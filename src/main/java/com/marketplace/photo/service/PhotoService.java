package com.marketplace.photo.service;

import com.marketplace.photo.model.Photo;
import com.marketplace.photo.repository.PhotoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PhotoService {

    private final PhotoRepository photoRepository;

    public List<Photo> findAllPhotos() {
        return photoRepository.findAll();
    }

    public List<Photo> searchPhotoByKeyword(String keyword) {
        return photoRepository.findByTitleContainingIgnoreCaseOrDescriptionContainingIgnoreCase(keyword, keyword);
    }

    public Photo savePhoto(Photo photo) {
        return photoRepository.save(photo);
    }

    public Photo getPhotoById(Long id) {
        return photoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Photo introuvable avec id : " + id));
    }

    public void deletePhoto(Long id) {
        photoRepository.deleteById(id);
    }
}
