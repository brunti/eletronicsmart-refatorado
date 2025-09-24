package model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Venda {
    private int idVenda;
    private LocalDateTime dataCompra;
    private BigDecimal valorTotal;
    private String tipoPagamento;
    private Integer clienteId; // pode ser null

    public Venda() {}

    public Venda(int idVenda, LocalDateTime dataCompra, BigDecimal valorTotal, String tipoPagamento, Integer clienteId) {
        this.idVenda = idVenda;
        this.dataCompra = dataCompra;
        this.valorTotal = valorTotal;
        this.tipoPagamento = tipoPagamento;
        this.clienteId = clienteId;
    }

    public int getIdVenda() { return idVenda; }
    public void setIdVenda(int idVenda) { this.idVenda = idVenda; }

    public LocalDateTime getDataCompra() { return dataCompra; }
    public void setDataCompra(LocalDateTime dataCompra) { this.dataCompra = dataCompra; }

    public BigDecimal getValorTotal() { return valorTotal; }
    public void setValorTotal(BigDecimal valorTotal) { this.valorTotal = valorTotal; }

    public String getTipoPagamento() { return tipoPagamento; }
    public void setTipoPagamento(String tipoPagamento) { this.tipoPagamento = tipoPagamento; }

    public Integer getClienteId() { return clienteId; }
    public void setClienteId(Integer clienteId) { this.clienteId = clienteId; }
}
