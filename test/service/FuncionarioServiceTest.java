package service;

import org.junit.Test;
import model.Funcionario;

public class FuncionarioServiceTest {

    @Test
    public void testCadastrarFuncionarioValido() throws Exception {
        FuncionarioService service = new FuncionarioService();
        Funcionario funcionario = new Funcionario();
        funcionario.setNome("Carlos");
        funcionario.setSobrenome("Silva");
        funcionario.setCpf("12345678901");
        funcionario.setCargoId(1);

        service.cadastrarFuncionario(funcionario); // Deve passar
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCadastrarFuncionarioCpfInvalido() throws Exception {
        FuncionarioService service = new FuncionarioService();
        Funcionario funcionario = new Funcionario();
        funcionario.setNome("Maria");
        funcionario.setSobrenome("Souza");
        funcionario.setCpf("123"); // Inválido
        funcionario.setCargoId(1);

        service.cadastrarFuncionario(funcionario); // Deve falhar
    }
}
