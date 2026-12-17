package com.swftcoin.infrastructure.blockchain.model.gat;


import com.swftcoin.infrastructure.blockchain.model.BaseChainModel;

/**
 * @ClassName:GatSendModel
 * @Description:
 * @author: Boris
 */
public class GatSendModel extends BaseChainModel {

	public String sourceAccountId;

	public String label;
	
	private String targetAccountId;

	private String amount;

	private String memo;

	public GatSendModel(BaseChainModel model, String sourceAccountId, String label,
                        String targetAccountId, String amount, String memo) {
        super(model.getSerialNo(), model.getTimeStamp(), model.getChannelNo(), model.getSign());
        this.sourceAccountId = sourceAccountId;
        this.targetAccountId = targetAccountId;
        this.amount = amount;
        this.memo = memo;
        this.label = label;
    }

	public GatSendModel() {
		super();
	}

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getSourceAccountId() {
        return sourceAccountId;
    }

    public void setSourceAccountId(String sourceAccountId) {
        this.sourceAccountId = sourceAccountId;
    }

    public String getTargetAccountId() {
        return targetAccountId;
    }

    public void setTargetAccountId(String targetAccountId) {
        this.targetAccountId = targetAccountId;
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public String getMemo() {
        return memo;
    }

    public void setMemo(String memo) {
        this.memo = memo;
    }
}
