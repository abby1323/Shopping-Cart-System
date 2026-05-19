package com.demoproject.dreamshoppers.service.image;

import com.demoproject.dreamshoppers.dto.ImageDto;
import com.demoproject.dreamshoppers.model.Image;
import com.demoproject.dreamshoppers.model.Product;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface IImageService {
    Image getImageById(Long id);
    void deleteImageById(Long id);
    List<ImageDto> saveImage(List<MultipartFile> image, Long productId);
    void updateImage(MultipartFile image, Long imageId);
}
