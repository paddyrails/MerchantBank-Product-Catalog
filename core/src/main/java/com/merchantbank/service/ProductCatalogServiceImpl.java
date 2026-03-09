package com.merchantbank.service;

import com.merchantbank.common.constants.AppResult;
import com.merchantbank.common.core.ProductCatalogService;
import com.merchantbank.common.dao.ProductCatalogEntity;
import com.merchantbank.common.dto.ProductCatalogReqDto;
import com.merchantbank.common.dto.ProductCatalogRespDto;
import com.merchantbank.dao.product_catalog.implementation.ProductCatalogDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Service
public class ProductCatalogServiceImpl implements ProductCatalogService {

    @Autowired
    private ProductCatalogDao productCatalogDao;


    @Override
    @Transactional
    public int create(ProductCatalogReqDto reqDto, ProductCatalogRespDto respDto) {

        reqDto.getEntity().setCreatedDate(LocalDateTime.now());
        reqDto.getEntity().setId(UUID.randomUUID().toString());
        ProductCatalogEntity newEntity = this.productCatalogDao.save(reqDto.getEntity());
        respDto.setId(newEntity.getId());

        return AppResult.Success;

    }

    @Override
    @Transactional
    public int update(ProductCatalogReqDto reqDto, ProductCatalogRespDto respDto) {
        this.get(reqDto, respDto);
        respDto.getEntity().setName(reqDto.getEntity().getName());
        respDto.getEntity().setDescription((reqDto.getEntity().getDescription()));
        respDto.getEntity().setUpdatedDate(LocalDateTime.now());
        this.productCatalogDao.save(respDto.getEntity());

        return AppResult.Success;
    }

    @Override
    public int get(ProductCatalogReqDto reqDto, ProductCatalogRespDto respDto) {
        Optional<ProductCatalogEntity> productCatalogEntity = this.productCatalogDao.findById(reqDto.getId());
        if(productCatalogEntity.isPresent()){
            respDto.setEntity(productCatalogEntity.get());
        }else{

        }
        return AppResult.Success;
    }

    @Override
    public int getAll(ProductCatalogReqDto reqDto, ProductCatalogRespDto respDto, Pageable page) {
        respDto.setEntities(this.productCatalogDao.findAll(page));
        return AppResult.Success;
    }

    @Override
    public int delete(ProductCatalogReqDto reqDto, ProductCatalogRespDto respDto) {
        this.get(reqDto, respDto);
        this.productCatalogDao.delete(respDto.getEntity());

        return AppResult.Success;
    }
}
