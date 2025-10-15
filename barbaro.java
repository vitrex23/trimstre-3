
public class barbaro extends PersonajeBase implements accion {

 
    public barbaro(String nombre, int nivel, int salud) {
 
        super(nombre, nivel, salud);
    }

    @Override
    public void habilidadEspecial() {
        System.out.println("-> " + getNombre() + " sorprende con su fuerza realiza un golpe atronador");
    }

 
    public void embestir() {
        System.out.println("" + getNombre() + " embiste con su escud.");
    }
}