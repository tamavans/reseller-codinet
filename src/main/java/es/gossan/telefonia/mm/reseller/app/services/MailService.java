package es.gossan.telefonia.mm.reseller.app.services;

import java.util.Map;

public interface MailService {

    public static final String KEY_REPLY_TO = "replyTo";
    public static final String KEY_CC_MAIL = "ccMail";

    void sendMessage(String to, String subject, String text);

    void sendMessage(String template, String to, String subject, Map<String, Object> map);
}
