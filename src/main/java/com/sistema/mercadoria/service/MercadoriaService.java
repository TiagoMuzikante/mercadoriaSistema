package com.sistema.mercadoria.service;

import com.sistema.mercadoria.domain.Mercadoria;
import com.sistema.mercadoria.dtos.mercadoria.MercadoriaGetDTO;
import com.sistema.mercadoria.dtos.mercadoria.MercadoriaPostDTO;
import com.sistema.mercadoria.mapper.MercadoriaMapper;
import com.sistema.mercadoria.repository.MercadoriaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MercadoriaService {

  private final MercadoriaRepository mercadoriaRepository;
  private final MercadoriaMapper mercadoriaMapper;

  public MercadoriaGetDTO save(MercadoriaPostDTO mercadoriaPostDTO){
    return mercadoriaMapper.toGetDto(mercadoriaRepository.save(mercadoriaMapper.toMercadoria(mercadoriaPostDTO)));
  }

  public MercadoriaGetDTO findById(Long id){
    return mercadoriaMapper.toGetDto(mercadoriaRepository.findById(id).orElseThrow((() -> new RuntimeException("Mercadoria não encontrada"))));
  }

  public List<MercadoriaGetDTO> findAll(){
    return mercadoriaRepository.findAll().stream()
        .map(mercadoriaMapper::toGetDto)
        .collect(Collectors.toList());
  }

  public MercadoriaGetDTO replace(MercadoriaPostDTO mercadoriaPostDTO, Long id){
    Mercadoria mercadoria = mercadoriaMapper.toMercadoria(mercadoriaPostDTO);
    mercadoria.setId(id);
    return mercadoriaMapper.toGetDto(mercadoriaRepository.save(mercadoria));
  }

  public void destroy(Long id){
    mercadoriaRepository.deleteById(id);
  }

}
