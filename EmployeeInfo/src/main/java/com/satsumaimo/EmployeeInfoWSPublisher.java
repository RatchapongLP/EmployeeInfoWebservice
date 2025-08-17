package com.satsumaimo;

import com.satsumaimo.webservice.EmployeeInfoWS;
import jakarta.xml.ws.Endpoint;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class EmployeeInfoWSPublisher implements CommandLineRunner {

    @Override
    public void run(String... args) throws Exception {
        String soapUrl = "http://localhost:8090/EmployeeInfoWS";
        Endpoint.publish(soapUrl, new EmployeeInfoWS());
        System.out.println("SOAP Service published at: " + soapUrl + "?wsdl");
    }
}
