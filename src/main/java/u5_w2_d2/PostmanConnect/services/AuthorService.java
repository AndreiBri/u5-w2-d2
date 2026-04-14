package u5_w2_d2.PostmanConnect.services;

import org.springframework.stereotype.Service;
import u5_w2_d2.PostmanConnect.entities.Author;

import java.util.ArrayList;
import java.util.List;

@Service
public class AuthorService {

    private List<Author> authors = new ArrayList<>();
    private int currentId = 1;

    public List<Author> findAll() {
        return authors;
    }

    public Author findById(int id) {
        return authors.stream()
                .filter(a -> a.getId() == id)
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Autore non trovato"));
    }

    public Author save(Author author) {
        author.setId(currentId++);
        author.setAvatar(generateAvatar(author));
        authors.add(author);
        return author;
    }

    public Author update(int id, Author updated) {
        Author author = findById(id);

        author.setNome(updated.getNome());
        author.setCognome(updated.getCognome());
        author.setEmail(updated.getEmail());
        author.setDataDiNascita(updated.getDataDiNascita());

        author.setAvatar(generateAvatar(updated));

        return author;
    }

    public void delete(int id) {
        authors.removeIf(a -> a.getId() == id);
    }

    private String generateAvatar(Author author) {
        return "https://ui-avatars.com/api/?name="
                + author.getNome() + "+"
                + author.getCognome();
    }
}