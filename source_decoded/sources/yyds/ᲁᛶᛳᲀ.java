package yyds;

import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛶᛳᲀ {
    public static final ᲁᛶᛳᲀ ᲈᛵᲇᛶ = new ᲁᛶᛳᲀ(new ᲈᛸᛴᛷ(new LocaleList(new Locale[0])));
    public final ᲈᛸᛴᛷ ᛶᛴᛵᲁ;

    public ᲁᛶᛳᲀ(ᲈᛸᛴᛷ r1) {
        this.ᛶᛴᛵᲁ = r1;
    }

    public static ᲁᛶᛳᲀ ᛶᛴᛵᲁ(String str) {
        if (str == null || str.isEmpty()) {
            return ᲈᛵᲇᛶ;
        }
        String[] strArrSplit = str.split(",", -1);
        int length = strArrSplit.length;
        Locale[] localeArr = new Locale[length];
        for (int i = 0; i < length; i++) {
            localeArr[i] = Locale.forLanguageTag(strArrSplit[i]);
        }
        return new ᲁᛶᛳᲀ(new ᲈᛸᛴᛷ(new LocaleList(localeArr)));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ᲁᛶᛳᲀ) {
            return this.ᛶᛴᛵᲁ.equals(((ᲁᛶᛳᲀ) obj).ᛶᛴᛵᲁ);
        }
        return false;
    }

    public final int hashCode() {
        return this.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ.hashCode();
    }

    public final String toString() {
        return this.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ.toString();
    }
}
