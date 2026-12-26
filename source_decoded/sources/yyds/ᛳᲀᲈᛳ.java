package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᲀᲈᛳ extends ᛴᛸᛴᛸ {
    public final Object ᲇᛲᛲᛳ;

    public ᛳᲀᲈᛳ(int i) {
        super(i);
        this.ᲇᛲᛲᛳ = new Object();
    }

    @Override // yyds.ᛴᛸᛴᛸ
    public final Object ᛶᛴᛵᲁ() {
        Object obj;
        synchronized (this.ᲇᛲᛲᛳ) {
            obj = super.ᛶᛴᛵᲁ();
        }
        return obj;
    }

    @Override // yyds.ᛴᛸᛴᛸ
    public final boolean ᲇᛲᛲᛳ(Object obj) {
        boolean z;
        synchronized (this.ᲇᛲᛲᛳ) {
            z = super.ᲇᛲᛲᛳ(obj);
        }
        return z;
    }
}
