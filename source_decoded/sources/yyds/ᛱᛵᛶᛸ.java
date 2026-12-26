package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛵᛶᛸ extends ᲁᛱᛵᲁ implements ᛶᲀᛲᛶ {
    public ᛸᲈᛲᛶ ᲈᛶᛱᛳ;

    @Override // yyds.ᛶᲀᛲᛶ
    public final ᛸᛳᛸᛷ ᲇᛸᛵᛶ(ᛶᛷᛶᲁ r9, ᛲᲈᲀᲇ r10, long j) {
        ᛸᲈᛲᛶ r0 = this.ᲈᛶᛱᛳ;
        ᲀᲈᲈᲁ layoutDirection = r9.getLayoutDirection();
        ᲀᲈᲈᲁ r2 = ᲀᲈᲈᲁ.ᛴᛱᛲᛵ;
        float f = layoutDirection == r2 ? r0.ᛶᛴᛵᲁ : r0.ᲇᛲᛲᛳ;
        ᛸᲈᛲᛶ r1 = this.ᲈᛶᛱᛳ;
        float f2 = r1.ᲈᛵᲇᛶ;
        float f3 = r9.getLayoutDirection() == r2 ? r1.ᲇᛲᛲᛳ : r1.ᛶᛴᛵᲁ;
        float f4 = this.ᲈᛶᛱᛳ.ᛸᛲᛵᲁ;
        if (!((ᛴᛶᛵᛲ.ᛶᛴᛵᲁ(f, 0.0f) >= 0) & (ᛴᛶᛵᛲ.ᛶᛴᛵᲁ(f2, 0.0f) >= 0) & (ᛴᛶᛵᛲ.ᛶᛴᛵᲁ(f3, 0.0f) >= 0) & (ᛴᛶᛵᛲ.ᛶᛴᛵᲁ(f4, 0.0f) >= 0))) {
            ᛲᛱᛴᛵ.ᛶᛴᛵᲁ("Padding must be non-negative");
        }
        int i = r9.ᛲᲀᛳᛶ(f);
        int i2 = r9.ᛲᲀᛳᛶ(f3) + i;
        int i3 = r9.ᛲᲀᛳᛶ(f2);
        int i4 = r9.ᛲᲀᛳᛶ(f4) + i3;
        ᛳᛱ r11 = r10.ᲇᛸᛵᛶ(ᛴᛸᛶᛶ.ᲁᲈᲁᛶ(-i2, -i4, j));
        return r9.ᲀᛱᛶ(ᛴᛸᛶᛶ.ᛴᛱᛲᛵ(r11.ᛴᛱᛲᛵ + i2, j), ᛴᛸᛶᛶ.ᲇᛸᛵᛶ(r11.ᛲᛲᛸᲈ + i4, j), ᛶᲇᛵᲈ.ᛴᛱᛲᛵ, new ᛳᲈᲁᛳ(r11, i, i3, (byte) 1));
    }
}
