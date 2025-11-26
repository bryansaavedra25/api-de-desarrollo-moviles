package com.photosearch.api.photo_search_api.controller;
import com.photosearch.api.photo_search_api.model.PhotoEntity;
import com.photosearch.api.photo_search_api.service.PhotoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/photos")
@CrossOrigin("*")
public class PhotoController {

    private final PhotoService service;

    public PhotoController(PhotoService service) {
        this.service = service;
    }

    @PostMapping
    public PhotoEntity save(@RequestBody PhotoEntity data) {
        return service.save(data);
    }

    @GetMapping
    public List<PhotoEntity> getAll() {
        return service.getAll();
    }

    @PutMapping("/{id}")
    public PhotoEntity update(@PathVariable Long id, @RequestBody PhotoEntity data) {
        return service.update(id, data);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
