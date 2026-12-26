package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛲᛶᛶ implements ᛵᲁᛴᛱ {
    public final ᲇᛳᲈᛵ[] ᛶᛴᛵᲁ;

    public ᛳᛲᛶᛶ(ᲇᛳᲈᛵ[] r1) {
        this.ᛶᛴᛵᲁ = r1;
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.ᛶᛴᛵᲁ + ']';
    }

    @Override // yyds.ᛵᲁᛴᛱ
    public final void ᛶᛴᛵᲁ(Throwable th) {
        ᲈᛵᲇᛶ();
    }

    public final void ᲈᛵᲇᛶ() {
        for (ᲇᛳᲈᛵ r0 : this.ᛶᛴᛵᲁ) {
            ᛳᛸᲈᛴ r2 = r0.ᛷᲈᛸᲀ;
            if (r2 == null) {
                r2 = null;
            }
            r2.ᛶᛴᛵᲁ();
        }
    }
}
