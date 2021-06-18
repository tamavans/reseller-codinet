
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
 *         &lt;element ref="{http://xmlns.example.com/unique/default/namespace/1185524255900}numberPortDetails"/>
 *         &lt;element ref="{http://xmlns.example.com/unique/default/namespace/1185524255900}clientDetails"/>
 *         &lt;element ref="{http://xmlns.example.com/unique/default/namespace/1185524255900}address"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = { "numberPortDetails", "clientDetails", "address" })
@XmlRootElement(name = "activate")
public class Activate {

    @XmlElement(required = true)
    protected NumberPortDetails numberPortDetails;
    @XmlElement(required = true)
    protected ClientDetails clientDetails;
    @XmlElement(required = true)
    protected Address address;

    /**
     * Obtiene el valor de la propiedad numberPortDetails.
     * 
     * @return possible object is {@link NumberPortDetails }
     * 
     */
    public NumberPortDetails getNumberPortDetails() {
        return numberPortDetails;
    }

    /**
     * Define el valor de la propiedad numberPortDetails.
     * 
     * @param value
     *            allowed object is {@link NumberPortDetails }
     * 
     */
    public void setNumberPortDetails(NumberPortDetails value) {
        this.numberPortDetails = value;
    }

    /**
     * Obtiene el valor de la propiedad clientDetails.
     * 
     * @return possible object is {@link ClientDetails }
     * 
     */
    public ClientDetails getClientDetails() {
        return clientDetails;
    }

    /**
     * Define el valor de la propiedad clientDetails.
     * 
     * @param value
     *            allowed object is {@link ClientDetails }
     * 
     */
    public void setClientDetails(ClientDetails value) {
        this.clientDetails = value;
    }

    /**
     * Obtiene el valor de la propiedad address.
     * 
     * @return possible object is {@link Address }
     * 
     */
    public Address getAddress() {
        return address;
    }

    /**
     * Define el valor de la propiedad address.
     * 
     * @param value
     *            allowed object is {@link Address }
     * 
     */
    public void setAddress(Address value) {
        this.address = value;
    }

}
