package com.merchantbank.common.core;

import com.merchantbank.common.dto.ProductCatalogReqDto;
import com.merchantbank.common.dto.ProductCatalogRespDto;
import org.springframework.data.domain.Pageable;

public interface ProductCatalogService {
    public int create(ProductCatalogReqDto reqDto, ProductCatalogRespDto respDto);

    public int update(ProductCatalogReqDto reqDto, ProductCatalogRespDto respDto);

    public int get(ProductCatalogReqDto reqDto, ProductCatalogRespDto respDto);

    public int getAll(ProductCatalogReqDto reqDto, ProductCatalogRespDto respDto, Pageable page);

    public int delete(ProductCatalogReqDto reqDto, ProductCatalogRespDto respDto);
}
