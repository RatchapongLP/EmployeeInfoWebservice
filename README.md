# EmployeeInfoWebservice
A jax-ws web service provider and client spring boot application chain.

### IntelliJ
#### Web Service Provider: EmployeeInfo
1. Go to https://start.spring.io and create a web service provider project.
- Use Maven
- Select Java
- Select War packaging
- Select Java 21
- Add Spring Web and Spring Web Service dependencies

2. Move the project folder into the repo's directory.

3. Unload the root directory and set the provider project as a module.

4. Mark `src` and `test` directories as necessary.

5. Create web service class, annotate it with `@WebService`.

6. Add these dependencies
- https://mvnrepository.com/artifact/jakarta.xml.ws/jakarta.xml.ws-api
- https://mvnrepository.com/artifact/com.sun.xml.ws/jaxws-ri

7. Run the provider application server in the `EmployeeInfoWebService/EmployeeInfo` directory.
```
./mvnw spring-boot:run
```

8. Check the wsdl and xml schema published according to `Endpoint.publish` on the local server at
- http://localhost:8090/EmployeeInfoWS?wsdl
- http://localhost:8090/EmployeeInfoWS?xsd=1

9. Write the wsdl and xml schema files at the `EmployeeInfoWebService/wsdl` directory with the ones from step 8, 
especially if the provider web service code is modified.

10. Test the welcome page. Note that the server's main port is not the same as the web service published port
```
http://localhost:8080/EmployeeInfo/welcome.html
```
 
11. with SoapUI, adding wsdl files from the file path at step 9.
```
// createRandomEmployees
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" xmlns:web="http://webservice.satsumaimo.com/">
   <soapenv:Header/>
   <soapenv:Body>
      <web:createRandomEmployees>
         <arg0>3</arg0>
      </web:createRandomEmployees>
   </soapenv:Body>
</soapenv:Envelope>

// updateEmail
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" xmlns:web="http://webservice.satsumaimo.com/">
   <soapenv:Header/>
   <soapenv:Body>
      <web:updateEmail>
         <!--Optional:-->
         <arg0>
            <!--Optional:-->
            <email>yoyo1@gmail.com</email>
            <!--Optional:-->
            <firstName>Ryoma</firstName>
            <id></id>
            <!--Optional:-->
            <lastName xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance" xsi:nil="true" />
         </arg0>
      </web:updateEmail>
   </soapenv:Body>
</soapenv:Envelope>
```





#### Web Service Client: EmployeeInfoClient
1. Go to https://start.spring.io and create a web service client project.
- Use Maven
- Select Java
- Select War packaging
- Select Java 21
- Add Spring Web dependency

2. Move the project folder into the repo's directory.

3. Unload the root directory and set the client project as a module.

4. Mark src and test directories as necessary.

5. Add the jaxws plugin for generating SEI and web service classes from WSDL.
```
<groupId>com.sun.xml.ws</groupId>
<artifactId>jaxws-maven-plugin</artifactId>
<version>4.0.2</version>
```

6. Edit the wsdl's schemaLocation at `EmployeeInfoWebService/wsdl/EmployeeInfoWS.wsdl` as
```
<types>
    <xsd:schema>
        <xsd:import namespace="http://webservice.satsumaimo.com/" schemaLocation="EmployeeInfoWS.xsd"/>
    </xsd:schema>
</types>
```

7. Generate the client stub classes in the `EmployeeInfoWebService/EmployeeInfoClient` directory.
```
./mvnw jaxws:wsimport
```

8. Build REST APIs and service classes.

9. Add these dependencies
- https://mvnrepository.com/artifact/jakarta.xml.ws/jakarta.xml.ws-api
- https://mvnrepository.com/artifact/com.sun.xml.ws/jaxws-ri

10. Run the client application in the `EmployeeInfoWebService/EmployeeInfoClient` directory.
```
./mvnw spring-boot:run
```

11. Test with Postman.
```
GET http://localhost:8081/EmployeeInfoClient/rest/v1/create-employees?numberOfEmployees=3

POST http://localhost:8081/EmployeeInfoClient/rest/v1/update-employee
body: 
{
    "email": "John1Doe1@gmail.com",
    "firstName": "John1",
    "id": 0,
    "lastName": "Doe1"
}
```
The results should look like these.
![rest/v1/create-employees?numberOfEmployees=3](test-results/webservice_test1.png "rest/v1/create-employees?numberOfEmployees=3")
![rest/v1/update-employee](test-results/webservice_test1.png "rest/v1/update-employee")

