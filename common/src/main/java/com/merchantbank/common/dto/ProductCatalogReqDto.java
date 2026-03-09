package com.merchantbank.common.dto;

import com.merchantbank.common.dao.ProductCatalogEntity;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.domain.Pageable;

@Getter
@Setter
public class ProductCatalogReqDto {
    private String id;

    private ProductCatalogEntity entity;
}
