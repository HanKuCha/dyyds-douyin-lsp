package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛳᛳᛶ {
    public final boolean ᛶᛴᛵᲁ;
    public final ᲈᲈᛷᛱ ᛸᛲᛵᲁ;
    public final ᛱᲁᲀᛵ ᲇᛲᛲᛳ;
    public final ᛱᲁᲀᛵ ᲈᛵᲇᛶ;
    public static final ᛱᛳᛳᛶ ᲇᛸᛵᛶ = new ᛱᛳᛳᛶ(0);
    public static final ᛱᛳᛳᛶ ᛴᛱᛲᛵ = new ᛱᛳᛳᛶ(2);

    public ᛱᛳᛳᛶ(int i) {
        ᲀᛷᲇᛵ r0 = ᛶᛸᛵᛶ.ᲈᛵᲇᛶ;
        boolean z = (i & 2) == 0;
        this.ᛶᛴᛵᲁ = false;
        this.ᲇᛲᛲᛳ = r0;
        this.ᲈᛵᲇᛶ = r0;
        if (z) {
            this.ᛸᛲᛵᲁ = ᛶᛸᛵᛶ.ᛸᛲᛵᲁ;
        } else {
            this.ᛸᛲᛵᲁ = ᛶᛸᛵᛶ.ᲇᛲᛲᛳ;
        }
    }

    public final void ᛶᛴᛵᲁ(String str, StringBuilder sb) {
        if (!this.ᲇᛲᛲᛳ.ᛸᛳᛱᛷ(str)) {
            sb.append((CharSequence) str);
            return;
        }
        sb.append('\"');
        ᛱᛳᛳᛶ r1 = ᛱᛸᛸ.ᛶᛴᛵᲁ;
        if (str != null) {
            this.ᛸᛲᛵᲁ.ᲀᛵᛵᲁ(str, sb);
        }
        sb.append('\"');
    }
}
