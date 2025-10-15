
public class PersonajeBase {
    private String nombre;
    private int nivel;
    private int salud;


    public PersonajeBase(String nombre, int nivel, int salud) {
        this.nombre = nombre;
        this.nivel = nivel;
        this.salud = salud;
    }

    public void saludar() {
        System.out.println(this.nombre + " dice: 'hola, soy un personaje de nivel " + this.nivel + "'.");
    }

    public String getNombre() {
        return nombre;
    }

    public int getNivel() {
        return nivel;
    }

    public int getSalud() {
        return salud;
    }

    public void setSalud(int nuevaSalud) {
        if (nuevaSalud >= 0) { 
            this.salud = nuevaSalud;
            System.out.println("la salud de " + this.nombre + " ahora es" + this.salud + "");
        } else {
            this.salud = 0;
            System.out.println(  this.nombre + " ha sido derrotado. salud en 0");
        }
    }

    public void subirNivel() {
        this.nivel += 1;
        System.out.println("-> " + this.nombre + " ha subido al nivel " + this.nivel + ".");
    }
}