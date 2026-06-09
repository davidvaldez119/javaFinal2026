import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GestionPersona {

  Map<String, Persona> personas;

  public GestionPersona() {
    this.personas = new HashMap<>();
  }

  public void carga1Persona(Persona p) {
    this.personas.put(p.getDni(), p);
  }

  public void Elimina1Persona(Persona p) {
    if (this.personas.containsKey(p.getDni())) {
      personas.remove(p.getDni());
      System.out.println("persona eliminada");
    }
    System.out.println("la persona no esta");
  }

  public Persona busca1Persona(String dni) {
    Persona buscada = new Persona();
    if (this.personas.containsKey(dni)) {
      buscada = this.personas.get(dni);
    } else {
      System.out.println("no esta la persona");
    }

    return buscada;
  }

  public void Modifica(String dni, String nombrenuevo, Integer edad) {
    Persona busca = new Persona();// conviene usar if(busca!=null)
    busca = busca1Persona(dni);
    busca.setEdad(edad);
    busca.setNombre(nombrenuevo);

  }

  public List<Persona> pasaMapAarrayList() {
    List<Persona> lista = new ArrayList<>(this.personas.values());
    return lista;
  }

  public List<Persona> OrdenaPorEdad() {
    List<Persona> lista = new ArrayList<>();
    lista = pasaMapAarrayList();
    lista.sort(Comparator.comparing(Persona::getEdad));// lista .sort ordena,Comparator.comparing le pedis que compare ,
    return lista; // persona::getedad le desis nue compara cada persona por edad
  }
}
