package com.sistema.mercadoria.controller;

import com.sistema.mercadoria.dtos.mercadoria.MercadoriaGetDTO;
import com.sistema.mercadoria.dtos.mercadoria.MercadoriaPostDTO;
import com.sistema.mercadoria.dtos.supplier.SupplierGetDTO;
import com.sistema.mercadoria.dtos.supplier.SupplierPostDTO;
import com.sistema.mercadoria.service.MercadoriaService;
import com.sistema.mercadoria.service.SupplierService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/mercadorias")
public class MercadoriaController {


  private MercadoriaService mercadoriaService;

  @PostMapping
  public ResponseEntity<MercadoriaGetDTO> save(@RequestBody MercadoriaPostDTO mercadoriaPostDto){
    return new ResponseEntity<MercadoriaGetDTO>(mercadoriaService.save(mercadoriaPostDto), HttpStatus.CREATED);
  }

  @GetMapping
  public ResponseEntity<List<MercadoriaGetDTO>> findAll(){
    return ResponseEntity.ok(mercadoriaService.findAll());
  }

  @GetMapping("/{id}")
  public ResponseEntity<MercadoriaGetDTO> findById(@PathVariable Long id){
    return ResponseEntity.ok(mercadoriaService.findById(id));
  }

  @PutMapping("/{id}")
  public ResponseEntity<MercadoriaGetDTO> replace(@RequestBody MercadoriaPostDTO mercadoriaPostDto, @PathVariable Long id){
    return ResponseEntity.ok(mercadoriaService.replace(mercadoriaPostDto, id));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> destroy(@PathVariable Long id){
    mercadoriaService.destroy(id);
    return ResponseEntity.noContent().build();
  }


}
