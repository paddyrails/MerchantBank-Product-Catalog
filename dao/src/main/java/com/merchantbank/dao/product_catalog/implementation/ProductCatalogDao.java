package com.merchantbank.dao.product_catalog.implementation;

import com.merchantbank.common.dao.ProductCatalogEntity;
import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProductCatalogDao extends JpaRepository<ProductCatalogEntity, String> {

    @Override
    @NonNull
    Optional<ProductCatalogEntity> findById(@NonNull String id);

    @Override
    @NonNull
    <S extends ProductCatalogEntity>S save(@NonNull S entity);

    @Override
    void delete(@NonNull ProductCatalogEntity entity);
}
