package in.aniketdubbewar.billing.Service;

import java.io.IOException;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import in.aniketdubbewar.billing.io.ItemRequest;
import in.aniketdubbewar.billing.io.ItemResponse;

public interface ItemService {
	
    ItemResponse	add(ItemRequest request , MultipartFile file) throws IOException;
   
    List<ItemResponse> fatchItems();
   
    void deleteItem(String itemId);

}
