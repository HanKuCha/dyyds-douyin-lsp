package yyds;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᲇᛴᛶ implements Serializable {
    public final Throwable ᛴᛱᛲᛵ;

    public ᛴᲇᛴᛶ(Throwable th) {
        this.ᛴᛱᛲᛵ = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ᛴᲇᛴᛶ) {
            return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛴᛱᛲᛵ, ((ᛴᲇᛴᛶ) obj).ᛴᛱᛲᛵ);
        }
        return false;
    }

    public final int hashCode() {
        return this.ᛴᛱᛲᛵ.hashCode();
    }

    public final String toString() {
        return "Failure(" + this.ᛴᛱᛲᛵ + ')';
    }
}
