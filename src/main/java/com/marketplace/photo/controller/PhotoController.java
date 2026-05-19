package com.marketplace.photo.controller;

import com.marketplace.photo.model.Photo;
import com.marketplace.photo.service.PhotoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/photos")
public class PhotoController {

    private final PhotoService photoService;

    public PhotoController(PhotoService photoService) {
        this.photoService = photoService;
    }

    @GetMapping
    public List<Photo> getAllPhotos() {
      return photoService.findAllPhotos();
    }

    @GetMapping("/search")
    public List<Photo> search(@RequestParam String keyword) {
        return photoService.searchPhotoByKeyword(keyword);
    }

    @PostMapping
    public Photo create(@RequestBody Photo photo) {
        return photoService.savePhoto(photo);
    }

    // Var dyna
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        photoService.deletePhoto(id);
    }
}
