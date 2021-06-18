
package es.gossan.telefonia.mm.reseller.it.movil.msisdns_alta_bono_adicional;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para anonymous complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType>
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="bonoAlta" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
    "bonoAlta"
})
@XmlRootElement(name = "lineProductDetails")
public class LineProductDetails {

    @XmlElement(required = true)
    protected String bonoAlta;

    /**
     * Obtiene el valor de la propiedad bonoAlta.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBonoAlta() {
        return bonoAlta;
    }

    /**
     * Define el valor de la propiedad bonoAlta.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBonoAlta(String value) {
        this.bonoAlta = value;
    }

}
