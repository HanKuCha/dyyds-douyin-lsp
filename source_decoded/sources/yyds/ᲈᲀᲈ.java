package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᲀᲈ extends ᛲᛶᛴᲇ {
    public static final ᲈᛲᛶᛱ ᛸᛲᛵᲁ = ᛸᛵᛱᛶ.ᲈᛵᲇᛶ(ᲈᲀᲈ.class);
    public final ᛸᛶᲁᛲ ᛶᛴᛵᲁ;
    public final ᛸᛶᲁᛲ ᲇᛲᛲᛳ;
    public final ᛵᛲᲇᲁ ᲈᛵᲇᛶ;

    public ᲈᲀᲈ(ᛸᛶᲁᛲ r1, ᛵᛲᲇᲁ r2, ᛸᛶᲁᛲ r3) {
        this.ᛶᛴᛵᲁ = r1;
        this.ᲈᛵᲇᛶ = r2;
        this.ᲇᛲᛲᛳ = r3;
        ᛸᛲᛵᲁ.ᲁᲈᲁᛶ(toString());
    }

    public final String toString() {
        ᛵᛲᲇᲁ r0 = this.ᲈᛵᲇᛶ;
        ᛵᛲᲇᲁ r1 = ᛵᛲᲇᲁ.ᛵᲇᛴᲇ;
        ᛸᛶᲁᛲ r2 = this.ᛶᛴᛵᲁ;
        if (r0 == r1) {
            return r2.toString();
        }
        return r2.toString() + " " + r0.ᛴᛱᛲᛵ + " " + this.ᲇᛲᛲᛳ.toString();
    }

    @Override // yyds.ᛶᲈᛷᛴ
    public final boolean ᛶᛴᛵᲁ(ᲈᛱᛶ r4) {
        ᛸᛶᲁᛲ r0 = this.ᛶᛴᛵᲁ;
        r0.getClass();
        if (r0 instanceof ᲀᛶᛱᛶ) {
            r0 = r0.ᛴᛱᛲᛵ().ᛷᲈᛸᲀ(r4);
        }
        ᛸᛶᲁᛲ r1 = this.ᲇᛲᛲᛳ;
        r1.getClass();
        if (r1 instanceof ᲀᛶᛱᛶ) {
            r1 = r1.ᛴᛱᛲᛵ().ᛷᲈᛸᲀ(r4);
        }
        ᲈᛱᛵᲀ r3 = (ᲈᛱᛵᲀ) ᲀᲈᲀᛴ.ᛶᛴᛵᲁ.get(this.ᲈᛵᲇᛶ);
        if (r3 != null) {
            return r3.ᛶᛴᛵᲁ(r0, r1, r4);
        }
        return false;
    }
}
