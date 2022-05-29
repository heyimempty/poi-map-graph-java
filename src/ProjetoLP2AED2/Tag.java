package ProjetoLP2AED2;

/**
 * This class represents a tag in OSM which is a pair of key=value
 */
public class Tag {

    private String key;
    private String value;

    //Constructor

    /**
     * Tag constructor
     *
     * @param key   Tag key
     * @param value Tag value
     */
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

    @Override
    public String toString() {
        return "Tag{" +
                "key='" + key + '\'' +
                ", value='" + value + '\'' +
                '}';
    }
}