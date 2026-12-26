package yyds;

import android.os.LocaleList;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛸᛵᛷᛲ {
    public static LocaleList ᛶᛴᛵᲁ(String str) {
        return LocaleList.forLanguageTags(str);
    }

    public static void ᲈᛵᲇᛶ(TextView textView, LocaleList localeList) {
        textView.setTextLocales(localeList);
    }
}
