package com.example.backend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.backend.entity.Comment;
import com.example.backend.vo.CommentVO;
import com.example.backend.vo.CommentStatsVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 评论Mapper接口
 */
@Mapper
public interface CommentMapper extends BaseMapper<Comment> {
    
    /**
     * 分页查询评论列表（带用户信息）
     */
    IPage<CommentVO> selectCommentPageWithUser(Page<CommentVO> page, @Param("productId") Long productId, 
                                               @Param("rating") Integer rating, @Param("status") Integer status);
    
    /**
     * 获取评论统计信息
     */
    CommentStatsVO selectCommentStats(@Param("productId") Long productId);
    
    /**
     * 检查用户是否已对订单中的商品进行评论
     */
    int checkUserCommentExists(@Param("userId") Long userId, @Param("orderId") Long orderId, @Param("productId") Long productId);
    
    /**
     * 获取用户的评论列表
     */
    IPage<CommentVO> selectUserCommentPage(Page<CommentVO> page, @Param("userId") Long userId);
    
    /**
     * 获取商品的好评率
     */
    Double getGoodRate(@Param("productId") Long productId);
    
    /**
     * 获取商品的平均评分
     */
    Double getAvgRating(@Param("productId") Long productId);
    
    /**
     * 获取店铺的评论列表
     */
    IPage<CommentVO> selectShopCommentPage(Page<CommentVO> page, @Param("shopId") Long shopId, @Param("status") Integer status);
}

