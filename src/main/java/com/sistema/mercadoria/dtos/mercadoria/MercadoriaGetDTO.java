package com.sistema.mercadoria.dtos.mercadoria;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MercadoriaGetDTO {

  private Long id;
  private String name;
  private Double value;
  private Integer amount;
  private String supplier;
  private String category;

}
