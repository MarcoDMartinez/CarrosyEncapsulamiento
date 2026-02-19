public class Main {

    public static void main(String[] args) {
        
        Autos carro1 = new Autos();

        carro1.setMarca("BMW");
        carro1.setColor("Rojo");
        carro1.setModelo("2025");
        carro1.setTipo(true);

        System.out.println("Marca: "+ carro1.getMarca());
        System.out.println("Color: "+carro1.getColor());
        System.out.println("Modelo: "+carro1.getModelo());
        System.out.println("Es automático: "+carro1.getTipo());
    }
    
}
