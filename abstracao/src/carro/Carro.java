 public class Carro {

    private String marca;
    private String modelo;
    private String cor;
    private String cambio;
    private int ano;
    private double preco;
    private boolean eletrico;

    public Carro(int ano, String cambio, String cor, boolean eletrico, String marca, String modelo, double preco) {
        this.ano = ano;
        this.cambio = cambio;
        this.cor = cor;
        this.eletrico = eletrico;
        this.marca = marca;
        this.modelo = modelo;
        this.preco = preco;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public String getCambio() {
        return cambio;
    }

    public void setCambio(String cambio) {
        this.cambio = cambio;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public boolean isEletrico() {
        return eletrico;
    }

    public void setEletrico(boolean eletrico) {
        this.eletrico = eletrico;
    }

    public int acelerar(){
        return 220;
    }

    public int freiar(){
        return 0;
    }

    public boolean ligar(){
        return true;        
    }

    public boolean desligar(){
        return false;
    }

    public void recarregar(){
        System.out.println("Carregarndo carro eletrico");
    }
    
    }
