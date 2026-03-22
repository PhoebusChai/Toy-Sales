package com.example.backend.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.backend.dto.CommentDTO;
import com.example.backend.dto.CommentQueryDTO;
import com.example.backend.dto.CommentReplyDTO;
import com.example.backend.entity.Comment;
import com.example.backend.vo.CommentVO;
import com.example.backend.vo.CommentStatsVO;

/**
 * 评论服务接口
 */
public interface CommentService {
    
    /**
     * 发表评论
     */
    Long createComment(Long userId, CommentDTO commentDTO);
    
    /**
     * 分页查询评论列表
     */
    IPage<CommentVO> getCommentPage(CommentQueryDTO queryDTO);
    
    /**
     * 获取评论统计信息
     */
    CommentStatsVO getCommentStats(Long productId);
    
    /**
     * 商家回复评论
     */
    void replyComment(Long commentId, CommentReplyDTO replyDTO);
    
    /**
     * 获取用户的评论列表
     */
    IPage<CommentVO> getUserCommentPage(Long userId, Integer pageNum, Integer pageSize);
    
    /**
     * 检查用户是否已对订单中的商品进行评论
     */
    boolean checkUserCommentExists(Long userId, Long orderId, Long productId);
    
    /**
     * 删除评论（软删除）
     */
    void deleteComment(Long commentId, Long userId);
    
    /**
     * 获取评论详情
     */
    CommentVO getCommentDetail(Long commentId);
    
    /**
     * 获取店铺评论列表
     */
    IPage<CommentVO> getShopCommentPage(Long shopId, Integer pageNum, Integer pageSize, Integer status);
}

