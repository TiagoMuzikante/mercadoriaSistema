package com.sistema.mercadoria.mapper;

import com.sistema.mercadoria.domain.Category;
import com.sistema.mercadoria.dtos.category.CategoryGetDTO;
import com.sistema.mercadoria.dtos.category.CategoryPostDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public abstract class CategoryMapper {

  public abstract Category toCategory(CategoryPostDTO categoryPostDTO);

  public abstract CategoryGetDTO toGetDto(Category category);

}
