
package es.gossan.telefonia.mm.reseller.it.movil.clis_newline;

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
 *         &lt;element name="Ani" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="Ip" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="Port">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;enumeration value=""/>
 *               &lt;enumeration value="1"/>
 *               &lt;enumeration value="2"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="Tecnology">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;enumeration value=""/>
 *               &lt;enumeration value="SIP"/>
 *               &lt;enumeration value="H323"/>
 *               &lt;enumeration value="Packetcable"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="Gestor">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;enumeration value=""/>
 *               &lt;enumeration value="ENTICE"/>
 *               &lt;enumeration value="Nivis Xtra"/>
 *               &lt;enumeration value="Nivis Local"/>
 *               &lt;enumeration value="GateKeeper"/>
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
@XmlType(name = "", propOrder = { "ani", "ip", "port", "tecnology", "gestor" })
@XmlRootElement(name = "lineDetails")
public class LineDetails {

    @XmlElement(name = "Ani", required = true)
    protected String ani;
    @XmlElement(name = "Ip", required = true)
    protected String ip;
    @XmlElement(name = "Port", required = true)
    protected String port;
    @XmlElement(name = "Tecnology", required = true)
    protected String tecnology;
    @XmlElement(name = "Gestor", required = true)
    protected String gestor;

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
     * Obtiene el valor de la propiedad ip.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getIp() {
        return ip;
    }

    /**
     * Define el valor de la propiedad ip.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setIp(String value) {
        this.ip = value;
    }

    /**
     * Obtiene el valor de la propiedad port.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getPort() {
        return port;
    }

    /**
     * Define el valor de la propiedad port.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setPort(String value) {
        this.port = value;
    }

    /**
     * Obtiene el valor de la propiedad tecnology.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getTecnology() {
        return tecnology;
    }

    /**
     * Define el valor de la propiedad tecnology.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setTecnology(String value) {
        this.tecnology = value;
    }

    /**
     * Obtiene el valor de la propiedad gestor.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getGestor() {
        return gestor;
    }

    /**
     * Define el valor de la propiedad gestor.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setGestor(String value) {
        this.gestor = value;
    }

}
