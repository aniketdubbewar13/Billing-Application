package in.aniketdubbewar.billing.Service;

import java.io.IOException;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import in.aniketdubbewar.billing.io.CategoryRequest;
import in.aniketdubbewar.billing.io.CategoryResponse;

public interface CategoryService {

	CategoryResponse add(CategoryRequest categoryRequest,MultipartFile file) throws IOException ;
	 
	List<CategoryResponse> read();
	void delete(String categoryId);
}
