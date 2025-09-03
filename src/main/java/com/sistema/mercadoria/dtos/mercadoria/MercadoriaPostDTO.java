package com.sistema.mercadoria.dtos.mercadoria;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MercadoriaPostDTO {

  private String name;
  private Double value;
  private Integer amount;
  private Long supplier_id;
  private Long category_id;


}
