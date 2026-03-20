package com.example.hyoru;

import java.util.List;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;

import org.springframework.web.multipart.MultipartFile;

@RestController
public class HelloController {

    private final MemoryRepository repository;

    @Autowired
    private Cloudinary cloudinary;

    public HelloController(MemoryRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/memories")
    public List<Memory> memories() {
        return repository.findAll();
    }

    @PostMapping("/memories")
    public Memory addMemory(@RequestBody Memory memory) {
        return repository.save(memory);
    }

    @DeleteMapping("/memories/{id}")
    public void deleteMemory(@PathVariable Long id) {
        repository.deleteById(id);
    }

    @PutMapping("/memories/{id}")
    public Memory updateMemory(@PathVariable Long id, @RequestBody Memory updated) {
        Memory memory = repository.findById(id).orElseThrow();
        memory.title = updated.title;
        memory.date = updated.date;
        memory.imageUrl = updated.imageUrl;
        return repository.save(memory);
    }

    @PostMapping("/upload")
    public String upload(@RequestParam("file") MultipartFile file) {
        try {
            var uploadResult = cloudinary.uploader().upload(
                    file.getBytes(),
                    ObjectUtils.emptyMap()
            );
            return uploadResult.get("url").toString();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
