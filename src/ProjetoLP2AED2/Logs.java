package ProjetoLP2AED2;

import edu.princeton.cs.algs4.Date;

import java.io.Serializable;

/**
 * This is the logs class which keeps the users logs
 */
public class Logs implements Serializable {

  public String message;

  public Date timestamp;

  //Constructor
  public Logs(String message, Date timestamp) {
    this.message = message;
    this.timestamp = timestamp;
  }

  public Logs() {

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