package service;

import org.junit.Test;
import model.Cargo;

public class CargoServiceTest {

    @Test
    public void testCadastrarCargoValido() throws Exception {
        CargoService service = new CargoService();
        Cargo cargo = new Cargo("Gerente", 5000.0);

        // Deve passar sem lançar exceção
        service.cadastrarCargo(cargo);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCadastrarCargoSalarioInvalido() throws Exception {
        CargoService service = new CargoService();
        Cargo cargo = new Cargo("Estagiário", -1000.0);

        service.cadastrarCargo(cargo); // Deve lançar exceção
    }
}
