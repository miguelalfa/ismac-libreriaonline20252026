package dao;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

@DataJpaTest
class AutorRepositoryTest {

    @Autowired
    private AutorRepository autorRepository;

    @Test
    void guardarAutor() {
        Autor autor = new Autor();
        autor.setNombre("Gabriel García Márquez");
        autor.setNacionalidad("Colombiana");

        Autor guardado = autorRepository.save(autor);

        assertThat(guardado).isNotNull();
        assertThat(guardado.getId()).isNotNull();
        assertThat(guardado.getNombre()).isEqualTo("Gabriel García Márquez");
        assertThat(guardado.getNacionalidad()).isEqualTo("Colombiana");
    }

    @Test
    void guardarYBuscarAutor() {
        Autor autor = new Autor();
        autor.setNombre("Jorge Luis Borges");
        autor.setNacionalidad("Argentina");

        Autor guardado = autorRepository.save(autor);
        assertThat(guardado.getId()).isNotNull();

        Autor encontrado = autorRepository.findById(guardado.getId()).orElse(null);

        assertThat(encontrado).isNotNull();
        assertThat(encontrado.getNombre()).isEqualTo("Jorge Luis Borges");
        assertThat(encontrado.getNacionalidad()).isEqualTo("Argentina");
    }

    @Test
    void findAllDebeRetornarAutores() {
        Autor a1 = new Autor();
        a1.setNombre("Isabel Allende");
        a1.setNacionalidad("Chilena");

        Autor a2 = new Autor();
        a2.setNombre("Mario Vargas Llosa");
        a2.setNacionalidad("Peruana");

        autorRepository.save(a1);
        autorRepository.save(a2);

        List<Autor> lista = autorRepository.findAll();

        assertThat(lista).isNotEmpty();
        assertThat(lista.size()).isEqualTo(2);
    }
}

