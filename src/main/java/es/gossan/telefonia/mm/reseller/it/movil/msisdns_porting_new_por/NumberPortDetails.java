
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
 *         &lt;element name="newIccid" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="fromSIMCardNumber" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="fromServiceProvider" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="fromPhoneNumber" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="fromContractType">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;enumeration value="1"/>
 *               &lt;enumeration value="0"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="portingDate" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = { "newIccid", "fromSIMCardNumber", "fromServiceProvider", "fromPhoneNumber", "fromContractType", "portingDate" })
@XmlRootElement(name = "numberPortDetails")
public class NumberPortDetails {

    @XmlElement(required = true)
    protected String newIccid;
    @XmlElement(required = true)
    protected String fromSIMCardNumber;
    @XmlElement(required = true)
    protected String fromServiceProvider;
    @XmlElement(required = true)
    protected String fromPhoneNumber;
    @XmlElement(required = true)
    protected String fromContractType;
    @XmlElement(required = true)
    protected String portingDate;

    /**
     * Obtiene el valor de la propiedad newIccid.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getNewIccid() {
        return newIccid;
    }

    /**
     * Define el valor de la propiedad newIccid.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setNewIccid(String value) {
        this.newIccid = value;
    }

    /**
     * Obtiene el valor de la propiedad fromSIMCardNumber.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getFromSIMCardNumber() {
        return fromSIMCardNumber;
    }

    /**
     * Define el valor de la propiedad fromSIMCardNumber.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setFromSIMCardNumber(String value) {
        this.fromSIMCardNumber = value;
    }

    /**
     * Obtiene el valor de la propiedad fromServiceProvider.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getFromServiceProvider() {
        return fromServiceProvider;
    }

    /**
     * Define el valor de la propiedad fromServiceProvider.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setFromServiceProvider(String value) {
        this.fromServiceProvider = value;
    }

    /**
     * Obtiene el valor de la propiedad fromPhoneNumber.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getFromPhoneNumber() {
        return fromPhoneNumber;
    }

    /**
     * Define el valor de la propiedad fromPhoneNumber.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setFromPhoneNumber(String value) {
        this.fromPhoneNumber = value;
    }

    /**
     * Obtiene el valor de la propiedad fromContractType.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getFromContractType() {
        return fromContractType;
    }

    /**
     * Define el valor de la propiedad fromContractType.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setFromContractType(String value) {
        this.fromContractType = value;
    }

    /**
     * Obtiene el valor de la propiedad portingDate.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getPortingDate() {
        return portingDate;
    }

    /**
     * Define el valor de la propiedad portingDate.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setPortingDate(String value) {
        this.portingDate = value;
    }

}
