package SDT_Lab1.Exercise2;

public class Car {
    private String brand;
    private int productionYear;
    private int enginePower;
    private String fuelType;
    private String chassisNumber;
    private Sound soundSystem;
    private Navigation navigation;
    private Air airConditioning;

    private Car(Builder builder) {
        this.brand = builder.brand;
        this.productionYear = builder.productionYear;   
        this.enginePower = builder.enginePower;
        this.fuelType = builder.fuelType;
        this.chassisNumber = builder.chassisNumber; 
        this.soundSystem = builder.soundSystem;
        this.navigation = builder.navigation;
        this.airConditioning = builder.airConditioning;
    }

    public String getBrand() {
        return brand;
    }

    public int getProductionYear() {
        return productionYear;
    }

    public int getEnginePower() {
        return enginePower;
    }

    public String getFuelType() {
        return fuelType;
    }

    public String getChassisNumber() {
        return chassisNumber;
    }

    public Sound getSoundSystem() {
        return soundSystem;
    }

    public Navigation getNavigation() {
        return navigation;
    }

    public Air getAirConditioning() {
        return airConditioning;
    }

    public static class Builder {
        private String brand;
        private int productionYear;
        private int enginePower;
        private String fuelType;
        private String chassisNumber; 

        private Sound soundSystem = Sound.RadioCD;
        private Navigation navigation = Navigation.None;
        private Air airConditioning = Air.MANUAL;

        public Builder(String brand, int productionYear, int enginePower, String fuelType, String chassisNumber) {
            this.brand = brand;
            this.productionYear = productionYear;
            this.enginePower = enginePower;
            this.fuelType = fuelType;
            this.chassisNumber = chassisNumber;
        }       
        public Builder sound(Sound soundSystem) {
            this.soundSystem = soundSystem;
            return this;
        }
        public Builder navigation(Navigation navigation) {
            this.navigation = navigation;
            return this;
        }

        public Builder air(Air airConditioning) {
            this.airConditioning = airConditioning;
            return this;
        }
        public Car build() {
            return new Car(this);
        }
    }           
                


}
