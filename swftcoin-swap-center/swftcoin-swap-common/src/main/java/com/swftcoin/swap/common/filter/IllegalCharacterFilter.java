package com.swftcoin.swap.common.filter;

import com.swftcoin.infrastructure.utils.ApplicationUtils;
import lombok.extern.slf4j.Slf4j;
import org.jsoup.Jsoup;
import org.jsoup.safety.Whitelist;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.servlet.*;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

@Component
@Slf4j
public class IllegalCharacterFilter  implements Filter {

    @Autowired
    private ApplicationUtils applicationUtils;



    @Override
    public void init(FilterConfig filterConfig) throws ServletException {

    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest httpServletRequest = (HttpServletRequest) servletRequest;
        BodyReaderHttpServletRequestWrapper mRequestWrapper = new BodyReaderHttpServletRequestWrapper(httpServletRequest);
        // 不过滤某些请求
        String[] noFilterUri = applicationUtils.getNoFilterUri().split(",");
        List<String> noFilterList = Arrays.asList(noFilterUri);
        if (!noFilterList.contains(mRequestWrapper.getRequestURI())) {
            String requetJson =mRequestWrapper.getBody();
            // log.info("Request Body:{}",requetJson);
            Whitelist whitelist = Whitelist.none();
            String cleanJson = Jsoup.clean(requetJson, whitelist);//采用JSOUP的白名单过滤
            cleanJson = cleanJson.replaceAll("java\\.", "forbidforbidforbid")
                    .replaceAll("JEditorPane", "forbidforbidforbid")
                    .replaceAll("javascript", "forbidforbidforbid")
                    .replaceAll("[$][{]", "forbidforbidforbid");
            // log.info("Clean Request Body:{}",cleanJson);
            mRequestWrapper.setBody(cleanJson);
        }
        filterChain.doFilter(mRequestWrapper,servletResponse);
    }

    @Override
    public void destroy() {

    }
}
