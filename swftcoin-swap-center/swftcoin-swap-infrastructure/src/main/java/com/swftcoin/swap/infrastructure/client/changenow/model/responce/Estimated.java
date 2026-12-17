package com.swftcoin.swap.infrastructure.client.changenow.model.responce;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/**
 * Created by samosudovd on 07/06/2018.
 */

public class Estimated {

        @Expose
        @SerializedName("estimatedAmount")
        private Float estimatedAmount;
        @Expose
        @SerializedName("networkFee")
        private Float networkFee;
        @Expose
        @SerializedName("transactionSpeedForecast")
        private String transactionSpeedForecast;
        @Expose
        @SerializedName("warningMessage")
        private String warningMessage;

        public Float getEstimatedAmount() {
                return estimatedAmount;
        }

        public void setEstimatedAmount(Float estimatedAmount) {
                this.estimatedAmount = estimatedAmount;
        }

        public Float getNetworkFee() {
                return networkFee;
        }

        public void setNetworkFee(Float networkFee) {
                this.networkFee = networkFee;
        }

        public String getTransactionSpeedForecast() {
                return transactionSpeedForecast;
        }

        public void setTransactionSpeedForecast(String transactionSpeedForecast) {
                this.transactionSpeedForecast = transactionSpeedForecast;
        }

        public String getWarningMessage() {
                return warningMessage;
        }

        public void setWarningMessage(String warningMessage) {
                this.warningMessage = warningMessage;
        }

        @Override
        public String toString() {
                return "Estimated{" +
                        "estimatedAmount=" + estimatedAmount +
                        ", networkFee=" + networkFee +
                        ", transactionSpeedForecast='" + transactionSpeedForecast + '\'' +
                        ", warningMessage='" + warningMessage + '\'' +
                        '}';
        }
}
