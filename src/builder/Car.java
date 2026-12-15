package builder;

public class Car {
    private String carId;
    private String model;
    private String make;
    private  String color;


    public Car(Builder builder){
        this.carId=builder.carId;
        this.color=builder.color;
        this.make=builder.make;
        this.model=builder.model;
    }


    public static class Builder{

        private String carId;
        private String model;
        private String make;
        private  String color;

        public Builder carId(String carId){
            this.carId=carId;
            return this;
        }

        public Builder model(String model){
            this.model=model;
            return this;
        }

        public Builder make(String make){
            this.make=make;
            return  this;
        }

        public Builder color(String color){
            this.color=color;
            return this;
        }

        public Car build(){
            return new Car(this);
        }

    }

    @Override
    public String toString() {
        return "Car{" +
                "carId='" + carId + '\'' +
                ", model='" + model + '\'' +
                ", make='" + make + '\'' +
                ", color='" + color + '\'' +
                '}';
    }
}
