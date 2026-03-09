package com.merchantbank.common.dto;

import com.merchantbank.common.dao.ProductCatalogEntity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.domain.Page;

@Getter
@Setter
@NoArgsConstructor
public class ProductCatalogRespDto {
    private String id;

    private ProductCatalogEntity entity;

    private Page<ProductCatalogEntity> entities;

}
