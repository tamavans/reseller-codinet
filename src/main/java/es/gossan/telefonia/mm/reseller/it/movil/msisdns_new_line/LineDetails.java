
package es.gossan.telefonia.mm.reseller.it.movil.msisdns_new_line;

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
 *         &lt;element name="iccid" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="msisdn" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="lineaFija" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = { "iccid", "msisdn", "lineaFija" })
@XmlRootElement(name = "lineDetails")
public class LineDetails {

    @XmlElement(required = true)
    protected String iccid;
    @XmlElement(required = true)
    protected String msisdn;
    protected String lineaFija;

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
     * Obtiene el valor de la propiedad lineaFija.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getLineaFija() {
        return lineaFija;
    }

    /**
     * Define el valor de la propiedad lineaFija.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setLineaFija(String value) {
        this.lineaFija = value;
    }

}
