
package es.gossan.telefonia.mm.reseller.it.movil.iccid_find;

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
 *                   &lt;element name="changesList">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;sequence>
 *                             &lt;element name="iccdChange">
 *                               &lt;complexType>
 *                                 &lt;complexContent>
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     &lt;sequence>
 *                                       &lt;element name="msisdn" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="date" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="hour" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="changeReason" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="iccid" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="iccidReplacement" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="status" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="description" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
@XmlRootElement(name = "iccidMaintenanceRequestResponse", namespace = "http://xmlns.example.com/unique/default/namespace/1185524255961")
public class IccidMaintenanceRequestResponse {

    @XmlElement(name = "return")
    protected IccidMaintenanceRequestResponse.Return _return;

    /**
     * Obtiene el valor de la propiedad return.
     * 
     * @return possible object is {@link IccidMaintenanceRequestResponse.Return }
     * 
     */
    public IccidMaintenanceRequestResponse.Return getReturn() {
        return _return;
    }

    /**
     * Define el valor de la propiedad return.
     * 
     * @param value
     *            allowed object is {@link IccidMaintenanceRequestResponse.Return }
     * 
     */
    public void setReturn(IccidMaintenanceRequestResponse.Return value) {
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
     *         &lt;element name="changesList">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;sequence>
     *                   &lt;element name="iccdChange">
     *                     &lt;complexType>
     *                       &lt;complexContent>
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           &lt;sequence>
     *                             &lt;element name="msisdn" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="date" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="hour" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="changeReason" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="iccid" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="iccidReplacement" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="status" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="description" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
        protected IccidMaintenanceRequestResponse.Return.ChangesList changesList;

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
         * Obtiene el valor de la propiedad changesList.
         * 
         * @return possible object is {@link IccidMaintenanceRequestResponse.Return.ChangesList }
         * 
         */
        public IccidMaintenanceRequestResponse.Return.ChangesList getChangesList() {
            return changesList;
        }

        /**
         * Define el valor de la propiedad changesList.
         * 
         * @param value
         *            allowed object is {@link IccidMaintenanceRequestResponse.Return.ChangesList }
         * 
         */
        public void setChangesList(IccidMaintenanceRequestResponse.Return.ChangesList value) {
            this.changesList = value;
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
         *         &lt;element name="iccdChange">
         *           &lt;complexType>
         *             &lt;complexContent>
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 &lt;sequence>
         *                   &lt;element name="msisdn" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="date" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="hour" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="changeReason" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="iccid" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="iccidReplacement" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="status" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="description" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
        @XmlType(name = "", propOrder = { "iccdChange" })
        public static class ChangesList {

            @XmlElement(required = true)
            protected IccidMaintenanceRequestResponse.Return.ChangesList.IccdChange iccdChange;

            /**
             * Obtiene el valor de la propiedad iccdChange.
             * 
             * @return possible object is {@link IccidMaintenanceRequestResponse.Return.ChangesList.IccdChange }
             * 
             */
            public IccidMaintenanceRequestResponse.Return.ChangesList.IccdChange getIccdChange() {
                return iccdChange;
            }

            /**
             * Define el valor de la propiedad iccdChange.
             * 
             * @param value
             *            allowed object is {@link IccidMaintenanceRequestResponse.Return.ChangesList.IccdChange }
             * 
             */
            public void setIccdChange(IccidMaintenanceRequestResponse.Return.ChangesList.IccdChange value) {
                this.iccdChange = value;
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
             *         &lt;element name="msisdn" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="date" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="hour" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="changeReason" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="iccid" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="iccidReplacement" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="status" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="description" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *       &lt;/sequence>
             *     &lt;/restriction>
             *   &lt;/complexContent>
             * &lt;/complexType>
             * </pre>
             * 
             * 
             */
            @XmlAccessorType(XmlAccessType.FIELD)
            @XmlType(name = "", propOrder = { "msisdn", "date", "hour", "changeReason", "iccid", "iccidReplacement", "status", "description" })
            public static class IccdChange {

                @XmlElement(required = true)
                protected String msisdn;
                @XmlElement(required = true)
                protected String date;
                @XmlElement(required = true)
                protected String hour;
                @XmlElement(required = true)
                protected String changeReason;
                @XmlElement(required = true)
                protected String iccid;
                @XmlElement(required = true)
                protected String iccidReplacement;
                @XmlElement(required = true)
                protected String status;
                @XmlElement(required = true)
                protected String description;

                /**
                 * Obtiene el valor de la propiedad msisdn.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getMsisdn() {
                    return msisdn;
                }

                /**
                 * Define el valor de la propiedad msisdn.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setMsisdn(String value) {
                    this.msisdn = value;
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
                 * Obtiene el valor de la propiedad hour.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getHour() {
                    return hour;
                }

                /**
                 * Define el valor de la propiedad hour.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setHour(String value) {
                    this.hour = value;
                }

                /**
                 * Obtiene el valor de la propiedad changeReason.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getChangeReason() {
                    return changeReason;
                }

                /**
                 * Define el valor de la propiedad changeReason.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setChangeReason(String value) {
                    this.changeReason = value;
                }

                /**
                 * Obtiene el valor de la propiedad iccid.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getIccid() {
                    return iccid;
                }

                /**
                 * Define el valor de la propiedad iccid.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setIccid(String value) {
                    this.iccid = value;
                }

                /**
                 * Obtiene el valor de la propiedad iccidReplacement.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getIccidReplacement() {
                    return iccidReplacement;
                }

                /**
                 * Define el valor de la propiedad iccidReplacement.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setIccidReplacement(String value) {
                    this.iccidReplacement = value;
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
                 * Obtiene el valor de la propiedad description.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getDescription() {
                    return description;
                }

                /**
                 * Define el valor de la propiedad description.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setDescription(String value) {
                    this.description = value;
                }

            }

        }

    }

}
