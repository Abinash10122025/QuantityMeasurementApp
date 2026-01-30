package org.example;

public class QuantityMeasurmentApp {
    public static class Feet{
        private final double value;

        public Feet(double value) {
            this.value = value;
        }
        @Override
        public boolean equals(Object obj){
            if(this == obj) {
                System.out.println("this != obj" + obj);
                return true;
            }
            if(obj == null) {
                System.out.println("obj == null");
                return false;
            }
            if(obj.getClass() != this.getClass()) {
                System.out.println("obj.getClass() != this.getClass()");
                return false;
            }
            Feet other = (Feet) obj;
            return Double.compare(this.value, other.value) == 0;
        }
    }
    public static class Inche{
        private final double value;

        public Inche(double value) {
            this.value = value;
        }
        @Override
        public boolean equals(Object obj){
            if(this == obj) {
                System.out.println("this != obj" + obj);
                return true;
            }
            if(obj == null) {
                System.out.println("obj == null");
                return false;
            }
            if(obj.getClass() != this.getClass()) {
                System.out.println("obj.getClass() != this.getClass()");
                return false;
            }
            Inche other = (Inche) obj;
            return Double.compare(this.value, other.value) == 0;
        }
    }
    public static void demonstrateFeetEquality(){
        Feet feetValue1 = new Feet(1.0);
        Feet feetValue2 = new Feet(1.0);
        Feet feetValue3 = new Feet(2.0);
        System.out.println("Result of measurement for Feet is : " + feetValue1.equals(feetValue2));
    }
    public static void demonstrateIncheEquality(){
        Inche incheValue1 = new Inche(1.0);
        Inche incheValue2 = new Inche(1.0);
        Inche incheValue3 = new Inche(5.0);
        System.out.println("Result of measurement for Inche is : " + incheValue1.equals(incheValue2));
    }
    public static void main(String[] args){
        demonstrateFeetEquality();
        demonstrateIncheEquality();
        //System.out.println("Result of measurement is : " +response +response2);
    }
}
