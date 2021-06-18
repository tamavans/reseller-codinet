package es.gossan.telefonia.mm.reseller.app.services;

import java.io.UnsupportedEncodingException;
import java.util.Map;

import javax.mail.MessagingException;
import javax.mail.internet.MimeMessage;
import javax.validation.constraints.NotEmpty;

import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.TemplateSpec;
import org.thymeleaf.context.Context;

@Service
public class MailServiceImpl implements MailService {

    private static final Logger LOGGER = LogManager.getLogger(MailServiceImpl.class);

    @NotEmpty
    @Value("${app.reseller.mail.from}")
    private String fromAccount;
    @NotEmpty
    @Value("${app.reseller.mail.from.name}")
    private String fromName;

    @Autowired
    public JavaMailSender emailSender;

    @Autowired
    private TemplateEngine templateEngine;

    @Override
    public void sendMessage(String to, String subject, String text) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject(subject);
        message.setText(text);
        emailSender.send(message);
    }

    @Override
    public void sendMessage(String template, String to, String subject, Map<String, Object> map) {
        MimeMessage mail = emailSender.createMimeMessage();
        Context context = new Context();
        if (map != null && !map.isEmpty())
            map.forEach((key, value) -> {
                context.setVariable(key, value);
            });

        String body = templateEngine.process(new TemplateSpec(template, map), context);
        try {
            MimeMessageHelper helper = new MimeMessageHelper(mail, true);
            try {
                helper.setFrom(fromAccount, fromName);
            } catch (UnsupportedEncodingException e) {
                LOGGER.error(e.getMessage(), e);
            }
            helper.setTo(to);

            if (map.containsKey(MailService.KEY_CC_MAIL)) {
                String ccMail = (String) map.get(MailService.KEY_CC_MAIL);
                if (!StringUtils.isBlank(ccMail))
                    helper.setCc(ccMail);
            }

            helper.setSubject(subject);
            helper.setText(body, true);
            if (map != null) {
                String replyTo = (String) map.get(MailService.KEY_REPLY_TO);
                if (!StringUtils.isBlank(replyTo)) {
                    helper.setReplyTo(replyTo);
                }
            }
            emailSender.send(mail);
        } catch (MessagingException mex) {
            LOGGER.error(mex.getMessage(), mex);
        }
    }
}
