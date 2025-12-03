package starpattern;

import java.util.Locale;

public class User {
   private String name;
   private int age;
   private String city;
   private int year;

     public  User(Builder builder){
         this.name=builder.name;
         this.age=builder.age;
         this.city=builder.city;
         this.year= builder.year;

     }

     public static class Builder{
         private String name;
         private int age;
         private String city;
         private int year;

         Builder setName(String name){
             this.name=name;
             return this;
         }
         Builder setAge(String name){
             this.name=name;
             return this;
         }
         Builder setCity(String name){
             this.name=name;
             return this;
         }
         Builder setYear(String name){
             this.name=name;
             return this;
         }

         User build(){
             return new User(this);
         }


     }

}
