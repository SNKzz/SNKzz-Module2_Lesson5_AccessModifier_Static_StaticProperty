public class Car {
    private String name;
    private String engine;
    public static int number_cars;

    public Car(String name, String engine) {
        this.name = name;
        this.engine = engine;
        number_cars++;
    }

    public int get_number() {
        return this.number_cars;
    }

}
