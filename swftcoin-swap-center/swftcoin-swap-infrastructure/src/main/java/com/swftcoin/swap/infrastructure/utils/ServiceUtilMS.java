package com.swftcoin.swap.infrastructure.utils;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * 
 * @ClassName:ServiceUtilMS
 * @Description:
 * @author: wxz
 *
 */
@Component
public class ServiceUtilMS {
    private static ManagerUtils managerUtils;

    public static ManagerUtils getManagerUtils() {
        return managerUtils;
    }

    @Autowired
    public void setManagerUtils(ManagerUtils managerUtils) {
        ServiceUtilMS.managerUtils = managerUtils;
    }
}
