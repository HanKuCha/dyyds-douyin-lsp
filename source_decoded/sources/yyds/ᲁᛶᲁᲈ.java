package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛶᲁᲈ extends ᲈᛶᛱᲁ implements ᲈᛵᛸᲈ {
    public final ᛱᲈᲀᲈ ᲀᛵᛵᲁ;

    public ᲁᛶᲁᲈ(ᛱᲈᲀᲈ r1) {
        this.ᲀᛵᛵᲁ = r1;
    }

    @Override // yyds.ᲈᛵᛸᲈ
    public final ᛵᛳᛵᛶ getParent() {
        ᛱᲈᲀᲈ r0 = this.ᛸᛳᛱᛷ;
        if (r0 != null) {
            return r0;
        }
        return null;
    }

    @Override // yyds.ᲈᛶᛱᲁ
    public final void ᛶᛲᲁᲀ(Throwable th) {
        ᛱᲈᲀᲈ r1 = this.ᛸᛳᛱᛷ;
        if (r1 == null) {
            r1 = null;
        }
        this.ᲀᛵᛵᲁ.ᲈᛴᛱᲇ(r1);
    }

    @Override // yyds.ᲈᛶᛱᲁ
    public final boolean ᲁᲈᛳᛸ() {
        return true;
    }

    @Override // yyds.ᲈᛵᛸᲈ
    public final boolean ᲇᛲᛲᛳ(Throwable th) {
        ᛱᲈᲀᲈ r0 = this.ᛸᛳᛱᛷ;
        if (r0 == null) {
            r0 = null;
        }
        return r0.ᛱᛸᛷᛸ(th);
    }
}
