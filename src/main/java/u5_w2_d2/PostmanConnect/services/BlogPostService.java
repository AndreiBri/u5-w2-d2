package u5_w2_d2.PostmanConnect.services;

import org.springframework.stereotype.Service;
import u5_w2_d2.PostmanConnect.entities.BlogPost;

import java.util.ArrayList;
import java.util.List;

@Service
public class BlogPostService {

    private List<BlogPost> posts = new ArrayList<>();
    private int currentId = 1;

    public List<BlogPost> findAll() {
        return posts;
    }

    public BlogPost findById(int id) {
        return posts.stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .orElseThrow();
    }

    public BlogPost save(BlogPost post) {
        post.setId(currentId++);
        post.setCover("https://picsum.photos/200/300");
        posts.add(post);
        return post;
    }

    public BlogPost update(int id, BlogPost updated) {
        BlogPost post = findById(id);
        post.setTitolo(updated.getTitolo());
        post.setCategoria(updated.getCategoria());
        post.setContenuto(updated.getContenuto());
        post.setTempoDiLettura(updated.getTempoDiLettura());
        return post;
    }

    public void delete(int id) {
        posts.removeIf(p -> p.getId() == id);
    }
}
