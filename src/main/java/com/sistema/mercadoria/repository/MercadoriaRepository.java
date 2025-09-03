package com.sistema.mercadoria.repository;

import com.sistema.mercadoria.domain.Mercadoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MercadoriaRepository extends JpaRepository<Mercadoria, Long> {
}
