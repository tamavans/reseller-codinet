
package es.gossan.telefonia.mm.reseller.it.movil.msisdns_consumption_agru;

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
 *         &lt;element name="traffic_type" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="month" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="year" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = { "msisdn", "trafficType", "month", "year" })
@XmlRootElement(name = "lineDetails")
public class LineDetails {

    @XmlElement(required = true)
    protected String msisdn;
    @XmlElement(name = "traffic_type", required = true)
    protected String trafficType;
    @XmlElement(required = true)
    protected String month;
    @XmlElement(required = true)
    protected String year;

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
     * Obtiene el valor de la propiedad trafficType.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getTrafficType() {
        return trafficType;
    }

    /**
     * Define el valor de la propiedad trafficType.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setTrafficType(String value) {
        this.trafficType = value;
    }

    /**
     * Obtiene el valor de la propiedad month.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getMonth() {
        return month;
    }

    /**
     * Define el valor de la propiedad month.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setMonth(String value) {
        this.month = value;
    }

    /**
     * Obtiene el valor de la propiedad year.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getYear() {
        return year;
    }

    /**
     * Define el valor de la propiedad year.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setYear(String value) {
        this.year = value;
    }

}
