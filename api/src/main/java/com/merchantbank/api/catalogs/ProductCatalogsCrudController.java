package com.merchantbank.api.catalogs;

import com.merchantbank.common.core.ProductCatalogService;
import com.merchantbank.common.dto.ProductCatalogReqDto;
import com.merchantbank.common.dto.ProductCatalogRespDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path="/v1/product-catalogs", produces = "application/json")
public class ProductCatalogsCrudController {

    @Autowired
    private ProductCatalogService productCatalogService;

    @PostMapping(path = "/create")
    public ResponseEntity<ProductCatalogRespDto> create(@RequestBody ProductCatalogReqDto req){
        ProductCatalogRespDto resp = new ProductCatalogRespDto();
        this.productCatalogService.create(req, resp);

        return ResponseEntity.ok(resp);
    }

    @GetMapping(path="/get/{id}")
    public ResponseEntity<ProductCatalogRespDto> get(@PathVariable("id") String id){
        ProductCatalogRespDto resp = new ProductCatalogRespDto();
        ProductCatalogReqDto req = new ProductCatalogReqDto();
        req.setId(id);
        this.productCatalogService.get(req, resp);

        return ResponseEntity.ok(resp);
    }

    @GetMapping(path="/get/all")
    public  ResponseEntity<ProductCatalogRespDto> getAll(@PageableDefault(size = 20, sort = "createdDate")Pageable page){
        ProductCatalogRespDto resp = new ProductCatalogRespDto();
        ProductCatalogReqDto req = new ProductCatalogReqDto();
        this.productCatalogService.getAll(req, resp, page);

        return ResponseEntity.ok(resp);
    }

    @PostMapping(path="/update")
    public ResponseEntity<ProductCatalogRespDto> update(@RequestBody ProductCatalogReqDto req){
        ProductCatalogRespDto resp = new ProductCatalogRespDto();
        this.productCatalogService.update(req, resp);

        return ResponseEntity.ok(resp);
    }

    @DeleteMapping(path = "/delete/{id}")
    public ResponseEntity<ProductCatalogRespDto> delete(@PathVariable("id") String id){
        ProductCatalogRespDto resp = new ProductCatalogRespDto();
        ProductCatalogReqDto req = new ProductCatalogReqDto();
        req.setId(id);
        this.productCatalogService.delete(req, resp);

        return ResponseEntity.ok(resp);
    }
}
