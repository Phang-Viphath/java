// // យើងមានClass Carមួយ

// // public class Car{

// //     private String name; 

// //     public void setName(String name){

// //         this.name = name;

// //     }

// //     public String getName(){

// //         return name;

// //     }

// // }

// // ចូរបង្កើតClassកូន មួយដែលមានឈ្មោះថា Tesla ដែល Inherit ពីClass មេ Car

// class Tesla extends Car{
    
// }

// // យើងមានClass Carមួយ

// // public class Car{

// //     private String name; 

// //     public void setName(String name){

// //         this.name = name;

// //     }

// //     public String getName(){

// //         return name;

// //     }

// // }

// // ចូរបង្កើតClassកូន មួយដែលមានឈ្មោះថា Dodge ដែល Inherit ពីClass មេ Car

// class Dodge extends Car{
    
// }

// // ចូរបង្កើតClass Person (id, name, gender), Class Employee ដែលInherit ពី Class Person
// // Class Employee មានattribute (int salary, String position) ជា Private និងមានGet/Set Method នៃ Position និង Salary

// public class Person {
//      int id;
//      String name;
//      String gender;

//     public int getId() {
//         return id;
//     }

//     public void setId(int id) {
//         this.id = id;
//     }

//     public String getName() {
//         return name;
//     }

//     public void setName(String name) {
//         this.name = name;
//     }

//     public String getGender() {
//         return gender;
//     }

//     public void setGender(String gender) {
//         this.gender = gender;
//     }
// }

// public class Employee extends Person {
//     private int salary;
//     private String position;


//     public int getSalary() {
//         return salary;
//     }

//     public void setSalary(int salary) {
//         this.salary = salary;
//     }

//     public String getPosition() {
//         return position;
//     }

//     public void setPosition(String position) {
//         this.position = position;
//     }
// }

// // យើងមានClass Carមួយ

// // public class Car{

// //     private String name; 

// //     public void setName(String name){

// //         this.name = name;

// //     }

// //     public String getName(){

// //         return name;

// //     }

// // }

// // ចូរបង្កើតClassកូន មួយដែលមានឈ្មោះថា BMW ដែល Inherit ពីClass មេ Car 

// // និងមាន Attribute color ជា Private និងបង្កើត Getter/Setter Method សម្រាប់ Attribute color

// class BMW extends Car{
//     private String color;
//     public void setColor(String color) {
//         this.color = color;
//     }

//     public String getColor() {
//         return color;
//     }
// }

// // ចូរបង្កើតClassមួយដែលមានឈ្មោះថា Human និងមានClass Attribute (int id, name, gender) 

// // ហើយមានConstructor បី ដែល

// // - Constructor ទី១ជាConstructor ទទេ ។

// // - Constructor ទី២មាន Parameter id, nameមួយសម្រាប់ឲ្យតម្លៃទៅ Class Attribute : id, name។

// // - Constructor ទី៣ មាន Parameter id, name, gender មួយសម្រាប់ឲ្យតម្លៃទៅ Class Attribute : id, name, gender។

// public class Human{
//     int id;
//     String name;
//     String gender ;
//     public  Human(){
//         this.id = id;
//         this.name = name;
//         this.gender= gender;
//     }
//     public Human(  int id , String name){
//         this.id = id;
//         this.name = name; 
       
//     }
//     public Human(  int id , String name ,String gender){
//         this.id = id;
//         this.name = name; 
//         this.gender= gender;
//     }
// }


// យើងមានClass Carមួយ

// public class Car{

//     private String name; 

//     public void setName(String name){

//         this.name = name;

//     }

//     public String getName(){

//         return name;

//     }

// }

// ចូរបង្កើតClassកូន មួយដែលមានឈ្មោះថា BMW ដែល Inherit ពីClass មេ Car 

// និងមាន Attribute numberOfSeat (ចំនួនកៅអី) ជា Private និងបង្កើត Getter/Setter Method សម្រាប់ Attribute numberOfSeat 

// public class BMW extends Car {
//     private int numberOfSeat;
    
//     public int getNumberOfSeat() {
//         return numberOfSeat;
//     }

//     public void setNumberOfSeat(int numberOfSeat) {
//         this.numberOfSeat = numberOfSeat;
//     }
// }


// ចូរបង្កើតClass Person (id, name, gender), Class Employee ដែលInherit ពី Class Person និងមានattribute (int salary, String position)

// public class Person {
//      int id;
//      String name;
//      String gender;
// }

// public class Employee extends Person {
//     int salary;
//     String position;
// }