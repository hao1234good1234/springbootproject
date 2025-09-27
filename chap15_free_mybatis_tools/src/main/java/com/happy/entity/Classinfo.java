package com.happy.entity;

import java.io.Serializable;
import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * 班级信息
 * classinfo
 */
@Data
@AllArgsConstructor
public class Classinfo implements Serializable {
    /**
     * 主键
     */
    private Integer id;

    /**
     * 创建时间
     */
    private Date createdTime;

    /**
     * 班级名
     */
    private String className;

    private static final long serialVersionUID = 1L;

    public Classinfo(String className, Date createdTime) {
        this.createdTime = createdTime;
        this.className = className;
    }
}