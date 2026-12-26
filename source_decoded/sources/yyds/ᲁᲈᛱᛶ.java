package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᲈᛱᛶ extends ᲁᛱᛵᲁ implements ᛷᛵᲇᲈ {
    public boolean ᛵᲇᛴᲇ;
    public boolean ᛸᛴᲈᛳ;
    public boolean ᲈᛴᛱᲇ;
    public final ᛶᛵᲁᛵ ᲈᛶᛱᛳ;

    public ᲁᲈᛱᛶ(ᛶᛵᲁᛵ r1) {
        this.ᲈᛶᛱᛳ = r1;
    }

    @Override // yyds.ᲁᛱᛵᲁ
    public final void ᛶᛵᛵᛷ() {
        ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᛸᛲᛱᲀ(), new ᛸᲁᛴᲇ(this, null, (byte) 2));
    }

    @Override // yyds.ᛷᛵᲇᲈ
    public final void ᲇᛳᛸᛱ(ᛸᛸᛲᛳ r11) {
        r11.ᛶᛴᛵᲁ();
        ᲀᛷᛶᛲ r2 = r11.ᛴᛱᛲᛵ;
        if (this.ᛵᲇᛴᲇ) {
            ᛲᲁᛷᛷ.ᛵᛷᛶ(r11, ᲀᛷᛳᲇ.ᲈᛵᲇᛶ(ᲀᛷᛳᲇ.ᲈᛵᲇᛶ, 0.3f), 0L, r2.ᛸᛲᛵᲁ(), 0.0f, null, 122);
        } else if (this.ᛸᛴᲈᛳ || this.ᲈᛴᛱᲇ) {
            ᛲᲁᛷᛷ.ᛵᛷᛶ(r11, ᲀᛷᛳᲇ.ᲈᛵᲇᛶ(ᲀᛷᛳᲇ.ᲈᛵᲇᛶ, 0.1f), 0L, r2.ᛸᛲᛵᲁ(), 0.0f, null, 122);
        }
    }
}
