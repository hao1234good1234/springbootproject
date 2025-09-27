package com.happy.newjava;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class CollectNewTest {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9);
        List<Integer> collect = list.stream().filter(i -> i % 2 == 0).collect(Collectors.toList());
        System.out.println(collect);
        //新的写法
        List<Integer> list1 = list.stream().filter(i -> i % 2 == 0).toList();
        System.out.println(list1);


    }
}
