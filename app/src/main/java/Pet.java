

public class Pet {
    private int id;
    private String name;
    private String species;
    private String location;
    private String age;
    private String status;

    public Pet(int id, String name, String species, String location, String age, String status, String imagePath) {
        this.id = id;
        this.name = name;
        this.species = species;
        this.location = location;
        this.age = age;
        this.status = status;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSpecies() {
        return species;
    }

    public String getLocation() {
        return location;
    }

    public String getAge() {
        return age;
    }

    public String getStatus() {
        return status;
    }


    // Setters
    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSpecies(String species) {
        this.species = species;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setAge(String age) {
        this.age = age;
    }

    public void setStatus(String status) {
        this.status = status;
    }

}