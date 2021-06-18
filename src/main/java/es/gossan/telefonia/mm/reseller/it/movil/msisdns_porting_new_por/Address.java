
package es.gossan.telefonia.mm.reseller.it.movil.msisdns_porting_new_por;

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
 *         &lt;element name="streetName" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="propertyNumber" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="flatName" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="locality" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="postalTown" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="country" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
@XmlType(name = "", propOrder = { "streetName", "propertyNumber", "flatName", "locality", "postalTown", "country", "postcode" })
@XmlRootElement(name = "address")
public class Address {

    @XmlElement(required = true)
    protected String streetName;
    @XmlElement(required = true)
    protected String propertyNumber;
    @XmlElement(required = true)
    protected String flatName;
    @XmlElement(required = true)
    protected String locality;
    @XmlElement(required = true)
    protected String postalTown;
    @XmlElement(required = true)
    protected String country;
    @XmlElement(required = true)
    protected String postcode;

    /**
     * Obtiene el valor de la propiedad streetName.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getStreetName() {
        return streetName;
    }

    /**
     * Define el valor de la propiedad streetName.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setStreetName(String value) {
        this.streetName = value;
    }

    /**
     * Obtiene el valor de la propiedad propertyNumber.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getPropertyNumber() {
        return propertyNumber;
    }

    /**
     * Define el valor de la propiedad propertyNumber.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setPropertyNumber(String value) {
        this.propertyNumber = value;
    }

    /**
     * Obtiene el valor de la propiedad flatName.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getFlatName() {
        return flatName;
    }

    /**
     * Define el valor de la propiedad flatName.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setFlatName(String value) {
        this.flatName = value;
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
     * Obtiene el valor de la propiedad country.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getCountry() {
        return country;
    }

    /**
     * Define el valor de la propiedad country.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setCountry(String value) {
        this.country = value;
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
