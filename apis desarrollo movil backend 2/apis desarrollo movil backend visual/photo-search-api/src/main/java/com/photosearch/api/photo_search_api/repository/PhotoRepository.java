package com.photosearch.api.photo_search_api.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.photosearch.api.photo_search_api.model.PhotoEntity;

public interface PhotoRepository extends JpaRepository<PhotoEntity, Long> {
}
