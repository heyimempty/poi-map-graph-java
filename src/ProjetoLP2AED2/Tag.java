package ProjetoLP2AED2;

import edu.princeton.cs.algs4.ST;

import java.util.ArrayList;


public class Tag {

    private ST<String, ArrayList<String>> Tags = new ST<>();


    public ST<String, ArrayList<String>> getTags() {
        return Tags;
    }

    public void setTags(ST<String, ArrayList<String>> tags) {
        Tags = tags;
    }

    public Tag() {
    }


}