package SDT_Lab1.Exercise2;

public class Main {
    public static void main(String[] args) {
        Car fordTrend = new Car.Builder("Ford", 2009, 87, "diesel", "XYZ").build();

        Car fordTitanium = new Car.Builder("Ford", 2018, 125, "diesel", "WWW")
                .sound(Sound.MP3)
                .navigation(Navigation.GPS)
                .build();

        Car fordEco = new Car.Builder("Ford", 2019, 100, "gas", "YHD")
                .air(Air.AUTO)
                .build();

        printCar("fordTrend", fordTrend);
        printCar("fordTitanium", fordTitanium);
        printCar("fordEco", fordEco);
    }

    private static void printCar(String name, Car car) {
        System.out.println(name + ": "
            + "brand=" + car.getBrand()
            + ", year=" + car.getProductionYear()
            + ", power=" + car.getEnginePower()
            + ", fuel=" + car.getFuelType()
            + ", chassis=" + car.getChassisNumber()
            + ", sound=" + car.getSoundSystem()
            + ", navigation=" + car.getNavigation()
            + ", air=" + car.getAirConditioning());
    }
}

