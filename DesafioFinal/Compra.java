package Desafios.DesafioFinal;

public class Compra implements Comparable<Compra>{
    private String compra;
    private double valor;

    public void setCompra(String compra) {
        this.compra = compra;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    @Override
    public String toString() {
        return "Compra: " + compra + " - R$" + valor;
    }

    @Override
    public int compareTo(Compra outraCompra) {
        return Double.compare(this.valor, outraCompra.getValor());
    }
}
