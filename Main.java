import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Main {
    public static void main(String[] args) {

        HashMap<String, Curso> cursos = new HashMap<>();

      cursos.put("1",new Curso("matematica","prof.,Rodrieguez"));
      cursos.put("2",new Curso("programcion","prof. Martinez"));
      cursos.put("3",new Curso("ingles","prof. Inez"));

     System.out.println("Curso recuperado por clave");

     String codigo ="1";
     Curso cursoencontrado= cursos.get(codigo);
     System.out.println("Recuperado por clave "+codigo+": "+cursoencontrado);
     System.out.println();

     System.out.println("Recorre el map con entrySet e imprime");
     System.out.println();

     for (Map.Entry<String, Curso> entry : cursos.entrySet()) {

         System.out.println("Codigo del curso:"+entry.getKey()+" : "+entry.getValue());
     }


    }
}
