public class Perro {

    private int cantidadPatas;
    private String nombre;
    private String color;

    public Perro(){


    }

    public Perro(int cantidadPatas, String nombre, String color){

        this.cantidadPatas = cantidadPatas;
        this.nombre = nombre;
        this.color = color;

    }

    public Perro(int cantidadPatas, String color){
        this.cantidadPatas = cantidadPatas;
        this.color = color;

    }


     public Perro(int cantidadPatas){
        this.cantidadPatas = cantidadPatas;
    

    }

     public Perro(String color){
        this.color = color;

    }





    public void ladrar(){
        System.out.println("Guau en " + this.color);



    }

    public void caminar(){
        System.out.println("El perro está caminando en " + this.cantidadPatas + " patas");



    }


}
