package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛵᛳᛳ {
    public final ᛴᛸᲁᛴ ᛲᛲᛸᲈ;
    public final ᛴᛸᲁᛴ ᛴᛱᛲᛵ;
    public final ᛲᲈᲇᛷ ᛶᛴᛵᲁ;
    public final ᲇᛷᛶᛵ ᛸᛲᛵᲁ;
    public final ᛴᛸᲁᛴ ᲁᲈᲁᛶ;
    public final ᛳᛷᲀᛴ ᲇᛲᛲᛳ;
    public final ᛴᛸᲁᛴ ᲇᛸᛵᛶ;
    public final ᛳᛷᲀᛴ ᲈᛵᲇᛶ;

    public ᛸᛵᛳᛳ(Float f, Float f2) {
        ᛲᲈᲇᛷ r0 = new ᛲᲈᲇᛷ(f, null, 60);
        this.ᛶᛴᛵᲁ = r0;
        this.ᲈᛵᲇᛶ = ᛳᛲᛵᲁ.ᲈᛶᛱᛳ(Boolean.FALSE);
        this.ᲇᛲᛲᛳ = ᛳᛲᛵᲁ.ᲈᛶᛱᛳ(f);
        this.ᛸᛲᛵᲁ = new ᲇᛷᛶᛵ();
        new ᛷᲁᲇᛷ(1.0f, 1500.0f, f2);
        ᛴᛸᲁᛴ r4 = r0.ᲁᲈᲁᛶ;
        boolean z = r4 instanceof ᛲᛲᛱᛲ;
        ᛴᛸᲁᛴ r1 = z ? ᛸᲁᛴᛵ.ᲇᛸᛵᛶ : r4 instanceof ᲇᛷᲈᛳ ? ᛸᲁᛴᛵ.ᛴᛱᛲᛵ : r4 instanceof ᛵᛴᛶᲇ ? ᛸᲁᛴᛵ.ᛲᛲᛸᲈ : ᛸᲁᛴᛵ.ᲁᲈᲁᛶ;
        this.ᲇᛸᛵᛶ = r1;
        ᛴᛸᲁᛴ r5 = z ? ᛸᲁᛴᛵ.ᛶᛴᛵᲁ : r4 instanceof ᲇᛷᲈᛳ ? ᛸᲁᛴᛵ.ᲈᛵᲇᛶ : r4 instanceof ᛵᛴᛶᲇ ? ᛸᲁᛴᛵ.ᲇᛲᛲᛳ : ᛸᲁᛴᛵ.ᛸᛲᛵᲁ;
        this.ᛴᛱᛲᛵ = r5;
        this.ᛲᛲᛸᲈ = r1;
        this.ᲁᲈᲁᛶ = r5;
    }

    public static Object ᛶᛴᛵᲁ(ᛸᛵᛳᛳ r10, Float f, ᛷᛳᲇᲁ r12, ᛸᛶᛶᛳ r13) {
        ᲀᛶᛵᲈ r2 = ᛱᲈᛳᛲ.ᛸᛲᛵᲁ;
        r10.getClass();
        Object obj = r2.ᛲᛲᛸᲈ.ᲁᲈᲁᛶ(r10.ᛶᛴᛵᲁ.ᲁᲈᲁᛶ);
        return ᲀᛷᛷᛱ.ᲁᛱᲇᛳ(new ᲈᲈᛳᛵ(r10.ᛸᛲᛵᲁ, new ᲀᛵᛵᛳ(r10, obj, new ᲈᛸᛵᲈ(r12, r2, r10.ᲇᛲᛲᛳ(), f, (ᛴᛸᲁᛴ) r2.ᛴᛱᛲᛵ.ᲁᲈᲁᛶ(obj)), r10.ᛶᛴᛵᲁ.ᛸᛳᛱᛷ, null), null), r13);
    }

    public final Object ᲇᛲᛲᛳ() {
        return this.ᛶᛴᛵᲁ.ᛲᛲᛸᲈ.getValue();
    }

    public final Object ᲈᛵᲇᛶ(Object obj) {
        ᲀᛶᛵᲈ r0 = ᛱᲈᛳᛲ.ᛸᛲᛵᲁ;
        ᛴᛸᲁᛴ r1 = this.ᲇᛸᛵᛶ;
        ᛴᛸᲁᛴ r2 = this.ᛲᛲᛸᲈ;
        boolean zEquals = r2.equals(r1);
        ᛴᛸᲁᛴ r3 = this.ᲁᲈᲁᛶ;
        if (!zEquals || !r3.equals(this.ᛴᛱᛲᛵ)) {
            ᛴᛸᲁᛴ r8 = (ᛴᛸᲁᛴ) r0.ᛴᛱᛲᛵ.ᲁᲈᲁᛶ(obj);
            int i = r8.ᲈᛵᲇᛶ();
            boolean z = false;
            for (int i2 = 0; i2 < i; i2++) {
                if (r8.ᛶᛴᛵᲁ(i2) < r2.ᛶᛴᛵᲁ(i2) || r8.ᛶᛴᛵᲁ(i2) > r3.ᛶᛴᛵᲁ(i2)) {
                    r8.ᲇᛸᛵᛶ(i2, ᛲᛸᛸᛲ.ᲇᛲᛲᛳ(r8.ᛶᛴᛵᲁ(i2), r2.ᛶᛴᛵᲁ(i2), r3.ᛶᛴᛵᲁ(i2)));
                    z = true;
                }
            }
            if (z) {
                return r0.ᛲᛲᛸᲈ.ᲁᲈᲁᛶ(r8);
            }
        }
        return obj;
    }
}
