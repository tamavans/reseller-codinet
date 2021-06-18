
package es.gossan.telefonia.mm.reseller.it.movil.msisdns_change_product;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

/**
 * Header about the transaction
 * 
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
 *         &lt;element name="timeStamp">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="19"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="resellerId">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;length value="12"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="resellerPin">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="20"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="branchId" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="posId" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="transactionId" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="refCustomerId" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="fechaCambioProducto" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="operationType">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;enumeration value="CHANGE_PRODUCT"/>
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
@XmlType(name = "", propOrder = { "timeStamp", "resellerId", "resellerPin", "branchId", "posId", "transactionId", "refCustomerId",
        "fechaCambioProducto", "operationType" })
@XmlRootElement(name = "instruction")
public class Instruction {

    @XmlElement(required = true)
    protected String timeStamp;
    @XmlElement(required = true)
    protected String resellerId;
    @XmlElement(required = true)
    protected String resellerPin;
    @XmlElement(required = true)
    protected String branchId;
    @XmlElement(required = true)
    protected String posId;
    @XmlElement(required = true)
    protected String transactionId;
    @XmlElement(required = true)
    protected String refCustomerId;
    @XmlElement(required = true)
    protected String fechaCambioProducto;
    @XmlElement(required = true)
    protected String operationType;

    /**
     * Obtiene el valor de la propiedad timeStamp.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getTimeStamp() {
        return timeStamp;
    }

    /**
     * Define el valor de la propiedad timeStamp.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setTimeStamp(String value) {
        this.timeStamp = value;
    }

    /**
     * Obtiene el valor de la propiedad resellerId.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getResellerId() {
        return resellerId;
    }

    /**
     * Define el valor de la propiedad resellerId.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setResellerId(String value) {
        this.resellerId = value;
    }

    /**
     * Obtiene el valor de la propiedad resellerPin.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getResellerPin() {
        return resellerPin;
    }

    /**
     * Define el valor de la propiedad resellerPin.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setResellerPin(String value) {
        this.resellerPin = value;
    }

    /**
     * Obtiene el valor de la propiedad branchId.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getBranchId() {
        return branchId;
    }

    /**
     * Define el valor de la propiedad branchId.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setBranchId(String value) {
        this.branchId = value;
    }

    /**
     * Obtiene el valor de la propiedad posId.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getPosId() {
        return posId;
    }

    /**
     * Define el valor de la propiedad posId.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setPosId(String value) {
        this.posId = value;
    }

    /**
     * Obtiene el valor de la propiedad transactionId.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getTransactionId() {
        return transactionId;
    }

    /**
     * Define el valor de la propiedad transactionId.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setTransactionId(String value) {
        this.transactionId = value;
    }

    /**
     * Obtiene el valor de la propiedad refCustomerId.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getRefCustomerId() {
        return refCustomerId;
    }

    /**
     * Define el valor de la propiedad refCustomerId.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setRefCustomerId(String value) {
        this.refCustomerId = value;
    }

    /**
     * Obtiene el valor de la propiedad fechaCambioProducto.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getFechaCambioProducto() {
        return fechaCambioProducto;
    }

    /**
     * Define el valor de la propiedad fechaCambioProducto.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setFechaCambioProducto(String value) {
        this.fechaCambioProducto = value;
    }

    /**
     * Obtiene el valor de la propiedad operationType.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getOperationType() {
        return operationType;
    }

    /**
     * Define el valor de la propiedad operationType.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setOperationType(String value) {
        this.operationType = value;
    }

}
