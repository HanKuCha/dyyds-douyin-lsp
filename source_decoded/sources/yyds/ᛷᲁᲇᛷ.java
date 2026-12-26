package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᲁᲇᛷ implements ᛷᛳᲇᲁ {
    public final float ᛶᛴᛵᲁ;
    public final Object ᲇᛲᛲᛳ;
    public final float ᲈᛵᲇᛶ;

    public ᛷᲁᲇᛷ(float f, float f2, Object obj) {
        this.ᛶᛴᛵᲁ = f;
        this.ᲈᛵᲇᛶ = f2;
        this.ᲇᛲᛲᛳ = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ᛷᲁᲇᛷ) {
            ᛷᲁᲇᛷ r4 = (ᛷᲁᲇᛷ) obj;
            if (r4.ᛶᛴᛵᲁ == this.ᛶᛴᛵᲁ && r4.ᲈᛵᲇᛶ == this.ᲈᛵᲇᛶ && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r4.ᲇᛲᛲᛳ, this.ᲇᛲᛲᛳ)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.ᲇᛲᛲᛳ;
        return Float.hashCode(this.ᲈᛵᲇᛶ) + ᲁᛸᛵᛴ.ᲈᛵᲇᛶ(this.ᛶᛴᛵᲁ, (obj != null ? obj.hashCode() : 0) * 31, 31);
    }

    @Override // yyds.ᛸᲈᛳᛴ
    public final ᲁᲈᛱ ᛶᛴᛵᲁ(ᲀᛶᛵᲈ r5) {
        ᲇᛴᛱᲇ r2;
        Object obj = this.ᲇᛲᛲᛳ;
        ᛴᛸᲁᛴ r6 = obj == null ? null : (ᛴᛸᲁᛴ) r5.ᛴᛱᛲᛵ.ᲁᲈᲁᛶ(obj);
        int i = ᛵᛲᛴ.ᛶᛴᛵᲁ;
        float f = this.ᛶᛴᛵᲁ;
        float f2 = this.ᲈᛵᲇᛶ;
        if (r6 != null) {
            r2 = new ᛸᛴᲀᲈ(r6, f, f2);
        } else {
            ᲁᲀᛵᲀ r3 = new ᲁᲀᛵᲀ();
            r3.ᛴᛱᛲᛵ = new ᲈᲈᛴᛴ(f, f2, 0.01f);
            r2 = r3;
        }
        ᲁᲀᛵᲀ r0 = new ᲁᲀᛵᲀ();
        r0.ᛴᛱᛲᛵ = new ᛶᛴᛲᲀ(r2);
        return r0;
    }
}
