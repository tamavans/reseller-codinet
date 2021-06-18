
package es.gossan.telefonia.mm.reseller.it.movil.msisdns_porting_list_por;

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
 *         &lt;element name="fromServiceProvider" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="fromPhoneNumber" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="Contract" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="name" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="sinceDate" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="untilDate" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = { "fromServiceProvider", "fromPhoneNumber", "contract", "name", "sinceDate", "untilDate" })
@XmlRootElement(name = "portDetails")
public class PortDetails {

    @XmlElement(required = true)
    protected String fromServiceProvider;
    @XmlElement(required = true)
    protected String fromPhoneNumber;
    @XmlElement(name = "Contract", required = true)
    protected String contract;
    @XmlElement(required = true)
    protected String name;
    @XmlElement(required = true)
    protected String sinceDate;
    @XmlElement(required = true)
    protected String untilDate;

    /**
     * Obtiene el valor de la propiedad fromServiceProvider.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getFromServiceProvider() {
        return fromServiceProvider;
    }

    /**
     * Define el valor de la propiedad fromServiceProvider.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setFromServiceProvider(String value) {
        this.fromServiceProvider = value;
    }

    /**
     * Obtiene el valor de la propiedad fromPhoneNumber.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getFromPhoneNumber() {
        return fromPhoneNumber;
    }

    /**
     * Define el valor de la propiedad fromPhoneNumber.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setFromPhoneNumber(String value) {
        this.fromPhoneNumber = value;
    }

    /**
     * Obtiene el valor de la propiedad contract.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getContract() {
        return contract;
    }

    /**
     * Define el valor de la propiedad contract.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setContract(String value) {
        this.contract = value;
    }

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
     * Obtiene el valor de la propiedad sinceDate.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getSinceDate() {
        return sinceDate;
    }

    /**
     * Define el valor de la propiedad sinceDate.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setSinceDate(String value) {
        this.sinceDate = value;
    }

    /**
     * Obtiene el valor de la propiedad untilDate.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getUntilDate() {
        return untilDate;
    }

    /**
     * Define el valor de la propiedad untilDate.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setUntilDate(String value) {
        this.untilDate = value;
    }

}
