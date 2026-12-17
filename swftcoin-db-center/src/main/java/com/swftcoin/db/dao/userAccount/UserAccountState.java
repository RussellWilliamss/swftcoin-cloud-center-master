package com.swftcoin.db.dao.userAccount;

import java.util.Random;

public class UserAccountState extends UserAccountPO {

    //额外验证
    private String additionalVerification;
    //是否开启谷歌验证
    private String isGoogleAuthAvail;
    //是否已进行邮箱验证(验证码登录不用在验证邮箱)
    private String isEmailVerification;
    //是否是邮箱用户
    private String isBindEmail;
    //随机码
    private String randomCode;

    public String getRandomCode(int codeLength) {
        String code = "";
        for (int i = 0; i < codeLength; i++) {
            code += new Random().nextInt(10);
        }
        return code;
    }

    public UserAccountState(String isGoogleAuthAvail, String isEmailVerification, String isBindEmail) {
        this.additionalVerification = "Y";
        this.isGoogleAuthAvail = isGoogleAuthAvail;
        this.isEmailVerification = isEmailVerification;
        this.isBindEmail = isBindEmail;
        this.randomCode = this.getRandomCode(6);
    }

    public String getAdditionalVerification() {
        return additionalVerification;
    }

    public String getIsGoogleAuthAvail() {
        return isGoogleAuthAvail;
    }

    public void setIsGoogleAuthAvail(String isGoogleAuthAvail) {
        this.isGoogleAuthAvail = isGoogleAuthAvail;
    }

    public String getRandomCode() {
        return randomCode;
    }

    public void setAdditionalVerification(String additionalVerification) {
        this.additionalVerification = additionalVerification;
    }

    public String getIsEmailVerification() {
        return isEmailVerification;
    }

    public void setIsEmailVerification(String isEmailVerification) {
        this.isEmailVerification = isEmailVerification;
    }

    public String getIsBindEmail() {
        return isBindEmail;
    }

    public void setIsBindEmail(String isBindEmail) {
        this.isBindEmail = isBindEmail;
    }

    public void setRandomCode(String randomCode) {
        this.randomCode = randomCode;
    }
}
