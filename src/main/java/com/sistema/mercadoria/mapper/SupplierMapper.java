package com.sistema.mercadoria.mapper;

import com.sistema.mercadoria.domain.Supplier;
import com.sistema.mercadoria.dtos.supplier.SupplierGetDTO;
import com.sistema.mercadoria.dtos.supplier.SupplierPostDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public abstract class SupplierMapper {

  public abstract Supplier toSupplier(SupplierPostDTO supplierPostDTO);

  public abstract SupplierGetDTO toGetDto(Supplier supplier);

}
