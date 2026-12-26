package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᲁᲁᛵᲀ extends ᲁᲇᲇᛲ implements ᛳᛲᲇᲇ {
    public final boolean ᲁᲈᛳᛸ;

    public ᲁᲁᛵᲀ(int i, Class cls, Object obj, String str, String str2) {
        super(obj, cls, str, str2, (i & 1) == 1);
        this.ᲁᲈᛳᛸ = false;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ᲁᲁᛵᲀ) {
            ᲁᲁᛵᲀ r3 = (ᲁᲁᛵᲀ) obj;
            return ᛸᛲᛵᲁ().equals(r3.ᛸᛲᛵᲁ()) && this.ᛸᛳᛱᛷ.equals(r3.ᛸᛳᛱᛷ) && this.ᲀᛵᛵᲁ.equals(r3.ᲀᛵᛵᲁ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛲᛲᛸᲈ, r3.ᛲᛲᛸᲈ);
        }
        if (obj instanceof ᛳᛲᲇᲇ) {
            return obj.equals(ᛲᛲᛸᲈ());
        }
        return false;
    }

    public final int hashCode() {
        return this.ᲀᛵᛵᲁ.hashCode() + ᲁᛴᛸᛱ.ᲀᛵᛵᲁ(this.ᛸᛳᛱᛷ, ᛸᛲᛵᲁ().hashCode() * 31, 31);
    }

    public final String toString() {
        ᛳᲇᛱᲀ r0 = ᛲᛲᛸᲈ();
        return r0 != this ? r0.toString() : ᲁᛸᛵᛴ.ᲀᛵᛵᲁ(new StringBuilder("property "), this.ᛸᛳᛱᛷ, " (Kotlin reflection is not available)");
    }

    public final ᛳᲇᛱᲀ ᛲᛲᛸᲈ() {
        if (this.ᲁᲈᛳᛸ) {
            return this;
        }
        ᛳᲇᛱᲀ r0 = this.ᛴᛱᛲᛵ;
        if (r0 != null) {
            return r0;
        }
        ᛳᲇᛱᲀ r1 = ᛶᛴᛵᲁ();
        this.ᛴᛱᛲᛵ = r1;
        return r1;
    }
}
