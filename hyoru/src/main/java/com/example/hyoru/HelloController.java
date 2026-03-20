package com.example.hyoru;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    private final MemoryRepository repository;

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
}
