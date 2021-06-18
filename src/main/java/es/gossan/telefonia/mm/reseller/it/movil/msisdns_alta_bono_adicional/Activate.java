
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
 *         &lt;element ref="{http://xmlns.example.com/unique/default/namespace/1185524255900}lineDetails"/>
 *         &lt;element ref="{http://xmlns.example.com/unique/default/namespace/1185524255900}lineProductDetails"/>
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
    "lineDetails",
    "lineProductDetails"
})
@XmlRootElement(name = "activate")
public class Activate {

    @XmlElement(required = true)
    protected LineDetails lineDetails;
    @XmlElement(required = true)
    protected LineProductDetails lineProductDetails;

    /**
     * Obtiene el valor de la propiedad lineDetails.
     * 
     * @return
     *     possible object is
     *     {@link LineDetails }
     *     
     */
    public LineDetails getLineDetails() {
        return lineDetails;
    }

    /**
     * Define el valor de la propiedad lineDetails.
     * 
     * @param value
     *     allowed object is
     *     {@link LineDetails }
     *     
     */
    public void setLineDetails(LineDetails value) {
        this.lineDetails = value;
    }

    /**
     * Obtiene el valor de la propiedad lineProductDetails.
     * 
     * @return
     *     possible object is
     *     {@link LineProductDetails }
     *     
     */
    public LineProductDetails getLineProductDetails() {
        return lineProductDetails;
    }

    /**
     * Define el valor de la propiedad lineProductDetails.
     * 
     * @param value
     *     allowed object is
     *     {@link LineProductDetails }
     *     
     */
    public void setLineProductDetails(LineProductDetails value) {
        this.lineProductDetails = value;
    }

}
