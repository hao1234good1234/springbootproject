package com.happy.newjava;

public class RecordTest {
    public static void main(String[] args) {
        UserRecord happy = new UserRecord("happy", 18);
        System.out.println(happy.age());
        System.out.println(happy.name());

    }
}

class User {
    String name;
    int age;


    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
}
// 等同于上面的user类，不用写setter和getter方法
record UserRecord(String name, int age) {
}
