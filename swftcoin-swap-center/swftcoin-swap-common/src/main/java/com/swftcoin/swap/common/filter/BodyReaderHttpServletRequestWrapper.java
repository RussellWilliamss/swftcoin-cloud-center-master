package com.swftcoin.swap.common.filter;
/**
 * Created by 郑明亮 on 2018/5/30 10:37.
 */


import com.swftcoin.infrastructure.utils.IOUtils;

import javax.servlet.ReadListener;
import javax.servlet.ServletInputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletRequestWrapper;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;

/**
 * <ol>
 * 2018/5/30 10:37 <br>
 * <p>
 * </ol>
 *
 * @author 郑明亮
 * @version 1.0
 */
public class BodyReaderHttpServletRequestWrapper extends HttpServletRequestWrapper{


    private  byte[] body ;
    /**
     * Constructs a request object wrapping the given request.
     *
     * @param request
     * @throws IllegalArgumentException if the request is null
     */
    public BodyReaderHttpServletRequestWrapper(HttpServletRequest request) {
        super(request);
        try {
            body = IOUtils.isToBytes(request.getInputStream());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void setBody(String body){
        this.body = body.getBytes(Charset.forName("UTF-8"));
    }

    public String getBody(){
        if( body != null){
            return new String(body, Charset.forName("UTF-8"));
        }
        return "";
    }

    @Override
    public ServletInputStream getInputStream() throws IOException {
        final ByteArrayInputStream bais = new ByteArrayInputStream(body);

        return new ServletInputStream(){
            @Override
            public boolean isFinished() {
                return true;
            }

            @Override
            public boolean isReady() {
                return true;
            }

            @Override
            public void setReadListener(ReadListener readListener) {

            }

            @Override
            public int read() throws IOException {
                return bais.read();
            }
        } ;
    }

    @Override
    public BufferedReader getReader() throws IOException {
        return new BufferedReader(new InputStreamReader(getInputStream()));
    }
}
