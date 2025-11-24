package dao;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

@DataJpaTest
class ClienteRepositoryTest {

    @Autowired
    private ClienteRepository clienteRepository;

    @Test
    void guardarYBuscarCliente() {
        // Crear un cliente de prueba
        Cliente cliente = new Cliente();
        cliente.setNombre("Juan Pérez");
        cliente.setEmail("juan@example.com");

        // Guardar
        Cliente guardado = clienteRepository.save(cliente);

        // Comprobar que tiene ID
        assertThat(guardado.getId()).isNotNull();

        // Buscar por ID
        Cliente encontrado = clienteRepository.findById(guardado.getId()).orElse(null);

        // Verificaciones básicas
        assertThat(encontrado).isNotNull();
        assertThat(encontrado.getNombre()).isEqualTo("Juan Pérez");
        assertThat(encontrado.getEmail()).isEqualTo("juan@example.com");
    }
}
