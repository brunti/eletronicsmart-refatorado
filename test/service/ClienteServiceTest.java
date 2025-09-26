package service;

import static junit.framework.Assert.assertFalse;
import static junit.framework.Assert.assertTrue;
import org.junit.Test;

public class ClienteServiceTest {

    @Test
    public void testValidarCPFValido() {
        ClienteService service = new ClienteService();
        assertTrue(service.validarCPF("12345678901")); // CPF com 11 dígitos
    }

    @Test
    public void testValidarCPFInvalido() {
        ClienteService service = new ClienteService();
        assertFalse(service.validarCPF("12345")); // muito curto
        assertFalse(service.validarCPF("abcdef12345")); // contém letras
        assertFalse(service.validarCPF(null)); // nulo
    }
}
