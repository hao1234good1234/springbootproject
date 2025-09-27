package com.happy.entity;

import lombok.Builder;
import lombok.Data;
import lombok.Singular;

import java.util.List;

/**
 * 使用Lombok的Builder模式来实现建造模式
 */
@Data
@Builder
public class User {
    private String name;
    private int age;
    // 当需要添加集合时，使用@Singular
    @Singular("addHobby")
    private List<String> hobbys;
}
