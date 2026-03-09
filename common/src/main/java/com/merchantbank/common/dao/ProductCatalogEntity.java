package com.merchantbank.common.dao;

import com.merchantbank.common.constants.ChannelListConverter;
import com.merchantbank.common.constants.Status;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity(name="Product_Catalog")
@Getter
@Setter
@NoArgsConstructor
public class ProductCatalogEntity {

    @Id
    @Column(name="id")
    private String id;

    @Column(name = "name", length = 100)
    private String name;

    @Column(name = "description", length = 1000)
    private String description;

    @Column(name = "created_date", columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private LocalDateTime createdDate;

    @Column(name="supported_channels")
    @Convert(converter = ChannelListConverter.class)
    @Enumerated(EnumType.STRING)
    private Status status;

    @Column(name = "updated_date")
    private LocalDateTime updatedDate;

    @Column(name="created_by", length = 50)
    private String createdBy = "app_db_user";

    @Column(name="updated_by", length = 50)
    private String updatedBy = "app_db_user";
}
