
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
 *         &lt;element name="holderName" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="bankAccountName" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="bankCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="branchCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="checkDigit" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="bankAccountNumber" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = { "holderName", "bankAccountName", "bankCode", "branchCode", "checkDigit", "bankAccountNumber" })
@XmlRootElement(name = "bankDetails")
public class BankDetails {

    @XmlElement(required = true)
    protected String holderName;
    @XmlElement(required = true)
    protected String bankAccountName;
    @XmlElement(required = true)
    protected String bankCode;
    @XmlElement(required = true)
    protected String branchCode;
    @XmlElement(required = true)
    protected String checkDigit;
    @XmlElement(required = true)
    protected String bankAccountNumber;

    /**
     * Obtiene el valor de la propiedad holderName.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getHolderName() {
        return holderName;
    }

    /**
     * Define el valor de la propiedad holderName.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setHolderName(String value) {
        this.holderName = value;
    }

    /**
     * Obtiene el valor de la propiedad bankAccountName.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getBankAccountName() {
        return bankAccountName;
    }

    /**
     * Define el valor de la propiedad bankAccountName.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setBankAccountName(String value) {
        this.bankAccountName = value;
    }

    /**
     * Obtiene el valor de la propiedad bankCode.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getBankCode() {
        return bankCode;
    }

    /**
     * Define el valor de la propiedad bankCode.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setBankCode(String value) {
        this.bankCode = value;
    }

    /**
     * Obtiene el valor de la propiedad branchCode.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getBranchCode() {
        return branchCode;
    }

    /**
     * Define el valor de la propiedad branchCode.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setBranchCode(String value) {
        this.branchCode = value;
    }

    /**
     * Obtiene el valor de la propiedad checkDigit.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getCheckDigit() {
        return checkDigit;
    }

    /**
     * Define el valor de la propiedad checkDigit.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setCheckDigit(String value) {
        this.checkDigit = value;
    }

    /**
     * Obtiene el valor de la propiedad bankAccountNumber.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getBankAccountNumber() {
        return bankAccountNumber;
    }

    /**
     * Define el valor de la propiedad bankAccountNumber.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setBankAccountNumber(String value) {
        this.bankAccountNumber = value;
    }

}
