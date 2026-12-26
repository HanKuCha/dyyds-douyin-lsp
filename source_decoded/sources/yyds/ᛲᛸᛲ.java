package yyds;

import android.content.res.Configuration;
import android.os.LocaleList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛲᛸᛲ {
    public static void ᛶᛴᛵᲁ(Configuration configuration, Configuration configuration2, Configuration configuration3) {
        LocaleList locales = configuration.getLocales();
        LocaleList locales2 = configuration2.getLocales();
        if (locales.equals(locales2)) {
            return;
        }
        configuration3.setLocales(locales2);
        configuration3.locale = configuration2.locale;
    }

    public static void ᛸᛲᛵᲁ(Configuration configuration, ᲁᛶᛳᲀ r1) {
        configuration.setLocales(LocaleList.forLanguageTags(r1.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ.toLanguageTags()));
    }

    public static void ᲇᛲᛲᛳ(ᲁᛶᛳᲀ r0) {
        LocaleList.setDefault(LocaleList.forLanguageTags(r0.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ.toLanguageTags()));
    }

    public static ᲁᛶᛳᲀ ᲈᛵᲇᛶ(Configuration configuration) {
        return ᲁᛶᛳᲀ.ᛶᛴᛵᲁ(configuration.getLocales().toLanguageTags());
    }
}
