
package es.gossan.telefonia.mm.reseller.it.movil.msisdns_porting_new_por;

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
 *         &lt;element name="lineaFija" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="idBonoCompartido" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="idUnicoBonoCompartido" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="perfil" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = { "lineaFija", "idBonoCompartido", "idUnicoBonoCompartido", "perfil" })
@XmlRootElement(name = "bonoCompartido")
public class BonoCompartido {

    @XmlElement(required = true)
    protected String lineaFija;
    @XmlElement(required = true)
    protected String idBonoCompartido;
    @XmlElement(required = true)
    protected String idUnicoBonoCompartido;
    @XmlElement(required = true)
    protected String perfil;

    /**
     * Obtiene el valor de la propiedad lineaFija.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getLineaFija() {
        return lineaFija;
    }

    /**
     * Define el valor de la propiedad lineaFija.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setLineaFija(String value) {
        this.lineaFija = value;
    }

    /**
     * Obtiene el valor de la propiedad idBonoCompartido.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getIdBonoCompartido() {
        return idBonoCompartido;
    }

    /**
     * Define el valor de la propiedad idBonoCompartido.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setIdBonoCompartido(String value) {
        this.idBonoCompartido = value;
    }

    /**
     * Obtiene el valor de la propiedad idUnicoBonoCompartido.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getIdUnicoBonoCompartido() {
        return idUnicoBonoCompartido;
    }

    /**
     * Define el valor de la propiedad idUnicoBonoCompartido.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setIdUnicoBonoCompartido(String value) {
        this.idUnicoBonoCompartido = value;
    }

    /**
     * Obtiene el valor de la propiedad perfil.
     * 
     * @return possible object is {@link String }
     * 
     */
    public String getPerfil() {
        return perfil;
    }

    /**
     * Define el valor de la propiedad perfil.
     * 
     * @param value
     *            allowed object is {@link String }
     * 
     */
    public void setPerfil(String value) {
        this.perfil = value;
    }

}
