package yyds;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᲁᲇᲇᛲ implements ᛳᲇᛱᲀ, Serializable {
    public final Object ᛲᛲᛸᲈ;
    public transient ᛳᲇᛱᲀ ᛴᛱᛲᛵ;
    public final boolean ᛷᲈᛸᲀ;
    public final String ᛸᛳᛱᛷ;
    public final String ᲀᛵᛵᲁ;
    public final Class ᲁᲈᲁᛶ;

    public ᲁᲇᲇᛲ(Object obj, Class cls, String str, String str2, boolean z) {
        this.ᛲᛲᛸᲈ = obj;
        this.ᲁᲈᲁᛶ = cls;
        this.ᛸᛳᛱᛷ = str;
        this.ᲀᛵᛵᲁ = str2;
        this.ᛷᲈᛸᲀ = z;
    }

    public ᛳᲇᛱᲀ ᛶᛴᛵᲁ() {
        ᲁᲇᛸᲁ.ᛶᛴᛵᲁ.getClass();
        return this;
    }

    public final ᛸᛸᲀᛴ ᛸᛲᛵᲁ() {
        boolean z = this.ᛷᲈᛸᲀ;
        Class cls = this.ᲁᲈᲁᛶ;
        if (!z) {
            return ᲁᲇᛸᲁ.ᛶᛴᛵᲁ(cls);
        }
        ᲁᲇᛸᲁ.ᛶᛴᛵᲁ.getClass();
        return new ᛳᛳᛴᲈ(cls);
    }
}
