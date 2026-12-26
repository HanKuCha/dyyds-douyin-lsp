package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛵᛷᛲ implements ᛱᲀᛴᛵ {
    public ᛸᲇᛷᛶ ᛶᛴᛵᲁ;
    public final ᛳᛷᲀᛴ ᲇᛲᛲᛳ = ᛳᛲᛵᲁ.ᲈᛶᛱᛳ(Boolean.FALSE);
    public ᛳᛷᲀᛴ ᲈᛵᲇᛶ;

    public final long ᛶᛴᛵᲁ() {
        ᛳᛷᲀᛴ r0 = this.ᲈᛵᲇᛶ;
        if (r0 == null) {
            ᛸᲇᛷᛶ r1 = this.ᛶᛴᛵᲁ;
            r0 = ᛳᛲᛵᲁ.ᲈᛶᛱᛳ(r1 != null ? (ᛵᛳᲁ) r1.ᲈᛵᲇᛶ() : ᛵᛳᲁ.ᲇᛲᛲᛳ);
            this.ᲈᛵᲇᛶ = r0;
            this.ᛶᛴᛵᲁ = null;
        }
        return ((ᛵᛳᲁ) r0.getValue()).ᲈᛵᲇᛶ;
    }
}
