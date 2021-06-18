package es.gossan.telefonia.mm.reseller.app;

import java.util.Locale;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Component;

@Component
public class MessagesUtils {
    @Autowired
    public MessageSource messageSource;

    public String getMessage(String code) {
        return messageSource.getMessage(code, null, getLocale());
    }

    public String getMessage(String code, Object... args) {
        return messageSource.getMessage(code, args, getLocale());
    }

    private Locale getLocale() {
        Locale l = LocaleContextHolder.getLocale();
        if (l == null) {
            l = new Locale("es", "ES");
            LocaleContextHolder.setLocale(l);
        }
        return l;
    }
}
