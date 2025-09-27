package com.happy.newjava;

public class JsonStrTest {
    public static void main(String[] args) {
        // 新的存放json字符串的形式
        String jsonStr = """
                {   
                    "name":"lisi",
                    "age":18
                }""";
        System.out.println("jsonStr = " + jsonStr);
    }
}
