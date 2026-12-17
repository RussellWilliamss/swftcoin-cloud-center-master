package com.swftcoin.swap.api.vo.swap;

import java.io.Serializable;
import java.util.List;

public class QueryOrderDetailsVO implements Serializable {
    private List<QueryOrderDetailsVOS> orders;
    private String total;

    public List<QueryOrderDetailsVOS> getOrders() {
        return orders;
    }

    public void setOrders(List<QueryOrderDetailsVOS> orders) {
        this.orders = orders;
    }

    public String getTotal() {
        return total;
    }

    public void setTotal(String total) {
        this.total = total;
    }

    @Override
    public String toString() {
        return "QueryOrderDetailsVO{" +
                "orders=" + orders +
                ", total='" + total + '\'' +
                '}';
    }
}
