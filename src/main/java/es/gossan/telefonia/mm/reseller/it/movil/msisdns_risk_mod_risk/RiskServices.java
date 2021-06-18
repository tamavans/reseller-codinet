
package es.gossan.telefonia.mm.reseller.it.movil.msisdns_risk_mod_risk;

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
 *         &lt;element name="riskAction" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="riskAmount" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = { "riskAction", "riskAmount" })
@XmlRootElement(name = "riskServices")
public class RiskServices {

    @XmlElement(required = true)
    protected String riskAction;
    @XmlElement(required = true)
    protected String riskAmount;

    /**
     * Obtiene el valor de la propiedad riskAction.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getRiskAction() {
        return riskAction;
    }

    /**
     * Define el valor de la propiedad riskAction.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setRiskAction(String value) {
        this.riskAction = value;
    }

    /**
     * Obtiene el valor de la propiedad riskAmount.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getRiskAmount() {
        return riskAmount;
    }

    /**
     * Define el valor de la propiedad riskAmount.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setRiskAmount(String value) {
        this.riskAmount = value;
    }

}
