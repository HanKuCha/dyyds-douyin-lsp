package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛱᛱᛴ extends ᲁᛸᛸᲀ implements Runnable {
    public final long ᲀᛵᛵᲁ;

    public ᲈᛱᛱᛴ(long j, ᲀᛶᛲᲀ r4) {
        super(r4, r4.ᛶᛴᛵᲁ());
        this.ᲀᛵᛵᲁ = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ᛱᲈᛳᛲ.ᲁᛱᲇᛳ(this.ᲁᲈᲁᛶ);
        ᲈᛴᛱᲇ(new ᛲᛲᛸᛱ("Timed out waiting for " + this.ᲀᛵᛵᲁ + " ms", this));
    }

    @Override // yyds.ᲇᛳᛸᛱ, yyds.ᛱᲈᲀᲈ
    public final String ᲀᛱᛶ() {
        StringBuilder sb = new StringBuilder(super.ᲀᛱᛶ());
        sb.append("(timeMillis=");
        return ᲁᛸᛵᛴ.ᛸᛳᛱᛷ(sb, this.ᲀᛵᛵᲁ, ')');
    }
}
