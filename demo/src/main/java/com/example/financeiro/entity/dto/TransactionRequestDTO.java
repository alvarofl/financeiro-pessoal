package com.example.demo.dto;
public record TransactionRequestDTO (
@NotNull
@Positive
BigDecimal valor,
@NotBlank
//verifica se a string não é vasia e nula
@NotNull
    TipoTransacao tipo

Long categoriaId,
@NotNull
    LocalDate data,
    bolean recorrente
){}
