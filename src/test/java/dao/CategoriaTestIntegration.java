package dao;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

@DataJpaTest
class CategoriaRepositoryTest {

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Test
    void guardarCategoria() {
        Categoria categoria = new Categoria();
        categoria.setNombre("Tecnología");
        categoria.setDescripcion("Artículos relacionados con tecnología");

        Categoria guardada = categoriaRepository.save(categoria);

        assertThat(guardada).isNotNull();
        assertThat(guardada.getId()).isNotNull();
        assertThat(guardada.getNombre()).isEqualTo("Tecnología");
        assertThat(guardada.getDescripcion()).isEqualTo("Artículos relacionados con tecnología");
    }

    @Test
    void guardarYBuscarCategoria() {
        Categoria categoria = new Categoria();
        categoria.setNombre("Cocina");
        categoria.setDescripcion("Recetas y utensilios");

        Categoria guardada = categoriaRepository.save(categoria);
        assertThat(guardada.getId()).isNotNull();

        Categoria encontrada = categoriaRepository.findById(guardada.getId()).orElse(null);

        assertThat(encontrada).isNotNull();
        assertThat(encontrada.getNombre()).isEqualTo("Cocina");
        assertThat(encontrada.getDescripcion()).isEqualTo("Recetas y utensilios");
    }

    @Test
    void findAllDebeRetornarCategorias() {
        Categoria c1 = new Categoria();
        c1.setNombre("Hogar");
        c1.setDescripcion("Productos para el hogar");

        Categoria c2 = new Categoria();
        c2.setNombre("Jardinería");
        c2.setDescripcion("Herramientas y plantas");

        categoriaRepository.save(c1);
        categoriaRepository.save(c2);

        List<Categoria> lista = categoriaRepository.findAll();

        assertThat(lista).isNotEmpty();
        assertThat(lista.size()).isEqualTo(2);
    }
}

