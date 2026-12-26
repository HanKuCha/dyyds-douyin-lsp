package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛸᲁᛲ extends ᛵᲀᛵᲈ {
    public final String ᛲᛲᛸᲈ;
    public final ᲁᛴᛸᛳ ᛸᛳᛱᛷ;
    public final long ᲁᲈᲁᛶ;

    public ᲀᛸᲁᛲ(String str, long j, ᲁᛴᛸᛳ r4) {
        this.ᛲᛲᛸᲈ = str;
        this.ᲁᲈᲁᛶ = j;
        this.ᛸᛳᛱᛷ = r4;
    }

    @Override // yyds.ᛵᲀᛵᲈ
    public final ᛱᛷᲀᲇ ᛸᛲᛵᲁ() {
        String str = this.ᛲᛲᛸᲈ;
        if (str != null) {
            ᛵᛶᛱᛱ r1 = ᛱᛷᲀᲇ.ᲇᛲᛲᛳ;
            try {
                return ᛴᛵᲈᛷ.ᛲᛲᛸᲈ(str);
            } catch (IllegalArgumentException unused) {
            }
        }
        return null;
    }

    @Override // yyds.ᛵᲀᛵᲈ
    public final long ᲇᛲᛲᛳ() {
        return this.ᲁᲈᲁᛶ;
    }

    @Override // yyds.ᛵᲀᛵᲈ
    public final ᲁᛱᲁᛴ ᲇᛸᛵᛶ() {
        return this.ᛸᛳᛱᛷ;
    }
}
