public class App {
    public static void main(String[] args) throws Exception {
        Car car_1 = new Car("Lexus", "Robotaim");
        System.out.println(Car.number_cars);

        Car car_2 = new Car("Exceed", "EVO");
        System.out.println(car_2.get_number());
    }
}
