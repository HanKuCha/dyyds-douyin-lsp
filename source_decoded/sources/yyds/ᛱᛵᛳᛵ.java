package yyds;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛱᛵᛳᛵ implements ᛶᲀᲇᲁ, ᛸᛳᛲᲈ, Serializable {
    public final Class ᛲᛲᛸᲈ;
    public final Object ᛴᛱᛲᛵ;
    public final byte ᛷᲈᛸᲀ;
    public final String ᛸᛳᛱᛷ;
    public final boolean ᲀᛵᛵᲁ = false;
    public final int ᲁᲈᛳᛸ = 4;
    public final String ᲁᲈᲁᛶ;

    /* JADX WARN: Multi-variable type inference failed */
    public ᛱᛵᛳᛵ(int i, Class cls, Object obj, String str, String str2) {
        this.ᛴᛱᛲᛵ = obj;
        this.ᛲᛲᛸᲈ = cls;
        this.ᲁᲈᲁᛶ = str;
        this.ᛸᛳᛱᛷ = str2;
        this.ᛷᲈᛸᲀ = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛱᛵᛳᛵ)) {
            return false;
        }
        ᛱᛵᛳᛵ r3 = (ᛱᛵᛳᛵ) obj;
        return this.ᲀᛵᛵᲁ == r3.ᲀᛵᛵᲁ && this.ᛷᲈᛸᲀ == r3.ᛷᲈᛸᲀ && this.ᲁᲈᛳᛸ == r3.ᲁᲈᛳᛸ && this.ᛴᛱᛲᛵ.equals(r3.ᛴᛱᛲᛵ) && this.ᛲᛲᛸᲈ.equals(r3.ᛲᛲᛸᲈ) && this.ᲁᲈᲁᛶ.equals(r3.ᲁᲈᲁᛶ) && this.ᛸᛳᛱᛷ.equals(r3.ᛸᛳᛱᛷ);
    }

    public final int hashCode() {
        return ((((ᲁᛴᛸᛱ.ᲀᛵᛵᲁ(this.ᛸᛳᛱᛷ, ᲁᛴᛸᛱ.ᲀᛵᛵᲁ(this.ᲁᲈᲁᛶ, (this.ᛲᛲᛸᲈ.hashCode() + (this.ᛴᛱᛲᛵ.hashCode() * 31)) * 31, 31), 31) + (this.ᲀᛵᛵᲁ ? 1231 : 1237)) * 31) + this.ᛷᲈᛸᲀ) * 31) + this.ᲁᲈᛳᛸ;
    }

    public final String toString() {
        ᲁᲇᛸᲁ.ᛶᛴᛵᲁ.getClass();
        return ᛷᛵᲈᛷ.ᛶᛴᛵᲁ(this);
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        int iIntValue = ((Number) obj2).intValue();
        ((ᲁᛷᛷᛴ) this.ᛴᛱᛲᛵ).ᛲᛲᛸᲈ((ᛶᲁᲀᲁ) obj, iIntValue);
        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
    }

    @Override // yyds.ᛸᛳᛲᲈ
    public final int ᲇᛲᛲᛳ() {
        return this.ᛷᲈᛸᲀ;
    }
}
