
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
 *         &lt;element ref="{http://xmlns.example.com/unique/default/namespace/1185524255900}soap_request"/>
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
    "soapRequest"
})
@XmlRootElement(name = "msisdnsMaintenanceRequest")
public class MsisdnsMaintenanceRequest {

    @XmlElement(name = "soap_request", required = true)
    protected SoapRequest soapRequest;

    /**
     * Obtiene el valor de la propiedad soapRequest.
     * 
     * @return
     *     possible object is
     *     {@link SoapRequest }
     *     
     */
    public SoapRequest getSoapRequest() {
        return soapRequest;
    }

    /**
     * Define el valor de la propiedad soapRequest.
     * 
     * @param value
     *     allowed object is
     *     {@link SoapRequest }
     *     
     */
    public void setSoapRequest(SoapRequest value) {
        this.soapRequest = value;
    }

}
