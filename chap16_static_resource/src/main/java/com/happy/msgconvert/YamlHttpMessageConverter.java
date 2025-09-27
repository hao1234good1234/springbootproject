package com.happy.msgconvert;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
import com.fasterxml.jackson.dataformat.yaml.YAMLGenerator;
import com.happy.entity.User;
import org.springframework.http.HttpInputMessage;
import org.springframework.http.HttpOutputMessage;
import org.springframework.http.MediaType;
import org.springframework.http.converter.AbstractHttpMessageConverter;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.http.converter.HttpMessageNotWritableException;

import java.io.IOException;
import java.nio.charset.Charset;

public class YamlHttpMessageConverter extends AbstractHttpMessageConverter {
    // 创建一个对象映射器，用于将java对象转换为yaml格式的字符串
    // 创建一个yaml工厂，并禁用文档开始标记
    YAMLFactory factory = YAMLFactory.builder()
            .disable(YAMLGenerator.Feature.WRITE_DOC_START_MARKER)
            .build();

    ObjectMapper objectMapper = new ObjectMapper(factory);
    // 将转换器和媒体类型关联起来
    public YamlHttpMessageConverter() {
        super(new MediaType("application", "yaml", Charset.forName("UTF-8")));
    }

    // 这个方法用于指定消息转换器支持哪一种类型的对象
    @Override

    protected boolean supports(Class clazz) {
        return User.class.isAssignableFrom(clazz);
    }

    // 这个方法用于将输入流（yaml格式的字符串）转换为对象（java对象），类似于反序列化，类似于@RequestBody
    @Override
    protected Object readInternal(Class clazz, HttpInputMessage inputMessage) throws IOException, HttpMessageNotReadableException {
        // TODO: 实现反序列化逻辑
        return objectMapper.readValue(inputMessage.getBody(), clazz);
    }

    // 这个方法用于将java对象转换为输出流（yaml格式的字符串），类似于序列化，类似于@ResponseBody
    @Override
    protected void writeInternal(Object o, HttpOutputMessage outputMessage) throws IOException, HttpMessageNotWritableException {
        objectMapper.writeValue(outputMessage.getBody(), o);
    }
}
