package com.demoproject.dreamshoppers.service.image;

import com.demoproject.dreamshoppers.dto.ImageDto;
import com.demoproject.dreamshoppers.exceptions.ResourceNotFoundException;
import com.demoproject.dreamshoppers.model.Image;
import com.demoproject.dreamshoppers.model.Product;
import com.demoproject.dreamshoppers.repository.ImageRepository;
import com.demoproject.dreamshoppers.service.product.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.sql.rowset.serial.SerialBlob;
import javax.sql.rowset.serial.SerialException;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ImageService implements IImageService{

    private final ImageRepository imageRepository;
    private final ProductService productService;

    @Override
    public Image getImageById(Long id) {
        return imageRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Image Not Found"));
    }

    @Override
    public void deleteImageById(Long id) {
        imageRepository.findById(id).ifPresentOrElse(imageRepository::delete, () -> {throw new ResourceNotFoundException("Image Not Found");});
    }

    @Override
    public List<ImageDto> saveImage(List<MultipartFile> files, Long productId) {
        Product product = productService.getProductById(productId);
        List<ImageDto> saveImageDtos = new ArrayList<>();
        for(MultipartFile file : files){
            try{
                Image image = new Image();
                image.setName(file.getOriginalFilename());
                image.setFileType(file.getContentType());
                image.setImage(new SerialBlob(file.getBytes()));
                image.setProduct(product);

                String downloadUrl = "/api/v1/images/image/downloads/" + image.getId() + "/";
                image.setDownloadURL(downloadUrl);

                Image savedImage = imageRepository.save(image);
                savedImage.setDownloadURL("/api/v1/images/image/downloads/" + savedImage.getId() + "/");
                imageRepository.save(savedImage);

                ImageDto imageDto = new ImageDto();
                imageDto.setId(savedImage.getId());
                imageDto.setName(savedImage.getFileName());
                imageDto.setDownloadUrl(savedImage.getDownloadURL());

                saveImageDtos.add(imageDto);

            }catch (IOException | SQLException e){
                throw new RuntimeException(e.getMessage());
            }
        }
        return saveImageDtos;
    }

    @Override
    public void updateImage(MultipartFile file, Long imageId) {
        Image image = getImageById(imageId);
        try{
            image.setFileName(file.getOriginalFilename());
            image.setFileType(file.getContentType());
            image.setImage(new SerialBlob(file.getBytes()));
        }catch (IOException  | SQLException e){
            throw new RuntimeException(e.getMessage());
        }


    }
}
