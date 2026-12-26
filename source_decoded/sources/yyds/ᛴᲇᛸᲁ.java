package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᲇᛸᲁ extends ᛷᲈᛱᲇ {
    public final String ᛲᛲᛸᲈ;
    public ᛷᲈᛱᲇ ᛴᛱᛲᛵ = this;

    public ᛴᲇᛸᲁ(char c) {
        this.ᛲᛲᛸᲈ = Character.toString(c);
    }

    @Override // yyds.ᛷᲈᛱᲇ
    public final boolean ᛲᛲᛸᲈ() {
        return true;
    }

    @Override // yyds.ᛷᲈᛱᲇ
    public final void ᛶᛴᛵᲁ(String str, ᲈᲇᲁᛴ r3, Object obj, ᛱᛵᛵᛵ r5) {
        boolean z = ᲇᛸᛵᛶ();
        String str2 = this.ᛲᛲᛸᲈ;
        if (z) {
            r5.ᛶᛴᛵᲁ(str2, ᲈᲇᲁᛴ.ᛲᛲᛸᲈ, obj);
        } else {
            ᛸᛳᛱᛷ().ᛶᛴᛵᲁ(str2, r3, obj, r5);
        }
    }

    @Override // yyds.ᛷᲈᛱᲇ
    public final String ᲈᛵᲇᛶ() {
        return this.ᛲᛲᛸᲈ;
    }
}
