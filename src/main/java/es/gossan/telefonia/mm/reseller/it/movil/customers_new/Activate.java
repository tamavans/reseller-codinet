
package es.gossan.telefonia.mm.reseller.it.movil.customers_new;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

/**
 * <p>
 * Clase Java para anonymous complex type.
 * 
 * <p>
 * El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType>
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element ref="{http://xmlns.example.com/unique/default/namespace/1185524255900}individualDetails"/>
 *         &lt;element ref="{http://xmlns.example.com/unique/default/namespace/1185524255900}contact"/>
 *         &lt;element ref="{http://xmlns.example.com/unique/default/namespace/1185524255900}address"/>
 *         &lt;element ref="{http://xmlns.example.com/unique/default/namespace/1185524255900}bankDetails"/>
 *         &lt;element ref="{http://xmlns.example.com/unique/default/namespace/1185524255900}services"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = { "individualDetails", "contact", "address", "bankDetails", "services" })
@XmlRootElement(name = "activate")
public class Activate {

    @XmlElement(required = true)
    protected IndividualDetails individualDetails;
    @XmlElement(required = true)
    protected Contact contact;
    @XmlElement(required = true)
    protected Address address;
    @XmlElement(required = true)
    protected BankDetails bankDetails;
    @XmlElement(required = true)
    protected Services services;

    /**
     * Obtiene el valor de la propiedad individualDetails.
     * 
     * @return possible object is {@link IndividualDetails }
     * 
     */
    public IndividualDetails getIndividualDetails() {
        return individualDetails;
    }

    /**
     * Define el valor de la propiedad individualDetails.
     * 
     * @param value
     *            allowed object is {@link IndividualDetails }
     * 
     */
    public void setIndividualDetails(IndividualDetails value) {
        this.individualDetails = value;
    }

    /**
     * Obtiene el valor de la propiedad contact.
     * 
     * @return possible object is {@link Contact }
     * 
     */
    public Contact getContact() {
        return contact;
    }

    /**
     * Define el valor de la propiedad contact.
     * 
     * @param value
     *            allowed object is {@link Contact }
     * 
     */
    public void setContact(Contact value) {
        this.contact = value;
    }

    /**
     * Obtiene el valor de la propiedad address.
     * 
     * @return possible object is {@link Address }
     * 
     */
    public Address getAddress() {
        return address;
    }

    /**
     * Define el valor de la propiedad address.
     * 
     * @param value
     *            allowed object is {@link Address }
     * 
     */
    public void setAddress(Address value) {
        this.address = value;
    }

    /**
     * Obtiene el valor de la propiedad bankDetails.
     * 
     * @return possible object is {@link BankDetails }
     * 
     */
    public BankDetails getBankDetails() {
        return bankDetails;
    }

    /**
     * Define el valor de la propiedad bankDetails.
     * 
     * @param value
     *            allowed object is {@link BankDetails }
     * 
     */
    public void setBankDetails(BankDetails value) {
        this.bankDetails = value;
    }

    /**
     * Obtiene el valor de la propiedad services.
     * 
     * @return possible object is {@link Services }
     * 
     */
    public Services getServices() {
        return services;
    }

    /**
     * Define el valor de la propiedad services.
     * 
     * @param value
     *            allowed object is {@link Services }
     * 
     */
    public void setServices(Services value) {
        this.services = value;
    }

}
