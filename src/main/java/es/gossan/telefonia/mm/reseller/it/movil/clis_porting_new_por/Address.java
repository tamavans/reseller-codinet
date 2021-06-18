
package es.gossan.telefonia.mm.reseller.it.movil.clis_porting_new_por;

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
 *         &lt;element name="address" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="locality" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="postalTown" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="postcode" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = { "address", "locality", "postalTown", "postcode" })
@XmlRootElement(name = "address")
public class Address {

    @XmlElement(required = true)
    protected String address;
    @XmlElement(required = true)
    protected String locality;
    @XmlElement(required = true)
    protected String postalTown;
    @XmlElement(required = true)
    protected String postcode;

    /**
     * Obtiene el valor de la propiedad address.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getAddress() {
        return address;
    }

    /**
     * Define el valor de la propiedad address.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setAddress(String value) {
        this.address = value;
    }

    /**
     * Obtiene el valor de la propiedad locality.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getLocality() {
        return locality;
    }

    /**
     * Define el valor de la propiedad locality.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setLocality(String value) {
        this.locality = value;
    }

    /**
     * Obtiene el valor de la propiedad postalTown.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getPostalTown() {
        return postalTown;
    }

    /**
     * Define el valor de la propiedad postalTown.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setPostalTown(String value) {
        this.postalTown = value;
    }

    /**
     * Obtiene el valor de la propiedad postcode.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getPostcode() {
        return postcode;
    }

    /**
     * Define el valor de la propiedad postcode.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setPostcode(String value) {
        this.postcode = value;
    }

}
