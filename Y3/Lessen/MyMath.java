// // ចូរបង្កើតClassមួយដែលមានឈ្មោះថា MyMath
// // រួចបង្កើតMethod១ ដែល
// //  ប្រើប្រាស់សម្រាប់គណនាក្រឡាផ្ទៃការេ ដែលមានឈ្មោះ calculateArea (double width, double height) ដែលមានReturn type ជា double

// public class MyMath {
//     public double calculateArea(double width, double height) {
//         return width * height;
//     }
//     public static void main(String[] args) {
//         MyMath math = new MyMath();
//         System.out.println(math.calculateArea(5.0, 3.0));
//     }
// }



// // ចូរបង្កើតClassមួយដែលមានឈ្មោះថា MyMath 
// // រួចបង្កើតMethod១ ដែល
// //  ប្រើប្រាស់សម្រាប់គណនាក្រឡារង្វង់ ដែលមានឈ្មោះ calculateArea(double r) ដែលមានReturn type ជា double
// // រូបមន្ត កាំxកាំx3.14

// public class MyMath {
//     public double calculateArea(double r) {
//         return r * r * 3.14;
//     }
//     public static void main(String[] args) {
//         MyMath math = new MyMath();
//         System.out.println(math.calculateArea(5.0));
//     }
// }



// // ចូរបង្កើតClassមួយដែលមានឈ្មោះថា MyMath
// // រួចបង្កើតMethod១ ដែល
// //  ប្រើប្រាស់សម្រាប់គណនារកលេខដែលតូចបំផុត ដែលមានឈ្មោះ minOf(int a, int b) ដែលមានReturn type ជា int

// public class MyMath {
//     public int minOf(int a, int b) {
//         int min = a;
//         if (b < min) {
//             min = b;
//         }
//         return min;
//     }
//     public static void main(String[] args) {
//         MyMath m = new MyMath();
//         System.out.println(m.minOf(5, 2));
//     }
// }



// // ចូរបង្កើតClassមួយដែលមានឈ្មោះថា MyMath
// // រួចបង្កើតMethod១ ដែល
// // ប្រើប្រាស់សម្រាប់គណនារកលេខដែលតូចបំផុត ដែលមានឈ្មោះ minOf(int a, int b, int c) ដែលមានReturn type ជា int

// public class MyMath {
//     public int minOf(int a, int b, int c) {
//         int min = a;
//         if (b < min) {
//             min = b;
//         }
//         if (c < min) {
//             min = c;
//         }
//         return min;
//     }
//     public static void main(String[] args) {
//         MyMath math = new MyMath();
//         System.out.println(math.minOf(10, 5,1));
//     }
// }



// ចូរបង្កើតClassមួយដែលមានឈ្មោះថា MyMath
// រួចបង្កើតMethod២ ដែល

//  Methodទី១ជាប្រភេទ Non-static ដែលមានឈ្មោះcalculateABSValue(input) ដែលតម្លៃលទ្ធផលរបស់វាជាចំនួនគត់
//  Methodទី២ជាប្រភេទ Static ដែលមានឈ្មោះgetABS(input) ដែលតម្លៃលទ្ធផលរបស់វាជាចំនួនគត់

// public class MyMath {
//     public int calculateABSValue(int input) {
//         return (input >= 0) ? input : -input;
//     }
//     public static int getABS(int input) {
//         return (input >= 0) ? input : -input;
//     }
// }
