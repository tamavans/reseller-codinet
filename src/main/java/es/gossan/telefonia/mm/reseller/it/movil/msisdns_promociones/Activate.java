
package es.gossan.telefonia.mm.reseller.it.movil.msisdns_promociones;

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
 *         &lt;element ref="{http://xmlns.example.com/unique/default/namespace/1185524255900}lineServices"/>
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
    "lineServices"
})
@XmlRootElement(name = "activate")
public class Activate {

    @XmlElement(required = true)
    protected LineDetails lineDetails;
    @XmlElement(required = true)
    protected LineServices lineServices;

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
     * Obtiene el valor de la propiedad lineServices.
     * 
     * @return
     *     possible object is
     *     {@link LineServices }
     *     
     */
    public LineServices getLineServices() {
        return lineServices;
    }

    /**
     * Define el valor de la propiedad lineServices.
     * 
     * @param value
     *     allowed object is
     *     {@link LineServices }
     *     
     */
    public void setLineServices(LineServices value) {
        this.lineServices = value;
    }

}
