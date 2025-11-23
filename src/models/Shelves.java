package models;

import java.util.HashMap;
import java.util.Map;

public class Shelves {
    private Map<Integer, Compartments> compartments = new HashMap<>();
    private Long shelveId;

    public Map<Integer, Compartments> getCompartments() {
        return compartments;
    }

    public void setCompartments(Map<Integer, Compartments> compartments) {
        this.compartments = compartments;
    }

    public Long getShelveId() {
        return shelveId;
    }

    public void setShelveId(Long shelveId) {
        this.shelveId = shelveId;
    }
}
