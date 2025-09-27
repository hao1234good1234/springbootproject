package com.happy.entity;

import lombok.Data;

import java.io.Serializable;

/**
 * student
 */
@Data
public class Student implements Serializable {
    private Integer id;

    private String name;

    private Integer age;

    private static final long serialVersionUID = 1L;
}