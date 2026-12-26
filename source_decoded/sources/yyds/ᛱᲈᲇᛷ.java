package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᲈᲇᛷ extends ᛶᛴᛲᛵ {
    public final ᛶᲈᲈᛴ ᲁᛱᲇᛳ;

    public ᛱᲈᲇᛷ(ᛲᛲᛷ r2, ᛶᲈᲈᛴ r3) {
        super(1, r2);
        this.ᲁᛱᲇᛳ = r3;
    }

    @Override // yyds.ᛶᛴᛲᛵ
    public final Throwable ᛸᛳᛶᲁ(ᛵᛳᛵᛶ r2) {
        Throwable th;
        Object obj = this.ᲁᛱᲇᛳ.ᲇᛱᲈᛵ();
        if (!(obj instanceof ᲁᲇᲇᛶ) || (th = ((ᲁᲇᲇᛶ) obj).ᲇᛲᛲᛳ()) == null) {
            return obj instanceof ᲈᛸᛷᛶ ? ((ᲈᛸᛷᛶ) obj).ᛶᛴᛵᲁ : r2.ᛵᛷᛶ();
        }
        return th;
    }

    @Override // yyds.ᛶᛴᛲᛵ
    public final String ᲇᲀᛴᛸ() {
        return "AwaitContinuation";
    }
}
