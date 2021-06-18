
package es.gossan.telefonia.mm.reseller.it.movil.iccid_find;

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
 *         &lt;element name="iccidReplacement" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="dateFind" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = { "msisdn", "iccidReplacement", "dateFind" })
@XmlRootElement(name = "find")
public class Find {

    @XmlElement(required = true)
    protected String msisdn;
    @XmlElement(required = true)
    protected String iccidReplacement;
    @XmlElement(required = true)
    protected String dateFind;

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
     * Obtiene el valor de la propiedad iccidReplacement.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getIccidReplacement() {
        return iccidReplacement;
    }

    /**
     * Define el valor de la propiedad iccidReplacement.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setIccidReplacement(String value) {
        this.iccidReplacement = value;
    }

    /**
     * Obtiene el valor de la propiedad dateFind.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getDateFind() {
        return dateFind;
    }

    /**
     * Define el valor de la propiedad dateFind.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setDateFind(String value) {
        this.dateFind = value;
    }

}
