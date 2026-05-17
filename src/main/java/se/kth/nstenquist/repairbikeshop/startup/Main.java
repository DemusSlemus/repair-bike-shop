package se.kth.nstenquist.repairbikeshop.startup;

import java.io.IOException;
import se.kth.nstenquist.repairbikeshop.controller.Controller;
import se.kth.nstenquist.repairbikeshop.integration.Printer;
import se.kth.nstenquist.repairbikeshop.integration.RegistryCreator;
import se.kth.nstenquist.repairbikeshop.view.View;

/**
 * Contains the <code>main<code> method. Performs all startup of the 
 * application.
 */
public class Main {

    /**
     * Starts the application
     * 
     * @param args The applications does not take any command line parameters.
     */
    public static void main(String[] args) throws IOException {
        RegistryCreator creator = new RegistryCreator();
        Printer printer = new Printer();
        Controller controller = new Controller(creator, printer);
        new View(controller).sampleExecution();
    }
}
