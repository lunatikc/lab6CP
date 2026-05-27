package lab6;

public class Planet {private int id;
    private String name;
    private int radius;
    public Planet(int id, String name, int radius) {
        this.id = id;
        this.name = name;
        this.radius = radius;
    }
    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public int getRadius() {
        return radius;
    }
    @Override
    public String toString() {
        return "FileInfo{id=" + id +
                ", name='" + name + '\'' +
                ", radius=" + radius + "MB}";
    }

}
