package br.com.alura.conversordemoeda.modelos;

public class SwitchCaseOpcoes {

    /*
    Classe com opções do Switch case onde define moeda de origem e moeda para ser convertida.
    */
        private String moedaOrigem = "";
    private String moedaConversao = "";


    public String getMoedaOrigem() {
        return moedaOrigem;
    }

    public void setMoedaOrigem(String moedaOrigem) {
        this.moedaOrigem = moedaOrigem;
    }

    public String getMoedaConversao() {
        return moedaConversao;
    }

    public void setMoedaConversao(String moedaConversao) {
        this.moedaConversao = moedaConversao;
    }

    public void opcoes(int i) {

        switch (i) {


            case 1: {
                setMoedaOrigem( "USD");
                setMoedaConversao( "ARS");
                break;

            }
            case 2: {
                setMoedaOrigem( "ARS");
                setMoedaConversao( "USD");
                break;
            }
            case 3: {
                setMoedaOrigem( "USD");
                setMoedaConversao( "BRL");
                break;
            }
            case 4: {
                setMoedaOrigem( "BRL");
                setMoedaConversao( "USD");
                break;
            }
            case 5: {
                setMoedaOrigem( "USD");
                setMoedaConversao( "COP");
                break;
            }
            case 6: {
                setMoedaOrigem( "COP");
                setMoedaConversao( "USD");
                break;
            }

            default:
                System.out.println("Opção inválida.");
        }
    }

}
