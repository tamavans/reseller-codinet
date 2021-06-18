
package es.gossan.telefonia.mm.reseller.it.movil.customers_update;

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
 *         &lt;element name="contactName" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="contactPhone" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="contactMobile" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="contactFax" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="contactEmail" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = { "contactName", "contactPhone", "contactMobile", "contactFax", "contactEmail" })
@XmlRootElement(name = "contact")
public class Contact {

    @XmlElement(required = true)
    protected String contactName;
    @XmlElement(required = true)
    protected String contactPhone;
    @XmlElement(required = true)
    protected String contactMobile;
    @XmlElement(required = true)
    protected String contactFax;
    @XmlElement(required = true)
    protected String contactEmail;

    /**
     * Obtiene el valor de la propiedad contactName.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getContactName() {
        return contactName;
    }

    /**
     * Define el valor de la propiedad contactName.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setContactName(String value) {
        this.contactName = value;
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

    /**
     * Obtiene el valor de la propiedad contactMobile.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getContactMobile() {
        return contactMobile;
    }

    /**
     * Define el valor de la propiedad contactMobile.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setContactMobile(String value) {
        this.contactMobile = value;
    }

    /**
     * Obtiene el valor de la propiedad contactFax.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getContactFax() {
        return contactFax;
    }

    /**
     * Define el valor de la propiedad contactFax.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setContactFax(String value) {
        this.contactFax = value;
    }

    /**
     * Obtiene el valor de la propiedad contactEmail.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getContactEmail() {
        return contactEmail;
    }

    /**
     * Define el valor de la propiedad contactEmail.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setContactEmail(String value) {
        this.contactEmail = value;
    }

}
