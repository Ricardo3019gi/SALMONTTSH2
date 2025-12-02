package cl.duoc.salmonttsh.ui;

public class Main {


    import data.GestorUnidades;
    import model.UnidadOperativa;

    public static void main(String[] args) {

            GestorUnidades gestor = new GestorUnidades();

            UnidadOperativa[] unidades = gestor.crearUnidadesEjemplo();

            System.out.println("=== Unidades Operativas Salmontt ===\n");

            for (UnidadOperativa u : unidades) {
                System.out.println(u.toString());
            }
        }
    }


}

