package com.happy.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * lombok注解
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
//生成必须的构造方法。
// 如果类中有 final 修饰的实例变量，则生成带有该实例变量的构造方法：
// 如果类中没有 final 修饰的实例变量，则自动添加无参数构造方法。
//@RequiredArgsConstructor
public class Person {
    private String name;
    private int age;
}
