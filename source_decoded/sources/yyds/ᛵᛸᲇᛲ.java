package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛸᲇᛲ extends ᲁᛱᛷᛸ {
    public final /* synthetic */ ᲇᲀᛶᲇ ᛴᛱᛲᛵ;
    public final /* synthetic */ ᛴᲁᛵᛱ ᲇᛸᛵᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛵᛸᲇᛲ(String str, ᛴᲁᛵᛱ r2, ᲇᲀᛶᲇ r3) {
        super(str, true);
        this.ᲇᛸᛵᛶ = r2;
        this.ᛴᛱᛲᛵ = r3;
    }

    @Override // yyds.ᲁᛱᛷᛸ
    public final long ᛶᛴᛵᲁ() throws InterruptedException {
        ᛴᲀ r1;
        ᛴᲁᛵᛱ r0 = this.ᲇᛸᛵᛶ;
        try {
            r1 = r0.ᛲᛲᛸᲈ();
        } catch (Throwable th) {
            r1 = new ᛴᲀ(r0, null, th, 2);
        }
        ᲇᲀᛶᲇ r5 = this.ᛴᛱᛲᛵ;
        if (!r5.ᛸᛳᛱᛷ.contains(r0)) {
            return -1L;
        }
        r5.ᲀᛵᛵᲁ.put(r1);
        return -1L;
    }
}
