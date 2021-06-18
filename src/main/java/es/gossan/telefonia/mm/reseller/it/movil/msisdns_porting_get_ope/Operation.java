
package es.gossan.telefonia.mm.reseller.it.movil.msisdns_porting_get_ope;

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
 *         &lt;element ref="{http://xmlns.example.com/unique/default/namespace/1185524255900}instruction"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = { "instruction" })
@XmlRootElement(name = "Operation")
public class Operation {

    @XmlElement(required = true)
    protected Instruction instruction;

    /**
     * Obtiene el valor de la propiedad instruction.
     * 
     * @return possible object is {@link Instruction }
     * 
     */
    public Instruction getInstruction() {
        return instruction;
    }

    /**
     * Define el valor de la propiedad instruction.
     * 
     * @param value
     *            allowed object is {@link Instruction }
     * 
     */
    public void setInstruction(Instruction value) {
        this.instruction = value;
    }

}
