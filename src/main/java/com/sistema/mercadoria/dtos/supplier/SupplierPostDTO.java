package com.sistema.mercadoria.dtos.supplier;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SupplierPostDTO {

  private String name;
  private String contact;
  private String address;

}
