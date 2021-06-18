
package es.gossan.telefonia.mm.reseller.it.movil.msisdns_change_product;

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
 *         &lt;element name="idBono" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="nombreParametro" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="valorParametro" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = { "idBono", "nombreParametro", "valorParametro" })
@XmlRootElement(name = "atributosBonos")
public class AtributosBonos {

    @XmlElement(required = true)
    protected String idBono;
    @XmlElement(required = true)
    protected String nombreParametro;
    @XmlElement(required = true)
    protected String valorParametro;

    /**
     * Obtiene el valor de la propiedad idBono.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getIdBono() {
        return idBono;
    }

    /**
     * Define el valor de la propiedad idBono.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setIdBono(String value) {
        this.idBono = value;
    }

    /**
     * Obtiene el valor de la propiedad nombreParametro.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getNombreParametro() {
        return nombreParametro;
    }

    /**
     * Define el valor de la propiedad nombreParametro.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setNombreParametro(String value) {
        this.nombreParametro = value;
    }

    /**
     * Obtiene el valor de la propiedad valorParametro.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getValorParametro() {
        return valorParametro;
    }

    /**
     * Define el valor de la propiedad valorParametro.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setValorParametro(String value) {
        this.valorParametro = value;
    }

}
