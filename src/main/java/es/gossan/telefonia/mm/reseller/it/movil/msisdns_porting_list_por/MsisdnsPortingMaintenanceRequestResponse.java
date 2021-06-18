
package es.gossan.telefonia.mm.reseller.it.movil.msisdns_porting_list_por;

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
 *                   &lt;element name="Portabilidades">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;sequence>
 *                             &lt;element name="SolicitudPortabilidad">
 *                               &lt;complexType>
 *                                 &lt;complexContent>
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     &lt;sequence>
 *                                       &lt;element name="Contract" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="fromPhoneNumber" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="fromServiceProvider" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="firstName" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="lastName" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="secondLastName" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="companyName" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="Date" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="productProfile" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="productId" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="id_fase" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="fase" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="Estado" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="Subestado" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="descripcion" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="bonosAlta" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="dateLastModified" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="portStates" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
@XmlRootElement(name = "msisdnsPortingMaintenanceRequestResponse", namespace = "http://xmlns.example.com/unique/default/namespace/1185524255961")
public class MsisdnsPortingMaintenanceRequestResponse {

    @XmlElement(name = "return")
    protected MsisdnsPortingMaintenanceRequestResponse.Return _return;

    /**
     * Obtiene el valor de la propiedad return.
     * 
     * @return possible object is {@link MsisdnsPortingMaintenanceRequestResponse.Return }
     * 
     */
    public MsisdnsPortingMaintenanceRequestResponse.Return getReturn() {
        return _return;
    }

    /**
     * Define el valor de la propiedad return.
     * 
     * @param value
     *            allowed object is {@link MsisdnsPortingMaintenanceRequestResponse.Return }
     * 
     */
    public void setReturn(MsisdnsPortingMaintenanceRequestResponse.Return value) {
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
     *         &lt;element name="Portabilidades">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;sequence>
     *                   &lt;element name="SolicitudPortabilidad">
     *                     &lt;complexType>
     *                       &lt;complexContent>
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           &lt;sequence>
     *                             &lt;element name="Contract" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="fromPhoneNumber" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="fromServiceProvider" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="firstName" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="lastName" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="secondLastName" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="companyName" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="Date" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="productProfile" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="productId" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="id_fase" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="fase" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="Estado" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="Subestado" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="descripcion" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="bonosAlta" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="dateLastModified" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="portStates" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
        @XmlElement(name = "Portabilidades", required = true)
        protected MsisdnsPortingMaintenanceRequestResponse.Return.Portabilidades portabilidades;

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
         * Obtiene el valor de la propiedad portabilidades.
         * 
         * @return possible object is {@link MsisdnsPortingMaintenanceRequestResponse.Return.Portabilidades }
         * 
         */
        public MsisdnsPortingMaintenanceRequestResponse.Return.Portabilidades getPortabilidades() {
            return portabilidades;
        }

        /**
         * Define el valor de la propiedad portabilidades.
         * 
         * @param value
         *            allowed object is {@link MsisdnsPortingMaintenanceRequestResponse.Return.Portabilidades }
         * 
         */
        public void setPortabilidades(MsisdnsPortingMaintenanceRequestResponse.Return.Portabilidades value) {
            this.portabilidades = value;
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
         *         &lt;element name="SolicitudPortabilidad">
         *           &lt;complexType>
         *             &lt;complexContent>
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 &lt;sequence>
         *                   &lt;element name="Contract" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="fromPhoneNumber" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="fromServiceProvider" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="firstName" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="lastName" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="secondLastName" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="companyName" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="Date" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="productProfile" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="productId" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="id_fase" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="fase" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="Estado" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="Subestado" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="descripcion" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="bonosAlta" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="dateLastModified" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="portStates" type="{http://www.w3.org/2001/XMLSchema}string"/>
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

            @XmlElement(name = "SolicitudPortabilidad", required = true)
            protected List<MsisdnsPortingMaintenanceRequestResponse.Return.Portabilidades.SolicitudPortabilidad> solicitudPortabilidad;

            /**
             * Obtiene el valor de la propiedad solicitudPortabilidad.
             * 
             * @return possible object is {@link MsisdnsPortingMaintenanceRequestResponse.Return.Portabilidades.SolicitudPortabilidad }
             * 
             */
            public List<MsisdnsPortingMaintenanceRequestResponse.Return.Portabilidades.SolicitudPortabilidad> getSolicitudPortabilidad() {
                return solicitudPortabilidad;
            }

            /**
             * Define el valor de la propiedad solicitudPortabilidad.
             * 
             * @param value
             *            allowed object is {@link MsisdnsPortingMaintenanceRequestResponse.Return.Portabilidades.SolicitudPortabilidad }
             * 
             */
            public void setSolicitudPortabilidad(List<MsisdnsPortingMaintenanceRequestResponse.Return.Portabilidades.SolicitudPortabilidad> value) {
                this.solicitudPortabilidad = value;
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
             *         &lt;element name="fromPhoneNumber" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="fromServiceProvider" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="firstName" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="lastName" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="secondLastName" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="companyName" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="Date" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="productProfile" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="productId" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="id_fase" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="fase" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="Estado" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="Subestado" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="descripcion" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="bonosAlta" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="dateLastModified" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="portStates" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *       &lt;/sequence>
             *     &lt;/restriction>
             *   &lt;/complexContent>
             * &lt;/complexType>
             * </pre>
             * 
             * 
             */
            @XmlAccessorType(XmlAccessType.FIELD)
            @XmlType(name = "", propOrder = { "contract", "fromPhoneNumber", "fromServiceProvider", "firstName", "lastName", "secondLastName",
                    "companyName", "date", "productProfile", "productId", "idFase", "fase", "estado", "subestado", "descripcion", "bonosAlta",
                    "dateLastModified", "portStates" })
            public static class SolicitudPortabilidad {

                @XmlElement(name = "Contract", required = true)
                protected String contract;
                @XmlElement(required = true)
                protected String fromPhoneNumber;
                @XmlElement(required = true)
                protected String fromServiceProvider;
                @XmlElement(required = true)
                protected String firstName;
                @XmlElement(required = true)
                protected String lastName;
                @XmlElement(required = true)
                protected String secondLastName;
                @XmlElement(required = true)
                protected String companyName;
                @XmlElement(name = "Date", required = true)
                protected String date;
                @XmlElement(required = true)
                protected String productProfile;
                @XmlElement(required = true)
                protected String productId;
                @XmlElement(name = "id_fase", required = true)
                protected String idFase;
                @XmlElement(required = true)
                protected String fase;
                @XmlElement(name = "Estado", required = true)
                protected String estado;
                @XmlElement(name = "Subestado", required = true)
                protected String subestado;
                @XmlElement(required = true)
                protected String descripcion;
                @XmlElement(required = true)
                protected String bonosAlta;
                @XmlElement(required = true)
                protected String dateLastModified;
                @XmlElement(required = true)
                protected String portStates;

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
                 * Obtiene el valor de la propiedad fromPhoneNumber.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getFromPhoneNumber() {
                    return fromPhoneNumber;
                }

                /**
                 * Define el valor de la propiedad fromPhoneNumber.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setFromPhoneNumber(String value) {
                    this.fromPhoneNumber = value;
                }

                /**
                 * Obtiene el valor de la propiedad fromServiceProvider.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getFromServiceProvider() {
                    return fromServiceProvider;
                }

                /**
                 * Define el valor de la propiedad fromServiceProvider.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setFromServiceProvider(String value) {
                    this.fromServiceProvider = value;
                }

                /**
                 * Obtiene el valor de la propiedad firstName.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getFirstName() {
                    return firstName;
                }

                /**
                 * Define el valor de la propiedad firstName.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setFirstName(String value) {
                    this.firstName = value;
                }

                /**
                 * Obtiene el valor de la propiedad lastName.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getLastName() {
                    return lastName;
                }

                /**
                 * Define el valor de la propiedad lastName.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setLastName(String value) {
                    this.lastName = value;
                }

                /**
                 * Obtiene el valor de la propiedad secondLastName.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getSecondLastName() {
                    return secondLastName;
                }

                /**
                 * Define el valor de la propiedad secondLastName.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setSecondLastName(String value) {
                    this.secondLastName = value;
                }

                /**
                 * Obtiene el valor de la propiedad companyName.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getCompanyName() {
                    return companyName;
                }

                /**
                 * Define el valor de la propiedad companyName.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setCompanyName(String value) {
                    this.companyName = value;
                }

                /**
                 * Obtiene el valor de la propiedad date.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getDate() {
                    return date;
                }

                /**
                 * Define el valor de la propiedad date.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setDate(String value) {
                    this.date = value;
                }

                /**
                 * Obtiene el valor de la propiedad productProfile.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getProductProfile() {
                    return productProfile;
                }

                /**
                 * Define el valor de la propiedad productProfile.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setProductProfile(String value) {
                    this.productProfile = value;
                }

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
                 * Obtiene el valor de la propiedad idFase.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getIdFase() {
                    return idFase;
                }

                /**
                 * Define el valor de la propiedad idFase.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setIdFase(String value) {
                    this.idFase = value;
                }

                /**
                 * Obtiene el valor de la propiedad fase.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getFase() {
                    return fase;
                }

                /**
                 * Define el valor de la propiedad fase.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setFase(String value) {
                    this.fase = value;
                }

                /**
                 * Obtiene el valor de la propiedad estado.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getEstado() {
                    return estado;
                }

                /**
                 * Define el valor de la propiedad estado.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setEstado(String value) {
                    this.estado = value;
                }

                /**
                 * Obtiene el valor de la propiedad subestado.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getSubestado() {
                    return subestado;
                }

                /**
                 * Define el valor de la propiedad subestado.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setSubestado(String value) {
                    this.subestado = value;
                }

                /**
                 * Obtiene el valor de la propiedad descripcion.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getDescripcion() {
                    return descripcion;
                }

                /**
                 * Define el valor de la propiedad descripcion.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setDescripcion(String value) {
                    this.descripcion = value;
                }

                /**
                 * Obtiene el valor de la propiedad bonosAlta.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getBonosAlta() {
                    return bonosAlta;
                }

                /**
                 * Define el valor de la propiedad bonosAlta.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setBonosAlta(String value) {
                    this.bonosAlta = value;
                }

                /**
                 * Obtiene el valor de la propiedad dateLastModified.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getDateLastModified() {
                    return dateLastModified;
                }

                /**
                 * Define el valor de la propiedad dateLastModified.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setDateLastModified(String value) {
                    this.dateLastModified = value;
                }

                /**
                 * Obtiene el valor de la propiedad portStates.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getPortStates() {
                    return portStates;
                }

                /**
                 * Define el valor de la propiedad portStates.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setPortStates(String value) {
                    this.portStates = value;
                }

            }

        }

    }

}
