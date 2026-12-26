package yyds;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛴᛷ implements ᛳᛵᛳᲁ {
    public final ᲁᛴᛸᛳ ᛲᛲᛸᲈ;
    public byte ᛴᛱᛲᛵ;
    public final ᛵᛶᛵᲁ ᛸᛳᛱᛷ;
    public final CRC32 ᲀᛵᛵᲁ;
    public final Inflater ᲁᲈᲁᛶ;

    public ᛴᛴᛷ(ᲁᛱᲁᛴ r3) {
        ᲁᛴᛸᛳ r0 = new ᲁᛴᛸᛳ(r3);
        this.ᛲᛲᛸᲈ = r0;
        Inflater inflater = new Inflater(true);
        this.ᲁᲈᲁᛶ = inflater;
        this.ᛸᛳᛱᛷ = new ᛵᛶᛵᲁ(r0, inflater);
        this.ᲀᛵᛵᲁ = new CRC32();
    }

    public static void ᲈᛵᲇᛶ(String str, int i, int i2) throws IOException {
        if (i2 == i) {
            return;
        }
        throw new IOException(str + ": actual 0x" + ᛷᛶᲈᛳ.ᛸᛲᛱᲀ(ᲁᛲᲇᛳ.ᲇᛵᲀᛷ(i2)) + " != expected 0x" + ᛷᛶᲈᛳ.ᛸᛲᛱᲀ(ᲁᛲᲇᛳ.ᲇᛵᲀᛷ(i)));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.ᛸᛳᛱᛷ.close();
    }

    @Override // yyds.ᛳᛵᛳᲁ
    public final ᛳᲀᲁᛲ ᛶᛴᛵᲁ() {
        return this.ᛲᛲᛸᲈ.ᛴᛱᛲᛵ.ᛶᛴᛵᲁ();
    }

    public final void ᲇᛲᛲᛳ(ᲀᛷᛴᛴ r5, long j, long j2) {
        ᛶᛳᲁ r6 = r5.ᛴᛱᛲᛵ;
        while (true) {
            long j3 = r6.ᲇᛲᛲᛳ - r6.ᲈᛵᲇᛶ;
            if (j < j3) {
                break;
            }
            j -= j3;
            r6 = r6.ᛴᛱᛲᛵ;
        }
        while (j2 > 0) {
            int i = (int) (((long) r6.ᲈᛵᲇᛶ) + j);
            int iMin = (int) Math.min(r6.ᲇᛲᛲᛳ - i, j2);
            this.ᲀᛵᛵᲁ.update(r6.ᛶᛴᛵᲁ, i, iMin);
            j2 -= (long) iMin;
            r6 = r6.ᛴᛱᛲᛵ;
            j = 0;
        }
    }

    @Override // yyds.ᛳᛵᛳᲁ
    public final long ᲈᛶᛱᛳ(long j, ᲀᛷᛴᛴ r23) throws IOException {
        long j2;
        long j3;
        ᲀᛷᛴᛴ r1;
        ᛴᛴᛷ r0 = this;
        ᲁᛴᛸᛳ r7 = r0.ᛲᛲᛸᲈ;
        ᲀᛷᛴᛴ r2 = r7.ᛲᛲᛸᲈ;
        byte b = r0.ᛴᛱᛲᛵ;
        CRC32 crc32 = r0.ᲀᛵᛵᲁ;
        if (b == 0) {
            r7.ᲇᲈᛱᛵ(10L);
            byte b2 = r2.ᲇᛲᛲᛳ(3L);
            boolean z = ((b2 >> 1) & 1) == 1;
            if (z) {
                r0.ᲇᛲᛲᛳ(r2, 0L, 10L);
            }
            ᲈᛵᲇᛶ("ID1ID2", 8075, r7.ᲁᛱᲇᛳ());
            r7.ᛵᛷᛶ(8L);
            if (((b2 >> 2) & 1) == 1) {
                r7.ᲇᲈᛱᛵ(2L);
                if (z) {
                    j2 = -1;
                    j3 = 2;
                    ᲇᛲᛲᛳ(r2, 0L, 2L);
                } else {
                    j3 = 2;
                    j2 = -1;
                }
                short s = r2.ᲇᲈᛱᛵ();
                long j4 = ((short) (((s & 65280) >>> 8) | ((s & 255) << 8))) & 65535;
                r7.ᲇᲈᛱᛵ(j4);
                if (z) {
                    ᲇᛲᛲᛳ(r2, 0L, j4);
                }
                r7.ᛵᛷᛶ(j4);
            } else {
                j3 = 2;
                j2 = -1;
            }
            if (((b2 >> 3) & 1) == 1) {
                long j5 = r7.ᲇᛲᛲᛳ((byte) 0, 0L, Long.MAX_VALUE);
                if (j5 == j2) {
                    throw new EOFException();
                }
                if (z) {
                    ᲇᛲᛲᛳ(r2, 0L, j5 + 1);
                }
                r7.ᛵᛷᛶ(j5 + 1);
            }
            if (((b2 >> 4) & 1) == 1) {
                long j6 = r7.ᲇᛲᛲᛳ((byte) 0, 0L, Long.MAX_VALUE);
                if (j6 == j2) {
                    throw new EOFException();
                }
                if (z) {
                    r0 = this;
                    r1 = r2;
                    r0.ᲇᛲᛲᛳ(r1, 0L, j6 + 1);
                } else {
                    r0 = this;
                    r1 = r2;
                }
                r7.ᛵᛷᛶ(j6 + 1);
            } else {
                r0 = this;
                r1 = r2;
            }
            if (z) {
                r7.ᲇᲈᛱᛵ(j3);
                short s2 = r1.ᲇᲈᛱᛵ();
                ᲈᛵᲇᛶ("FHCRC", (short) (((65280 & s2) >>> 8) | ((s2 & 255) << 8)), (short) crc32.getValue());
                crc32.reset();
            }
            r0.ᛴᛱᛲᛵ = (byte) 1;
            b = 1;
        } else {
            j2 = -1;
        }
        if (b == 1) {
            long j7 = r23.ᛲᛲᛸᲈ;
            long j8 = r0.ᛸᛳᛱᛷ.ᲈᛶᛱᛳ(8192L, r23);
            if (j8 != j2) {
                r0.ᲇᛲᛲᛳ(r23, j7, j8);
                return j8;
            }
            r0.ᛴᛱᛲᛵ = (byte) 2;
            b = 2;
        }
        if (b == 2) {
            ᲈᛵᲇᛶ("CRC", r7.ᲀᛵᛵᲁ(), (int) crc32.getValue());
            ᲈᛵᲇᛶ("ISIZE", r7.ᲀᛵᛵᲁ(), (int) r0.ᲁᲈᲁᛶ.getBytesWritten());
            r0.ᛴᛱᛲᛵ = (byte) 3;
            if (!r7.ᲈᛵᲇᛶ()) {
                ᛶᲀᲁᛲ.ᲀᛵᛵᲁ("gzip finished without exhausting source");
                return 0L;
            }
        }
        return j2;
    }
}
