package models;

public class Compartments {
    private Long compartmentId;
    private CompartmentSize compartmentSize;

    public CompartmentSize getCompartmentSize() {
        return compartmentSize;
    }

    public void setCompartmentSize(CompartmentSize compartmentSize) {
        this.compartmentSize = compartmentSize;
    }

    public Long getCompartmentId() {
        return compartmentId;
    }

    public void setCompartmentId(Long compartmentId) {
        this.compartmentId = compartmentId;
    }
}
