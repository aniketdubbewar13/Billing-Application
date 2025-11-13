
package in.aniketdubbewar.billing.io;
import java.sql.Timestamp;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CategoryResponse {
    private String categoryId;
    private String name;
    private String description;
    private String bgcolor;
    private String imageurl;
    private Timestamp createdAt;
    private Timestamp updatedAt;
    private Integer  items; 
}
