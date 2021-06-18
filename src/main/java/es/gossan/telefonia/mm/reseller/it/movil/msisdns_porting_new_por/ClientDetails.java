
package es.gossan.telefonia.mm.reseller.it.movil.msisdns_porting_new_por;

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
 *         &lt;element name="clientType">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;enumeration value="1"/>
 *               &lt;enumeration value="0"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="firstName" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="lastName" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="secondLastName" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="identityType">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;enumeration value="NIF"/>
 *               &lt;enumeration value="NIE"/>
 *               &lt;enumeration value="PAS"/>
 *               &lt;enumeration value="CIF"/>
 *               &lt;enumeration value="TAR"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="identityValue" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="identityCountry" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="companyName" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="contactMail" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="contactPhone" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = { "clientType", "firstName", "lastName", "secondLastName", "identityType", "identityValue", "identityCountry",
        "companyName", "contactMail", "contactPhone" })
@XmlRootElement(name = "clientDetails")
public class ClientDetails {

    @XmlElement(required = true)
    protected String clientType;
    @XmlElement(required = true)
    protected String firstName;
    @XmlElement(required = true)
    protected String lastName;
    @XmlElement(required = true)
    protected String secondLastName;
    @XmlElement(required = true)
    protected String identityType;
    @XmlElement(required = true)
    protected String identityValue;
    protected String identityCountry;
    @XmlElement(required = true)
    protected String companyName;
    @XmlElement(required = true)
    protected String contactMail;
    @XmlElement(required = true)
    protected String contactPhone;

    /**
     * Obtiene el valor de la propiedad clientType.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getClientType() {
        return clientType;
    }

    /**
     * Define el valor de la propiedad clientType.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setClientType(String value) {
        this.clientType = value;
    }

    /**
     * Obtiene el valor de la propiedad firstName.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getFirstName() {
        return firstName;
    }

    /**
     * Define el valor de la propiedad firstName.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setFirstName(String value) {
        this.firstName = value;
    }

    /**
     * Obtiene el valor de la propiedad lastName.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getLastName() {
        return lastName;
    }

    /**
     * Define el valor de la propiedad lastName.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setLastName(String value) {
        this.lastName = value;
    }

    /**
     * Obtiene el valor de la propiedad secondLastName.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getSecondLastName() {
        return secondLastName;
    }

    /**
     * Define el valor de la propiedad secondLastName.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setSecondLastName(String value) {
        this.secondLastName = value;
    }

    /**
     * Obtiene el valor de la propiedad identityType.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getIdentityType() {
        return identityType;
    }

    /**
     * Define el valor de la propiedad identityType.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setIdentityType(String value) {
        this.identityType = value;
    }

    /**
     * Obtiene el valor de la propiedad identityValue.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getIdentityValue() {
        return identityValue;
    }

    /**
     * Define el valor de la propiedad identityValue.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setIdentityValue(String value) {
        this.identityValue = value;
    }

    /**
     * Obtiene el valor de la propiedad identityCountry.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getIdentityCountry() {
        return identityCountry;
    }

    /**
     * Define el valor de la propiedad identityCountry.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setIdentityCountry(String value) {
        this.identityCountry = value;
    }

    /**
     * Obtiene el valor de la propiedad companyName.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getCompanyName() {
        return companyName;
    }

    /**
     * Define el valor de la propiedad companyName.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setCompanyName(String value) {
        this.companyName = value;
    }

    /**
     * Obtiene el valor de la propiedad contactMail.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getContactMail() {
        return contactMail;
    }

    /**
     * Define el valor de la propiedad contactMail.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setContactMail(String value) {
        this.contactMail = value;
    }

    /**
     * Obtiene el valor de la propiedad contactPhone.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getContactPhone() {
        return contactPhone;
    }

    /**
     * Define el valor de la propiedad contactPhone.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setContactPhone(String value) {
        this.contactPhone = value;
    }

}
