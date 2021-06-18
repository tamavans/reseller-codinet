
package es.gossan.telefonia.mm.reseller.it.movil.msisdns_porting_det_por;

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
 *                   &lt;element name="Portabilidad">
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
 *                                       &lt;element name="fromContractType" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="fromSIMCardNumber" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="newIccid" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="firstName" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="lastName" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="secondLastName" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="identityType" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="identityValue" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="clientType" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="Date" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="portingDate" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="productProfile" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="productId" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="streetName" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="propertyNumber" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="flatName" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="locality" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="postcode" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="postalTown" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="companyName" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="country" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="contactPhone" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="email" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="id_fase" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="fase" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="bonosAlta" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="dateContract" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="timeContract" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
     *         &lt;element name="Portabilidad">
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
     *                             &lt;element name="fromContractType" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="fromSIMCardNumber" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="newIccid" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="firstName" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="lastName" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="secondLastName" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="identityType" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="identityValue" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="clientType" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="Date" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="portingDate" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="productProfile" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="productId" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="streetName" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="propertyNumber" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="flatName" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="locality" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="postcode" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="postalTown" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="companyName" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="country" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="contactPhone" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="email" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="id_fase" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="fase" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="bonosAlta" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="dateContract" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="timeContract" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
        @XmlElement(name = "Portabilidad", required = true)
        protected MsisdnsPortingMaintenanceRequestResponse.Return.Portabilidad portabilidad;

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
         * Obtiene el valor de la propiedad portabilidad.
         * 
         * @return possible object is {@link MsisdnsPortingMaintenanceRequestResponse.Return.Portabilidad }
         * 
         */
        public MsisdnsPortingMaintenanceRequestResponse.Return.Portabilidad getPortabilidad() {
            return portabilidad;
        }

        /**
         * Define el valor de la propiedad portabilidad.
         * 
         * @param value
         *            allowed object is {@link MsisdnsPortingMaintenanceRequestResponse.Return.Portabilidad }
         * 
         */
        public void setPortabilidad(MsisdnsPortingMaintenanceRequestResponse.Return.Portabilidad value) {
            this.portabilidad = value;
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
         *                   &lt;element name="fromContractType" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="fromSIMCardNumber" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="newIccid" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="firstName" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="lastName" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="secondLastName" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="identityType" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="identityValue" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="clientType" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="Date" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="portingDate" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="productProfile" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="productId" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="streetName" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="propertyNumber" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="flatName" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="locality" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="postcode" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="postalTown" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="companyName" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="country" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="contactPhone" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="email" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="id_fase" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="fase" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="bonosAlta" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="dateContract" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="timeContract" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
        public static class Portabilidad {

            @XmlElement(name = "SolicitudPortabilidad", required = true)
            protected MsisdnsPortingMaintenanceRequestResponse.Return.Portabilidad.SolicitudPortabilidad solicitudPortabilidad;

            /**
             * Obtiene el valor de la propiedad solicitudPortabilidad.
             * 
             * @return possible object is {@link MsisdnsPortingMaintenanceRequestResponse.Return.Portabilidad.SolicitudPortabilidad }
             * 
             */
            public MsisdnsPortingMaintenanceRequestResponse.Return.Portabilidad.SolicitudPortabilidad getSolicitudPortabilidad() {
                return solicitudPortabilidad;
            }

            /**
             * Define el valor de la propiedad solicitudPortabilidad.
             * 
             * @param value
             *            allowed object is {@link MsisdnsPortingMaintenanceRequestResponse.Return.Portabilidad.SolicitudPortabilidad }
             * 
             */
            public void setSolicitudPortabilidad(MsisdnsPortingMaintenanceRequestResponse.Return.Portabilidad.SolicitudPortabilidad value) {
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
             *         &lt;element name="fromContractType" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="fromSIMCardNumber" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="newIccid" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="firstName" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="lastName" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="secondLastName" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="identityType" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="identityValue" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="clientType" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="Date" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="portingDate" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="productProfile" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="productId" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="streetName" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="propertyNumber" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="flatName" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="locality" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="postcode" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="postalTown" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="companyName" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="country" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="contactPhone" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="email" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="id_fase" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="fase" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="bonosAlta" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="dateContract" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="timeContract" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *       &lt;/sequence>
             *     &lt;/restriction>
             *   &lt;/complexContent>
             * &lt;/complexType>
             * </pre>
             * 
             * 
             */
            @XmlAccessorType(XmlAccessType.FIELD)
            @XmlType(name = "", propOrder = { "contract", "fromPhoneNumber", "fromServiceProvider", "fromContractType", "fromSIMCardNumber",
                    "newIccid", "firstName", "lastName", "secondLastName", "identityType", "identityValue", "clientType", "date", "portingDate",
                    "productProfile", "productId", "streetName", "propertyNumber", "flatName", "locality", "postcode", "postalTown", "companyName",
                    "country", "contactPhone", "email", "idFase", "fase", "bonosAlta", "dateContract", "timeContract" })
            public static class SolicitudPortabilidad {

                @XmlElement(name = "Contract", required = true)
                protected String contract;
                @XmlElement(required = true)
                protected String fromPhoneNumber;
                @XmlElement(required = true)
                protected String fromServiceProvider;
                @XmlElement(required = true)
                protected String fromContractType;
                @XmlElement(required = true)
                protected String fromSIMCardNumber;
                @XmlElement(required = true)
                protected String newIccid;
                @XmlElement(required = true)
                protected String firstName;
                @XmlElement(required = true)
                protected String lastName;
                @XmlElement(required = true)
                protected String secondLastName;
                @XmlElement(required = true)
                protected String identityType;
                @XmlElement(required = true)
                protected String identityValue;
                @XmlElement(required = true)
                protected String clientType;
                @XmlElement(name = "Date", required = true)
                protected String date;
                @XmlElement(required = true)
                protected String portingDate;
                @XmlElement(required = true)
                protected String productProfile;
                @XmlElement(required = true)
                protected String productId;
                @XmlElement(required = true)
                protected String streetName;
                @XmlElement(required = true)
                protected String propertyNumber;
                @XmlElement(required = true)
                protected String flatName;
                @XmlElement(required = true)
                protected String locality;
                @XmlElement(required = true)
                protected String postcode;
                @XmlElement(required = true)
                protected String postalTown;
                @XmlElement(required = true)
                protected String companyName;
                @XmlElement(required = true)
                protected String country;
                @XmlElement(required = true)
                protected String contactPhone;
                @XmlElement(required = true)
                protected String email;
                @XmlElement(name = "id_fase", required = true)
                protected String idFase;
                @XmlElement(required = true)
                protected String fase;
                @XmlElement(required = true)
                protected String bonosAlta;
                @XmlElement(required = true)
                protected String dateContract;
                @XmlElement(required = true)
                protected String timeContract;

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
                 * Obtiene el valor de la propiedad fromContractType.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getFromContractType() {
                    return fromContractType;
                }

                /**
                 * Define el valor de la propiedad fromContractType.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setFromContractType(String value) {
                    this.fromContractType = value;
                }

                /**
                 * Obtiene el valor de la propiedad fromSIMCardNumber.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getFromSIMCardNumber() {
                    return fromSIMCardNumber;
                }

                /**
                 * Define el valor de la propiedad fromSIMCardNumber.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setFromSIMCardNumber(String value) {
                    this.fromSIMCardNumber = value;
                }

                /**
                 * Obtiene el valor de la propiedad newIccid.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getNewIccid() {
                    return newIccid;
                }

                /**
                 * Define el valor de la propiedad newIccid.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setNewIccid(String value) {
                    this.newIccid = value;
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
                 * Obtiene el valor de la propiedad identityType.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getIdentityType() {
                    return identityType;
                }

                /**
                 * Define el valor de la propiedad identityType.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setIdentityType(String value) {
                    this.identityType = value;
                }

                /**
                 * Obtiene el valor de la propiedad identityValue.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getIdentityValue() {
                    return identityValue;
                }

                /**
                 * Define el valor de la propiedad identityValue.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setIdentityValue(String value) {
                    this.identityValue = value;
                }

                /**
                 * Obtiene el valor de la propiedad clientType.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getClientType() {
                    return clientType;
                }

                /**
                 * Define el valor de la propiedad clientType.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setClientType(String value) {
                    this.clientType = value;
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
                 * Obtiene el valor de la propiedad streetName.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getStreetName() {
                    return streetName;
                }

                /**
                 * Define el valor de la propiedad streetName.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setStreetName(String value) {
                    this.streetName = value;
                }

                /**
                 * Obtiene el valor de la propiedad propertyNumber.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getPropertyNumber() {
                    return propertyNumber;
                }

                /**
                 * Define el valor de la propiedad propertyNumber.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setPropertyNumber(String value) {
                    this.propertyNumber = value;
                }

                /**
                 * Obtiene el valor de la propiedad flatName.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getFlatName() {
                    return flatName;
                }

                /**
                 * Define el valor de la propiedad flatName.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setFlatName(String value) {
                    this.flatName = value;
                }

                /**
                 * Obtiene el valor de la propiedad locality.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getLocality() {
                    return locality;
                }

                /**
                 * Define el valor de la propiedad locality.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setLocality(String value) {
                    this.locality = value;
                }

                /**
                 * Obtiene el valor de la propiedad postcode.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getPostcode() {
                    return postcode;
                }

                /**
                 * Define el valor de la propiedad postcode.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setPostcode(String value) {
                    this.postcode = value;
                }

                /**
                 * Obtiene el valor de la propiedad postalTown.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getPostalTown() {
                    return postalTown;
                }

                /**
                 * Define el valor de la propiedad postalTown.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setPostalTown(String value) {
                    this.postalTown = value;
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
                 * Obtiene el valor de la propiedad country.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getCountry() {
                    return country;
                }

                /**
                 * Define el valor de la propiedad country.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setCountry(String value) {
                    this.country = value;
                }

                /**
                 * Obtiene el valor de la propiedad contactPhone.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getContactPhone() {
                    return contactPhone;
                }

                /**
                 * Define el valor de la propiedad contactPhone.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setContactPhone(String value) {
                    this.contactPhone = value;
                }

                /**
                 * Obtiene el valor de la propiedad email.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getEmail() {
                    return email;
                }

                /**
                 * Define el valor de la propiedad email.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setEmail(String value) {
                    this.email = value;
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
                 * Obtiene el valor de la propiedad dateContract.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getDateContract() {
                    return dateContract;
                }

                /**
                 * Define el valor de la propiedad dateContract.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setDateContract(String value) {
                    this.dateContract = value;
                }

                /**
                 * Obtiene el valor de la propiedad timeContract.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getTimeContract() {
                    return timeContract;
                }

                /**
                 * Define el valor de la propiedad timeContract.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setTimeContract(String value) {
                    this.timeContract = value;
                }

            }

        }

    }

}
