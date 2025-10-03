
public class Carro {
    private String marca;
    private int año; 
    private String modelo;
    
    public Carro(String marca, int año, String modelo) {
        this.marca = marca;
        this.año = año;
        this.modelo = modelo;
    }
    
    public Carro() {} 
    
    public String getMarca() {
        return this.marca;
    }
    
    public int getAño() { 
        return this.año;
    }
    
    public String getModelo() {
        return this.modelo;
    }
}