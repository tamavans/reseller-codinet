
package es.gossan.telefonia.mm.reseller.it.movil.clis_risk_mod_risk;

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
 *         &lt;element name="mailReport" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="smsPhoneNumber" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="cliReport" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="cliWeeklyRisk" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="cliMonthlyRisk" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="mvnoReport" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = { "mailReport", "smsPhoneNumber", "cliReport", "cliWeeklyRisk", "cliMonthlyRisk", "mvnoReport" })
@XmlRootElement(name = "riskConfig")
public class RiskConfig {

    @XmlElement(required = true)
    protected String mailReport;
    @XmlElement(required = true)
    protected String smsPhoneNumber;
    @XmlElement(required = true)
    protected String cliReport;
    @XmlElement(required = true)
    protected String cliWeeklyRisk;
    @XmlElement(required = true)
    protected String cliMonthlyRisk;
    @XmlElement(required = true)
    protected String mvnoReport;

    /**
     * Obtiene el valor de la propiedad mailReport.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getMailReport() {
        return mailReport;
    }

    /**
     * Define el valor de la propiedad mailReport.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setMailReport(String value) {
        this.mailReport = value;
    }

    /**
     * Obtiene el valor de la propiedad smsPhoneNumber.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getSmsPhoneNumber() {
        return smsPhoneNumber;
    }

    /**
     * Define el valor de la propiedad smsPhoneNumber.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setSmsPhoneNumber(String value) {
        this.smsPhoneNumber = value;
    }

    /**
     * Obtiene el valor de la propiedad cliReport.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getCliReport() {
        return cliReport;
    }

    /**
     * Define el valor de la propiedad cliReport.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setCliReport(String value) {
        this.cliReport = value;
    }

    /**
     * Obtiene el valor de la propiedad cliWeeklyRisk.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getCliWeeklyRisk() {
        return cliWeeklyRisk;
    }

    /**
     * Define el valor de la propiedad cliWeeklyRisk.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setCliWeeklyRisk(String value) {
        this.cliWeeklyRisk = value;
    }

    /**
     * Obtiene el valor de la propiedad cliMonthlyRisk.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getCliMonthlyRisk() {
        return cliMonthlyRisk;
    }

    /**
     * Define el valor de la propiedad cliMonthlyRisk.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setCliMonthlyRisk(String value) {
        this.cliMonthlyRisk = value;
    }

    /**
     * Obtiene el valor de la propiedad mvnoReport.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getMvnoReport() {
        return mvnoReport;
    }

    /**
     * Define el valor de la propiedad mvnoReport.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setMvnoReport(String value) {
        this.mvnoReport = value;
    }

}
