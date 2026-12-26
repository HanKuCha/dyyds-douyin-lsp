package yyds;

import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᲈᛸᛷ implements Closeable {
    public final ᛳᛲᲈᛸ ᛲᛲᛸᲈ;
    public final ᛸᲈᛸᛷ ᛲᛴᲁᛷ;
    public final ᛵᛳᛴᛳ ᛴᛱᛲᛵ;
    public final long ᛵᛷᛶ;
    public final boolean ᛵᲇᛴᲇ;
    public final ᛸᛴᲇ ᛶᛲᲁᲀ;
    public final ᛱᛳᛸᲈ ᛷᲈᛸᲀ;
    public final int ᛸᛳᛱᛷ;
    public final long ᛸᛳᛶᲁ;
    public final ᛶᛴᛵᛸ ᲀᛵᛵᲁ;
    public final ᛸᲈᛸᛷ ᲁᛱᲇᛳ;
    public final ᲀᲇᲈ ᲁᛵᲀᛵ;
    public final ᛵᲀᛵᲈ ᲁᲈᛳᛸ;
    public final String ᲁᲈᲁᛶ;
    public final ᛸᲈᛸᛷ ᲇᲈᛱᛵ;
    public final ᛷᲇᛷᲈ ᲈᛶᛱᛳ;

    public ᛸᲈᛸᛷ(ᛵᛳᛴᛳ r1, ᛳᛲᲈᛸ r2, String str, int i, ᛶᛴᛵᛸ r5, ᛱᛳᛸᲈ r6, ᛵᲀᛵᲈ r7, ᛸᛴᲇ r8, ᛸᲈᛸᛷ r9, ᛸᲈᛸᛷ r10, ᛸᲈᛸᛷ r11, long j, long j2, ᲀᲇᲈ r16, ᛷᲇᛷᲈ r17) {
        this.ᛴᛱᛲᛵ = r1;
        this.ᛲᛲᛸᲈ = r2;
        this.ᲁᲈᲁᛶ = str;
        this.ᛸᛳᛱᛷ = i;
        this.ᲀᛵᛵᲁ = r5;
        this.ᛷᲈᛸᲀ = r6;
        this.ᲁᲈᛳᛸ = r7;
        this.ᛶᛲᲁᲀ = r8;
        this.ᲁᛱᲇᛳ = r9;
        this.ᛲᛴᲁᛷ = r10;
        this.ᲇᲈᛱᛵ = r11;
        this.ᛵᛷᛶ = j;
        this.ᛸᛳᛶᲁ = j2;
        this.ᲁᛵᲀᛵ = r16;
        this.ᲈᛶᛱᛳ = r17;
        boolean z = false;
        if (200 <= i && i < 300) {
            z = true;
        }
        this.ᛵᲇᛴᲇ = z;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.ᲁᲈᛳᛸ.close();
    }

    public final String toString() {
        return "Response{protocol=" + this.ᛲᛲᛸᲈ + ", code=" + this.ᛸᛳᛱᛷ + ", message=" + this.ᲁᲈᲁᛶ + ", url=" + this.ᛴᛱᛲᛵ.ᛶᛴᛵᲁ + '}';
    }

    public final ᛳᛱᛶ ᲈᛵᲇᛶ() {
        ᛳᛱᛶ r0 = new ᛳᛱᛶ();
        r0.ᲇᛲᛲᛳ = -1;
        r0.ᛲᛲᛸᲈ = ᛵᲀᛵᲈ.ᛴᛱᛲᛵ;
        r0.ᛲᛴᲁᛷ = ᛷᲇᛷᲈ.ᲇᛸᛵᛶ;
        r0.ᛶᛴᛵᲁ = this.ᛴᛱᛲᛵ;
        r0.ᲈᛵᲇᛶ = this.ᛲᛲᛸᲈ;
        r0.ᲇᛲᛲᛳ = this.ᛸᛳᛱᛷ;
        r0.ᛸᛲᛵᲁ = this.ᲁᲈᲁᛶ;
        r0.ᲇᛸᛵᛶ = this.ᲀᛵᛵᲁ;
        r0.ᛴᛱᛲᛵ = ᛸᲁᛴᛵ.ᲁᲈᲁᛶ(this.ᛷᲈᛸᲀ);
        r0.ᛲᛲᛸᲈ = this.ᲁᲈᛳᛸ;
        r0.ᲁᲈᲁᛶ = this.ᛶᛲᲁᲀ;
        r0.ᛸᛳᛱᛷ = this.ᲁᛱᲇᛳ;
        r0.ᲀᛵᛵᲁ = this.ᛲᛴᲁᛷ;
        r0.ᛷᲈᛸᲀ = this.ᲇᲈᛱᛵ;
        r0.ᲁᲈᛳᛸ = this.ᛵᛷᛶ;
        r0.ᛶᛲᲁᲀ = this.ᛸᛳᛶᲁ;
        r0.ᲁᛱᲇᛳ = this.ᲁᛵᲀᛵ;
        r0.ᛲᛴᲁᛷ = this.ᲈᛶᛱᛳ;
        return r0;
    }
}
