
package es.gossan.telefonia.mm.reseller.it.movil.clis_porting_can_por;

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
 *         &lt;element name="contract" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="observations" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = { "contract", "observations" })
@XmlRootElement(name = "portDetails")
public class PortDetails {

    @XmlElement(required = true)
    protected String contract;
    @XmlElement(required = true)
    protected String observations;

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
     * Obtiene el valor de la propiedad observations.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getObservations() {
        return observations;
    }

    /**
     * Define el valor de la propiedad observations.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setObservations(String value) {
        this.observations = value;
    }

}
