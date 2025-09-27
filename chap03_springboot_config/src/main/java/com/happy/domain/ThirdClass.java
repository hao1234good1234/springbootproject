package com.happy.domain;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * 假设这个是一个第三方类，看如何将配置绑定到该类的对象上
 */

public class ThirdClass {
    private String name;
    private Integer age;

    public void setAge(Integer age) {
        this.age = age;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "ThirdClass{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }
}
