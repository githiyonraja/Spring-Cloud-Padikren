package com.springcloud.insurance_feign_client.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import com.springcloud.insurance_feign_client.dto.UserResponse; 
import com.springcloud.insurance_feign_client.dto.PhotoResponse;
import java.util.List;

@FeignClient(name = "user-client", url = "https://jsonplaceholder.typicode.com")
public interface UserClient {

    @GetMapping("/users")
    public List<UserResponse> getUsers();

    @GetMapping("/photos")
    public List<PhotoResponse> getPhotos();

}
