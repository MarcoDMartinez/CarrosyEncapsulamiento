// Marca, Color, Modelo, Tipo

public class Autos {

    private String marca;
    private String color;
    private String modelo;
    private boolean tipo;

    public void setMarca(String marca){

        this.marca = marca;

    }

        public void setModelo(String modelo){

        this.modelo = modelo;
        
    }

        public void setColor(String color){

        this.color = color;
        
    }

        public void setTipo(boolean tipo){

        this.tipo = tipo;
        
    }


    public String getMarca(){

        return this.marca;
    }

        public String getColor(){

        return this.color;
    }

        public String getModelo(){

        return this.modelo;
    }

        public boolean getTipo(){

        return this.tipo;
    }
    
}
