package yyds;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛲᛶᲀ implements ᲀᛳᲈᲈ, Serializable {
    public Object ᛲᛲᛸᲈ;
    public ᛷᛲᲁᛶ ᛴᛱᛲᛵ;

    @Override // yyds.ᲀᛳᲈᲈ
    public final Object getValue() {
        Object obj = this.ᛲᛲᛸᲈ;
        if (obj != ᛱᲇᛵ.ᲇᲈᛱᛵ) {
            return obj;
        }
        Object obj2 = this.ᛴᛱᛲᛵ.ᲈᛵᲇᛶ();
        this.ᛲᛲᛸᲈ = obj2;
        this.ᛴᛱᛲᛵ = null;
        return obj2;
    }

    public final String toString() {
        return this.ᛲᛲᛸᲈ != ᛱᲇᛵ.ᲇᲈᛱᛵ ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
