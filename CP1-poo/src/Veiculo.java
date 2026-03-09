package br.com.fiapride.model;

public class Veiculo {
    private String motorista;
    private String placa;
    private double combustivel;

    public Veiculo(String motorista, String placa) {
        this.motorista = motorista;
        this.placa = placa;
        this.combustivel = 0.0;
    }

    public void abastecerCombustivel(double litros) {
        if (litros <= 0) {
            System.out.println("Erro: A quantidade deve ser maior que zero.");
            return;
        }
        this.combustivel += litros;
        System.out.println("Abastecimento registrado. Tanque: " + this.combustivel);
    }

    public void consumirCombustivel(double consumo) {
        if (consumo <= 0) {
            System.out.println("Erro: Registro inválido.");
            return;
        }
        if (this.combustivel < consumo) {
            System.out.println("Erro: Combustível insuficiente.");
            return;
        }
        this.combustivel -= consumo;
        System.out.println("Viagem registrada. Restam: " + this.combustivel + " litros.");
    }


    public String getMotorista() { return motorista; }
    public String getPlaca() { return placa; }
    public double getCombustivel() { return combustivel; }
}
