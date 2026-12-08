package Desafios.DesafioFinal;

public class Cartao {
    private double limite;

    public double getLimite() {
        return limite;
    }

    public void setLimite(double limite) {
        this.limite = limite;
    }

    public void saldo(Double valor){
        limite -= valor;
    }
}
