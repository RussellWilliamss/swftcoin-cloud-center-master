package com.swftcoin.infrastructure.utils;

import com.alibaba.fastjson.util.IOUtils;

import java.io.PrintWriter;
import java.io.StringWriter;

/**
 * 处理异常工具类
 *
 * @ClassName:ExceptionUtils
 * @Description:
 * @author: admin
 */
public class ExceptionUtils {

    /**
     * 获取错误信息
     *
     * @param e
     * @return
     */
    public static String getExceptionMsg(Exception e) {
        StringWriter writer = new StringWriter();
        PrintWriter printWriter = new PrintWriter(writer);
        e.printStackTrace(printWriter);
        return writer.toString();
    }

    /**
     * 获取堆栈异常信息
     *
     * @param e
     * @return
     * @author 郑明亮
     */
    public static String getStackTrace(Throwable e) {
        String detail = null;
        StringWriter sw = null;
        PrintWriter pw = null;
        try {
            sw = new StringWriter();
            pw = new PrintWriter(sw);
            e.printStackTrace(pw);
            detail = sw.toString();
        } catch (Exception e1) {
            e1.printStackTrace();
        } finally {
            IOUtils.close(pw);
            IOUtils.close(sw);
        }
        return detail;
    }
}
