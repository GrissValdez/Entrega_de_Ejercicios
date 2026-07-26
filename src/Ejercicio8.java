import java.util.ArrayList;

public class Ejercicio8 {
    public static void main(String[] args) {

        ArrayList<String> materias = new ArrayList<>();
        materias.add("ProgramaciónIII");
        materias.add("MatemáticaII");
        materias.add("Base de DatosII");

        for (int i = 0; i < materias.size(); i++) {
            if (i == 1) {
                materias.add("Inglés Técnico I");
                materias.add("Redes I");
            }
            System.out.println(materias.get(i));
        }
    }
}
