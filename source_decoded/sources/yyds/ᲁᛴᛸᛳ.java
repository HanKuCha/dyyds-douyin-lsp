package yyds;

import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛴᛸᛳ implements ᲁᛱᲁᛴ {
    public final ᲀᛷᛴᛴ ᛲᛲᛸᲈ = new ᲀᛷᛴᛴ();
    public final ᛳᛵᛳᲁ ᛴᛱᛲᛵ;
    public boolean ᲁᲈᲁᛶ;

    public ᲁᛴᛸᛳ(ᛳᛵᛳᲁ r1) {
        this.ᛴᛱᛲᛵ = r1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() {
        if (this.ᲁᲈᲁᛶ) {
            return;
        }
        this.ᲁᲈᲁᛶ = true;
        this.ᛴᛱᛲᛵ.close();
        ᲀᛷᛴᛴ r2 = this.ᛲᛲᛸᲈ;
        r2.ᛸᛴᲈᛳ(r2.ᛲᛲᛸᲈ);
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.ᲁᲈᲁᛶ;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        ᲀᛷᛴᛴ r0 = this.ᛲᛲᛸᲈ;
        if (r0.ᛲᛲᛸᲈ == 0 && this.ᛴᛱᛲᛵ.ᲈᛶᛱᛳ(8192L, r0) == -1) {
            return -1;
        }
        return r0.read(byteBuffer);
    }

    public final String toString() {
        return "buffer(" + this.ᛴᛱᛲᛵ + ')';
    }

    public final String ᛲᛴᲁᛷ(long j) {
        if (j < 0) {
            ᛱᛶᲁᛸ.ᛴᛱᛲᛵ(j, "limit < 0: ");
            return null;
        }
        long j2 = j == Long.MAX_VALUE ? Long.MAX_VALUE : j + 1;
        long j3 = ᲇᛲᛲᛳ((byte) 10, 0L, j2);
        ᲀᛷᛴᛴ r14 = this.ᛲᛲᛸᲈ;
        if (j3 != -1) {
            return ᲈᛵᲇᛶ.ᛶᛴᛵᲁ(j3, r14);
        }
        if (j2 < Long.MAX_VALUE && ᲁᲈᲁᛶ(j2) && r14.ᲇᛲᛲᛳ(j2 - 1) == 13 && ᲁᲈᲁᛶ(j2 + 1) && r14.ᲇᛲᛲᛳ(j2) == 10) {
            return ᲈᛵᲇᛶ.ᛶᛴᛵᲁ(j2, r14);
        }
        ᲀᛷᛴᛴ r0 = new ᲀᛷᛴᛴ();
        long jMin = Math.min(32L, r14.ᛲᛲᛸᲈ);
        long j4 = 0;
        ᲁᛲᲇᛳ.ᛸᛲᛵᲁ(r14.ᛲᛲᛸᲈ, 0L, jMin);
        if (jMin != 0) {
            r0.ᛲᛲᛸᲈ += jMin;
            ᛶᛳᲁ r1 = r14.ᛴᛱᛲᛵ;
            while (true) {
                long j5 = r1.ᲇᛲᛲᛳ - r1.ᲈᛵᲇᛶ;
                if (j4 < j5) {
                    break;
                }
                j4 -= j5;
                r1 = r1.ᛴᛱᛲᛵ;
            }
            long j6 = j4;
            long j7 = jMin;
            while (j7 > 0) {
                ᛶᛳᲁ r10 = r1.ᲇᛲᛲᛳ();
                int i = r10.ᲈᛵᲇᛶ + ((int) j6);
                r10.ᲈᛵᲇᛶ = i;
                r10.ᲇᛲᛲᛳ = Math.min(i + ((int) j7), r10.ᲇᛲᛲᛳ);
                ᛶᛳᲁ r2 = r0.ᛴᛱᛲᛵ;
                if (r2 == null) {
                    r10.ᛲᛲᛸᲈ = r10;
                    r10.ᛴᛱᛲᛵ = r10;
                    r0.ᛴᛱᛲᛵ = r10;
                } else {
                    r2.ᛲᛲᛸᲈ.ᲈᛵᲇᛶ(r10);
                }
                j7 -= (long) (r10.ᲇᛲᛲᛳ - r10.ᲈᛵᲇᛶ);
                r1 = r1.ᛴᛱᛲᛵ;
                j6 = 0;
            }
        }
        throw new EOFException("\\n not found: limit=" + Math.min(r14.ᛲᛲᛸᲈ, j) + " content=" + r0.ᲀᛵᛵᲁ(r0.ᛲᛲᛸᲈ).ᲇᛲᛲᛳ() + (char) 8230);
    }

    @Override // yyds.ᲁᛱᲁᛴ
    public final String ᛲᲀᛳᛶ(Charset charset) {
        ᛳᛵᛳᲁ r0 = this.ᛴᛱᛲᛵ;
        ᲀᛷᛴᛴ r2 = this.ᛲᛲᛸᲈ;
        r2.ᲇᛵᲀᛷ(r0);
        return r2.ᛵᛷᛶ(r2.ᛲᛲᛸᲈ, charset);
    }

    public final int ᛴᛱᛲᛵ() throws EOFException {
        ᲇᲈᛱᛵ(4L);
        return this.ᛲᛲᛸᲈ.ᛲᛴᲁᛷ();
    }

    public final void ᛵᛷᛶ(long j) throws EOFException {
        if (this.ᲁᲈᲁᛶ) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("closed");
            return;
        }
        while (j > 0) {
            ᲀᛷᛴᛴ r2 = this.ᛲᛲᛸᲈ;
            if (r2.ᛲᛲᛸᲈ == 0 && this.ᛴᛱᛲᛵ.ᲈᛶᛱᛳ(8192L, r2) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j, r2.ᛲᛲᛸᲈ);
            r2.ᛸᛴᲈᛳ(jMin);
            j -= jMin;
        }
    }

    @Override // yyds.ᛳᛵᛳᲁ
    public final ᛳᲀᲁᛲ ᛶᛴᛵᲁ() {
        return this.ᛴᛱᛲᛵ.ᛶᛴᛵᲁ();
    }

    @Override // yyds.ᲁᛱᲁᛴ
    public final int ᛷᲈᛸᲀ(ᛶᲈᛳ r7) throws EOFException {
        ᲀᛷᛴᛴ r1;
        if (this.ᲁᲈᲁᛶ) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("closed");
            return 0;
        }
        do {
            r1 = this.ᛲᛲᛸᲈ;
            int i = ᲈᛵᲇᛶ.ᲈᛵᲇᛶ(r1, r7, true);
            if (i != -2) {
                if (i == -1) {
                    break;
                }
                r1.ᛸᛴᲈᛳ(r7.ᛴᛱᛲᛵ[i].ᲈᛵᲇᛶ());
                return i;
            }
        } while (this.ᛴᛱᛲᛵ.ᲈᛶᛱᛳ(8192L, r1) != -1);
        return -1;
    }

    public final byte ᛸᛲᛵᲁ() throws EOFException {
        ᲇᲈᛱᛵ(1L);
        return this.ᛲᛲᛸᲈ.ᲇᛸᛵᛶ();
    }

    public final int ᲀᛵᛵᲁ() throws EOFException {
        ᲇᲈᛱᛵ(4L);
        int i = this.ᛲᛲᛸᲈ.ᛲᛴᲁᛷ();
        return (((-16777216) & i) >>> 24) | ((16711680 & i) >>> 8) | ((65280 & i) << 8) | ((i & 255) << 24);
    }

    public final short ᲁᛱᲇᛳ() throws EOFException {
        ᲇᲈᛱᛵ(2L);
        return this.ᛲᛲᛸᲈ.ᲇᲈᛱᛵ();
    }

    @Override // yyds.ᲁᛱᲁᛴ
    public final InputStream ᲁᛵᛵᛶ() {
        return new ᲇᛷᛴᛶ(this, (byte) 1);
    }

    @Override // yyds.ᲁᛱᲁᛴ
    public final boolean ᲁᲈᲁᛶ(long j) {
        ᲀᛷᛴᛴ r0;
        if (j < 0) {
            ᛱᛶᲁᛸ.ᛴᛱᛲᛵ(j, "byteCount < 0: ");
            return false;
        }
        if (this.ᲁᲈᲁᛶ) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("closed");
            return false;
        }
        do {
            r0 = this.ᛲᛲᛸᲈ;
            if (r0.ᛲᛲᛸᲈ >= j) {
                return true;
            }
        } while (this.ᛴᛱᛲᛵ.ᲈᛶᛱᛳ(8192L, r0) != -1);
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e1 A[SYNTHETIC] */
    public final long ᲇᛲᛲᛳ(byte b, long j, long j2) {
        long j3;
        long j4;
        long j5;
        long j6;
        ᛶᛳᲁ r4;
        long j7 = 0;
        if (this.ᲁᲈᲁᛶ) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("closed");
            return 0L;
        }
        if (0 > j2) {
            ᛱᛶᲁᛸ.ᛴᛱᛲᛵ(j2, "fromIndex=0 toIndex=");
            return 0L;
        }
        long jMax = 0;
        while (jMax < j2) {
            ᲀᛷᛴᛴ r11 = this.ᛲᛲᛸᲈ;
            if (j7 > jMax || jMax > j2) {
                throw new IllegalArgumentException(("size=" + r11.ᛲᛲᛸᲈ + " fromIndex=" + jMax + " toIndex=" + j2).toString());
            }
            long j8 = r11.ᛲᛲᛸᲈ;
            long j9 = j2 > j8 ? j8 : j2;
            if (jMax == j9 || (r4 = r11.ᛴᛱᛲᛵ) == null) {
                j3 = j7;
            } else {
                if (j8 - jMax >= jMax) {
                    j3 = j7;
                    j4 = -1;
                    while (true) {
                        long j10 = ((long) (r4.ᲇᛲᛲᛳ - r4.ᲈᛵᲇᛶ)) + j7;
                        if (j10 > jMax) {
                            break;
                        }
                        r4 = r4.ᛴᛱᛲᛵ;
                        j7 = j10;
                    }
                    long j11 = jMax;
                    while (true) {
                        if (j7 >= j9) {
                            j5 = j4;
                            break;
                        }
                        byte[] bArr = r4.ᛶᛴᛵᲁ;
                        long j12 = j7;
                        int iMin = (int) Math.min(r4.ᲇᛲᛲᛳ, (((long) r4.ᲈᛵᲇᛶ) + j9) - j12);
                        for (int i = (int) ((((long) r4.ᲈᛵᲇᛶ) + j11) - j12); i < iMin; i++) {
                            if (bArr[i] == b) {
                                j5 = ((long) (i - r4.ᲈᛵᲇᛶ)) + j12;
                                break;
                            }
                        }
                        j11 = j12 + ((long) (r4.ᲇᛲᛲᛳ - r4.ᲈᛵᲇᛶ));
                        r4 = r4.ᛴᛱᛲᛵ;
                        j7 = j11;
                    }
                } else {
                    while (j8 > jMax) {
                        r4 = r4.ᛲᛲᛸᲈ;
                        j8 -= (long) (r4.ᲇᛲᛲᛳ - r4.ᲈᛵᲇᛶ);
                        j7 = j7;
                    }
                    j3 = j7;
                    long j13 = jMax;
                    while (true) {
                        if (j8 < j9) {
                            j4 = -1;
                            byte[] bArr2 = r4.ᛶᛴᛵᲁ;
                            long j14 = j13;
                            int iMin2 = (int) Math.min(r4.ᲇᛲᛲᛳ, (((long) r4.ᲈᛵᲇᛶ) + j9) - j8);
                            int i2 = (int) ((((long) r4.ᲈᛵᲇᛶ) + j14) - j8);
                            while (true) {
                                if (i2 >= iMin2) {
                                    j13 = ((long) (r4.ᲇᛲᛲᛳ - r4.ᲈᛵᲇᛶ)) + j8;
                                    r4 = r4.ᛴᛱᛲᛵ;
                                    j8 = j13;
                                } else if (bArr2[i2] == b) {
                                    j5 = ((long) (i2 - r4.ᲈᛵᲇᛶ)) + j8;
                                } else {
                                    i2++;
                                }
                            }
                        }
                    }
                }
                if (j5 != j4) {
                    return j5;
                }
                j6 = r11.ᛲᛲᛸᲈ;
                if (j6 >= j2 && this.ᛴᛱᛲᛵ.ᲈᛶᛱᛳ(8192L, r11) != j4) {
                    jMax = Math.max(jMax, j6);
                    j7 = j3;
                }
            }
            j4 = -1;
            j5 = j4;
            if (j5 != j4) {
                return j5;
            }
            j6 = r11.ᛲᛲᛸᲈ;
            return j6 >= j2 ? j4 : j4;
        }
        return -1L;
    }

    public final ᲈᲇᛱᲈ ᲇᛸᛵᛶ(long j) throws EOFException {
        ᲇᲈᛱᛵ(j);
        return this.ᛲᛲᛸᲈ.ᲀᛵᛵᲁ(j);
    }

    public final void ᲇᲈᛱᛵ(long j) throws EOFException {
        if (!ᲁᲈᲁᛶ(j)) {
            throw new EOFException();
        }
    }

    public final boolean ᲈᛵᲇᛶ() {
        if (this.ᲁᲈᲁᛶ) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("closed");
            return false;
        }
        ᲀᛷᛴᛴ r0 = this.ᛲᛲᛸᲈ;
        return r0.ᲈᛵᲇᛶ() && this.ᛴᛱᛲᛵ.ᲈᛶᛱᛳ(8192L, r0) == -1;
    }

    @Override // yyds.ᛳᛵᛳᲁ
    public final long ᲈᛶᛱᛳ(long j, ᲀᛷᛴᛴ r9) {
        if (j < 0) {
            ᛱᛶᲁᛸ.ᛴᛱᛲᛵ(j, "byteCount < 0: ");
            return 0L;
        }
        if (this.ᲁᲈᲁᛶ) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("closed");
            return 0L;
        }
        ᲀᛷᛴᛴ r3 = this.ᛲᛲᛸᲈ;
        if (r3.ᛲᛲᛸᲈ == 0) {
            if (j == 0) {
                return 0L;
            }
            if (this.ᛴᛱᛲᛵ.ᲈᛶᛱᛳ(8192L, r3) == -1) {
                return -1L;
            }
        }
        return r3.ᲈᛶᛱᛳ(Math.min(j, r3.ᛲᛲᛸᲈ), r9);
    }
}
