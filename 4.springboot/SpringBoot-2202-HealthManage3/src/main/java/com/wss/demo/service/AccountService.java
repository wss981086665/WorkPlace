package com.wss.demo.service;

import com.wss.demo.domain.TransferDetail;

public interface AccountService {

    /**
     * 转账
     * @param transferDetail
     * @return
     */
    public String transfer(TransferDetail transferDetail);
}