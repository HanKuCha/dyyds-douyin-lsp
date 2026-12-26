package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᲇᛱ extends ᲇᛴᛸᛲ {
    public final /* synthetic */ ᛵᛵᛱᲁ ᛸᛳᛱᛷ;
    public final ᛶᛴᛲᛵ ᲁᲈᲁᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᲁᲇᛱ(ᛵᛵᛱᲁ r1, long j, ᛶᛴᛲᛵ r4) {
        super(j);
        this.ᛸᛳᛱᛷ = r1;
        this.ᲁᲈᲁᛶ = r4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.ᲁᲈᲁᛶ.ᲀᲈᛳᲁ(this.ᛸᛳᛱᛷ);
    }

    @Override // yyds.ᲇᛴᛸᛲ
    public final String toString() {
        return super.toString() + this.ᲁᲈᲁᛶ;
    }
}
