
package es.gossan.telefonia.mm.reseller.it.movil.msisdns_find;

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
 *         &lt;element name="msisdn" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="iccid" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
@XmlType(name = "", propOrder = { "msisdn", "iccid", "status", "activateDate" })
@XmlRootElement(name = "find")
public class Find {

    @XmlElement(required = true)
    protected String msisdn;
    @XmlElement(required = true)
    protected String iccid;
    @XmlElement(required = true)
    protected String status;
    @XmlElement(required = true)
    protected String activateDate;

    /**
     * Obtiene el valor de la propiedad msisdn.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getMsisdn() {
        return msisdn;
    }

    /**
     * Define el valor de la propiedad msisdn.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setMsisdn(String value) {
        this.msisdn = value;
    }

    /**
     * Obtiene el valor de la propiedad iccid.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getIccid() {
        return iccid;
    }

    /**
     * Define el valor de la propiedad iccid.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setIccid(String value) {
        this.iccid = value;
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
