
package com.satsumaimo.webservice;

import javax.xml.namespace.QName;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlElementDecl;
import jakarta.xml.bind.annotation.XmlRegistry;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.satsumaimo.webservice package. 
 * <p>An ObjectFactory allows you to programatically 
 * construct new instances of the Java representation 
 * for XML content. The Java representation of XML 
 * content can consist of schema derived interfaces 
 * and classes representing the binding of schema 
 * type definitions, element declarations and model 
 * groups.  Factory methods for each of these are 
 * provided in this class.
 * 
 */
@XmlRegistry
public class ObjectFactory {

    private static final QName _CreateRandomEmployees_QNAME = new QName("http://service.satsumaimo.com/", "createRandomEmployees");
    private static final QName _CreateRandomEmployeesResponse_QNAME = new QName("http://service.satsumaimo.com/", "createRandomEmployeesResponse");
    private static final QName _UpdateEmail_QNAME = new QName("http://service.satsumaimo.com/", "updateEmail");
    private static final QName _UpdateEmailResponse_QNAME = new QName("http://service.satsumaimo.com/", "updateEmailResponse");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.satsumaimo.webservice
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link CreateRandomEmployees }
     * 
     * @return
     *     the new instance of {@link CreateRandomEmployees }
     */
    public CreateRandomEmployees createCreateRandomEmployees() {
        return new CreateRandomEmployees();
    }

    /**
     * Create an instance of {@link CreateRandomEmployeesResponse }
     * 
     * @return
     *     the new instance of {@link CreateRandomEmployeesResponse }
     */
    public CreateRandomEmployeesResponse createCreateRandomEmployeesResponse() {
        return new CreateRandomEmployeesResponse();
    }

    /**
     * Create an instance of {@link UpdateEmail }
     * 
     * @return
     *     the new instance of {@link UpdateEmail }
     */
    public UpdateEmail createUpdateEmail() {
        return new UpdateEmail();
    }

    /**
     * Create an instance of {@link UpdateEmailResponse }
     * 
     * @return
     *     the new instance of {@link UpdateEmailResponse }
     */
    public UpdateEmailResponse createUpdateEmailResponse() {
        return new UpdateEmailResponse();
    }

    /**
     * Create an instance of {@link Employee }
     * 
     * @return
     *     the new instance of {@link Employee }
     */
    public Employee createEmployee() {
        return new Employee();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link CreateRandomEmployees }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link CreateRandomEmployees }{@code >}
     */
    @XmlElementDecl(namespace = "http://service.satsumaimo.com/", name = "createRandomEmployees")
    public JAXBElement<CreateRandomEmployees> createCreateRandomEmployees(CreateRandomEmployees value) {
        return new JAXBElement<>(_CreateRandomEmployees_QNAME, CreateRandomEmployees.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link CreateRandomEmployeesResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link CreateRandomEmployeesResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://service.satsumaimo.com/", name = "createRandomEmployeesResponse")
    public JAXBElement<CreateRandomEmployeesResponse> createCreateRandomEmployeesResponse(CreateRandomEmployeesResponse value) {
        return new JAXBElement<>(_CreateRandomEmployeesResponse_QNAME, CreateRandomEmployeesResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link UpdateEmail }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link UpdateEmail }{@code >}
     */
    @XmlElementDecl(namespace = "http://service.satsumaimo.com/", name = "updateEmail")
    public JAXBElement<UpdateEmail> createUpdateEmail(UpdateEmail value) {
        return new JAXBElement<>(_UpdateEmail_QNAME, UpdateEmail.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link UpdateEmailResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link UpdateEmailResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://service.satsumaimo.com/", name = "updateEmailResponse")
    public JAXBElement<UpdateEmailResponse> createUpdateEmailResponse(UpdateEmailResponse value) {
        return new JAXBElement<>(_UpdateEmailResponse_QNAME, UpdateEmailResponse.class, null, value);
    }

}
