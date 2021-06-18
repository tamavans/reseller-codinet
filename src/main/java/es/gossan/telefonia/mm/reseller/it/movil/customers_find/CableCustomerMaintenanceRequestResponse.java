
package es.gossan.telefonia.mm.reseller.it.movil.customers_find;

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
 *                   &lt;element name="clientsList">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;sequence>
 *                             &lt;element name="Client" maxOccurs="unbounded" minOccurs="0">
 *                               &lt;complexType>
 *                                 &lt;complexContent>
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     &lt;sequence>
 *                                       &lt;element name="refCustomerId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       &lt;element name="identityValue" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       &lt;element name="streetName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       &lt;element name="postcode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       &lt;element name="locality" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       &lt;element name="postalTown" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       &lt;element name="contactPhone" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       &lt;element name="contactFax" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       &lt;element name="contactEmail" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       &lt;element name="contactMobile" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       &lt;element name="defaultTariffPlan" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       &lt;element name="password" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       &lt;element name="status" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       &lt;element name="activateDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
@XmlRootElement(name = "cableCustomerMaintenanceRequestResponse", namespace = "http://xmlns.example.com/unique/default/namespace/1185524255961")
public class CableCustomerMaintenanceRequestResponse {

    @XmlElement(name = "return")
    protected CableCustomerMaintenanceRequestResponse.Return _return;

    /**
     * Obtiene el valor de la propiedad return.
     * 
     * @return possible object is {@link CableCustomerMaintenanceRequestResponse.Return }
     * 
     */
    public CableCustomerMaintenanceRequestResponse.Return getReturn() {
        return _return;
    }

    /**
     * Define el valor de la propiedad return.
     * 
     * @param value
     *            allowed object is {@link CableCustomerMaintenanceRequestResponse.Return }
     * 
     */
    public void setReturn(CableCustomerMaintenanceRequestResponse.Return value) {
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
     *         &lt;element name="clientsList">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;sequence>
     *                   &lt;element name="Client" maxOccurs="unbounded" minOccurs="0">
     *                     &lt;complexType>
     *                       &lt;complexContent>
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           &lt;sequence>
     *                             &lt;element name="refCustomerId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             &lt;element name="identityValue" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             &lt;element name="streetName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             &lt;element name="postcode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             &lt;element name="locality" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             &lt;element name="postalTown" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             &lt;element name="contactPhone" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             &lt;element name="contactFax" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             &lt;element name="contactEmail" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             &lt;element name="contactMobile" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             &lt;element name="defaultTariffPlan" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             &lt;element name="password" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             &lt;element name="status" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             &lt;element name="activateDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        @XmlElement(required = true)
        protected CableCustomerMaintenanceRequestResponse.Return.ClientsList clientsList;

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
         * Obtiene el valor de la propiedad clientsList.
         * 
         * @return possible object is {@link CableCustomerMaintenanceRequestResponse.Return.ClientsList }
         * 
         */
        public CableCustomerMaintenanceRequestResponse.Return.ClientsList getClientsList() {
            return clientsList;
        }

        /**
         * Define el valor de la propiedad clientsList.
         * 
         * @param value
         *            allowed object is {@link CableCustomerMaintenanceRequestResponse.Return.ClientsList }
         * 
         */
        public void setClientsList(CableCustomerMaintenanceRequestResponse.Return.ClientsList value) {
            this.clientsList = value;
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
         *         &lt;element name="Client" maxOccurs="unbounded" minOccurs="0">
         *           &lt;complexType>
         *             &lt;complexContent>
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 &lt;sequence>
         *                   &lt;element name="refCustomerId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   &lt;element name="identityValue" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   &lt;element name="streetName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   &lt;element name="postcode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   &lt;element name="locality" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   &lt;element name="postalTown" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   &lt;element name="contactPhone" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   &lt;element name="contactFax" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   &lt;element name="contactEmail" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   &lt;element name="contactMobile" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   &lt;element name="defaultTariffPlan" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   &lt;element name="password" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   &lt;element name="status" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   &lt;element name="activateDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        @XmlType(name = "", propOrder = { "client" })
        public static class ClientsList {

            @XmlElement(name = "Client")
            protected List<CableCustomerMaintenanceRequestResponse.Return.ClientsList.Client> client;

            /**
             * Gets the value of the client property.
             * 
             * <p>
             * This accessor method returns a reference to the live list, not a snapshot. Therefore any modification you make to the returned list
             * will be present inside the JAXB object. This is why there is not a <CODE>set</CODE> method for the client property.
             * 
             * <p>
             * For example, to add a new item, do as follows:
             * 
             * <pre>
             * getClient().add(newItem);
             * </pre>
             * 
             * 
             * <p>
             * Objects of the following type(s) are allowed in the list {@link CableCustomerMaintenanceRequestResponse.Return.ClientsList.Client }
             * 
             * 
             */
            public List<CableCustomerMaintenanceRequestResponse.Return.ClientsList.Client> getClient() {
                if (client == null) {
                    client = new ArrayList<CableCustomerMaintenanceRequestResponse.Return.ClientsList.Client>();
                }
                return this.client;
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
             *         &lt;element name="refCustomerId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         &lt;element name="identityValue" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         &lt;element name="streetName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         &lt;element name="postcode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         &lt;element name="locality" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         &lt;element name="postalTown" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         &lt;element name="contactPhone" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         &lt;element name="contactFax" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         &lt;element name="contactEmail" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         &lt;element name="contactMobile" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         &lt;element name="defaultTariffPlan" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         &lt;element name="password" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         &lt;element name="status" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         &lt;element name="activateDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *       &lt;/sequence>
             *     &lt;/restriction>
             *   &lt;/complexContent>
             * &lt;/complexType>
             * </pre>
             * 
             * 
             */
            @XmlAccessorType(XmlAccessType.FIELD)
            @XmlType(name = "", propOrder = { "refCustomerId", "name", "identityValue", "streetName", "postcode", "locality", "postalTown",
                    "contactPhone", "contactFax", "contactEmail", "contactMobile", "defaultTariffPlan", "password", "status", "activateDate" })
            public static class Client {

                @XmlElement
                protected String refCustomerId;
                @XmlElement(name = "Name")
                protected String name;
                @XmlElement
                protected String identityValue;
                @XmlElement
                protected String streetName;
                @XmlElement
                protected String postcode;
                @XmlElement
                protected String locality;
                @XmlElement
                protected String postalTown;
                @XmlElement
                protected String contactPhone;
                @XmlElement
                protected String contactFax;
                @XmlElement
                protected String contactEmail;
                @XmlElement
                protected String contactMobile;
                @XmlElement
                protected String defaultTariffPlan;
                @XmlElement
                protected String password;
                @XmlElement
                protected String status;
                @XmlElement
                protected String activateDate;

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
                 * Obtiene el valor de la propiedad name.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getName() {
                    return name;
                }

                /**
                 * Define el valor de la propiedad name.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setName(String value) {
                    this.name = value;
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
                 * Obtiene el valor de la propiedad contactFax.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getContactFax() {
                    return contactFax;
                }

                /**
                 * Define el valor de la propiedad contactFax.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setContactFax(String value) {
                    this.contactFax = value;
                }

                /**
                 * Obtiene el valor de la propiedad contactEmail.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getContactEmail() {
                    return contactEmail;
                }

                /**
                 * Define el valor de la propiedad contactEmail.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setContactEmail(String value) {
                    this.contactEmail = value;
                }

                /**
                 * Obtiene el valor de la propiedad contactMobile.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getContactMobile() {
                    return contactMobile;
                }

                /**
                 * Define el valor de la propiedad contactMobile.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setContactMobile(String value) {
                    this.contactMobile = value;
                }

                /**
                 * Obtiene el valor de la propiedad defaultTariffPlan.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getDefaultTariffPlan() {
                    return defaultTariffPlan;
                }

                /**
                 * Define el valor de la propiedad defaultTariffPlan.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setDefaultTariffPlan(String value) {
                    this.defaultTariffPlan = value;
                }

                /**
                 * Obtiene el valor de la propiedad password.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getPassword() {
                    return password;
                }

                /**
                 * Define el valor de la propiedad password.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setPassword(String value) {
                    this.password = value;
                }

                /**
                 * Obtiene el valor de la propiedad status.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getStatus() {
                    return status;
                }

                /**
                 * Define el valor de la propiedad status.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setStatus(String value) {
                    this.status = value;
                }

                /**
                 * Obtiene el valor de la propiedad activateDate.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getActivateDate() {
                    return activateDate;
                }

                /**
                 * Define el valor de la propiedad activateDate.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setActivateDate(String value) {
                    this.activateDate = value;
                }

            }

        }

    }

}
