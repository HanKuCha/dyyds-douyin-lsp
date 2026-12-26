package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᲈᲇᛷ implements ᛷᲇᛸᛸ {
    public final ᛳᛷᲀᛴ ᛲᛲᛸᲈ;
    public final ᲀᛶᛵᲈ ᛴᛱᛲᛵ;
    public boolean ᛷᲈᛸᲀ;
    public long ᛸᛳᛱᛷ;
    public long ᲀᛵᛵᲁ;
    public ᛴᛸᲁᛴ ᲁᲈᲁᛶ;

    public ᛲᲈᲇᛷ(ᲀᛶᛵᲈ r2, Object obj, ᛴᛸᲁᛴ r4, long j, long j2, boolean z) {
        ᛴᛸᲁᛴ r3;
        this.ᛴᛱᛲᛵ = r2;
        this.ᛲᛲᛸᲈ = ᛳᛲᛵᲁ.ᲈᛶᛱᛳ(obj);
        if (r4 != null) {
            r3 = ᛳᛱᛶᛸ.ᲁᲈᲁᛶ(r4);
        } else {
            r3 = (ᛴᛸᲁᛴ) r2.ᛴᛱᛲᛵ.ᲁᲈᲁᛶ(obj);
            r3.ᛸᛲᛵᲁ();
        }
        this.ᲁᲈᲁᛶ = r3;
        this.ᛸᛳᛱᛷ = j;
        this.ᲀᛵᛵᲁ = j2;
        this.ᛷᲈᛸᲀ = z;
    }

    @Override // yyds.ᛷᲇᛸᛸ
    public final Object getValue() {
        return this.ᛲᛲᛸᲈ.getValue();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AnimationState(value=");
        sb.append(this.ᛲᛲᛸᲈ.getValue());
        sb.append(", velocity=");
        sb.append(this.ᛴᛱᛲᛵ.ᛲᛲᛸᲈ.ᲁᲈᲁᛶ(this.ᲁᲈᲁᛶ));
        sb.append(", isRunning=");
        sb.append(this.ᛷᲈᛸᲀ);
        sb.append(", lastFrameTimeNanos=");
        sb.append(this.ᛸᛳᛱᛷ);
        sb.append(", finishedTimeNanos=");
        return ᲁᛸᛵᛴ.ᛸᛳᛱᛷ(sb, this.ᲀᛵᛵᲁ, ')');
    }

    public /* synthetic */ ᛲᲈᲇᛷ(Float f, ᛴᛸᲁᛴ r11, int i) {
        this(ᛱᲈᛳᛲ.ᛸᛲᛵᲁ, f, (i & 4) != 0 ? null : r11, Long.MIN_VALUE, Long.MIN_VALUE, false);
    }
}
