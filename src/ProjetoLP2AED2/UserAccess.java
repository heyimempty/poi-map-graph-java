package ProjetoLP2AED2;
import edu.princeton.cs.algs4.*;

public class UserAccess {
    private Database database;

    public LinearProbingHashST<Integer, Poi> getList(User user) {
        if (user instanceof Admin) {
            return database.getListPois();
        }
        return null;
    }


}
