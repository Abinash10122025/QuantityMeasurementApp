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
    public static void main(String[] args){
        Feet feetValue1 = new Feet(1);
        Feet feetValue2 = new Feet(1);
        Feet feetValue3 = new Feet(1);
        boolean response = feetValue1.equals(feetValue2);
        boolean response2 = feetValue1.equals(feetValue3);
        System.out.println("Result of measurement is : " +response +response2);
    }
}
