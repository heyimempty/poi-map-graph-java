package ProjetoLP2AED2;


public class Tag {

    private String key;
    private String value;

    //Constructor
    public Tag(String key, String value) {
        this.key = key;
        this.value = value;
    }

    //Getters and Setters
    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }
}