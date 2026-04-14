package u5_w2_d2.PostmanConnect.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import u5_w2_d2.PostmanConnect.entities.BlogPost;
import u5_w2_d2.PostmanConnect.services.BlogPostService;

import java.util.List;

@RestController
@RequestMapping("/blogPosts")
public class BlogPostController {

    @Autowired
    private BlogPostService service;

    @GetMapping
    public List<BlogPost> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public BlogPost getById(@PathVariable int id) {
        return service.findById(id);
    }

    @PostMapping
    public BlogPost create(@RequestBody BlogPost post) {
        return service.save(post);
    }

    @PutMapping("/{id}")
    public BlogPost update(@PathVariable int id, @RequestBody BlogPost post) {
        return service.update(id, post);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id) {
        service.delete(id);
    }
}
