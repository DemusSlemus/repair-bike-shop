package se.kth.nstenquist.repairbikeshop.integration;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import se.kth.nstenquist.repairbikeshop.model.Bike;

public class BikeDTOTest {

    @Test
    public void testEquals() {
        String bikeBrand = "Merida";
        String bikeModel = "Big-Nine 400";
        String bikeSerialNo = "12345";
        Bike bike = new Bike(bikeBrand, bikeModel, bikeSerialNo);
        BikeDTO instance = new BikeDTO(bike);
        BikeDTO anotherInstance = new BikeDTO(bike);
        boolean expResult = true;
        boolean result = instance.equals(anotherInstance);
        assertEquals(expResult, result, "Two BikeDTO instances with the same states are not equal");
    }

    @Test
    public void testEqualsBikeBrand() {
        String bikeBrand = "Merida";
        String bikeModel = "Big-Nine 400";
        String bikeSerialNo = "12345";
        Bike bike = new Bike(bikeBrand, bikeModel, bikeSerialNo);
        Bike anotherBike = new Bike("Biltema", bikeModel, bikeSerialNo);
        BikeDTO instance = new BikeDTO(bike);
        BikeDTO anotherInstance = new BikeDTO(anotherBike);
        boolean expResult = false;
        boolean result = instance.equals(anotherInstance);
        assertEquals(expResult, result, "Two BikeDTO instances with different bike brands are equal");
    }

    @Test
    public void testEqualsBikeModel() {
        String bikeBrand = "Merida";
        String bikeModel = "Big-Nine 400";
        String bikeSerialNo = "12345";
        Bike bike = new Bike(bikeBrand, bikeModel, bikeSerialNo);
        Bike anotherBike = new Bike(bikeBrand, "SuperBike1000", bikeSerialNo);
        BikeDTO instance = new BikeDTO(bike);
        BikeDTO anotherInstance = new BikeDTO(anotherBike);
        boolean expResult = false;
        boolean result = instance.equals(anotherInstance);
        assertEquals(expResult, result, "Two BikeDTO instances with different bike models are equal");
    }

    @Test
    public void testEqualsBikeSerialNo() {
        String bikeBrand = "Merida";
        String bikeModel = "Big-Nine 400";
        String bikeSerialNo = "12345";
        Bike bike = new Bike(bikeBrand, bikeModel, bikeSerialNo);
        Bike anotherBike = new Bike(bikeBrand, bikeModel, "999999");
        BikeDTO instance = new BikeDTO(bike);
        BikeDTO anotherInstance = new BikeDTO(anotherBike);
        boolean expResult = false;
        boolean result = instance.equals(anotherInstance);
        assertEquals(expResult, result, "Two BikeDTO instances with different bike serial no. are equal");
    }

    @Test
    public void testEqualsNullParam() {
        String bikeBrand = "Merida";
        String bikeModel = "Big-Nine 400";
        String bikeSerialNo = "12345";
        Bike bike = new Bike(bikeBrand, bikeModel, bikeSerialNo);
        Bike anotherBike = new Bike(bikeBrand, bikeModel, null);
        BikeDTO instance = new BikeDTO(bike);
        BikeDTO anotherInstance = new BikeDTO(anotherBike);
        boolean expResult = false;
        boolean result = instance.equals(anotherInstance);
        assertEquals(expResult, result, "Two BikeDTO instances with different bike serial no. are equal");
    }

    @Test
    public void testEqualsEmptyStringParam() {
        String bikeBrand = "Merida";
        String bikeModel = "Big-Nine 400";
        String bikeSerialNo = "12345";
        Bike bike = new Bike(bikeBrand, bikeModel, bikeSerialNo);
        Bike anotherBike = new Bike(bikeBrand, bikeModel, "");
        BikeDTO instance = new BikeDTO(bike);
        BikeDTO anotherInstance = new BikeDTO(anotherBike);
        boolean expResult = false;
        boolean result = instance.equals(anotherInstance);
        assertEquals(expResult, result, "Two BikeDTO instances with different bike serial no. are equal");
    }

    @Test
    public void testEqualsToJavaLangObject() {
        String bikeBrand = "Merida";
        String bikeModel = "Big-Nine 400";
        String bikeSerialNo = "12345";
        Bike bike = new Bike(bikeBrand, bikeModel, bikeSerialNo);
        BikeDTO instance = new BikeDTO(bike);
        Object anotherInstance = new Object();
        boolean expResult = false;
        boolean result = instance.equals(anotherInstance);
        assertEquals(expResult, result, "BikeDTO instance equal to instance of java.lang.Object");
    }

    @Test
    public void testEqualsNull() {
        String bikeBrand = "Merida";
        String bikeModel = "Big-Nine 400";
        String bikeSerialNo = "12345";
        Bike bike = new Bike(bikeBrand, bikeModel, bikeSerialNo);
        BikeDTO instance = new BikeDTO(bike);
        Object anotherInstance = null;
        boolean expResult = false;
        boolean result = instance.equals(anotherInstance);
        assertEquals(expResult, result, "BikeDTO instance equal to null");
    }
}
