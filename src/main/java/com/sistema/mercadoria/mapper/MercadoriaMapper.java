package com.sistema.mercadoria.mapper;

import com.sistema.mercadoria.domain.Category;
import com.sistema.mercadoria.domain.Mercadoria;
import com.sistema.mercadoria.domain.Supplier;
import com.sistema.mercadoria.dtos.mercadoria.MercadoriaGetDTO;
import com.sistema.mercadoria.dtos.mercadoria.MercadoriaPostDTO;
import com.sistema.mercadoria.service.CategoryService;
import com.sistema.mercadoria.service.SupplierService;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.springframework.beans.factory.annotation.Autowired;

@Mapper(componentModel = "spring")
public abstract class MercadoriaMapper {

  @Autowired
  private CategoryService categoryService;
  @Autowired
  private SupplierService supplierService;

  @Mapping(source = "category_id", target = "category", qualifiedByName = "findCategoryById")
  //@Mapping(source = "supplier_id", target = "supplier", qualifiedByName = "findSupplierById")
  public abstract Mercadoria toMercadoria(MercadoriaPostDTO mercadoriaPostDTO);

  //@Mapping(target = "category", expression = "java(mercadoria.getCategory().getName())")
  //@Mapping(target = "supplier", expression = "java(mercadoria.getSupplier().getName())")
  public abstract MercadoriaGetDTO toGetDto(Mercadoria mercadoria);

  @Named("findCategoryById")
  public Category findCategoryById(Long id){
    return  categoryService.findByIdInternal(id);
  }

  @Named("findSupplierById")
  public Supplier findSupplierById(Long id){
    return supplierService.findByIdInternal(id);
  }

}
