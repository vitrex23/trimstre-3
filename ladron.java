
public class Ladron extends PersonajeBase implements accion {


    public Ladron(String nombre, int nivel, int salud) {
        super(nombre, nivel, salud);
    }


    @Override
    public void habilidadEspecial() {
        System.out.println("-> " + getNombre() + " usa habilidades inesperadas, se oculta en las sombras");
    }
}