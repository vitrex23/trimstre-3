
public class Mago extends PersonajeBase implements accion {

    public Mago(String nombre, int nivel, int salud) {
        super(nombre, nivel, salud);
    }

    @Override
    public void habilidadEspecial() {
        System.out.println("-> " + getNombre() + " usa su inteligencia para lanzar un hechizo de fuego.");
    }
} 
