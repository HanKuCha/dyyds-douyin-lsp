package yyds;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛸᲇᲇ {
    public static final ThreadLocal ᛸᛲᛵᲁ = new ThreadLocal();
    public final int ᛶᛴᛵᲁ;
    public volatile int ᲇᛲᛲᛳ = 0;
    public final ᛶᛴᛲᲀ ᲈᛵᲇᛶ;

    public ᛵᛸᲇᲇ(ᛶᛴᛲᲀ r2, int i) {
        this.ᲈᛵᲇᛶ = r2;
        this.ᛶᛴᛵᲁ = i;
    }

    public final String toString() {
        int i;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        ᛵᲁᲀᲇ r1 = ᲈᛵᲇᛶ();
        int i2 = r1.ᛶᛴᛵᲁ(4);
        sb.append(Integer.toHexString(i2 != 0 ? ((ByteBuffer) r1.ᛸᛳᛱᛷ).getInt(i2 + r1.ᛴᛱᛲᛵ) : 0));
        sb.append(", codepoints:");
        ᛵᲁᲀᲇ r2 = ᲈᛵᲇᛶ();
        int i3 = r2.ᛶᛴᛵᲁ(16);
        if (i3 != 0) {
            int i4 = i3 + r2.ᛴᛱᛲᛵ;
            i = ((ByteBuffer) r2.ᛸᛳᛱᛷ).getInt(((ByteBuffer) r2.ᛸᛳᛱᛷ).getInt(i4) + i4);
        } else {
            i = 0;
        }
        for (int i5 = 0; i5 < i; i5++) {
            sb.append(Integer.toHexString(ᛶᛴᛵᲁ(i5)));
            sb.append(" ");
        }
        return sb.toString();
    }

    public final int ᛶᛴᛵᲁ(int i) {
        ᛵᲁᲀᲇ r2 = ᲈᛵᲇᛶ();
        int i2 = r2.ᛶᛴᛵᲁ(16);
        if (i2 == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = (ByteBuffer) r2.ᛸᛳᛱᛷ;
        int i3 = i2 + r2.ᛴᛱᛲᛵ;
        return byteBuffer.getInt(byteBuffer.getInt(i3) + i3 + 4 + (i << 2));
    }

    public final ᛵᲁᲀᲇ ᲈᛵᲇᛶ() {
        ThreadLocal threadLocal = ᛸᛲᛵᲁ;
        ᛵᲁᲀᲇ r1 = (ᛵᲁᲀᲇ) threadLocal.get();
        if (r1 == null) {
            r1 = new ᛵᲁᲀᲇ();
            threadLocal.set(r1);
        }
        ᛸᛳᛸᲀ r0 = (ᛸᛳᛸᲀ) this.ᲈᛵᲇᛶ.ᛲᛲᛸᲈ;
        int i = r0.ᛶᛴᛵᲁ(6);
        if (i != 0) {
            int i2 = i + r0.ᛴᛱᛲᛵ;
            int i3 = ((ByteBuffer) r0.ᛸᛳᛱᛷ).getInt(i2) + i2 + 4 + (this.ᛶᛴᛵᲁ << 2);
            int i4 = ((ByteBuffer) r0.ᛸᛳᛱᛷ).getInt(i3) + i3;
            ByteBuffer byteBuffer = (ByteBuffer) r0.ᛸᛳᛱᛷ;
            r1.ᛸᛳᛱᛷ = byteBuffer;
            if (byteBuffer != null) {
                r1.ᛴᛱᛲᛵ = i4;
                int i5 = i4 - byteBuffer.getInt(i4);
                r1.ᛲᛲᛸᲈ = i5;
                r1.ᲁᲈᲁᛶ = ((ByteBuffer) r1.ᛸᛳᛱᛷ).getShort(i5);
                return r1;
            }
            r1.ᛴᛱᛲᛵ = 0;
            r1.ᛲᛲᛸᲈ = 0;
            r1.ᲁᲈᲁᛶ = 0;
        }
        return r1;
    }
}
