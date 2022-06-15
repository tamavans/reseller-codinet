package es.gossan.telefonia.mm.reseller.app;

public final class Constantes {

    public final class MasMovilInstructionLimits {
        public static final int RESELLER_ID = 12;
        public static final int PIN = 20;
        public static final int BRANCH_ID = 12;
        public static final int POS_ID = 12;
    }

    public final class MasMovilLimits {
        public static final int CONSUMPTION_MONTH = 6;
    }

    public final class DateFormat {
        public static final String MM_DATE_TIME = "MM/dd/yyyy HH:mm:ss";
        public static final String MM_DATE = "yyyyMMdd";
        public static final String MM_TIME = "HHmmss";
    }

    public final class Vistas {
        public static final String HOME = "home";
        public static final String DOMAIN_LIST = "admin/domain-list";
        public static final String DOMAIN_RECORD = "admin/domain-record";
        public static final String USER_LIST = "admin/user-list";
        public static final String USER_RECORD = "admin/user-record";
        public static final String CUSTOMER_LIST = "customer/customer-list";
        public static final String CUSTOMER_RECORD = "customer/customer-record";
        public static final String CUSTOMER_INFO = "customer/customer-info";
        public static final String PORTABILITY_LIST = "line/portability-line-list";
        public static final String PORTABILITY_DETAIL = "line/portability-detail";
        public static final String PORTABILITY_CREATE = "line/portability-create";
        public static final String NEW_LINE_CREATE = "line/new-line";
        public static final String RECORD_LINE = "line/record-line";
        public static final String EDIT_LINE = "line/edit-line";
        public static final String RISK_LINE = "line/line-risk";
        public static final String LINE_LIST = "line/line-list";
        public static final String LINE_DETAIL = "line/line-detail";
        public static final String LINE_CONSUMPTION = "line/line-consumption";
        public static final String LINE_CHANGE_ICCID = "line/line-change-iccid";
        public static final String LINE_STATUS_CHANGE_ICCID = "line/line-status-change-iccid";
        public static final String LINE_FORM_BONOS = "line/form-bonus :: #formBonus";
        public static final String LINE_FORM_SHARE_BONOS = "line/form-share-bonus :: #formShareBonus";
        public static final String ADDITIONAL_BONUS_LINE = "line/line-additional-bonus";
        public static final String SUPPORT = "line/support";
        public static final String CDRS_DOWNLOAD = "cdrs/cdrs-download";
    }

    public final class Redirect {
        public static final String CUSTOMER_LIST = "redirect:/customer/list";
        public static final String CUSTOMER_INFO = "redirect:/customer/info/";
        public static final String LINE_RECORD = "redirect:/line/record/";
        public static final String DOMAIN_LIST = "redirect:/domain/list";
        public static final String USER_LIST = "redirect:/user/list";
        public static final String ICCID_STATUS_CHANGE = "redirect:/line/iccid/status/change/";
    }

    public final class Params {
        public static final String AVISO_OP_COMPLETADA = "?aviso=1";
    }

    public final class Atributos {
        public static final String ID = "id";
        public static final String MESSAGES = "messages";
        public static final String MESSAGES_SHARE_BONUS = "messagesBonusShare";
        public static final String PAGE_TITLE = "pageTitle";
        public static final String SMALL_TITLE = "smallTitle";
        public static final String LIST = "list";
        public static final String DOMAIN = "domain";
        public static final String USER = "user";
        public static final String PERMISOS = "permisos";
        public static final String CUSTOMER = "customer";
        public static final String TIPOS_DOCUMENTOS = "tiposDocumento";
        public static final String LINE = "line";
        public static final String CONSUMPTION = "consumption";
        public static final String RISK = "risk";
        public static final String OPERATORS = "operators";
        public static final String PRODUCTS = "products";
        public static final String SELECTED_PRODUCT = "selectedRate";
        public static final String BONOS = "bonos";
        public static final String BONUS_SHARE = "bonusShare";
        public static final String BONUS_SHARE_LINE = "bonusShareLine";
        public static final String BONUS_SHARE_PROFILE = "profiles";
        public static final String BONUS_SHARE_TYPE = "typeShareBonus";
        public static final String BONUS_SHARE_PRODUCT = "productShareBonus";
        public static final String REASONS = "reasons";
        public static final String DATE_CHANGE_PRODUCT = "dateChangeProduct";
        public static final String COUNTRIES = "countries";
        public static final String YEARS = "years";
        public static final String MONTHS = "months";
        public static final String FILTER_CONSUMPTION = "filterConsumption";
    }

    public final class MasMovilStatusLine {
        public static final String ACTIVE = "A";
        public static final String PORTABILITY_ACCEPTED = "S";
        public static final String PORTABILITY_IN_PROGRESS = "P";
        public static final String PORTABILITY_REJECTED = "E";
        public static final String CHANGE_ICCID_REJECTED = "M";
        public static final String CHANGE_ICCID_ACCEPTED = "S";
    }

}
