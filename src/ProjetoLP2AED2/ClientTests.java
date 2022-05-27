package ProjetoLP2AED2;

/**
 * This is the ClientTests class to implement all the required tests
 */
public class ClientTests {

    public static void main(String[] args) {


        Database db = Database.getInstance();
        db.startDatabase();
        db.printListWays();


    }



    }


