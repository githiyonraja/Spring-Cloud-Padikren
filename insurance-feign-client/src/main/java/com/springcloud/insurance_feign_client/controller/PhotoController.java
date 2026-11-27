package com.springcloud.insurance_feign_client.controller;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.springcloud.insurance_feign_client.client.UserClient;
import com.springcloud.insurance_feign_client.dto.PhotoResponse;

@RestController
@RequestMapping("/photos")
public class PhotoController {
    private final UserClient userClient;

    public PhotoController(UserClient userClient) {
        this.userClient = userClient;
    }

    @GetMapping("/findAllPhotos")
    public List<PhotoResponse> getAllPhotos() {
        return userClient.getPhotos();
    }

}
