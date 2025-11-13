package in.aniketdubbewar.billing.Service;

import java.util.List;
import in.aniketdubbewar.billing.io.UserRequest;
import  in.aniketdubbewar.billing.io.UserResponse;

public interface UserService {
    UserResponse createUser(UserRequest request);
    String getUserRole(String email);
    List<UserResponse> readUsers();
    void deleteUser(String id);
}
