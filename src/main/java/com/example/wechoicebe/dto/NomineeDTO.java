package com.example.wechoicebe.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class NomineeDTO {
    private Long id;
    private String name;
    private String shortDescription;
    private String imageUrl;
    private Long categoryId;
    private String categoryName;
}

