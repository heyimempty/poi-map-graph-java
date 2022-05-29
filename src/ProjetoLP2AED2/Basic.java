package ProjetoLP2AED2;

import edu.princeton.cs.algs4.Date;

/**
 * This class represents an User of Type basic
 */
public class Basic extends User {

    /**
     * Constructor
     *
     * @param name      User name
     * @param birthdate User birthdate
     * @param logs      User logs
     * @param vehicle   User vehicle
     * @param id        User id
     */
    public Basic(String name, Date birthdate, Logs logs, Vehicle vehicle, Integer id) {
        super(name, birthdate, logs, vehicle, id);
    }


}
