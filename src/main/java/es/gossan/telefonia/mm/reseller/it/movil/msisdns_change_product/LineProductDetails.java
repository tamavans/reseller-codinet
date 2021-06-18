
package es.gossan.telefonia.mm.reseller.it.movil.msisdns_change_product;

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
 *         &lt;element name="productProfile" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="bonosAlta" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = { "productProfile", "bonosAlta" })
@XmlRootElement(name = "lineProductDetails")
public class LineProductDetails {

    @XmlElement(required = true)
    protected String productProfile;
    @XmlElement(required = true)
    protected String bonosAlta;

    /**
     * Obtiene el valor de la propiedad productProfile.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getProductProfile() {
        return productProfile;
    }

    /**
     * Define el valor de la propiedad productProfile.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setProductProfile(String value) {
        this.productProfile = value;
    }

    /**
     * Obtiene el valor de la propiedad bonosAlta.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getBonosAlta() {
        return bonosAlta;
    }

    /**
     * Define el valor de la propiedad bonosAlta.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setBonosAlta(String value) {
        this.bonosAlta = value;
    }

}
