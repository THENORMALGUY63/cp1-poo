package br.com.fiapride.model.main;

import br.com.fiapride.model.Veiculo;

public class Main {
    public static void main(String[] args) {

        Veiculo carro1 = new Veiculo("Carlos", "ABC-1234");

        carro1.abastecerCombustivel(50);
        carro1.consumirCombustivel(100); // Isso disparará o erro de "Combustível insuficiente"

        System.out.println("Dono: " + carro1.getMotorista() + " | Placa: " + carro1.getPlaca() + " | Gasolina: " + carro1.getCombustivel());
    }
}
