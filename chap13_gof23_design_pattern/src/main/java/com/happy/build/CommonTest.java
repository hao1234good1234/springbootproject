package com.happy.build;

public class CommonTest {
    public static void main(String[] args) {
        Person person = Person.builder().name("lisi").age(18).build();
        System.out.println(person.getName());
        System.out.println(person.getAge());
        System.out.println(person);

        User user = User.builder()
                .name("libai")
                .age(19)
                .addHobby("swimming")
                .addHobby("soccer")
                .build();
        System.out.println(user);
    }
}
