package com.example.backend.vo;

import java.util.List;

/**
 * 评论统计VO
 */
public class CommentStatsVO {
    
    private Double avgRating;
    
    private Double goodRate;
    
    private Integer totalCount;
    
    private Integer goodCount;
    
    private Integer mediumCount;
    
    private Integer badCount;
    
    // 构造函数
    public CommentStatsVO() {}
    
    public CommentStatsVO(Double avgRating, Double goodRate, Integer totalCount, 
                         Integer goodCount, Integer mediumCount, Integer badCount) {
        this.avgRating = avgRating;
        this.goodRate = goodRate;
        this.totalCount = totalCount;
        this.goodCount = goodCount;
        this.mediumCount = mediumCount;
        this.badCount = badCount;
    }
    
    // Getter和Setter方法
    public Double getAvgRating() {
        return avgRating;
    }
    
    public void setAvgRating(Double avgRating) {
        this.avgRating = avgRating;
    }
    
    public Double getGoodRate() {
        return goodRate;
    }
    
    public void setGoodRate(Double goodRate) {
        this.goodRate = goodRate;
    }
    
    public Integer getTotalCount() {
        return totalCount;
    }
    
    public void setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
    }
    
    public Integer getGoodCount() {
        return goodCount;
    }
    
    public void setGoodCount(Integer goodCount) {
        this.goodCount = goodCount;
    }
    
    public Integer getMediumCount() {
        return mediumCount;
    }
    
    public void setMediumCount(Integer mediumCount) {
        this.mediumCount = mediumCount;
    }
    
    public Integer getBadCount() {
        return badCount;
    }
    
    public void setBadCount(Integer badCount) {
        this.badCount = badCount;
    }
    
    @Override
    public String toString() {
        return "CommentStatsVO{" +
                "avgRating=" + avgRating +
                ", goodRate=" + goodRate +
                ", totalCount=" + totalCount +
                ", goodCount=" + goodCount +
                ", mediumCount=" + mediumCount +
                ", badCount=" + badCount +
                '}';
    }
}

