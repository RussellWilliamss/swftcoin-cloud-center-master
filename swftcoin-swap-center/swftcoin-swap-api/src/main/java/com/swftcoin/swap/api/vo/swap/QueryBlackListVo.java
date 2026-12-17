package com.swftcoin.swap.api.vo.swap;

public class QueryBlackListVo {
    private String score;

    public String getScore() {
        return score;
    }

    public void setScore(String score) {
        this.score = score;
    }

    public QueryBlackListVo(String score) {
        this.score = score;
    }

    @Override
    public String toString() {
        return "QueryBlackListVo{" +
                "score='" + score + '\'' +
                '}';
    }
}
