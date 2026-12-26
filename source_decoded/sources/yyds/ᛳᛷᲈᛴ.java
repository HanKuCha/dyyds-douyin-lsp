package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛷᲈᛴ {
    public final long ᛲᛲᛸᲈ;
    public final long ᛴᛱᛲᛵ;
    public final long ᛶᛴᛵᲁ;
    public final boolean ᛸᛲᛵᲁ;
    public boolean ᛸᛳᛱᛷ;
    public final boolean ᲁᲈᲁᛶ;
    public final long ᲇᛲᛲᛳ;
    public final float ᲇᛸᛵᛶ;
    public final long ᲈᛵᲇᛶ;

    public ᛳᛷᲈᛴ(long j, long j2, long j3, boolean z, float f, long j4, long j5, boolean z2) {
        this.ᛶᛴᛵᲁ = j;
        this.ᲈᛵᲇᛶ = j2;
        this.ᲇᛲᛲᛳ = j3;
        this.ᛸᛲᛵᲁ = z;
        this.ᲇᛸᛵᛶ = f;
        this.ᛴᛱᛲᛵ = j4;
        this.ᛲᛲᛸᲈ = j5;
        this.ᲁᲈᲁᛶ = z2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("IndirectPointerInputChange(id=");
        sb.append((Object) ᛶᛸᛵᛶ.ᛵᛱᛲᛴ(this.ᛶᛴᛵᲁ));
        sb.append(", uptimeMillis=");
        sb.append(this.ᲈᛵᲇᛶ);
        sb.append(", position=");
        sb.append((Object) ᛳᛵᛸᛲ.ᛴᛱᛲᛵ(this.ᲇᛲᛲᛳ));
        sb.append(", pressed=");
        sb.append(this.ᛸᛲᛵᲁ);
        sb.append(", pressure=");
        sb.append(this.ᲇᛸᛵᛶ);
        sb.append(", previousUptimeMillis=");
        sb.append(this.ᛴᛱᛲᛵ);
        sb.append(", previousPosition=");
        sb.append((Object) ᛳᛵᛸᛲ.ᛴᛱᛲᛵ(this.ᛲᛲᛸᲈ));
        sb.append(", previousPressed=");
        sb.append(this.ᲁᲈᲁᛶ);
        sb.append(", isConsumed=");
        return ᲁᛸᛵᛴ.ᛷᲈᛸᲀ(sb, this.ᛸᛳᛱᛷ, ')');
    }
}
