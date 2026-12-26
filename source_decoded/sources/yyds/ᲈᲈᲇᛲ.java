package yyds;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᲈᲇᛲ implements Serializable {
    public final Object ᛴᛱᛲᛵ;

    public static final Throwable ᛶᛴᛵᲁ(Object obj) {
        if (obj instanceof ᛴᲇᛴᛶ) {
            return ((ᛴᲇᛴᛶ) obj).ᛴᛱᛲᛵ;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ᲈᲈᲇᛲ) {
            return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛴᛱᛲᛵ, ((ᲈᲈᲇᛲ) obj).ᛴᛱᛲᛵ);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.ᛴᛱᛲᛵ;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.ᛴᛱᛲᛵ;
        if (obj instanceof ᛴᲇᛴᛶ) {
            return ((ᛴᲇᛴᛶ) obj).toString();
        }
        return "Success(" + obj + ')';
    }
}
