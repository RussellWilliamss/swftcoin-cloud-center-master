package com.swftcoin.infrastructure.utils;
/**
 * Created by 郑明亮 on 2017/11/17 12:03.
 */


import java.io.*;

/**
 * @author 郑明亮   @email 1072307340@qq.com
 * @version 1.0
 * @time 2017/11/17 12:03
 * @description <p> </p>
 */
public class IOUtils {


    private IOUtils(){
        throw new UnsupportedOperationException("you can not instant me");
    }

    /**
     * 将输入流转换为byte[]
     *
     * @param is 输入流
     * @return
     */
    public static byte[] isToBytes(InputStream is) {

        ByteArrayOutputStream temp = null;
        byte[] buffer = new byte[1024];
        int len = 0;
        try(ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
            while ((len = is.read(buffer)) != -1) {
                bos.write(buffer, 0, len);
            }
            bos.flush();
            temp = bos;
        } catch (IOException e) {
            e.printStackTrace();
        }

        return temp != null ?temp.toByteArray() : new byte[0];
    }
 
    /**
     * 将输出流转化为输入流
     * @return
     * @author vefuwell
     */
    public static InputStream out2In(OutputStream out) {
		ByteArrayOutputStream baos = new ByteArrayOutputStream();
		baos = (ByteArrayOutputStream) out;
		ByteArrayInputStream swapStream = new ByteArrayInputStream(baos.toByteArray());
		return swapStream;
    }

    /**
     * @param closeable
     */
    public static void close(Closeable closeable) {
        try {
            if (closeable != null) {
                closeable.close();
            }
        } catch (IOException e) {
            System.out.println("流关闭异常" + e.getMessage());
        }
    }

}
