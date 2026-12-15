package dev.nonlog.colorosnative.panels;

import android.app.LocaleManager;
import android.content.Context;
import android.content.res.Configuration;
import android.icu.util.ULocale;
import android.os.Build;
import android.os.LocaleList;
import java.util.LinkedHashSet;
import java.util.Locale;

final class PanelLanguages {
    private PanelLanguages() {
    }

    static LocaleList forApp(Context context) {
        LocaleManager localeManager;
        LocaleList locales = context.getResources().getConfiguration().getLocales();
        if (Build.VERSION.SDK_INT >= 33 && (localeManager = (LocaleManager) context.getSystemService(LocaleManager.class)) != null) {
            LocaleList systemLocales = localeManager.getSystemLocales();
            if (systemLocales != null && !systemLocales.isEmpty()) {
                locales = systemLocales;
            }
            return resolve(localeManager.getApplicationLocales(), locales);
        }
        return resolve(LocaleList.getEmptyLocaleList(), locales);
    }

    static LocaleList resolve(LocaleList localeList, LocaleList localeList2) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        appendSupported(linkedHashSet, localeList);
        appendSupported(linkedHashSet, localeList2);
        if (linkedHashSet.isEmpty()) {
            linkedHashSet.add(Locale.ENGLISH);
        }
        return new LocaleList((Locale[]) linkedHashSet.toArray(new Locale[0]));
    }

    private static void appendSupported(LinkedHashSet<Locale> linkedHashSet, LocaleList localeList) {
        if (localeList == null) {
            return;
        }
        for (int i = 0; i < localeList.size(); i++) {
            Locale locale = localeList.get(i);
            String language = locale.getLanguage();
            language.hashCode();
            switch (language) {
                case "en":
                case "ja":
                    linkedHashSet.add(locale);
                    break;
                case "zh":
                    String script = ULocale.addLikelySubtags(ULocale.forLocale(locale)).getScript();
                    if (!"Hans".equals(script) && !"Hant".equals(script)) {
                        break;
                    } else {
                        linkedHashSet.add(locale);
                        break;
                    }
// unreachable:                     break;
            }
        }
    }

    static Context withLocales(Context context, LocaleList localeList) {
        Configuration configuration = new Configuration();
        configuration.setLocales(localeList);
        return context.createConfigurationContext(configuration);
    }
}
