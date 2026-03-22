package com.example.backend.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.backend.dto.CommentDTO;
import com.example.backend.dto.CommentQueryDTO;
import com.example.backend.dto.CommentReplyDTO;
import com.example.backend.entity.Comment;
import com.example.backend.exception.BusinessException;
import com.example.backend.mapper.CommentMapper;
import com.example.backend.service.CommentService;
import com.example.backend.vo.CommentVO;
import com.example.backend.vo.CommentStatsVO;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 评论服务实现类
 */
@Service
public class CommentServiceImpl implements CommentService {
    
    @Autowired
    private CommentMapper commentMapper;
    
    @Override
    @Transactional
    public Long createComment(Long userId, CommentDTO commentDTO) {
        // 检查用户是否已对该订单中的商品进行评论
        if (checkUserCommentExists(userId, commentDTO.getOrderId(), commentDTO.getProductId())) {
            throw new BusinessException("您已经对该商品进行过评价");
        }
        
        // 创建评论
        Comment comment = new Comment();
        comment.setProductId(commentDTO.getProductId());
        comment.setOrderId(commentDTO.getOrderId());
        comment.setUserId(userId);
        comment.setRating(commentDTO.getRating());
        comment.setContent(commentDTO.getContent());
        comment.setImages(commentDTO.getImages());
        comment.setStatus(1); // 默认显示
        comment.setCreateTime(LocalDateTime.now());
        
        commentMapper.insert(comment);
        return comment.getCommentId();
    }
    
    @Override
    public IPage<CommentVO> getCommentPage(CommentQueryDTO queryDTO) {
        Page<CommentVO> page = new Page<>(queryDTO.getPageNum(), queryDTO.getPageSize());
        return commentMapper.selectCommentPageWithUser(page, queryDTO.getProductId(), 
                queryDTO.getRating(), queryDTO.getStatus());
    }
    
    @Override
    public CommentStatsVO getCommentStats(Long productId) {
        return commentMapper.selectCommentStats(productId);
    }
    
    @Override
    @Transactional
    public void replyComment(Long commentId, CommentReplyDTO replyDTO) {
        Comment comment = commentMapper.selectById(commentId);
        if (comment == null) {
            throw new BusinessException("评论不存在");
        }
        
        comment.setReply(replyDTO.getReply());
        comment.setReplyTime(LocalDateTime.now());
        
        commentMapper.updateById(comment);
    }
    
    @Override
    public IPage<CommentVO> getUserCommentPage(Long userId, Integer pageNum, Integer pageSize) {
        Page<CommentVO> page = new Page<>(pageNum, pageSize);
        return commentMapper.selectUserCommentPage(page, userId);
    }
    
    @Override
    public boolean checkUserCommentExists(Long userId, Long orderId, Long productId) {
        return commentMapper.checkUserCommentExists(userId, orderId, productId) > 0;
    }
    
    @Override
    @Transactional
    public void deleteComment(Long commentId, Long userId) {
        Comment comment = commentMapper.selectById(commentId);
        if (comment == null) {
            throw new BusinessException("评论不存在");
        }
        
        if (!comment.getUserId().equals(userId)) {
            throw new BusinessException("无权限删除该评论");
        }
        
        // 软删除：设置状态为隐藏
        comment.setStatus(0);
        commentMapper.updateById(comment);
    }
    
    @Override
    public CommentVO getCommentDetail(Long commentId) {
        Comment comment = commentMapper.selectById(commentId);
        if (comment == null) {
            throw new BusinessException("评论不存在");
        }
        
        // 这里可以添加更多逻辑，比如获取用户信息等
        CommentVO commentVO = new CommentVO();
        BeanUtils.copyProperties(comment, commentVO);
        
        return commentVO;
    }
    
    @Override
    public IPage<CommentVO> getShopCommentPage(Long shopId, Integer pageNum, Integer pageSize, Integer status) {
        Page<CommentVO> page = new Page<>(pageNum, pageSize);
        return commentMapper.selectShopCommentPage(page, shopId, status);
    }
}

