package service;

import dao.CargoDAO;
import model.Cargo;
import java.sql.SQLException;
import java.util.List;

public class CargoService {
    private final CargoDAO cargoDAO;

    public CargoService() {
        this.cargoDAO = new CargoDAO();
    }

    public boolean cadastrarCargo(Cargo cargo) throws SQLException {
        if (cargo.getSalario() <= 0) {
            throw new IllegalArgumentException("O salário deve ser maior que zero.");
        }
        return cargoDAO.inserir(cargo);
    }

    public boolean atualizarCargo(Cargo cargo) throws SQLException {
        if (cargo.getIdCargo() <= 0) {
            throw new IllegalArgumentException("ID inválido para atualizar cargo.");
        }
        return cargoDAO.atualizar(cargo);
    }

    public boolean deletarCargo(int idCargo) throws SQLException {
        return cargoDAO.deletar(idCargo);
    }

    public Cargo buscarCargoPorId(int idCargo) throws SQLException {
        return cargoDAO.buscarPorId(idCargo);
    }

    public List<Cargo> listarCargos() throws SQLException {
        return cargoDAO.listarTodos();
    }
}
