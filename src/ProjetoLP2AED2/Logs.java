package ProjetoLP2AED2;

import edu.princeton.cs.algs4.Date;
import edu.princeton.cs.algs4.In;
import edu.princeton.cs.algs4.Out;

import java.io.Serializable;

/**
 * This is the logs class which keeps the users logs
 */
public class Logs implements Serializable {

    public String message;

    public Date timestamp;

    //Constructor

    /**
     * Logs Constructor
     *
     * @param message   The message
     * @param timestamp The date
     */
    public Logs(String message, Date timestamp) {
        this.message = message;
        this.timestamp = timestamp;
    }

    /**
     * Default constructor
     */
    public Logs() {

    }

    //Add Log

    /**
     * Function that adds a log to a certain file path
     *
     * @param mensagem The message
     * @param data     The date
     * @param file     The file path
     */
    public void adicionaLog(String mensagem, Date data, String file) {
        int k = 0, x = 0;
        In infile = new In(file);
        String[] allLines = infile.readAllLines();
        Out outfile = new Out(file);
        while (allLines.length > k) {
            outfile.println(allLines[k]);
            k++;
        }
        outfile.println(mensagem + ", na data de: " + data);
    }

    //Getters and Setters
    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Date getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Date timestamp) {
        this.timestamp = timestamp;
    }
}