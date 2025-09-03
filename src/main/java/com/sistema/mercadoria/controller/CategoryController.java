package com.sistema.mercadoria.controller;

import com.sistema.mercadoria.dtos.category.CategoryGetDTO;
import com.sistema.mercadoria.dtos.category.CategoryPostDTO;
import com.sistema.mercadoria.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/categorias")
public class CategoryController {

  private CategoryService categoryService;

  @PostMapping
  public ResponseEntity<CategoryGetDTO> save(@RequestBody CategoryPostDTO categoryPostDTO){
    return new ResponseEntity<CategoryGetDTO>(categoryService.save(categoryPostDTO), HttpStatus.CREATED);
  }

  @GetMapping
  public ResponseEntity<List<CategoryGetDTO>> findAll(){
    return ResponseEntity.ok(categoryService.findAll());
  }

  @GetMapping("/{id}")
  public ResponseEntity<CategoryGetDTO> findById(@PathVariable Long id){
    return ResponseEntity.ok(categoryService.findById(id));
  }

  @PutMapping("/{id}")
  public ResponseEntity<CategoryGetDTO> replace(@RequestBody CategoryPostDTO categoryPostDTO, @PathVariable Long id){
    return ResponseEntity.ok(categoryService.replace(categoryPostDTO, id));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> destroy(@PathVariable Long id){
    categoryService.destroy(id);
    return ResponseEntity.noContent().build();
  }

}
