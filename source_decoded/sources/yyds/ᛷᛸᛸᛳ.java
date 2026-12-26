package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛸᛸᛳ extends ᲈᛶᛱᲁ {
    public final ᛱᲈᲇᛷ ᲀᛵᛵᲁ;

    public ᛷᛸᛸᛳ(ᛱᲈᲇᛷ r1) {
        this.ᲀᛵᛵᲁ = r1;
    }

    @Override // yyds.ᲈᛶᛱᲁ
    public final void ᛶᛲᲁᲀ(Throwable th) {
        ᛱᲈᲀᲈ r2 = this.ᛸᛳᛱᛷ;
        if (r2 == null) {
            r2 = null;
        }
        Object obj = r2.ᲇᛱᲈᛵ();
        boolean z = obj instanceof ᲈᛸᛷᛶ;
        ᛱᲈᲇᛷ r1 = this.ᲀᛵᛵᲁ;
        if (z) {
            r1.ᛷᲈᛸᲀ(new ᛴᲇᛴᛶ(((ᲈᛸᛷᛶ) obj).ᛶᛴᛵᲁ));
        } else {
            r1.ᛷᲈᛸᲀ(ᛵᛳᲁᲈ.ᲇᲀᛴᛸ(obj));
        }
    }

    @Override // yyds.ᲈᛶᛱᲁ
    public final boolean ᲁᲈᛳᛸ() {
        return false;
    }
}
