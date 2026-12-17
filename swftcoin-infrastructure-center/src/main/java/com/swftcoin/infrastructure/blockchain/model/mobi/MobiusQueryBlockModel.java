package com.swftcoin.infrastructure.blockchain.model.mobi;

import com.swftcoin.infrastructure.blockchain.model.BaseChainModel;

/**
 * 
 * @ClassName:MobiusQueryBlockModel
 * @Description:
 * @author: Boris
 *
 */
public class MobiusQueryBlockModel extends BaseChainModel {
	/**
	 * 交易id
	 */
	private String trxId;

	public MobiusQueryBlockModel(String serialNo, String timeStamp, String channelNo, String sign, String trxId) {
		super(serialNo, timeStamp, channelNo, sign);
		this.trxId = trxId;
	}

	public MobiusQueryBlockModel() {
		super();
	}

	public String getTrxId() {
		return trxId;
	}

	public void setTrxId(String trxId) {
		this.trxId = trxId;
	}
}
