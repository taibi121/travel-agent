package com.han.agent.common;

import lombok.Data;

@Data
public class PageRequest {

    private long page = 1;

    private long size = 10;

    private String sortField;

    private String sortOrder;
}
