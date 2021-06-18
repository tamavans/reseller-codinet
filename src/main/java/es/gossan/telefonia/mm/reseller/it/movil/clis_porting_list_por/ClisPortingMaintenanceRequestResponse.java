
package es.gossan.telefonia.mm.reseller.it.movil.clis_porting_list_por;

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
 *                   &lt;element name="Portabilidades" maxOccurs="unbounded" minOccurs="0">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;sequence>
 *                             &lt;element name="SolicitudPortabilidad" maxOccurs="unbounded" minOccurs="0">
 *                               &lt;complexType>
 *                                 &lt;complexContent>
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     &lt;sequence>
 *                                       &lt;element name="Contract" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="refCustomerId" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="ani" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="Ddi" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="requestDate" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="portingDate" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="portStatus" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="refuseReasons" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="observations" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
@XmlRootElement(name = "clisPortingMaintenanceRequestResponse", namespace = "http://xmlns.example.com/unique/default/namespace/1185524255961")
public class ClisPortingMaintenanceRequestResponse {

    @XmlElement(name = "return", namespace = "http://xmlns.example.com/unique/default/namespace/1185524255961")
    protected ClisPortingMaintenanceRequestResponse.Return _return;

    /**
     * Obtiene el valor de la propiedad return.
     * 
     * @return possible object is {@link ClisPortingMaintenanceRequestResponse.Return }
     * 
     */
    public ClisPortingMaintenanceRequestResponse.Return getReturn() {
        return _return;
    }

    /**
     * Define el valor de la propiedad return.
     * 
     * @param value
     *            allowed object is {@link ClisPortingMaintenanceRequestResponse.Return }
     * 
     */
    public void setReturn(ClisPortingMaintenanceRequestResponse.Return value) {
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
     *         &lt;element name="Portabilidades" maxOccurs="unbounded" minOccurs="0">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;sequence>
     *                   &lt;element name="SolicitudPortabilidad" maxOccurs="unbounded" minOccurs="0">
     *                     &lt;complexType>
     *                       &lt;complexContent>
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           &lt;sequence>
     *                             &lt;element name="Contract" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="refCustomerId" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="ani" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="Ddi" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="requestDate" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="portingDate" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="portStatus" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="refuseReasons" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="observations" type="{http://www.w3.org/2001/XMLSchema}string"/>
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

        @XmlElement(namespace = "http://xmlns.example.com/unique/default/namespace/1185524255961", required = true)
        protected String transactionId;
        @XmlElement(namespace = "http://xmlns.example.com/unique/default/namespace/1185524255961", required = true)
        protected String activationCode;
        @XmlElement(name = "Portabilidades", namespace = "http://xmlns.example.com/unique/default/namespace/1185524255961")
        protected List<ClisPortingMaintenanceRequestResponse.Return.Portabilidades> portabilidades;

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
         * Gets the value of the portabilidades property.
         * 
         * <p>
         * This accessor method returns a reference to the live list, not a snapshot. Therefore any modification you make to the returned list will be
         * present inside the JAXB object. This is why there is not a <CODE>set</CODE> method for the portabilidades property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * 
         * <pre>
         * getPortabilidades().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list {@link ClisPortingMaintenanceRequestResponse.Return.Portabilidades }
         * 
         * 
         */
        public List<ClisPortingMaintenanceRequestResponse.Return.Portabilidades> getPortabilidades() {
            if (portabilidades == null) {
                portabilidades = new ArrayList<ClisPortingMaintenanceRequestResponse.Return.Portabilidades>();
            }
            return this.portabilidades;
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
         *         &lt;element name="SolicitudPortabilidad" maxOccurs="unbounded" minOccurs="0">
         *           &lt;complexType>
         *             &lt;complexContent>
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 &lt;sequence>
         *                   &lt;element name="Contract" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="refCustomerId" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="ani" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="Ddi" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="requestDate" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="portingDate" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="portStatus" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="refuseReasons" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="observations" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
        @XmlType(name = "", propOrder = { "solicitudPortabilidad" })
        public static class Portabilidades {

            @XmlElement(name = "SolicitudPortabilidad", namespace = "http://xmlns.example.com/unique/default/namespace/1185524255961")
            protected List<ClisPortingMaintenanceRequestResponse.Return.Portabilidades.SolicitudPortabilidad> solicitudPortabilidad;

            /**
             * Gets the value of the solicitudPortabilidad property.
             * 
             * <p>
             * This accessor method returns a reference to the live list, not a snapshot. Therefore any modification you make to the returned list
             * will be present inside the JAXB object. This is why there is not a <CODE>set</CODE> method for the solicitudPortabilidad property.
             * 
             * <p>
             * For example, to add a new item, do as follows:
             * 
             * <pre>
             * getSolicitudPortabilidad().add(newItem);
             * </pre>
             * 
             * 
             * <p>
             * Objects of the following type(s) are allowed in the list
             * {@link ClisPortingMaintenanceRequestResponse.Return.Portabilidades.SolicitudPortabilidad }
             * 
             * 
             */
            public List<ClisPortingMaintenanceRequestResponse.Return.Portabilidades.SolicitudPortabilidad> getSolicitudPortabilidad() {
                if (solicitudPortabilidad == null) {
                    solicitudPortabilidad = new ArrayList<ClisPortingMaintenanceRequestResponse.Return.Portabilidades.SolicitudPortabilidad>();
                }
                return this.solicitudPortabilidad;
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
             *         &lt;element name="Contract" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="refCustomerId" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="ani" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="Ddi" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="requestDate" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="portingDate" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="portStatus" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="refuseReasons" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="observations" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *       &lt;/sequence>
             *     &lt;/restriction>
             *   &lt;/complexContent>
             * &lt;/complexType>
             * </pre>
             * 
             * 
             */
            @XmlAccessorType(XmlAccessType.FIELD)
            @XmlType(name = "", propOrder = { "contract", "refCustomerId", "ani", "ddi", "requestDate", "portingDate", "portStatus", "refuseReasons",
                    "observations" })
            public static class SolicitudPortabilidad {

                @XmlElement(name = "Contract", namespace = "http://xmlns.example.com/unique/default/namespace/1185524255961", required = true)
                protected String contract;
                @XmlElement(namespace = "http://xmlns.example.com/unique/default/namespace/1185524255961", required = true)
                protected String refCustomerId;
                @XmlElement(namespace = "http://xmlns.example.com/unique/default/namespace/1185524255961", required = true)
                protected String ani;
                @XmlElement(name = "Ddi", namespace = "http://xmlns.example.com/unique/default/namespace/1185524255961", required = true)
                protected String ddi;
                @XmlElement(namespace = "http://xmlns.example.com/unique/default/namespace/1185524255961", required = true)
                protected String requestDate;
                @XmlElement(namespace = "http://xmlns.example.com/unique/default/namespace/1185524255961", required = true)
                protected String portingDate;
                @XmlElement(namespace = "http://xmlns.example.com/unique/default/namespace/1185524255961", required = true)
                protected String portStatus;
                @XmlElement(namespace = "http://xmlns.example.com/unique/default/namespace/1185524255961", required = true)
                protected String refuseReasons;
                @XmlElement(namespace = "http://xmlns.example.com/unique/default/namespace/1185524255961", required = true)
                protected String observations;

                /**
                 * Obtiene el valor de la propiedad contract.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getContract() {
                    return contract;
                }

                /**
                 * Define el valor de la propiedad contract.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setContract(String value) {
                    this.contract = value;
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
                 * Obtiene el valor de la propiedad ani.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getAni() {
                    return ani;
                }

                /**
                 * Define el valor de la propiedad ani.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setAni(String value) {
                    this.ani = value;
                }

                /**
                 * Obtiene el valor de la propiedad ddi.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getDdi() {
                    return ddi;
                }

                /**
                 * Define el valor de la propiedad ddi.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setDdi(String value) {
                    this.ddi = value;
                }

                /**
                 * Obtiene el valor de la propiedad requestDate.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getRequestDate() {
                    return requestDate;
                }

                /**
                 * Define el valor de la propiedad requestDate.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setRequestDate(String value) {
                    this.requestDate = value;
                }

                /**
                 * Obtiene el valor de la propiedad portingDate.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getPortingDate() {
                    return portingDate;
                }

                /**
                 * Define el valor de la propiedad portingDate.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setPortingDate(String value) {
                    this.portingDate = value;
                }

                /**
                 * Obtiene el valor de la propiedad portStatus.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getPortStatus() {
                    return portStatus;
                }

                /**
                 * Define el valor de la propiedad portStatus.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setPortStatus(String value) {
                    this.portStatus = value;
                }

                /**
                 * Obtiene el valor de la propiedad refuseReasons.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getRefuseReasons() {
                    return refuseReasons;
                }

                /**
                 * Define el valor de la propiedad refuseReasons.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setRefuseReasons(String value) {
                    this.refuseReasons = value;
                }

                /**
                 * Obtiene el valor de la propiedad observations.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getObservations() {
                    return observations;
                }

                /**
                 * Define el valor de la propiedad observations.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setObservations(String value) {
                    this.observations = value;
                }

            }

        }

    }

}
