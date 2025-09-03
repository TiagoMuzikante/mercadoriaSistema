package com.sistema.mercadoria.service;

import com.sistema.mercadoria.domain.Category;
import com.sistema.mercadoria.domain.Supplier;
import com.sistema.mercadoria.dtos.category.CategoryGetDTO;
import com.sistema.mercadoria.dtos.category.CategoryPostDTO;
import com.sistema.mercadoria.dtos.supplier.SupplierGetDTO;
import com.sistema.mercadoria.dtos.supplier.SupplierPostDTO;
import com.sistema.mercadoria.mapper.SupplierMapper;
import com.sistema.mercadoria.repository.SupplierRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class SupplierService {

  private SupplierRepository supplierRepository;
  private SupplierMapper supplierMapper;

  public Supplier findByIdInternal(Long id){
    return supplierRepository.findById(id).orElseThrow(() -> new RuntimeException("Fornecedor não encontrado"));
  }

  public SupplierGetDTO save(SupplierPostDTO supplierPostDto){
    return supplierMapper.toGetDto(supplierRepository.save(supplierMapper.toSupplier(supplierPostDto)));
  }

  public SupplierGetDTO findById(Long id){
    return supplierMapper.toGetDto(supplierRepository.findById(id).orElseThrow((() -> new RuntimeException("Fornecedor não encontrada"))));
  }

  public List<SupplierGetDTO> findAll(){
    return supplierRepository.findAll().stream()
        .map(supplierMapper::toGetDto)
        .collect(Collectors.toList());
  }

  public SupplierGetDTO replace(SupplierPostDTO categoryPostDto, Long id){
    Supplier category = supplierMapper.toSupplier(categoryPostDto);
    category.setId(id);
    return supplierMapper.toGetDto(supplierRepository.save(category));
  }

  public void destroy(Long id){
    supplierRepository.deleteById(id);
  }


}
