package com.demoproject.dreamshoppers.response;

import com.demoproject.dreamshoppers.dto.ImageDto;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class ApiResponse {
    private String message;
    private Object data;
}
