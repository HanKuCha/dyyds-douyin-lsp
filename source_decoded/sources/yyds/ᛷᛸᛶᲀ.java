package yyds;

import android.app.LocaleManager;
import android.os.LocaleList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛷᛸᛶᲀ {
    public static LocaleList ᛶᛴᛵᲁ(Object obj) {
        return ((LocaleManager) obj).getApplicationLocales();
    }

    public static void ᲈᛵᲇᛶ(Object obj, LocaleList localeList) {
        ((LocaleManager) obj).setApplicationLocales(localeList);
    }
}
