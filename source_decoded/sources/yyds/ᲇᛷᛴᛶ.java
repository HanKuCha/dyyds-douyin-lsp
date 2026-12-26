package yyds;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛷᛴᛶ extends InputStream {
    public final /* synthetic */ ᲁᛱᲁᛴ ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᲇᛷᛴᛶ(ᲁᛱᲁᛴ r1, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = r1;
    }

    private final void ᲈᛵᲇᛶ() {
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        byte b = this.ᛴᛱᛲᛵ;
        ᲁᛱᲁᛴ r5 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return (int) Math.min(((ᲀᛷᛴᛴ) r5).ᛲᛲᛸᲈ, 2147483647L);
            default:
                ᲁᛴᛸᛳ r6 = (ᲁᛴᛸᛳ) r5;
                if (!r6.ᲁᲈᲁᛶ) {
                    return (int) Math.min(r6.ᛲᛲᛸᲈ.ᛲᛲᛸᲈ, 2147483647L);
                }
                ᛶᲀᲁᛲ.ᲀᛵᛵᲁ("closed");
                return 0;
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                break;
            default:
                ((ᲁᛴᛸᛳ) this.ᛲᛲᛸᲈ).close();
                break;
        }
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        byte b = this.ᛴᛱᛲᛵ;
        ᲁᛱᲁᛴ r6 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲀᛷᛴᛴ r7 = (ᲀᛷᛴᛴ) r6;
                if (r7.ᛲᛲᛸᲈ > 0) {
                    return r7.ᲇᛸᛵᛶ() & 255;
                }
                return -1;
            default:
                ᲁᛴᛸᛳ r8 = (ᲁᛴᛸᛳ) r6;
                ᲀᛷᛴᛴ r0 = r8.ᛲᛲᛸᲈ;
                if (r8.ᲁᲈᲁᛶ) {
                    ᛶᲀᲁᛲ.ᲀᛵᛵᲁ("closed");
                    return 0;
                }
                if (r0.ᛲᛲᛸᲈ == 0 && r8.ᛴᛱᛲᛵ.ᲈᛶᛱᛳ(8192L, r0) == -1) {
                    return -1;
                }
                return r0.ᲇᛸᛵᛶ() & 255;
        }
    }

    public final String toString() {
        byte b = this.ᛴᛱᛲᛵ;
        ᲁᛱᲁᛴ r2 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ((ᲀᛷᛴᛴ) r2) + ".inputStream()";
            default:
                return ((ᲁᛴᛸᛳ) r2) + ".inputStream()";
        }
    }

    @Override // java.io.InputStream
    public final long transferTo(OutputStream outputStream) throws IOException {
        switch (this.ᛴᛱᛲᛵ) {
            case 1:
                ᲁᛴᛸᛳ r14 = (ᲁᛴᛸᛳ) this.ᛲᛲᛸᲈ;
                ᲀᛷᛴᛴ r0 = r14.ᛲᛲᛸᲈ;
                if (r14.ᲁᲈᲁᛶ) {
                    ᛶᲀᲁᛲ.ᲀᛵᛵᲁ("closed");
                    return 0L;
                }
                long j = 0;
                while (true) {
                    if (r0.ᛲᛲᛸᲈ == 0 && r14.ᛴᛱᛲᛵ.ᲈᛶᛱᛳ(8192L, r0) == -1) {
                        return j;
                    }
                    long j2 = r0.ᛲᛲᛸᲈ;
                    j += j2;
                    ᲁᛲᲇᛳ.ᛸᛲᛵᲁ(j2, 0L, j2);
                    ᛶᛳᲁ r1 = r0.ᛴᛱᛲᛵ;
                    while (j2 > 0) {
                        int iMin = (int) Math.min(j2, r1.ᲇᛲᛲᛳ - r1.ᲈᛵᲇᛶ);
                        outputStream.write(r1.ᛶᛴᛵᲁ, r1.ᲈᛵᲇᛶ, iMin);
                        int i = r1.ᲈᛵᲇᛶ + iMin;
                        r1.ᲈᛵᲇᛶ = i;
                        long j3 = iMin;
                        r0.ᛲᛲᛸᲈ -= j3;
                        j2 -= j3;
                        if (i == r1.ᲇᛲᛲᛳ) {
                            ᛶᛳᲁ r8 = r1.ᛶᛴᛵᲁ();
                            r0.ᛴᛱᛲᛵ = r8;
                            ᲀᛱᲀᛲ.ᛶᛴᛵᲁ(r1);
                            r1 = r8;
                        }
                    }
                }
                break;
            default:
                return super.transferTo(outputStream);
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        byte b = this.ᛴᛱᛲᛵ;
        ᲁᛱᲁᛴ r8 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ((ᲀᛷᛴᛴ) r8).read(bArr, i, i2);
            default:
                ᲁᛴᛸᛳ r9 = (ᲁᛴᛸᛳ) r8;
                ᲀᛷᛴᛴ r0 = r9.ᛲᛲᛸᲈ;
                if (!r9.ᲁᲈᲁᛶ) {
                    ᲁᛲᲇᛳ.ᛸᛲᛵᲁ(bArr.length, i, i2);
                    if (r0.ᛲᛲᛸᲈ == 0 && r9.ᛴᛱᛲᛵ.ᲈᛶᛱᛳ(8192L, r0) == -1) {
                        return -1;
                    }
                    return r0.read(bArr, i, i2);
                }
                ᛶᲀᲁᛲ.ᲀᛵᛵᲁ("closed");
                return 0;
        }
    }
}
