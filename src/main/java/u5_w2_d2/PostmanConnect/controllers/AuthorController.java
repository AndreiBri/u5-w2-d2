package u5_w2_d2.PostmanConnect.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import u5_w2_d2.PostmanConnect.entities.Author;
import u5_w2_d2.PostmanConnect.services.AuthorService;

import java.util.List;

@RestController
@RequestMapping("/authors")
public class AuthorController {

    @Autowired
    private AuthorService service;

    @GetMapping
    public List<Author> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Author getById(@PathVariable int id) {
        return service.findById(id);
    }

    @PostMapping
    public Author create(@RequestBody Author author) {
        return service.save(author);
    }

    @PutMapping("/{id}")
    public Author update(@PathVariable int id, @RequestBody Author author) {
        return service.update(id, author);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id) {
        service.delete(id);
    }
}