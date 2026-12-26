package yyds;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᲀᛲᛶ implements ᲀᛳᲈᲈ, Serializable {
    public ᛷᛲᲁᛶ ᛴᛱᛲᛵ;
    public volatile Object ᛲᛲᛸᲈ = ᛱᲇᛵ.ᲇᲈᛱᛵ;
    public final Object ᲁᲈᲁᛶ = this;

    public ᛷᲀᛲᛶ(ᛷᛲᲁᛶ r1) {
        this.ᛴᛱᛲᛵ = r1;
    }

    @Override // yyds.ᲀᛳᲈᲈ
    public final Object getValue() {
        Object obj;
        Object obj2 = this.ᛲᛲᛸᲈ;
        ᛱᲇᛵ r1 = ᛱᲇᛵ.ᲇᲈᛱᛵ;
        if (obj2 != r1) {
            return obj2;
        }
        synchronized (this.ᲁᲈᲁᛶ) {
            obj = this.ᛲᛲᛸᲈ;
            if (obj == r1) {
                obj = this.ᛴᛱᛲᛵ.ᲈᛵᲇᛶ();
                this.ᛲᛲᛸᲈ = obj;
                this.ᛴᛱᛲᛵ = null;
            }
        }
        return obj;
    }

    public final String toString() {
        return this.ᛲᛲᛸᲈ != ᛱᲇᛵ.ᲇᲈᛱᛵ ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
