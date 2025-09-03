package com.sistema.mercadoria.controller;

import com.sistema.mercadoria.dtos.supplier.SupplierGetDTO;
import com.sistema.mercadoria.dtos.supplier.SupplierPostDTO;
import com.sistema.mercadoria.service.SupplierService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/fornecedores")
@RequiredArgsConstructor
@RestController
public class SupplierController {

  private SupplierService supplierService;

  @PostMapping
  public ResponseEntity<SupplierGetDTO> save(@RequestBody SupplierPostDTO supplierPostDto){
    return new ResponseEntity<SupplierGetDTO>(supplierService.save(supplierPostDto), HttpStatus.CREATED);
  }

  @GetMapping
  public ResponseEntity<List<SupplierGetDTO>> findAll(){
    return ResponseEntity.ok(supplierService.findAll());
  }

  @GetMapping("/{id}")
  public ResponseEntity<SupplierGetDTO> findById(@PathVariable Long id){
    return ResponseEntity.ok(supplierService.findById(id));
  }

  @PutMapping("/{id}")
  public ResponseEntity<SupplierGetDTO> replace(@RequestBody SupplierPostDTO supplierPostDto, @PathVariable Long id){
    return ResponseEntity.ok(supplierService.replace(supplierPostDto, id));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> destroy(@PathVariable Long id){
    supplierService.destroy(id);
    return ResponseEntity.noContent().build();
  }

}
