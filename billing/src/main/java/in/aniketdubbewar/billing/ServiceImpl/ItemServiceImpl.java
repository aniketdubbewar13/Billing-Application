package in.aniketdubbewar.billing.ServiceImpl;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import in.aniketdubbewar.billing.Repository.CategoryRepository;
import in.aniketdubbewar.billing.Repository.ItemRepository;
import in.aniketdubbewar.billing.Service.FileUploadService;
import in.aniketdubbewar.billing.Service.ItemService;
import in.aniketdubbewar.billing.entity.CategoryEntity;
import in.aniketdubbewar.billing.entity.ItemEntity;
import in.aniketdubbewar.billing.io.ItemRequest;
import in.aniketdubbewar.billing.io.ItemResponse;
import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class ItemServiceImpl implements ItemService{
	
	private final ItemRepository itemRepository;
	
	private final FileUploadService fileUploadService;
	
	private final CategoryRepository categoryRepository;
	

	@Override
	public ItemResponse add(ItemRequest request, MultipartFile file) throws IOException {
		//String imgUrl = fileUploadService.uploadFile(file);
		
		String fileName = UUID.randomUUID().toString()+"."+StringUtils.getFilenameExtension(file.getOriginalFilename());
        Path uploadPath = Paths.get("Uploads").toAbsolutePath().normalize();
        Files.createDirectories(uploadPath);
        Path targetLoaction = uploadPath.resolve(fileName);
        Files.copy(file.getInputStream() , targetLoaction , StandardCopyOption.REPLACE_EXISTING);
        String imgUrl = "http://localhost:9090/api/v1.0/Uploads/" + fileName;
        
        
		ItemEntity newItem = convertToEntity(request);
		CategoryEntity existingCategory = categoryRepository.findByCategoryId(request.getCategoryId())
		.orElseThrow(()-> new RuntimeException("Category not found" + request.getCategoryId()));
		
		newItem.setCategory(existingCategory);
		newItem.setImgUrl(imgUrl);
		newItem = itemRepository.save(newItem);
		
		return convertToResponse(newItem);
		
		
	}

	private ItemResponse convertToResponse(ItemEntity newItem) {
		
		return ItemResponse.builder()
				.itemId(newItem.getItemId())
				.name(newItem.getName())
				.description(newItem.getDescription())
				.price(newItem.getPrice())
				.imageurl(newItem.getImgUrl())
				.categoryName(newItem.getCategory().getName())
				.categoryId(newItem.getCategory().getCategoryId())
				.createdAt(newItem.getCreatedAt())
				.updatedAt(newItem.getUpdatedAt())
				.build();
		
	}

	private ItemEntity convertToEntity(ItemRequest request) {
		
		return ItemEntity.builder()
				.itemId(UUID.randomUUID().toString())
				.name(request.getName())
				.description(request.getDescription())
				.price(request.getPrice())
				.build();
	}

	@Override
	public List<ItemResponse> fatchItems() {
		
		return itemRepository.findAll()
				.stream()
				.map(itemEntity -> convertToResponse(itemEntity))
				.collect(Collectors.toList());
		
		
	}

	@Override
	public void deleteItem(String itemId) {
		
	    ItemEntity existingItem = 	itemRepository.findByItemId(itemId)
		.orElseThrow(()-> new RuntimeException("Item not found: "+itemId));
	    
	  //  boolean isFileDelete = fileUploadService.deleteFile(existingItem.getImgUrl());
	    
	    String imgUrl = existingItem.getImgUrl();
        String fileName = imgUrl.substring(imgUrl.lastIndexOf("/") +1);
        Path uploadPath =   Paths.get("Uploads").toAbsolutePath().normalize();
        Path filePath = uploadPath.resolve(fileName);
        
        try {
        	
        	Files.deleteIfExists(filePath);
        	
        }catch(IOException e) {
        	e.printStackTrace();
        	throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR , "unable to delete the image");
        	
        }
	    
	    
	    	
	    	
	    	
	    
		
		
	}

}
