
package es.gossan.telefonia.mm.reseller.it.movil.customers_update;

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
 *         &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="companyName" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="identityType">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;enumeration value="NIF"/>
 *               &lt;enumeration value="CIF"/>
 *               &lt;enumeration value="DNI"/>
 *               &lt;enumeration value="RES"/>
 *               &lt;enumeration value="PAS"/>
 *               &lt;enumeration value="NIE"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="identityValue" type="{http://www.w3.org/2001/XMLSchema}anyType"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = { "name", "companyName", "identityType", "identityValue" })
@XmlRootElement(name = "individualDetails")
public class IndividualDetails {

    @XmlElement(name = "Name", required = true)
    protected String name;
    @XmlElement(required = true)
    protected String companyName;
    @XmlElement(required = true)
    protected String identityType;
    @XmlElement(required = true)
    protected Object identityValue;

    /**
     * Obtiene el valor de la propiedad name.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getName() {
        return name;
    }

    /**
     * Define el valor de la propiedad name.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setName(String value) {
        this.name = value;
    }

    /**
     * Obtiene el valor de la propiedad companyName.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getCompanyName() {
        return companyName;
    }

    /**
     * Define el valor de la propiedad companyName.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setCompanyName(String value) {
        this.companyName = value;
    }

    /**
     * Obtiene el valor de la propiedad identityType.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getIdentityType() {
        return identityType;
    }

    /**
     * Define el valor de la propiedad identityType.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setIdentityType(String value) {
        this.identityType = value;
    }

    /**
     * Obtiene el valor de la propiedad identityValue.
     * 
     * @return possible object is {@link Object }
     * 
     */
    public Object getIdentityValue() {
        return identityValue;
    }

    /**
     * Define el valor de la propiedad identityValue.
     * 
     * @param value
     *            allowed object is {@link Object }
     * 
     */
    public void setIdentityValue(Object value) {
        this.identityValue = value;
    }

}
