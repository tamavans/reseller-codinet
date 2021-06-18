
package es.gossan.telefonia.mm.reseller.it.movil.customers_find;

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
 *         &lt;element name="findName" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="phone" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="status" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="activateDate" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = { "findName", "phone", "status", "activateDate" })
@XmlRootElement(name = "find")
public class Find {

    @XmlElement(required = true)
    protected String findName;
    @XmlElement(required = true)
    protected String phone;
    @XmlElement(required = true)
    protected String status;
    @XmlElement(required = true)
    protected String activateDate;

    /**
     * Obtiene el valor de la propiedad findName.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getFindName() {
        return findName;
    }

    /**
     * Define el valor de la propiedad findName.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setFindName(String value) {
        this.findName = value;
    }

    /**
     * Obtiene el valor de la propiedad phone.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getPhone() {
        return phone;
    }

    /**
     * Define el valor de la propiedad phone.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setPhone(String value) {
        this.phone = value;
    }

    /**
     * Obtiene el valor de la propiedad status.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getStatus() {
        return status;
    }

    /**
     * Define el valor de la propiedad status.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setStatus(String value) {
        this.status = value;
    }

    /**
     * Obtiene el valor de la propiedad activateDate.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getActivateDate() {
        return activateDate;
    }

    /**
     * Define el valor de la propiedad activateDate.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setActivateDate(String value) {
        this.activateDate = value;
    }

}
