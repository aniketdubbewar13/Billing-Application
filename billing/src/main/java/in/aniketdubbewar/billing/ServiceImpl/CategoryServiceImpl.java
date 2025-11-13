package in.aniketdubbewar.billing.ServiceImpl;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import in.aniketdubbewar.billing.entity.CategoryEntity;
import in.aniketdubbewar.billing.io.CategoryRequest;
import in.aniketdubbewar.billing.io.CategoryResponse;
import in.aniketdubbewar.billing.Repository.CategoryRepository;
import in.aniketdubbewar.billing.Repository.ItemRepository;
import in.aniketdubbewar.billing.Service.CategoryService;
import in.aniketdubbewar.billing.Service.FileUploadService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final FileUploadService fileUploadService;
    private final ItemRepository itemRepository;

    @Override
    public CategoryResponse add(CategoryRequest request, MultipartFile file) throws IOException {
       // String imgUrl = fileUploadService.uploadFile(file);
    	
    	String fileName = UUID.randomUUID().toString()+"."+StringUtils.getFilenameExtension(file.getOriginalFilename());
        Path uploadPath = Paths.get("Uploads").toAbsolutePath().normalize();
        Files.createDirectories(uploadPath);
        Path targetLoaction = uploadPath.resolve(fileName);
        Files.copy(file.getInputStream() , targetLoaction , StandardCopyOption.REPLACE_EXISTING);
        String imgUrl = "http://localhost:9090/api/v1.0/Uploads/" + fileName;

        
        
        
        CategoryEntity newCategory = CategoryEntity.builder()
                .categoryId(UUID.randomUUID().toString())
                .name(request.getName())
                .description(request.getDescription())
                .bgcolor(request.getBgcolor())
                .imgUrl(imgUrl)
                .build();

        CategoryEntity saved = categoryRepository.save(newCategory);
        return convertToResponse(saved);
    }

    private CategoryResponse convertToResponse(CategoryEntity entity) {
    	
    	Integer itemsCount = itemRepository.countByCategoryId(entity.getId());
    	
        return CategoryResponse.builder()
                .categoryId(entity.getCategoryId())
                .name(entity.getName())
                .description(entity.getDescription())
                .bgcolor(entity.getBgcolor())
                .imageurl(entity.getImgUrl())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .items(itemsCount)
                .build();
    }

    @Override
    public List<CategoryResponse> read() {
        return categoryRepository.findAll().stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public void delete(String categoryId) {
        CategoryEntity existing = categoryRepository.findByCategoryId(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found: " + categoryId));
       // fileUploadService.deleteFile(existing.getImgUrl());
        
        String imgUrl = existing.getImgUrl();
        String fileName = imgUrl.substring(imgUrl.lastIndexOf("/") +1);
        Path uploadPath =   Paths.get("Uploads").toAbsolutePath().normalize();
        Path filePath = uploadPath.resolve(fileName);
        
        try {
        	
        	Files.deleteIfExists(filePath);
        	
        }catch(IOException e) {
        	e.printStackTrace();
        	
        }
        
        
        categoryRepository.delete(existing);
    }
}
