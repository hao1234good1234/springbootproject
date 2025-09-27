package com.happy.build;

/**
 * 建造模式
 */
public class Person {
    // 私有的final属性
    private final String name;
    private final int age;
    // 私有的全参构造方法
    private Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
    // get方法
    public String getName() {
        return name;
    }
    public int getAge() {
        return age;
    }

    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }
    // 外部创建对象的入口
    public static PersonBuilder builder() {
        return new PersonBuilder();
    }
    // 静态内部类
    public static class PersonBuilder {
        private String name;
        private int age;
        public PersonBuilder name(String name) {
            this.name = name;
            return this; // 返回this可以实现链式调用
        }
        public PersonBuilder age(int age) {
            this.age = age;
            return this;
        }
        // 创建对象的最终方法
        public Person build() {
            return new Person(name, age);
        }
    }

}
