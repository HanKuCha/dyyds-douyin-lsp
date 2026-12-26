package yyds;

import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛲᲀ implements ᲀᛱᲀᲀ {
    public final ᲀᛱᲀᲀ ᛲᛲᛸᲈ;
    public final Class ᛴᛱᛲᛵ;
    public final int ᛸᛲᛵᲁ;
    public final ᛲᛷᛴᛶ ᛸᛳᛱᛷ;
    public int ᲀᛵᛵᲁ;
    public final ᛸᲁᛳᲇ ᲁᲈᲁᛶ;
    public final int ᲇᛲᛲᛳ;
    public final Class ᲇᛸᛵᛶ;
    public final Object ᲈᛵᲇᛶ;

    public ᲈᛲᲀ(Object obj, ᲀᛱᲀᲀ r3, int i, int i2, ᛸᲁᛳᲇ r6, Class cls, Class cls2, ᛲᛷᛴᛶ r9) {
        ᲀᛵᛴᛶ.ᲀᛵᛵᲁ(obj, "Argument must not be null");
        this.ᲈᛵᲇᛶ = obj;
        this.ᛲᛲᛸᲈ = r3;
        this.ᲇᛲᛲᛳ = i;
        this.ᛸᛲᛵᲁ = i2;
        this.ᲁᲈᲁᛶ = r6;
        this.ᲇᛸᛵᛶ = cls;
        ᲀᛵᛴᛶ.ᲀᛵᛵᲁ(cls2, "Transcode class must not be null");
        this.ᛴᛱᛲᛵ = cls2;
        this.ᛸᛳᛱᛷ = r9;
    }

    @Override // yyds.ᲀᛱᲀᲀ
    public final boolean equals(Object obj) {
        if (!(obj instanceof ᲈᛲᲀ)) {
            return false;
        }
        ᲈᛲᲀ r3 = (ᲈᛲᲀ) obj;
        return this.ᲈᛵᲇᛶ.equals(r3.ᲈᛵᲇᛶ) && this.ᛲᛲᛸᲈ.equals(r3.ᛲᛲᛸᲈ) && this.ᛸᛲᛵᲁ == r3.ᛸᛲᛵᲁ && this.ᲇᛲᛲᛳ == r3.ᲇᛲᛲᛳ && this.ᲁᲈᲁᛶ.equals(r3.ᲁᲈᲁᛶ) && this.ᲇᛸᛵᛶ.equals(r3.ᲇᛸᛵᛶ) && this.ᛴᛱᛲᛵ.equals(r3.ᛴᛱᛲᛵ) && this.ᛸᛳᛱᛷ.equals(r3.ᛸᛳᛱᛷ);
    }

    @Override // yyds.ᲀᛱᲀᲀ
    public final int hashCode() {
        int i = this.ᲀᛵᛵᲁ;
        if (i != 0) {
            return i;
        }
        int iHashCode = this.ᲈᛵᲇᛶ.hashCode();
        this.ᲀᛵᛵᲁ = iHashCode;
        int iHashCode2 = ((((this.ᛲᛲᛸᲈ.hashCode() + (iHashCode * 31)) * 31) + this.ᲇᛲᛲᛳ) * 31) + this.ᛸᛲᛵᲁ;
        this.ᲀᛵᛵᲁ = iHashCode2;
        int iHashCode3 = this.ᲁᲈᲁᛶ.hashCode() + (iHashCode2 * 31);
        this.ᲀᛵᛵᲁ = iHashCode3;
        int iHashCode4 = this.ᲇᛸᛵᛶ.hashCode() + (iHashCode3 * 31);
        this.ᲀᛵᛵᲁ = iHashCode4;
        int iHashCode5 = this.ᛴᛱᛲᛵ.hashCode() + (iHashCode4 * 31);
        this.ᲀᛵᛵᲁ = iHashCode5;
        int iHashCode6 = this.ᛸᛳᛱᛷ.ᲈᛵᲇᛶ.hashCode() + (iHashCode5 * 31);
        this.ᲀᛵᛵᲁ = iHashCode6;
        return iHashCode6;
    }

    public final String toString() {
        return "EngineKey{model=" + this.ᲈᛵᲇᛶ + ", width=" + this.ᲇᛲᛲᛳ + ", height=" + this.ᛸᛲᛵᲁ + ", resourceClass=" + this.ᲇᛸᛵᛶ + ", transcodeClass=" + this.ᛴᛱᛲᛵ + ", signature=" + this.ᛲᛲᛸᲈ + ", hashCode=" + this.ᲀᛵᛵᲁ + ", transformations=" + this.ᲁᲈᲁᛶ + ", options=" + this.ᛸᛳᛱᛷ + '}';
    }

    @Override // yyds.ᲀᛱᲀᲀ
    public final void ᲈᛵᲇᛶ(MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }
}
