package com.swftcoin.swap.domain.model.user;

import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSON;
import com.swftcoin.db.dao.userAccount.UserAccountPO;
import com.swftcoin.infrastructure.common.ResponseErrorCodeEnum;
import com.swftcoin.infrastructure.exception.BusinessException;
import com.swftcoin.swap.api.request.BaseReqModel;
import com.swftcoin.swap.api.request.scatter.PlaceOrderReq;
import com.swftcoin.swap.domain.model.order.ScatterOrderDO;
import com.swftcoin.swap.infrastructure.utils.DataUtils;
import com.swftcoin.swap.infrastructure.utils.RedisUtil;
import com.swftcoin.swap.infrastructure.utils.ServiceUtilMS;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.StringUtils;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;
import java.util.Objects;

@Data
@Slf4j
public class UserLoginDO {


    private SourceTypeEnum sourceType;

    private String equipmentNo;

    private String sessionUuid;

    private String userNo;

    private boolean isLogin;

    private HttpServletRequest request;

    private String ip;

    private Integer port;


    public UserLoginDO(BaseReqModel req) {
        this.setUserNo(req.getUserNo());
        this.setSourceType(SourceTypeEnum.getEnumByCode(req.getSourceType()));
        this.setEquipmentNo(req.getEquipmentNo());
        this.setSessionUuid(req.getSessionUuid());
        this.setLogin(this.checkLogin());

        if(!ObjectUtil.isEmpty(RequestContextHolder.getRequestAttributes()) ){
            this.setRequest( ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest());
        }

        if(!ObjectUtil.isEmpty(this.getRequest())){
            String ip = request.getHeader("ip");
            String port = request.getHeader("port");
            if (!StringUtils.isEmpty(ip)){
                this.setIp(ip);
            }else {
                this.setIp(getRemoteIp(request));
            }
            if (!StringUtils.isEmpty(port)){
                this.setPort(Integer.valueOf(port));
            }else {
                this.setPort(request.getRemotePort());
            }
        }


        //防止用户名大小写问题,重新赋值
        if(isLogin){
            UserAccountPO userAccountPO = ServiceUtilMS.getManagerUtils().getUserAccountMapper().selectByUserNo(userNo);
            if(!ObjectUtil.isEmpty(userAccountPO) && !ObjectUtil.isEmpty(userAccountPO.getUserNo())){
                this.userNo = userAccountPO.getUserNo();
                req.setUserNo(userAccountPO.getUserNo());
            }
        }
    }


    public UserLoginDO() {

    }

    public UserLoginDO(String userNo, String equipmentNo, String sourceType, String ip, String port) {
        this.setUserNo(userNo);
        this.setEquipmentNo(equipmentNo);
        this.setSourceType(SourceTypeEnum.getEnumByCode(sourceType));
        this.setIp(ip);
        this.setPort(port == null ? null: Integer.parseInt(port));
    }


    /**
     * 判定另外一个用户是否是本人
     *
     * @param otherUser
     * @return true —— 本人
     * false —— 非本人
     */
    public boolean isMyself(UserLoginDO otherUser) {
        if (this.equals(otherUser)) {
            return true;
        } else {
            return false;
        }
    }

    /**
     * 判断移动端用户是否登录
     */
    public boolean checkLogin(RedisUtil redisUtil) throws BusinessException {

        if (ObjectUtil.isEmpty(sourceType)
                || ObjectUtil.isEmpty(equipmentNo)
                || ObjectUtil.isEmpty(userNo)){
            return false;
        }

        if ((SourceTypeEnum.ANDROID.equals(sourceType) || SourceTypeEnum.IOS.equals(sourceType))
                && !ObjectUtil.isEmpty(sessionUuid) ) {

            // App端的登录状态判断，使用redis中的状态信息进行判断。表示是Android app或者是IOS app
            String res = redisUtil.get(userNo +
                    "-" + sessionUuid +
                    "-" + equipmentNo);
            return !StringUtils.isEmpty(res);
        }

        if (SourceTypeEnum.H5.equals(sourceType)) {
            // H5登录状态判断，使用Session进行判断
            try {
                String res = redisUtil.get(userNo +
                        "-" + sourceType +
                        "-" + equipmentNo);
                return !StringUtils.isEmpty(res);
            } catch (Exception e) {
                return false;
            }
        }

        return false;
    }

    /**
     * 判断用户是否登录
     */
    public boolean checkLogin() throws BusinessException {

        return checkLogin(ServiceUtilMS.getManagerUtils().getRedisUtil());
    }

    /**
     * 校验设备号是否存在
     *
     * @throws BusinessException
     */
    public UserLoginDO checkEquipmentNoExist(ResponseErrorCodeEnum responseErrorCodeEnum) throws BusinessException {

        BusinessException.thorwExceptionIfTrue(ObjectUtil.isEmpty(equipmentNo), responseErrorCodeEnum);
        return this;
    }

    /**
     * 校验sourceType是否存在
     *
     * @throws BusinessException
     */
    public UserLoginDO checkSourceTypeExist(ResponseErrorCodeEnum responseErrorCodeEnum) throws BusinessException {

        BusinessException.thorwExceptionIfTrue(ObjectUtil.isEmpty(sourceType), responseErrorCodeEnum);
        return this;
    }

    /**
     * 校验sessionUuid是否存在
     *
     * @throws BusinessException
     */
    public UserLoginDO checkSessionUuidExist(ResponseErrorCodeEnum responseErrorCodeEnum) throws BusinessException {

        BusinessException.thorwExceptionIfTrue(
                !SourceTypeEnum.H5.equals(sourceType) && ObjectUtil.isEmpty(sessionUuid) && !ObjectUtil.isEmpty(userNo),
                responseErrorCodeEnum
        );
        return this;
    }


    public UserLoginDO build(){
        return this;
    }

    public AccountDO createAccountDO() {

        return new AccountDO(this);
    }

    public UserLoginDO thorwExceptionIfNotLogin() {
        BusinessException.thorwExceptionIfTrue(!isLogin, ResponseErrorCodeEnum.NOT_LOGIN);
        return this;
    }



    public enum SourceTypeEnum {

        ANDROID("ANDROID", "安卓"),
        IOS("IOS", "ios"),
        H5("H5", "H5"),
        EMPTY("" , ""),

        ;

        private String code;


        private String value;

        SourceTypeEnum(String code, String value) {
            this.code = code;
            this.value = value;
        }


        public String getValue() {
            return value;
        }

        public String getCode() {
            return code;
        }

        public static UserLoginDO.SourceTypeEnum getEnumByCode(String type){
            if(ObjectUtil.isEmpty(type)){
                return null;
            }

            for (UserLoginDO.SourceTypeEnum value : values()) {
                if(value.getCode().equalsIgnoreCase(type)){
                    return value;
                }
            }
            return null;
        }
    }

    public static String getRemoteIp(HttpServletRequest request){

        return DataUtils.getRemoteIp(request);
    }

}