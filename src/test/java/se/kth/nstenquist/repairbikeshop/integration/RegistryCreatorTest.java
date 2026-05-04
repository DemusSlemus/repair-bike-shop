package se.kth.nstenquist.repairbikeshop.integration;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RegistryCreatorTest {

    @Test
    void testRegistryCreatorCreatesRegistriesCorrectly() {
        RegistryCreator creator = new RegistryCreator();
        assertNotNull(creator.getCustomerRegistry(), "RegistryCreator did not create CustomerRegistry");
        assertNotNull(creator.getRepairOrderRegistry(), "RegistryCreator did not create RepairOrderRegistry");
    }

    @Test
    void testRegistryCreatorReturnsSameInstanceEachTime() {
        RegistryCreator creator = new RegistryCreator();
        assertSame(creator.getCustomerRegistry(), creator.getCustomerRegistry(), 
        "RegistryCreator returns different instances each time");
    }
}