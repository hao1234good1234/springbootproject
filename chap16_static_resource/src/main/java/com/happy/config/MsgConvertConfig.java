package com.happy.config;

import com.happy.msgconvert.YamlHttpMessageConverter;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.util.List;

@Configuration
public class MsgConvertConfig implements WebMvcConfigurer {
    @Override
    public void extendMessageConverters(List<HttpMessageConverter<?>> converters) {
        // 添加YamlHttpMessageConverter 到 converters 中
        // 属性index 为 0，表示优先级最高，会优先使用
        // 如果不设置为0，当转换yaml格式的字符串时，默认的MappingJackson2HttpMessageConverter转换器会优先进行转换，
        // 会出现明明已经禁用了yaml的文档开始标记，但是输出后还是有"---"文档开始标记，也就是说自定义的消息转换器没有生效，
        // 所以需要将自定义的消息转换器设置为优先级最高，也就是index=0
        converters.add(0, new YamlHttpMessageConverter());
    }
}
