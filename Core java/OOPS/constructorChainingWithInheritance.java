import java.util.Objects;

public class chainginconstructor {
    public static void main(String[] args) {
        Vehicle basic = new Vehicle("Toyota", "Corolla");
        Vehicle electric = new ElectricVehicle("Tesla", "Model 3", 75.0);

        System.out.println(basic);
        System.out.println(electric);
    }
}

class Vehicle {
    private final String make;
    private final String model;
    private final int year;

    // Short constructor delegates to the full constructor in this class.
    Vehicle(String make, String model) {
        this(make, model, 2026);
    }

    Vehicle(String make, String model, int year) {
        this.make = requireText(make, "make");
        this.model = requireText(model, "model");
        if (year < 1886) {
            throw new IllegalArgumentException("Year must be 1886 or later");
        }
        this.year = year;
    }

    // Shared validation helper keeps constructor checks consistent.
    static String requireText(String value, String fieldName) {
        Objects.requireNonNull(value, fieldName + " must not be null");
        if (value.isBlank()) {
            throw new IllegalArgumentException(fieldName + " must not be blank");
        }
        return value;
    }

    @Override
    public String toString() {
        return year + " " + make + " " + model;
    }
}

class ElectricVehicle extends Vehicle {
    private final double batteryCapacityKwh;

    ElectricVehicle(String make, String model, double batteryCapacityKwh) {
        // Calls the parent constructor before initializing this class's field.
        super(make, model);
        if (!Double.isFinite(batteryCapacityKwh) || batteryCapacityKwh <= 0) {
            throw new IllegalArgumentException("Battery capacity must be a positive finite number");
        }
        this.batteryCapacityKwh = batteryCapacityKwh;
    }

    @Override
    public String toString() {
        return super.toString() + " (" + batteryCapacityKwh + " kWh battery)";
    }
}
