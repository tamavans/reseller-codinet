
package es.gossan.telefonia.mm.reseller.it.movil.clis_product_activate;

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
 *         &lt;element name="Product_Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="Date_Activate" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="Date_Down" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = { "productId", "dateActivate", "dateDown" })
@XmlRootElement(name = "lineProductDetails")
public class LineProductDetails {

    @XmlElement(name = "Product_Id", required = true)
    protected String productId;
    @XmlElement(name = "Date_Activate", required = true)
    protected String dateActivate;
    @XmlElement(name = "Date_Down", required = true)
    protected String dateDown;

    /**
     * Obtiene el valor de la propiedad productId.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getProductId() {
        return productId;
    }

    /**
     * Define el valor de la propiedad productId.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setProductId(String value) {
        this.productId = value;
    }

    /**
     * Obtiene el valor de la propiedad dateActivate.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getDateActivate() {
        return dateActivate;
    }

    /**
     * Define el valor de la propiedad dateActivate.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setDateActivate(String value) {
        this.dateActivate = value;
    }

    /**
     * Obtiene el valor de la propiedad dateDown.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getDateDown() {
        return dateDown;
    }

    /**
     * Define el valor de la propiedad dateDown.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setDateDown(String value) {
        this.dateDown = value;
    }

}
