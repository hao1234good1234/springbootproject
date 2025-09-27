package com.happy.config;

import com.happy.filter.MyFilter;
import com.happy.listener.MyListener;
import com.happy.servlet.MyServlet;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.boot.web.servlet.ServletListenerRegistrationBean;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppMvcConfig {
    // 注册Servlet
    @Bean
    public ServletRegistrationBean servletRegistrationBean(){
        //1、创建servlet
        MyServlet myServlet = new MyServlet();
        //2、创建servlet的注册器
        ServletRegistrationBean<MyServlet> servletServletRegistrationBean = new ServletRegistrationBean<>();
        //3、把自定义的servlet交给注册器
        servletServletRegistrationBean.setServlet(myServlet);
        //4、配置映射
        servletServletRegistrationBean.addUrlMappings("/myservlet", "/myservlet2");
        return servletServletRegistrationBean;

    }
    // 注册Filter
    @Bean
    public FilterRegistrationBean filterRegistrationBean(){
        //1、创建filter
        MyFilter myFilter = new MyFilter();
        //2、创建filter的注册器
        FilterRegistrationBean<MyFilter> filterFilterRegistrationBean = new FilterRegistrationBean<>();
        //3、把自定义的filter交给注册器
        filterFilterRegistrationBean.setFilter(myFilter);
        //4、配置映射
        filterFilterRegistrationBean.addUrlPatterns("/*");
        return filterFilterRegistrationBean;
    }
    // 注册listener
    @Bean
    public ServletListenerRegistrationBean servletListenerRegistrationBean(){
        //1、创建listener
        MyListener myListener = new MyListener();
        //2、创建listener的注册器
        ServletListenerRegistrationBean<MyListener> servletListenerRegistrationBean = new ServletListenerRegistrationBean<>();
        //3、把自定义的listener交给注册器
        servletListenerRegistrationBean.setListener(myListener);
        return servletListenerRegistrationBean;
    }
}
