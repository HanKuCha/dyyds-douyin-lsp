package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ᛵᛴᲇ extends ᲁᲇᲇᛲ implements ᛸᛳᛲᲈ, ᛳᲇᛱᲀ, ᛵᛲᛱᛴ {
    public final byte ᲁᲈᛳᛸ;

    /* JADX WARN: Multi-variable type inference failed */
    public ᛵᛴᲇ(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.ᲁᲈᛳᛸ = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object] */
    public final boolean equals(Object obj) {
        ?? r2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof ᛵᛴᲇ) {
            ᛵᛴᲇ r3 = (ᛵᛴᲇ) obj;
            return this.ᛸᛳᛱᛷ.equals(r3.ᛸᛳᛱᛷ) && this.ᲀᛵᛵᲁ.equals(r3.ᲀᛵᛵᲁ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛲᛲᛸᲈ, r3.ᛲᛲᛸᲈ) && ᛸᛲᛵᲁ().equals(r3.ᛸᛲᛵᲁ());
        }
        if (!(obj instanceof ᛵᛴᲇ)) {
            return false;
        }
        ᛳᲇᛱᲀ r0 = this.ᛴᛱᛲᛵ;
        if (r0 == null) {
            ᛶᛴᛵᲁ();
            this.ᛴᛱᛲᛵ = this;
            this = this;
        } else {
            r2 = r0;
        }
        return obj.equals(r2);
    }

    public final int hashCode() {
        ᛸᛲᛵᲁ();
        return this.ᲀᛵᛵᲁ.hashCode() + ᲁᛴᛸᛱ.ᲀᛵᛵᲁ(this.ᛸᛳᛱᛷ, ᛸᛲᛵᲁ().hashCode() * 31, 31);
    }

    public final String toString() {
        ᛳᲇᛱᲀ r0 = this.ᛴᛱᛲᛵ;
        if (r0 == null) {
            ᛶᛴᛵᲁ();
            this.ᛴᛱᛲᛵ = this;
            r0 = this;
        }
        if (r0 != this) {
            return r0.toString();
        }
        String str = this.ᛸᛳᛱᛷ;
        return "<init>".equals(str) ? "constructor (Kotlin reflection is not available)" : ᲁᛸᛵᛴ.ᛴᛱᛲᛵ("function ", str, " (Kotlin reflection is not available)");
    }

    @Override // yyds.ᛸᛳᛲᲈ
    public final int ᲇᛲᛲᛳ() {
        return this.ᲁᲈᛳᛸ;
    }

    public ᛵᛴᲇ(int i, Class cls, String str, String str2, int i2) {
        this(i, ᛴᛳᛲᲀ.ᛴᛱᛲᛵ, cls, str, str2, i2);
    }
}
