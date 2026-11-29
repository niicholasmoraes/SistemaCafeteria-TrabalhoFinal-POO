package com.classes.BO;

import java.time.LocalDate;
import java.util.List;
import com.classes.DTO.LinhaRelatorio;
import com.classes.DAO.RelatorioDAO;

public class RelatorioBO {
    private boolean periodoValido(LocalDate inicio, LocalDate fim) {
        return inicio != null && fim != null && !inicio.isAfter(fim);
    }
    public List<LinhaRelatorio> faturamentoDiario(LocalDate inicio, LocalDate fim) {
        if (!periodoValido(inicio, fim)) {
            System.out.println("Periodo invalido.");
            return null;
        }
        RelatorioDAO dao = new RelatorioDAO();
        return dao.faturamentoDiario(inicio, fim);
    }
    public List<LinhaRelatorio> faturamentoSemanal(LocalDate inicio, LocalDate fim) {
        if (!periodoValido(inicio, fim)) {
            System.out.println("Periodo invalido.");
            return null;
        }
        RelatorioDAO dao = new RelatorioDAO();
        return dao.faturamentoSemanal(inicio, fim);
    }
    public List<LinhaRelatorio> faturamentoMensal(LocalDate inicio, LocalDate fim) {
        if (!periodoValido(inicio, fim)) {
            System.out.println("Periodo invalido.");
            return null;
        }
        RelatorioDAO dao = new RelatorioDAO();
        return dao.faturamentoMensal(inicio, fim);
    }
    public List<LinhaRelatorio> produtosMaisVendidos(LocalDate inicio, LocalDate fim) {
        if (!periodoValido(inicio, fim)) {
            System.out.println("Periodo invalido.");
            return null;
        }
        RelatorioDAO dao = new RelatorioDAO();
        return dao.produtosMaisVendidos(inicio, fim);
    }
    public List<LinhaRelatorio> pedidosPorPeriodo(LocalDate inicio, LocalDate fim) {
        if (!periodoValido(inicio, fim)) {
            System.out.println("Periodo invalido.");
            return null;
        }
        RelatorioDAO dao = new RelatorioDAO();
        return dao.pedidosPorPeriodo(inicio, fim);
    }
    public List<LinhaRelatorio> vendasPorPagamento(LocalDate inicio, LocalDate fim) {
        if (!periodoValido(inicio, fim)) {
            System.out.println("Periodo invalido.");
            return null;
        }
        RelatorioDAO dao = new RelatorioDAO();
        return dao.vendasPorPagamento(inicio, fim);
    }
    public List<LinhaRelatorio> quantidadePorPagamento(LocalDate inicio, LocalDate fim) {
        if (!periodoValido(inicio, fim)) {
            System.out.println("Periodo invalido.");
            return null;
        }
        RelatorioDAO dao = new RelatorioDAO();
        return dao.quantidadePorPagamento(inicio, fim);
    }
    public List<LinhaRelatorio> estoqueProdutos() {
        RelatorioDAO dao = new RelatorioDAO();
        return dao.estoqueProdutos();
    }
    public List<LinhaRelatorio> estoqueIngredientes() {
        RelatorioDAO dao = new RelatorioDAO();
        return dao.estoqueIngredientes();
    }
    public List<LinhaRelatorio> historicoCliente(int codigo) {
        if (codigo <= 0) {
            return null;
        }
        RelatorioDAO dao = new RelatorioDAO();
        return dao.historicoCliente(codigo);
    }
}
