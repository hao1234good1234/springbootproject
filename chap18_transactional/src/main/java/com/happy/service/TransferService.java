package com.happy.service;

import java.io.IOException;

public interface TransferService {
    void other(String fromActNO, String toActNO, Double money) ;
    void transfer(String fromActNO, String toActNO, Double money) ;
}
