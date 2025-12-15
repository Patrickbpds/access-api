package com.patrick.accessapi.adapter.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class ResidentDto {
    private Long id;
    private String name;
    private String cpf;
    private String address;
    private String phone;
}
