
package es.gossan.telefonia.mm.reseller.it.movil.msisdns_alta_bono_adicional;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para anonymous complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType>
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element ref="{http://xmlns.example.com/unique/default/namespace/1185524255900}instruction"/>
 *         &lt;element ref="{http://xmlns.example.com/unique/default/namespace/1185524255900}activate"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
    "instruction",
    "activate"
})
@XmlRootElement(name = "Operation")
public class Operation {

    @XmlElement(required = true)
    protected Instruction instruction;
    @XmlElement(required = true)
    protected Activate activate;

    /**
     * Obtiene el valor de la propiedad instruction.
     * 
     * @return
     *     possible object is
     *     {@link Instruction }
     *     
     */
    public Instruction getInstruction() {
        return instruction;
    }

    /**
     * Define el valor de la propiedad instruction.
     * 
     * @param value
     *     allowed object is
     *     {@link Instruction }
     *     
     */
    public void setInstruction(Instruction value) {
        this.instruction = value;
    }

    /**
     * Obtiene el valor de la propiedad activate.
     * 
     * @return
     *     possible object is
     *     {@link Activate }
     *     
     */
    public Activate getActivate() {
        return activate;
    }

    /**
     * Define el valor de la propiedad activate.
     * 
     * @param value
     *     allowed object is
     *     {@link Activate }
     *     
     */
    public void setActivate(Activate value) {
        this.activate = value;
    }

}
