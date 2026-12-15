package builder;

public class User {
    private  final String id;
    private  final String name;
    private final String mob;
    private final String city;

    public User(Builder builder){
        this.id=builder.id;
        this.name=builder.name;
        this.city=builder.city;
        this.mob=builder.mob;
    }

    public  static  class Builder{
        private  String id;
        private  String name;
        private  String mob;
        private  String city;

        public Builder id(String id){
            this.id=id;
            return  this;
        }
        public Builder name(String name){
            this.name=name;
            return  this;
        }
        public Builder mob(String mob){
            this.mob=mob;
            return  this;
        }
        public Builder city(String city){
            this.city=city;
            return  this;
        }

        public  User build(){
            return new User(this);
        }


    }

    @Override
    public String toString() {
        return "User{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", mob='" + mob + '\'' +
                ", city='" + city + '\'' +
                '}';
    }
}
