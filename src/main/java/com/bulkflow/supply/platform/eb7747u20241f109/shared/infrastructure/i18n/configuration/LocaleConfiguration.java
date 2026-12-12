package com.bulkflow.supply.platform.eb7747u20241f109.shared.infrastructure.i18n.configuration;

import java.util.List;
import java.util.Locale;
import org.springframework.context.annotation.*;
import org.springframework.web.servlet.LocaleResolver;
import org.springframework.web.servlet.i18n.AcceptHeaderLocaleResolver;

@Configuration
public class LocaleConfiguration {
    @Bean public LocaleResolver localeResolver() {
        var resolver = new AcceptHeaderLocaleResolver();
        resolver.setDefaultLocale(Locale.ENGLISH);
        resolver.setSupportedLocales(List.of(Locale.ENGLISH, Locale.US, Locale.forLanguageTag("es"), Locale.forLanguageTag("es-PE")));
        return resolver;
    }
}