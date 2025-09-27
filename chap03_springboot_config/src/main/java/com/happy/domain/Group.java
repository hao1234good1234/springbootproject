package com.happy.domain;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;

/**
 * 指定数据来源，将配置绑定到bean
 */
@Component
@ConfigurationProperties("group")
@PropertySource("classpath:group-info.properties")
public class Group {
    private String name;
    private int count;

    public void setName(String name) {
        this.name = name;
    }

    public void setCount(int count) {
        this.count = count;
    }

    @Override
    public String toString() {
        return "Group{" +
                "name='" + name + '\'' +
                ", count=" + count +
                '}';
    }
}
