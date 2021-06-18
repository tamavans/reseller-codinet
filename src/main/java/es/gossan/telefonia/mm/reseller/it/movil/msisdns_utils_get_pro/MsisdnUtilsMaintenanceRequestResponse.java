
package es.gossan.telefonia.mm.reseller.it.movil.msisdns_utils_get_pro;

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
 *                   &lt;element name="Productos">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;sequence>
 *                             &lt;element name="Producto">
 *                               &lt;complexType>
 *                                 &lt;complexContent>
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     &lt;sequence>
 *                                       &lt;element name="Id_Perfil" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="Descripcion" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="Bonos_Defecto" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="Bonos_Opcionales" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="Bonos_Conf_Voz" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="Bonos_Conf_Sms" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="Bonos_Conf_Dat" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="Bonos_Conf_Comp" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="Bonos_Comp_Clte">
 *                                         &lt;complexType>
 *                                           &lt;complexContent>
 *                                             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                               &lt;sequence>
 *                                                 &lt;element name="Bono_Comp_Clte">
 *                                                   &lt;complexType>
 *                                                     &lt;complexContent>
 *                                                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                                         &lt;sequence>
 *                                                           &lt;element name="Id_Bono" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                                           &lt;element name="IdUnicoBonoConfClte" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                                         &lt;/sequence>
 *                                                       &lt;/restriction>
 *                                                     &lt;/complexContent>
 *                                                   &lt;/complexType>
 *                                                 &lt;/element>
 *                                               &lt;/sequence>
 *                                             &lt;/restriction>
 *                                           &lt;/complexContent>
 *                                         &lt;/complexType>
 *                                       &lt;/element>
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
@XmlRootElement(name = "msisdnUtilsMaintenanceRequestResponse", namespace = "http://xmlns.example.com/unique/default/namespace/1185524255961")
public class MsisdnUtilsMaintenanceRequestResponse {

    @XmlElement(name = "return")
    protected MsisdnUtilsMaintenanceRequestResponse.Return _return;

    /**
     * Obtiene el valor de la propiedad return.
     * 
     * @return possible object is {@link MsisdnUtilsMaintenanceRequestResponse.Return }
     * 
     */
    public MsisdnUtilsMaintenanceRequestResponse.Return getReturn() {
        return _return;
    }

    /**
     * Define el valor de la propiedad return.
     * 
     * @param value
     *            allowed object is {@link MsisdnUtilsMaintenanceRequestResponse.Return }
     * 
     */
    public void setReturn(MsisdnUtilsMaintenanceRequestResponse.Return value) {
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
     *         &lt;element name="Productos">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;sequence>
     *                   &lt;element name="Producto">
     *                     &lt;complexType>
     *                       &lt;complexContent>
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           &lt;sequence>
     *                             &lt;element name="Id_Perfil" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="Descripcion" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="Bonos_Defecto" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="Bonos_Opcionales" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="Bonos_Conf_Voz" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="Bonos_Conf_Sms" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="Bonos_Conf_Dat" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="Bonos_Conf_Comp" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="Bonos_Comp_Clte">
     *                               &lt;complexType>
     *                                 &lt;complexContent>
     *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                                     &lt;sequence>
     *                                       &lt;element name="Bono_Comp_Clte">
     *                                         &lt;complexType>
     *                                           &lt;complexContent>
     *                                             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                                               &lt;sequence>
     *                                                 &lt;element name="Id_Bono" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                                                 &lt;element name="IdUnicoBonoConfClte" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                                               &lt;/sequence>
     *                                             &lt;/restriction>
     *                                           &lt;/complexContent>
     *                                         &lt;/complexType>
     *                                       &lt;/element>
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
        @XmlElement(name = "Productos", required = true)
        protected MsisdnUtilsMaintenanceRequestResponse.Return.Productos productos;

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
         * Obtiene el valor de la propiedad productos.
         * 
         * @return possible object is {@link MsisdnUtilsMaintenanceRequestResponse.Return.Productos }
         * 
         */
        public MsisdnUtilsMaintenanceRequestResponse.Return.Productos getProductos() {
            return productos;
        }

        /**
         * Define el valor de la propiedad productos.
         * 
         * @param value
         *            allowed object is {@link MsisdnUtilsMaintenanceRequestResponse.Return.Productos }
         * 
         */
        public void setProductos(MsisdnUtilsMaintenanceRequestResponse.Return.Productos value) {
            this.productos = value;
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
         *         &lt;element name="Producto">
         *           &lt;complexType>
         *             &lt;complexContent>
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 &lt;sequence>
         *                   &lt;element name="Id_Perfil" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="Descripcion" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="Bonos_Defecto" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="Bonos_Opcionales" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="Bonos_Conf_Voz" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="Bonos_Conf_Sms" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="Bonos_Conf_Dat" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="Bonos_Conf_Comp" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="Bonos_Comp_Clte">
         *                     &lt;complexType>
         *                       &lt;complexContent>
         *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                           &lt;sequence>
         *                             &lt;element name="Bono_Comp_Clte">
         *                               &lt;complexType>
         *                                 &lt;complexContent>
         *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                                     &lt;sequence>
         *                                       &lt;element name="Id_Bono" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                                       &lt;element name="IdUnicoBonoConfClte" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        @XmlType(name = "", propOrder = { "producto" })
        public static class Productos {

            @XmlElement(name = "Producto", required = true)
            protected List<MsisdnUtilsMaintenanceRequestResponse.Return.Productos.Producto> producto;

            /**
             * Obtiene el valor de la propiedad producto.
             * 
             * @return possible object is {@link MsisdnUtilsMaintenanceRequestResponse.Return.Productos.Producto }
             * 
             */
            public List<MsisdnUtilsMaintenanceRequestResponse.Return.Productos.Producto> getProducto() {
                return producto;
            }

            /**
             * Define el valor de la propiedad producto.
             * 
             * @param value
             *            allowed object is {@link MsisdnUtilsMaintenanceRequestResponse.Return.Productos.Producto }
             * 
             */
            public void setProducto(List<MsisdnUtilsMaintenanceRequestResponse.Return.Productos.Producto> value) {
                this.producto = value;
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
             *         &lt;element name="Id_Perfil" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="Descripcion" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="Bonos_Defecto" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="Bonos_Opcionales" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="Bonos_Conf_Voz" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="Bonos_Conf_Sms" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="Bonos_Conf_Dat" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="Bonos_Conf_Comp" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="Bonos_Comp_Clte">
             *           &lt;complexType>
             *             &lt;complexContent>
             *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
             *                 &lt;sequence>
             *                   &lt;element name="Bono_Comp_Clte">
             *                     &lt;complexType>
             *                       &lt;complexContent>
             *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
             *                           &lt;sequence>
             *                             &lt;element name="Id_Bono" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *                             &lt;element name="IdUnicoBonoConfClte" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
             *       &lt;/sequence>
             *     &lt;/restriction>
             *   &lt;/complexContent>
             * &lt;/complexType>
             * </pre>
             * 
             * 
             */
            @XmlAccessorType(XmlAccessType.FIELD)
            @XmlType(name = "", propOrder = { "idPerfil", "descripcion", "bonosDefecto", "bonosOpcionales", "bonosConfVoz", "bonosConfSms",
                    "bonosConfDat", "bonosConfComp", "bonosCompClte" })
            public static class Producto {

                @XmlElement(name = "Id_Perfil", required = true)
                protected String idPerfil;
                @XmlElement(name = "Descripcion", required = true)
                protected String descripcion;
                @XmlElement(name = "Bonos_Defecto", required = true)
                protected String bonosDefecto;
                @XmlElement(name = "Bonos_Opcionales", required = true)
                protected String bonosOpcionales;
                @XmlElement(name = "Bonos_Conf_Voz", required = true)
                protected String bonosConfVoz;
                @XmlElement(name = "Bonos_Conf_Sms", required = true)
                protected String bonosConfSms;
                @XmlElement(name = "Bonos_Conf_Dat", required = true)
                protected String bonosConfDat;
                @XmlElement(name = "Bonos_Conf_Comp", required = true)
                protected String bonosConfComp;
                @XmlElement(name = "Bonos_Comp_Clte", required = true)
                protected MsisdnUtilsMaintenanceRequestResponse.Return.Productos.Producto.BonosCompClte bonosCompClte;

                /**
                 * Obtiene el valor de la propiedad idPerfil.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getIdPerfil() {
                    return idPerfil;
                }

                /**
                 * Define el valor de la propiedad idPerfil.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setIdPerfil(String value) {
                    this.idPerfil = value;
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
                 * Obtiene el valor de la propiedad bonosDefecto.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getBonosDefecto() {
                    return bonosDefecto;
                }

                /**
                 * Define el valor de la propiedad bonosDefecto.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setBonosDefecto(String value) {
                    this.bonosDefecto = value;
                }

                /**
                 * Obtiene el valor de la propiedad bonosOpcionales.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getBonosOpcionales() {
                    return bonosOpcionales;
                }

                /**
                 * Define el valor de la propiedad bonosOpcionales.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setBonosOpcionales(String value) {
                    this.bonosOpcionales = value;
                }

                /**
                 * Obtiene el valor de la propiedad bonosConfVoz.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getBonosConfVoz() {
                    return bonosConfVoz;
                }

                /**
                 * Define el valor de la propiedad bonosConfVoz.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setBonosConfVoz(String value) {
                    this.bonosConfVoz = value;
                }

                /**
                 * Obtiene el valor de la propiedad bonosConfSms.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getBonosConfSms() {
                    return bonosConfSms;
                }

                /**
                 * Define el valor de la propiedad bonosConfSms.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setBonosConfSms(String value) {
                    this.bonosConfSms = value;
                }

                /**
                 * Obtiene el valor de la propiedad bonosConfDat.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getBonosConfDat() {
                    return bonosConfDat;
                }

                /**
                 * Define el valor de la propiedad bonosConfDat.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setBonosConfDat(String value) {
                    this.bonosConfDat = value;
                }

                /**
                 * Obtiene el valor de la propiedad bonosConfComp.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getBonosConfComp() {
                    return bonosConfComp;
                }

                /**
                 * Define el valor de la propiedad bonosConfComp.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setBonosConfComp(String value) {
                    this.bonosConfComp = value;
                }

                /**
                 * Obtiene el valor de la propiedad bonosCompClte.
                 * 
                 * @return possible object is {@link MsisdnUtilsMaintenanceRequestResponse.Return.Productos.Producto.BonosCompClte }
                 * 
                 */
                public MsisdnUtilsMaintenanceRequestResponse.Return.Productos.Producto.BonosCompClte getBonosCompClte() {
                    return bonosCompClte;
                }

                /**
                 * Define el valor de la propiedad bonosCompClte.
                 * 
                 * @param value
                 *            allowed object is {@link MsisdnUtilsMaintenanceRequestResponse.Return.Productos.Producto.BonosCompClte }
                 * 
                 */
                public void setBonosCompClte(MsisdnUtilsMaintenanceRequestResponse.Return.Productos.Producto.BonosCompClte value) {
                    this.bonosCompClte = value;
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
                 *         &lt;element name="Bono_Comp_Clte">
                 *           &lt;complexType>
                 *             &lt;complexContent>
                 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                 *                 &lt;sequence>
                 *                   &lt;element name="Id_Bono" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
                 *                   &lt;element name="IdUnicoBonoConfClte" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
                @XmlType(name = "", propOrder = { "bonoCompClte" })
                public static class BonosCompClte {

                    @XmlElement(name = "Bono_Comp_Clte", required = true)
                    protected MsisdnUtilsMaintenanceRequestResponse.Return.Productos.Producto.BonosCompClte.BonoCompClte bonoCompClte;

                    /**
                     * Obtiene el valor de la propiedad bonoCompClte.
                     * 
                     * @return possible object is {@link MsisdnUtilsMaintenanceRequestResponse.Return.Productos.Producto.BonosCompClte.BonoCompClte }
                     * 
                     */
                    public MsisdnUtilsMaintenanceRequestResponse.Return.Productos.Producto.BonosCompClte.BonoCompClte getBonoCompClte() {
                        return bonoCompClte;
                    }

                    /**
                     * Define el valor de la propiedad bonoCompClte.
                     * 
                     * @param value
                     *            allowed object is
                     *            {@link MsisdnUtilsMaintenanceRequestResponse.Return.Productos.Producto.BonosCompClte.BonoCompClte }
                     * 
                     */
                    public void setBonoCompClte(MsisdnUtilsMaintenanceRequestResponse.Return.Productos.Producto.BonosCompClte.BonoCompClte value) {
                        this.bonoCompClte = value;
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
                     *         &lt;element name="Id_Bono" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
                     *         &lt;element name="IdUnicoBonoConfClte" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
                     *       &lt;/sequence>
                     *     &lt;/restriction>
                     *   &lt;/complexContent>
                     * &lt;/complexType>
                     * </pre>
                     * 
                     * 
                     */
                    @XmlAccessorType(XmlAccessType.FIELD)
                    @XmlType(name = "", propOrder = { "idBono", "idUnicoBonoConfClte" })
                    public static class BonoCompClte {

                        @XmlElement(name = "Id_Bono")
                        protected String idBono;
                        @XmlElement(name = "IdUnicoBonoConfClte")
                        protected String idUnicoBonoConfClte;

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
                         * Obtiene el valor de la propiedad idUnicoBonoConfClte.
                         * 
                         * @return possible object is {@link String }
                         * 
                         */
                        public String getIdUnicoBonoConfClte() {
                            return idUnicoBonoConfClte;
                        }

                        /**
                         * Define el valor de la propiedad idUnicoBonoConfClte.
                         * 
                         * @param value
                         *            allowed object is {@link String }
                         * 
                         */
                        public void setIdUnicoBonoConfClte(String value) {
                            this.idUnicoBonoConfClte = value;
                        }

                    }

                }

            }

        }

    }

}
