package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛸᛲᛳ extends ᲈᛶᛱᲁ {
    public static final /* synthetic */ long ᛷᲈᛸᲀ = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.objectFieldOffset(ᛵᛸᛲᛳ.class.getDeclaredField("_invoked$volatile"));
    private volatile /* synthetic */ int _invoked$volatile = 0;
    public final ᛶᛲᲈᲈ ᲀᛵᛵᲁ;

    public ᛵᛸᛲᛳ(ᛶᛲᲈᲈ r1) {
        this.ᲀᛵᛵᲁ = r1;
    }

    @Override // yyds.ᲈᛶᛱᲁ
    public final void ᛶᛲᲁᲀ(Throwable th) {
        if (ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.compareAndSwapInt(this, ᛷᲈᛸᲀ, 0, 1)) {
            this.ᲀᛵᛵᲁ.ᲁᲈᲁᛶ(th);
        }
    }

    @Override // yyds.ᲈᛶᛱᲁ
    public final boolean ᲁᲈᛳᛸ() {
        return true;
    }
}
