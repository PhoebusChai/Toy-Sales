package com.example.backend.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.example.backend.common.Result;
import com.example.backend.dto.CommentDTO;
import com.example.backend.dto.CommentQueryDTO;
import com.example.backend.dto.CommentReplyDTO;
import com.example.backend.interceptor.JwtInterceptor;
import com.example.backend.service.CommentService;
import com.example.backend.vo.CommentVO;
import com.example.backend.vo.CommentStatsVO;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * 评论控制器
 */
@RestController
@RequestMapping("/api/v1/comment")
@Validated
public class CommentController {
    
    @Autowired
    private CommentService commentService;
    
    /**
     * 发表评论
     */
    @PostMapping
    public Result<?> createComment(@Valid @RequestBody CommentDTO commentDTO,
                                                   HttpServletRequest request) {
        Long userId = JwtInterceptor.getUserId(request);
        Long commentId = commentService.createComment(userId, commentDTO);
        
        Map<String, Long> result = new HashMap<>();
        result.put("commentId", commentId);
        
        return Result.success(result);
    }
    
    /**
     * 获取评论列表
     */
    @GetMapping("/list")
    public Result<?> getCommentList(@RequestParam(required = false) Long productId,
                                                      @RequestParam(defaultValue = "1") Integer pageNum,
                                                      @RequestParam(defaultValue = "10") Integer pageSize,
                                                      @RequestParam(required = false) Integer rating) {
        CommentQueryDTO queryDTO = new CommentQueryDTO(productId, pageNum, pageSize);
        queryDTO.setRating(rating);
        queryDTO.setStatus(1); // 只显示可见的评论
        
        IPage<CommentVO> commentPage = commentService.getCommentPage(queryDTO);
        CommentStatsVO stats = commentService.getCommentStats(productId);
        
        Map<String, Object> result = new HashMap<>();
        result.put("list", commentPage.getRecords());
        result.put("total", commentPage.getTotal());
        result.put("pageNum", commentPage.getCurrent());
        result.put("pageSize", commentPage.getSize());
        result.put("pages", commentPage.getPages());
        result.put("avgRating", stats.getAvgRating());
        result.put("goodRate", stats.getGoodRate());
        
        return Result.success(result);
    }
    
    /**
     * 获取评论统计信息
     */
    @GetMapping("/stats")
    public Result<CommentStatsVO> getCommentStats(@RequestParam Long productId) {
        CommentStatsVO stats = commentService.getCommentStats(productId);
        return Result.success(stats);
    }
    
    /**
     * 商家回复评论
     */
    @PostMapping("/{commentId}/reply")
    public Result<Void> replyComment(@PathVariable Long commentId, 
                                    @Valid @RequestBody CommentReplyDTO replyDTO,
                                    HttpServletRequest request) {
        Long userId = JwtInterceptor.getUserId(request);
        // 这里可以添加权限检查，确保只有商家可以回复
        
        commentService.replyComment(commentId, replyDTO);
        return Result.success();
    }
    
    /**
     * 获取用户的评论列表
     */
    @GetMapping("/user")
    public Result<Map<String, Object>> getUserCommentList(@RequestParam(defaultValue = "1") Integer pageNum,
                                                           @RequestParam(defaultValue = "10") Integer pageSize,
                                                           HttpServletRequest request) {
        Long userId = JwtInterceptor.getUserId(request);
        
        IPage<CommentVO> commentPage = commentService.getUserCommentPage(userId, pageNum, pageSize);
        
        Map<String, Object> result = new HashMap<>();
        result.put("list", commentPage.getRecords());
        result.put("total", commentPage.getTotal());
        result.put("pageNum", commentPage.getCurrent());
        result.put("pageSize", commentPage.getSize());
        result.put("pages", commentPage.getPages());
        
        return Result.success(result);
    }
    
    /**
     * 检查用户是否已对订单中的商品进行评论
     */
    @GetMapping("/check")
    public Result<Map<String, Boolean>> checkUserComment(@RequestParam Long orderId,
                                                         @RequestParam Long productId,
                                                         HttpServletRequest request) {
        Long userId = JwtInterceptor.getUserId(request);
        boolean exists = commentService.checkUserCommentExists(userId, orderId, productId);
        
        Map<String, Boolean> result = new HashMap<>();
        result.put("exists", exists);
        
        return Result.success(result);
    }
    
    /**
     * 删除评论
     */
    @DeleteMapping("/{commentId}")
    public Result<Void> deleteComment(@PathVariable Long commentId, HttpServletRequest request) {
        Long userId = JwtInterceptor.getUserId(request);
        commentService.deleteComment(commentId, userId);
        return Result.success(null);
    }
    
    /**
     * 获取评论详情
     */
    @GetMapping("/{commentId}")
    public Result<CommentVO> getCommentDetail(@PathVariable Long commentId) {
        CommentVO commentVO = commentService.getCommentDetail(commentId);
        return Result.success(commentVO);
    }
    
    @Autowired
    private com.example.backend.mapper.ShopMapper shopMapper;
    
    /**
     * 获取店铺评论列表（商家端）
     */
    @GetMapping("/shop")
    public Result<Map<String, Object>> getShopCommentList(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) Integer status,
            HttpServletRequest request) {
        Long userId = JwtInterceptor.getUserId(request);
        
        // 根据用户ID获取店铺ID
        com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<com.example.backend.entity.Shop> query = 
            new com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<>();
        query.eq(com.example.backend.entity.Shop::getSellerId, userId);
        com.example.backend.entity.Shop shop = shopMapper.selectOne(query);
        
        if (shop == null) {
            return Result.error("您还没有店铺");
        }
        
        IPage<CommentVO> commentPage = commentService.getShopCommentPage(shop.getShopId(), pageNum, pageSize, status);
        
        Map<String, Object> result = new HashMap<>();
        result.put("list", commentPage.getRecords());
        result.put("total", commentPage.getTotal());
        result.put("pageNum", commentPage.getCurrent());
        result.put("pageSize", commentPage.getSize());
        result.put("pages", commentPage.getPages());
        
        return Result.success(result);
    }
}

