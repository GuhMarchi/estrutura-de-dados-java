package analise;

public class AnaliseCidades {
    public static void main(String[] args) {
        String [] cidade = {"Itapolis (SP)", "Altinopolis (SP)", "Sorocaba (SP)", "Piracicaba (SP)", "Ribeirão Preto (SP)"};
        double [] veiculos = {2200, 2000, 1700, 1300, 5000};
        double [] acidente = {35, 27, 20, 31, 55};
        int quatCidade = cidade.length;

        double [] indices = new double[quatCidade];
        for (int i = 0; i < quatCidade; i++) {
            indices[i] = (acidente[i]/veiculos[i])*1000 ;
        }

        int indiceMin = 0;
        int indiceMax = 0;
        for (int i = 1; i < quatCidade; i++) {
            if (indices[i] <  indices[indiceMin]) {
                indiceMin = i;
            }
            if (indices[i] > indices[indiceMax]) {
                indiceMax = i;
            }

        }
        System.out.printf("Ex1 - O maior indice é: %.0f %s %n ", indices[indiceMax], cidade[indiceMax]);
        System.out.printf("     O menor indice é: %.0f %s %n%n",indices[indiceMin],cidade[indiceMin]);

        double totalVeiculo = 0;
        for (int i = 0; i < quatCidade; i++) {
            totalVeiculo += veiculos[i];
        }
        double mediaVeiculo = totalVeiculo/quatCidade;

        System.out.println("Ex2 - A média de carro nas cinco cidades é: " + mediaVeiculo + "\n");

        double acidente2k =0;
        double cidade2k = 0;
        for (int i = 0; i < quatCidade; i++) {
            if (veiculos[i] < 2000) {
                acidente2k += acidente[i];
                cidade2k++;
            }


        }
        double mediaAcidente = acidente2k/cidade2k;

        System.out.println("Ex3 - A média de acidente em cidades com menos de 2000 veiculos de passeio é: " + mediaAcidente);

    }
}
