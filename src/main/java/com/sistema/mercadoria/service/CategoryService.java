package com.sistema.mercadoria.service;

import com.sistema.mercadoria.domain.Category;
import com.sistema.mercadoria.domain.Mercadoria;
import com.sistema.mercadoria.dtos.category.CategoryGetDTO;
import com.sistema.mercadoria.dtos.category.CategoryPostDTO;
import com.sistema.mercadoria.dtos.mercadoria.MercadoriaGetDTO;
import com.sistema.mercadoria.dtos.mercadoria.MercadoriaPostDTO;
import com.sistema.mercadoria.mapper.CategoryMapper;
import com.sistema.mercadoria.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CategoryService {

  private final CategoryRepository categoryRepository;
  private final CategoryMapper categoryMapper;

  public Category findByIdInternal(Long id){
    return categoryRepository.findById(id).orElseThrow(() -> new RuntimeException("categoria nao encontrada"));
  }

  public CategoryGetDTO save(CategoryPostDTO categoryPostDto){
    return categoryMapper.toGetDto(categoryRepository.save(categoryMapper.toCategory(categoryPostDto)));
  }

  public CategoryGetDTO findById(Long id){
    return categoryMapper.toGetDto(categoryRepository.findById(id).orElseThrow((() -> new RuntimeException("categoria não encontrada"))));
  }

  public List<CategoryGetDTO> findAll(){
    return categoryRepository.findAll().stream()
        .map(categoryMapper::toGetDto)
        .collect(Collectors.toList());
  }

  public CategoryGetDTO replace(CategoryPostDTO categoryPostDto, Long id){
    Category category = categoryMapper.toCategory(categoryPostDto);
    category.setId(id);
    return categoryMapper.toGetDto(categoryRepository.save(category));
  }

  public void destroy(Long id){
    categoryRepository.deleteById(id);
  }

}
