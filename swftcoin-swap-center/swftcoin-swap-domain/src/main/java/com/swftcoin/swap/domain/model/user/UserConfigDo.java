package com.swftcoin.swap.domain.model.user;

import lombok.Data;

@Data
public class UserConfigDo {

    private String userNo;
    private String secret;
    private String sourceFlag;
    private String ip;

    public UserConfigDo(String userNo, String secret, String sourceFlag) {
        this.userNo = userNo;
        this.secret = secret;
        this.sourceFlag = sourceFlag;
    }

    public UserConfigDo(String userNo, String secret, String sourceFlag, String ip) {
        this.userNo = userNo;
        this.secret = secret;
        this.sourceFlag = sourceFlag;
        this.ip = ip;
    }


}
