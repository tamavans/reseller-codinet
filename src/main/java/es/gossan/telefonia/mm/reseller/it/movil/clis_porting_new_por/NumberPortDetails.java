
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
 *         &lt;element name="fromServiceProvider" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="fromServiceResellerProvider" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="ani" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="routingIp" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="accessType">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;enumeration value="M"/>
 *               &lt;enumeration value="A"/>
 *               &lt;enumeration value="R"/>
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
@XmlType(name = "", propOrder = { "fromServiceProvider", "fromServiceResellerProvider", "ani", "routingIp", "accessType" })
@XmlRootElement(name = "numberPortDetails")
public class NumberPortDetails {

    @XmlElement(required = true)
    protected String fromServiceProvider;
    @XmlElement(required = true)
    protected String fromServiceResellerProvider;
    @XmlElement(required = true)
    protected String ani;
    @XmlElement(required = true)
    protected String routingIp;
    @XmlElement(required = true)
    protected String accessType;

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
     * Obtiene el valor de la propiedad fromServiceResellerProvider.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getFromServiceResellerProvider() {
        return fromServiceResellerProvider;
    }

    /**
     * Define el valor de la propiedad fromServiceResellerProvider.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setFromServiceResellerProvider(String value) {
        this.fromServiceResellerProvider = value;
    }

    /**
     * Obtiene el valor de la propiedad ani.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getAni() {
        return ani;
    }

    /**
     * Define el valor de la propiedad ani.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setAni(String value) {
        this.ani = value;
    }

    /**
     * Obtiene el valor de la propiedad routingIp.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getRoutingIp() {
        return routingIp;
    }

    /**
     * Define el valor de la propiedad routingIp.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setRoutingIp(String value) {
        this.routingIp = value;
    }

    /**
     * Obtiene el valor de la propiedad accessType.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getAccessType() {
        return accessType;
    }

    /**
     * Define el valor de la propiedad accessType.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setAccessType(String value) {
        this.accessType = value;
    }

}
