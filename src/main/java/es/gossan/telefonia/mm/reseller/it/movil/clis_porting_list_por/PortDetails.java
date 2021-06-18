
package es.gossan.telefonia.mm.reseller.it.movil.clis_porting_list_por;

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
 *         &lt;element name="ani" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="iniDate" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="endDate" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="portStatus" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = { "ani", "iniDate", "endDate", "portStatus" })
@XmlRootElement(name = "portDetails")
public class PortDetails {

    @XmlElement(required = true)
    protected String ani;
    @XmlElement(required = true)
    protected String iniDate;
    @XmlElement(required = true)
    protected String endDate;
    @XmlElement(required = true)
    protected String portStatus;

    /**
     * Obtiene el valor de la propiedad ani.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getAni() {
        return ani;
    }

    /**
     * Define el valor de la propiedad ani.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setAni(String value) {
        this.ani = value;
    }

    /**
     * Obtiene el valor de la propiedad iniDate.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getIniDate() {
        return iniDate;
    }

    /**
     * Define el valor de la propiedad iniDate.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setIniDate(String value) {
        this.iniDate = value;
    }

    /**
     * Obtiene el valor de la propiedad endDate.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getEndDate() {
        return endDate;
    }

    /**
     * Define el valor de la propiedad endDate.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setEndDate(String value) {
        this.endDate = value;
    }

    /**
     * Obtiene el valor de la propiedad portStatus.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getPortStatus() {
        return portStatus;
    }

    /**
     * Define el valor de la propiedad portStatus.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setPortStatus(String value) {
        this.portStatus = value;
    }

}
