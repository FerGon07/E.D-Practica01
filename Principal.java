public class Principal {
    public static void main(String[] args) {
        Carro coche = new Carro("Audi", 2023, "Q5"); 
        
        System.out.println("Marca: " + coche.getMarca());
        System.out.println("Año: " + coche.getAño()); 
        System.out.println("Modelo: " + coche.getModelo());
    }
}