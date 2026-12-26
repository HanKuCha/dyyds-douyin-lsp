package yyds;

import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᲈᛴᛸ {
    public static final ᲁᛷᛱᲀ ᲇᛸᛵᛶ = new ᲁᛷᛱᲀ(10);
    public final Object ᛶᛴᛵᲁ;
    public volatile byte[] ᛸᛲᛵᲁ;
    public final String ᲇᛲᛲᛳ;
    public final ᛲᛳᲁᛱ ᲈᛵᲇᛶ;

    public ᛸᲈᛴᛸ(String str, Object obj, ᛲᛳᲁᛱ r4) {
        if (TextUtils.isEmpty(str)) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Must not be null or empty");
            throw null;
        }
        this.ᲇᛲᛲᛳ = str;
        this.ᛶᛴᛵᲁ = obj;
        this.ᲈᛵᲇᛶ = r4;
    }

    public static ᛸᲈᛴᛸ ᛶᛴᛵᲁ(Object obj, String str) {
        return new ᛸᲈᛴᛸ(str, obj, ᲇᛸᛵᛶ);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ᛸᲈᛴᛸ) {
            return this.ᲇᛲᛲᛳ.equals(((ᛸᲈᛴᛸ) obj).ᲇᛲᛲᛳ);
        }
        return false;
    }

    public final int hashCode() {
        return this.ᲇᛲᛲᛳ.hashCode();
    }

    public final String toString() {
        return ᲁᛸᛵᛴ.ᲀᛵᛵᲁ(new StringBuilder("Option{key='"), this.ᲇᛲᛲᛳ, "'}");
    }
}
