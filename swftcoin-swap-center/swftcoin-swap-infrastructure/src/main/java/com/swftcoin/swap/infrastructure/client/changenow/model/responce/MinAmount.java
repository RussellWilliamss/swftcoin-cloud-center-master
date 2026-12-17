package com.swftcoin.swap.infrastructure.client.changenow.model.responce;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/**
 * Created by samosudovd on 07/06/2018.
 */

public class MinAmount {

        @Expose
        @SerializedName("minAmount")
        Float minAmount;

        public Float getMinAmount() {
                return minAmount;
        }

        public void setMinAmount(Float minAmount) {
                this.minAmount = minAmount;
        }

        @Override
        public String toString() {
                return "MinAmount{" +
                        "minAmount=" + minAmount +
                        '}';
        }
}
