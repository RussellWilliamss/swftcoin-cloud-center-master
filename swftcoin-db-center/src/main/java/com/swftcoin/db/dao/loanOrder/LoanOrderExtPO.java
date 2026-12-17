package com.swftcoin.db.dao.loanOrder;

public class LoanOrderExtPO extends LoanOrderPO {
    private String orderBy ;
    private String orderStatusNotEquals ;

    public String getOrderBy() {
        return orderBy;
    }

    public void setOrderBy(String orderBy) {
        this.orderBy = orderBy;
    }

    public String getOrderStatusNotEquals() {
        return orderStatusNotEquals;
    }

    public void setOrderStatusNotEquals(String orderStatusNotEquals) {
        this.orderStatusNotEquals = orderStatusNotEquals;
    }
}
