package com.sistema.mercadoria.repository;

import com.sistema.mercadoria.domain.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}
