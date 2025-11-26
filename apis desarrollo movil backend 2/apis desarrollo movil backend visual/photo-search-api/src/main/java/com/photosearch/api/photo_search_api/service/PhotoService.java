package com.photosearch.api.photo_search_api.service;
import com.photosearch.api.photo_search_api.model.PhotoEntity;
import com.photosearch.api.photo_search_api.repository.PhotoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PhotoService {

    private final PhotoRepository repository;

    public PhotoService(PhotoRepository repository) {
        this.repository = repository;
    }

    public PhotoEntity save(PhotoEntity photo) {
        return repository.save(photo);
    }

    public List<PhotoEntity> getAll() {
        return repository.findAll();
    }

    public PhotoEntity update(Long id, PhotoEntity newData) {
        return repository.findById(id).map(photo -> {
            photo.setLabel(newData.getLabel());
            photo.setAddress(newData.getAddress());
            photo.setImagePath(newData.getImagePath());
            return repository.save(photo);
        }).orElse(null);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
