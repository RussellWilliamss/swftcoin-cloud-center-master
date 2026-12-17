package com.swftcoin.swap.common.utils;

import com.swftcoin.infrastructure.common.Constants;
import org.apache.commons.lang3.StringUtils;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class NumberValidationUtils {

    /**
     * 乘方
     * @param num
     * @return
     */
    public static String pow(Integer num, Integer n) {
        BigDecimal decimal1 = new BigDecimal(num);
        return decimal1.pow(n).toPlainString();
    }

    public static String multiply(String multiply1, String multiply2, int point) {
        BigDecimal multiply1Big = new BigDecimal(multiply1);
        BigDecimal multiply2Big = new BigDecimal(multiply2);
        return cutByPoint(multiply1Big.multiply(multiply2Big).toPlainString(), point);
    }

    /**
     * 除法
     *
     * @param divide1
     * @param divide2
     * @param point
     * @return
     */
    public static String divide(String divide1, String divide2, int point) {
        BigDecimal divide1Big = new BigDecimal(divide1);
        BigDecimal divide2Big = new BigDecimal(divide2);
        return cutByPoint(divide1Big.divide(divide2Big, Constants.SYS_DECIMAL_NUMBER_18, BigDecimal.ROUND_HALF_UP)
                .toPlainString(), point);
    }

    /**
     * 两个金额相减
     *
     * @param subtract1
     * @param subtract2
     * @return subtract1 - subtract2
     */
    public static String subtract(String subtract1, String subtract2, int point) {
        BigDecimal subtract1Big = new BigDecimal(subtract1);
        BigDecimal subtract2Big = new BigDecimal(subtract2);
        String result = cutByPoint(subtract1Big.subtract(subtract2Big).toPlainString(), point);
        return result;
    }

    /**
     * 小数截取
     *
     * @param amtStr
     * @param num
     * @return
     */
    public static String cutByPoint(String amtStr, int num) {
        String resu = new BigDecimal(amtStr).setScale(num, BigDecimal.ROUND_DOWN).toPlainString();
        resu = wipeEndzero(resu);
        return resu;
    }


    /**
     * 去除末尾的0
     *
     * @param amount
     * @return
     */
    public static String wipeEndzero(String amount) {
        if (!amount.contains(".")) {
            return amount;
        }
        return amount.replaceAll("0+?$", "").replaceAll("[.]$", "");
    }


    /**
     * 多个数相加
     * @param point 保留的小数点位数
     * @param nums 多个要相加的数组成的数组
     * @return
     */
    public static String add(int point, String... nums) {
        String result;
        if (nums != null && nums.length > 0) {
            BigDecimal addDecimal = new BigDecimal(0);
            for (String num : nums) {
                if (num == null) {
                    num = "0";
                }
                BigDecimal decimal = new BigDecimal(num);
                addDecimal = addDecimal.add(decimal);
            }

            result = cutByPoint(addDecimal.toPlainString(), point);
        } else {
            result = "0";
        }

        return result;
    }

    /**
     * 添加
     *
     * @param add1
     * @param add2
     * @param point
     * @return
     */
    public static String add(String add1, String add2, int point) {
        BigDecimal add1Big = new BigDecimal(add1);
        BigDecimal add2Big = new BigDecimal(add2);
        String result = cutByPoint(add1Big.add(add2Big).toPlainString(), point);
        return result;
    }

    /**
     * 16进制转成10进制
     *
     * @param
     */
    public static String hexToDecimal(String hexBalance) {
        return new BigInteger(hexBalance.replaceAll("^0[x|X]", ""), 16).toString();
    }

    /**
     * 任意进制转换
     *
     * @param number       数字
     * @param sourceDigits 源数字进制
     * @param targetDigits 目标数字进制
     * @return
     */
    public static String hexTransfer(String number, int sourceDigits, int targetDigits) {
        String[] ss = null;
        String returnStr = "";
        if (number.indexOf(".") != -1) {
            ss = number.split("\\.");
            String s1 = new BigInteger(ss[0], sourceDigits).toString(targetDigits);
            String s2 = new BigInteger(ss[1], sourceDigits).toString(targetDigits);
            returnStr = s1 + "." + s2;
        } else {
            ss = new String[]{number};
            returnStr = new BigInteger(ss[0], sourceDigits).toString(targetDigits);
        }
        return returnStr;
    }

    /**
     * 比较两个数大小
     *
     * @param number1
     * @param number2
     * @return
     */
    public static int compare(String number1, String number2) {
        BigDecimal decimal1 = new BigDecimal(number1);
        BigDecimal decimal2 = new BigDecimal(number2);
        return decimal1.compareTo(decimal2);
    }

    /**
     * 比较两个数绝对值的大小
     * @param number1
     * @param number2
     * @return
     * @author vefuwell
     */
    public static int compareAbs(String number1, String number2) {
        BigDecimal decimal1 = new BigDecimal(number1).abs();
        BigDecimal decimal2 = new BigDecimal(number2).abs();
        return decimal1.compareTo(decimal2);
    }

    /**
     * 判断某个数是否在某一个区间中 a,b 计算a和b的区间包含a也包含b
     * @param value
     * @param lowerBound 区间A
     * @param upperBound 区间B
     * @return
     * @author vefuwell
     */
    public static boolean isWithinInterval(String value, String lowerBound, String upperBound) {
        BigDecimal decimalValue = new BigDecimal(value);
        BigDecimal decimalLowerBound = new BigDecimal(lowerBound);
        BigDecimal decimalUpperBound = new BigDecimal(upperBound);
        int lowerCompare = decimalValue.compareTo(decimalLowerBound);
        int upperCompare = decimalValue.compareTo(decimalUpperBound);
        return lowerCompare >= 0 && upperCompare <= 0;
    }

    /**
     *  给一个数增加一个step点<br/>
     * <li>number = 23.112383,step=1,return 23.112384</li>
     * <li>number = 24,step=1,return <em>25</em></li>
     * <li>number = 23.112383,step=-3,return 23.112380</li>
     * @param number 数字
     * @param step 增加步长，可为负数
     * @return
     */
    public static String increaseStep(String number,int step) {
        if (StringUtils.isEmpty(number)) {
            return null;
        }
        int index = number.indexOf(".");
        int length = number.length();
        BigDecimal decimal;
        if(index !=-1){
            int offset = length - index - 1;
            decimal = new BigDecimal(number).movePointRight(offset).add(new BigDecimal(step)).movePointLeft(offset);
        }else{
            decimal = new BigDecimal(number).add(new BigDecimal(step));
        }

        return decimal.toPlainString();
    }

    public static String average(String number1, String number2, int point) {
        if (StringUtils.isEmpty(number1) || StringUtils.isEmpty(number2)) {
            return null;
        }
        String result = new BigDecimal(number1).add(new BigDecimal(number2)).divide(new BigDecimal(2)).toPlainString();
        return NumberValidationUtils.cutByPoint(result, point);
    }


    /**
     * 获取不大于的随机数
     * @param max
     * @return
     */
    public static double getRandomMax(double max){
        double random = Math.random();
        if(random > max){
            random = Math.abs(random*(1-random));
            if(random > max){
                return getRandomMax(max);
            }
        }
        return random;
    }

    public static int getAccuracy(String price) {
        price = cutByPoint(price, Constants.SYS_DECIMAL_NUMBER_18);
        if (!price.contains(".")) {
            return 0;
        }
        return price.split("\\.")[1].length();
    }

    public static int getAccuracyAll(String price) {
        if (!price.contains(".")) {
            return 0;
        }
        return price.split("\\.")[1].length();
    }
    /**
     * 获取两个数中最大的那个值
     * @param val1
     * @param val2
     * @return
     */
    public static String getMaxVal(String val1, String val2) {
        if (NumberValidationUtils.compare(val1, val2) > 0) {
            return val1;
        }
        return val2;
    }
    /**
     * 获取两个数中最小的那个值
     * @param val1
     * @param val2
     * @return
     */
    public static String getMinVal(String val1, String val2) {
        if (NumberValidationUtils.compare(val1, val2) > 0) {
            return val2;
        }
        return val1;
    }
    public static String getMinVal(String val1, String val2, String val3) {
        return getMinVal(getMinVal(val1, val2), val3);
    }

    public static String pow(String num, int n) {
        BigDecimal decimal1 = new BigDecimal(num);
        return decimal1.pow(n).toPlainString();
    }

    /**
     * 验证是否为货币金额：整数或者小数,可为0
     *
     * @param orginal
     * @return
     */
    public static boolean isCoinAmt(String orginal) {
        return isPositiveInteger(orginal) || isPositiveDecimal(orginal);
    }

    /**
     * 非负整数
     *
     * @param orginal
     * @return
     */
    public static boolean isPositiveInteger(String orginal) {
        return isMatch("^\\d+$", orginal);
    }

    /**
     * 非负浮点数
     *
     * @param orginal
     * @return
     */
    public static boolean isPositiveDecimal(String orginal) {
        return isMatch("\\d+\\.\\d+", orginal);
    }

    /**
     * 校验
     *
     * @param regex   表达式
     * @param orginal 参数
     * @return
     */
    private static boolean isMatch(String regex, String orginal) {
        if (orginal == null || orginal.trim().equals("")) {
            return false;
        }
        Pattern pattern = Pattern.compile(regex);
        Matcher isNum = pattern.matcher(orginal);
        return isNum.matches();
    }

    public static String intToPaddedHexString(int value, int minLength) {
        String hexString = Integer.toHexString(value);
        // 如果 hexString 的长度小于 minLength，则在前面添加零
        while (hexString.length() < minLength) {
            hexString = "0" + hexString;
        }
        return hexString;
    }
    public static String stringToPaddedHexString(String hexString, int minLength) {
        // 如果 hexString 的长度小于 minLength，则在前面添加零
        while (hexString.length() < minLength) {
            hexString = "0" + hexString;
        }
        return hexString;
    }
}
