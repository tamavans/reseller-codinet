
package es.gossan.telefonia.mm.reseller.it.movil.msisdns_utils_get_pro;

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
 *         &lt;element name="getProductPort">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;enumeration value=""/>
 *               &lt;enumeration value="N"/>
 *               &lt;enumeration value="S"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = { "getProductPort" })
@XmlRootElement(name = "auxData")
public class AuxData {

    @XmlElement(required = true)
    protected String getProductPort;

    /**
     * Obtiene el valor de la propiedad getProductPort.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getGetProductPort() {
        return getProductPort;
    }

    /**
     * Define el valor de la propiedad getProductPort.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setGetProductPort(String value) {
        this.getProductPort = value;
    }

}
