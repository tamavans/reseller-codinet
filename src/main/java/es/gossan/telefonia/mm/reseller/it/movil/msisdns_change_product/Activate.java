
package es.gossan.telefonia.mm.reseller.it.movil.msisdns_change_product;

import java.util.ArrayList;
import java.util.List;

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
 *         &lt;element ref="{http://xmlns.example.com/unique/default/namespace/1185524255900}lineDetails"/>
 *         &lt;element ref="{http://xmlns.example.com/unique/default/namespace/1185524255900}lineProductDetails"/>
 *         &lt;element ref="{http://xmlns.example.com/unique/default/namespace/1185524255900}atributosBonos" maxOccurs="unbounded" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = { "lineDetails", "lineProductDetails", "atributosBonos" })
@XmlRootElement(name = "activate")
public class Activate {

    @XmlElement(required = true)
    protected LineDetails lineDetails;
    @XmlElement(required = true)
    protected LineProductDetails lineProductDetails;
    protected List<AtributosBonos> atributosBonos;

    /**
     * Obtiene el valor de la propiedad lineDetails.
     * 
     * @return possible object is {@link LineDetails }
     * 
     */
    public LineDetails getLineDetails() {
        return lineDetails;
    }

    /**
     * Define el valor de la propiedad lineDetails.
     * 
     * @param value
     *            allowed object is {@link LineDetails }
     * 
     */
    public void setLineDetails(LineDetails value) {
        this.lineDetails = value;
    }

    /**
     * Obtiene el valor de la propiedad lineProductDetails.
     * 
     * @return possible object is {@link LineProductDetails }
     * 
     */
    public LineProductDetails getLineProductDetails() {
        return lineProductDetails;
    }

    /**
     * Define el valor de la propiedad lineProductDetails.
     * 
     * @param value
     *            allowed object is {@link LineProductDetails }
     * 
     */
    public void setLineProductDetails(LineProductDetails value) {
        this.lineProductDetails = value;
    }

    /**
     * Gets the value of the atributosBonos property.
     * 
     * <p>
     * This accessor method returns a reference to the live list, not a snapshot. Therefore any modification you make to the returned list will be
     * present inside the JAXB object. This is why there is not a <CODE>set</CODE> method for the atributosBonos property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * 
     * <pre>
     * getAtributosBonos().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list {@link AtributosBonos }
     * 
     * 
     */
    public List<AtributosBonos> getAtributosBonos() {
        if (atributosBonos == null) {
            atributosBonos = new ArrayList<AtributosBonos>();
        }
        return this.atributosBonos;
    }

}
