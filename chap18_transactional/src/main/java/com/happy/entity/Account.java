package com.happy.entity;

import java.io.Serializable;
import lombok.Data;

/**
 * account
 */
@Data
public class Account implements Serializable {
    private String actNo;

    private Double balance;

    private static final long serialVersionUID = 1L;
}