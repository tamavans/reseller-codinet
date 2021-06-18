
package es.gossan.telefonia.mm.reseller.it.movil.msisdns_risk_get_risk;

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
 *       &lt;all>
 *         &lt;element name="return" minOccurs="0">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;all>
 *                   &lt;element name="transactionId" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="activationCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="activateDescription" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="RiskDetails" minOccurs="0">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;sequence>
 *                             &lt;element name="Risk" maxOccurs="unbounded" minOccurs="0">
 *                               &lt;complexType>
 *                                 &lt;complexContent>
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     &lt;sequence>
 *                                       &lt;element name="Riesgo_Margen" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       &lt;element name="Tipo_Auto_Bloqueo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       &lt;element name="Tipo_Auto_Desbloqueo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       &lt;element name="Ampliacion" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       &lt;element name="Precio" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                     &lt;/sequence>
 *                                   &lt;/restriction>
 *                                 &lt;/complexContent>
 *                               &lt;/complexType>
 *                             &lt;/element>
 *                           &lt;/sequence>
 *                         &lt;/restriction>
 *                       &lt;/complexContent>
 *                     &lt;/complexType>
 *                   &lt;/element>
 *                 &lt;/all>
 *               &lt;/restriction>
 *             &lt;/complexContent>
 *           &lt;/complexType>
 *         &lt;/element>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {

})
@XmlRootElement(name = "msisdnsRiskMaintenanceRequestResponse", namespace = "http://xmlns.example.com/unique/default/namespace/1185524255961")
public class MsisdnsRiskMaintenanceRequestResponse {

    @XmlElement(name = "return")
    protected MsisdnsRiskMaintenanceRequestResponse.Return _return;

    /**
     * Obtiene el valor de la propiedad return.
     * 
     * @return possible object is {@link MsisdnsRiskMaintenanceRequestResponse.Return }
     * 
     */
    public MsisdnsRiskMaintenanceRequestResponse.Return getReturn() {
        return _return;
    }

    /**
     * Define el valor de la propiedad return.
     * 
     * @param value
     *            allowed object is {@link MsisdnsRiskMaintenanceRequestResponse.Return }
     * 
     */
    public void setReturn(MsisdnsRiskMaintenanceRequestResponse.Return value) {
        this._return = value;
    }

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
     *       &lt;all>
     *         &lt;element name="transactionId" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="activationCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="activateDescription" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="RiskDetails" minOccurs="0">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;sequence>
     *                   &lt;element name="Risk" maxOccurs="unbounded" minOccurs="0">
     *                     &lt;complexType>
     *                       &lt;complexContent>
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           &lt;sequence>
     *                             &lt;element name="Riesgo_Margen" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             &lt;element name="Tipo_Auto_Bloqueo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             &lt;element name="Tipo_Auto_Desbloqueo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             &lt;element name="Ampliacion" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             &lt;element name="Precio" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                           &lt;/sequence>
     *                         &lt;/restriction>
     *                       &lt;/complexContent>
     *                     &lt;/complexType>
     *                   &lt;/element>
     *                 &lt;/sequence>
     *               &lt;/restriction>
     *             &lt;/complexContent>
     *           &lt;/complexType>
     *         &lt;/element>
     *       &lt;/all>
     *     &lt;/restriction>
     *   &lt;/complexContent>
     * &lt;/complexType>
     * </pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {

    })
    public static class Return {

        @XmlElement(required = true)
        protected String transactionId;
        @XmlElement(required = true)
        protected String activationCode;
        @XmlElement(required = true)
        protected String activateDescription;
        @XmlElement(name = "RiskDetails")
        protected MsisdnsRiskMaintenanceRequestResponse.Return.RiskDetails riskDetails;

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
         * Obtiene el valor de la propiedad activationCode.
         * 
         * @return possible object is {@link String }
         * 
         */
        public String getActivationCode() {
            return activationCode;
        }

        /**
         * Define el valor de la propiedad activationCode.
         * 
         * @param value
         *            allowed object is {@link String }
         * 
         */
        public void setActivationCode(String value) {
            this.activationCode = value;
        }

        /**
         * Obtiene el valor de la propiedad activateDescription.
         * 
         * @return possible object is {@link String }
         * 
         */
        public String getActivateDescription() {
            return activateDescription;
        }

        /**
         * Define el valor de la propiedad activateDescription.
         * 
         * @param value
         *            allowed object is {@link String }
         * 
         */
        public void setActivateDescription(String value) {
            this.activateDescription = value;
        }

        /**
         * Obtiene el valor de la propiedad riskDetails.
         * 
         * @return possible object is {@link MsisdnsRiskMaintenanceRequestResponse.Return.RiskDetails }
         * 
         */
        public MsisdnsRiskMaintenanceRequestResponse.Return.RiskDetails getRiskDetails() {
            return riskDetails;
        }

        /**
         * Define el valor de la propiedad riskDetails.
         * 
         * @param value
         *            allowed object is {@link MsisdnsRiskMaintenanceRequestResponse.Return.RiskDetails }
         * 
         */
        public void setRiskDetails(MsisdnsRiskMaintenanceRequestResponse.Return.RiskDetails value) {
            this.riskDetails = value;
        }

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
         *         &lt;element name="Risk" maxOccurs="unbounded" minOccurs="0">
         *           &lt;complexType>
         *             &lt;complexContent>
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 &lt;sequence>
         *                   &lt;element name="Riesgo_Margen" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   &lt;element name="Tipo_Auto_Bloqueo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   &lt;element name="Tipo_Auto_Desbloqueo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   &lt;element name="Ampliacion" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   &lt;element name="Precio" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                 &lt;/sequence>
         *               &lt;/restriction>
         *             &lt;/complexContent>
         *           &lt;/complexType>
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
        @XmlType(name = "", propOrder = { "risk" })
        public static class RiskDetails {

            @XmlElement(name = "Risk")
            protected List<MsisdnsRiskMaintenanceRequestResponse.Return.RiskDetails.Risk> risk;

            /**
             * Gets the value of the risk property.
             * 
             * <p>
             * This accessor method returns a reference to the live list, not a snapshot. Therefore any modification you make to the returned list
             * will be present inside the JAXB object. This is why there is not a <CODE>set</CODE> method for the risk property.
             * 
             * <p>
             * For example, to add a new item, do as follows:
             * 
             * <pre>
             * getRisk().add(newItem);
             * </pre>
             * 
             * 
             * <p>
             * Objects of the following type(s) are allowed in the list {@link MsisdnsRiskMaintenanceRequestResponse.Return.RiskDetails.Risk }
             * 
             * 
             */
            public List<MsisdnsRiskMaintenanceRequestResponse.Return.RiskDetails.Risk> getRisk() {
                if (risk == null) {
                    risk = new ArrayList<MsisdnsRiskMaintenanceRequestResponse.Return.RiskDetails.Risk>();
                }
                return this.risk;
            }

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
             *         &lt;element name="Riesgo_Margen" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         &lt;element name="Tipo_Auto_Bloqueo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         &lt;element name="Tipo_Auto_Desbloqueo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         &lt;element name="Ampliacion" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         &lt;element name="Precio" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *       &lt;/sequence>
             *     &lt;/restriction>
             *   &lt;/complexContent>
             * &lt;/complexType>
             * </pre>
             * 
             * 
             */
            @XmlAccessorType(XmlAccessType.FIELD)
            @XmlType(name = "", propOrder = { "riesgoMargen", "tipoAutoBloqueo", "tipoAutoDesbloqueo", "ampliacion", "precio" })
            public static class Risk {

                @XmlElement(name = "Riesgo_Margen")
                protected String riesgoMargen;
                @XmlElement(name = "Tipo_Auto_Bloqueo")
                protected String tipoAutoBloqueo;
                @XmlElement(name = "Tipo_Auto_Desbloqueo")
                protected String tipoAutoDesbloqueo;
                @XmlElement(name = "Ampliacion")
                protected String ampliacion;
                @XmlElement(name = "Precio")
                protected String precio;

                /**
                 * Obtiene el valor de la propiedad riesgoMargen.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getRiesgoMargen() {
                    return riesgoMargen;
                }

                /**
                 * Define el valor de la propiedad riesgoMargen.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setRiesgoMargen(String value) {
                    this.riesgoMargen = value;
                }

                /**
                 * Obtiene el valor de la propiedad tipoAutoBloqueo.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getTipoAutoBloqueo() {
                    return tipoAutoBloqueo;
                }

                /**
                 * Define el valor de la propiedad tipoAutoBloqueo.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setTipoAutoBloqueo(String value) {
                    this.tipoAutoBloqueo = value;
                }

                /**
                 * Obtiene el valor de la propiedad tipoAutoDesbloqueo.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getTipoAutoDesbloqueo() {
                    return tipoAutoDesbloqueo;
                }

                /**
                 * Define el valor de la propiedad tipoAutoDesbloqueo.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setTipoAutoDesbloqueo(String value) {
                    this.tipoAutoDesbloqueo = value;
                }

                /**
                 * Obtiene el valor de la propiedad ampliacion.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getAmpliacion() {
                    return ampliacion;
                }

                /**
                 * Define el valor de la propiedad ampliacion.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setAmpliacion(String value) {
                    this.ampliacion = value;
                }

                /**
                 * Obtiene el valor de la propiedad precio.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getPrecio() {
                    return precio;
                }

                /**
                 * Define el valor de la propiedad precio.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setPrecio(String value) {
                    this.precio = value;
                }

            }

        }

    }

}
