package yyds;

import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛷᛴᛴ implements ᲁᛱᲁᛴ, ᛷᛱᲀᛱ, Cloneable, ByteChannel {
    public long ᛲᛲᛸᲈ;
    public ᛶᛳᲁ ᛴᛱᛲᛵ;

    public final Object clone() {
        ᲀᛷᛴᛴ r0 = new ᲀᛷᛴᛴ();
        if (this.ᛲᛲᛸᲈ == 0) {
            return r0;
        }
        ᛶᛳᲁ r1 = this.ᛴᛱᛲᛵ;
        ᛶᛳᲁ r2 = r1.ᲇᛲᛲᛳ();
        r0.ᛴᛱᛲᛵ = r2;
        r2.ᛲᛲᛸᲈ = r2;
        r2.ᛴᛱᛲᛵ = r2;
        ᛶᛳᲁ r3 = r1;
        while (true) {
            r3 = r3.ᛴᛱᛲᛵ;
            if (r3 == r1) {
                r0.ᛲᛲᛸᲈ = this.ᛲᛲᛸᲈ;
                return r0;
            }
            r2.ᛲᛲᛸᲈ.ᲈᛵᲇᛶ(r3.ᲇᛲᛲᛳ());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, yyds.ᛶᲇᲇᛲ
    public final void close() {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᲀᛷᛴᛴ)) {
            return false;
        }
        long j = this.ᛲᛲᛸᲈ;
        ᲀᛷᛴᛴ r1 = (ᲀᛷᛴᛴ) obj;
        if (j != r1.ᛲᛲᛸᲈ) {
            return false;
        }
        if (j == 0) {
            return true;
        }
        ᛶᛳᲁ r3 = this.ᛴᛱᛲᛵ;
        ᛶᛳᲁ r2 = r1.ᛴᛱᛲᛵ;
        int i = r3.ᲈᛵᲇᛶ;
        int i2 = r2.ᲈᛵᲇᛶ;
        long j2 = 0;
        while (j2 < this.ᛲᛲᛸᲈ) {
            long jMin = Math.min(r3.ᲇᛲᛲᛳ - i, r2.ᲇᛲᛲᛳ - i2);
            long j3 = 0;
            while (j3 < jMin) {
                int i3 = i + 1;
                int i4 = i2 + 1;
                if (r3.ᛶᛴᛵᲁ[i] != r2.ᛶᛴᛵᲁ[i2]) {
                    return false;
                }
                j3++;
                i = i3;
                i2 = i4;
            }
            if (i == r3.ᲇᛲᛲᛳ) {
                r3 = r3.ᛴᛱᛲᛵ;
                i = r3.ᲈᛵᲇᛶ;
            }
            if (i2 == r2.ᲇᛲᛲᛳ) {
                r2 = r2.ᛴᛱᛲᛵ;
                i2 = r2.ᲈᛵᲇᛶ;
            }
            j2 += jMin;
        }
        return true;
    }

    @Override // yyds.ᛶᲇᲇᛲ, java.io.Flushable
    public final void flush() {
    }

    public final int hashCode() {
        ᛶᛳᲁ r0 = this.ᛴᛱᛲᛵ;
        if (r0 == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = r0.ᲇᛲᛲᛳ;
            for (int i3 = r0.ᲈᛵᲇᛶ; i3 < i2; i3++) {
                i = (i * 31) + r0.ᛶᛴᛵᲁ[i3];
            }
            r0 = r0.ᛴᛱᛲᛵ;
        } while (r0 != this.ᛴᛱᛲᛵ);
        return i;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    public final int read(byte[] bArr, int i, int i2) {
        ᲁᛲᲇᛳ.ᛸᛲᛵᲁ(bArr.length, i, i2);
        ᛶᛳᲁ r0 = this.ᛴᛱᛲᛵ;
        if (r0 == null) {
            return -1;
        }
        int iMin = Math.min(i2, r0.ᲇᛲᛲᛳ - r0.ᲈᛵᲇᛶ);
        byte[] bArr2 = r0.ᛶᛴᛵᲁ;
        int i3 = r0.ᲈᛵᲇᛶ;
        ᲁᲇᲁᲈ.ᲇᛱᲈᛵ(bArr2, bArr, i, i3, i3 + iMin);
        int i4 = r0.ᲈᛵᲇᛶ + iMin;
        r0.ᲈᛵᲇᛶ = i4;
        this.ᛲᛲᛸᲈ -= (long) iMin;
        if (i4 == r0.ᲇᛲᛲᛳ) {
            this.ᛴᛱᛲᛵ = r0.ᛶᛴᛵᲁ();
            ᲀᛱᲀᛲ.ᛶᛴᛵᲁ(r0);
        }
        return iMin;
    }

    public final String toString() {
        long j = this.ᛲᛲᛸᲈ;
        if (j <= 2147483647L) {
            return ᛶᛱᛳᛸ((int) j).toString();
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + this.ᛲᛲᛸᲈ).toString());
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining();
        int i = iRemaining;
        while (i > 0) {
            ᛶᛳᲁ r2 = ᛳᲈᲁᛲ(1);
            int iMin = Math.min(i, 8192 - r2.ᲇᛲᛲᛳ);
            byteBuffer.get(r2.ᛶᛴᛵᲁ, r2.ᲇᛲᛲᛳ, iMin);
            i -= iMin;
            r2.ᲇᛲᛲᛳ += iMin;
        }
        this.ᛲᛲᛸᲈ += (long) iRemaining;
        return iRemaining;
    }

    public final void ᛱᛸᛷᛸ(ᲈᲇᛱᲈ r2) {
        r2.ᲁᲈᛳᛸ(this, r2.ᲈᛵᲇᛶ());
    }

    public final int ᛲᛴᲁᛷ() throws EOFException {
        long j = this.ᛲᛲᛸᲈ;
        if (j < 4) {
            throw new EOFException();
        }
        ᛶᛳᲁ r4 = this.ᛴᛱᛲᛵ;
        int i = r4.ᲈᛵᲇᛶ;
        int i2 = r4.ᲇᛲᛲᛳ;
        if (i2 - i < 4) {
            return ((ᲇᛸᛵᛶ() & 255) << 24) | ((ᲇᛸᛵᛶ() & 255) << 16) | ((ᲇᛸᛵᛶ() & 255) << 8) | (ᲇᛸᛵᛶ() & 255);
        }
        byte[] bArr = r4.ᛶᛴᛵᲁ;
        int i3 = i + 3;
        int i4 = ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
        int i5 = i + 4;
        int i6 = i4 | (bArr[i3] & 255);
        this.ᛲᛲᛸᲈ = j - 4;
        if (i5 != i2) {
            r4.ᲈᛵᲇᛶ = i5;
            return i6;
        }
        this.ᛴᛱᛲᛵ = r4.ᛶᛴᛵᲁ();
        ᲀᛱᲀᛲ.ᛶᛴᛵᲁ(r4);
        return i6;
    }

    @Override // yyds.ᲁᛱᲁᛴ
    public final String ᛲᲀᛳᛶ(Charset charset) {
        return ᛵᛷᛶ(this.ᛲᛲᛸᲈ, charset);
    }

    public final ᛶᛳᲁ ᛳᲈᲁᛲ(int i) {
        if (i < 1 || i > 8192) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("unexpected capacity");
            return null;
        }
        ᛶᛳᲁ r1 = this.ᛴᛱᛲᛵ;
        if (r1 == null) {
            ᛶᛳᲁ r3 = ᲀᛱᲀᛲ.ᲈᛵᲇᛶ();
            this.ᛴᛱᛲᛵ = r3;
            r3.ᛲᛲᛸᲈ = r3;
            r3.ᛴᛱᛲᛵ = r3;
            return r3;
        }
        ᛶᛳᲁ r2 = r1.ᛲᛲᛸᲈ;
        if (r2.ᲇᛲᛲᛳ + i <= 8192 && r2.ᲇᛸᛵᛶ) {
            return r2;
        }
        ᛶᛳᲁ r4 = ᲀᛱᲀᛲ.ᲈᛵᲇᛶ();
        r2.ᲈᛵᲇᛶ(r4);
        return r4;
    }

    public final byte[] ᛴᛱᛲᛵ(long j) throws EOFException {
        if (j < 0 || j > 2147483647L) {
            ᛱᛶᲁᛸ.ᛴᛱᛲᛵ(j, "byteCount: ");
            return null;
        }
        if (this.ᛲᛲᛸᲈ < j) {
            throw new EOFException();
        }
        int i = (int) j;
        byte[] bArr = new byte[i];
        int i2 = 0;
        while (i2 < i) {
            int i3 = read(bArr, i2, i - i2);
            if (i3 == -1) {
                throw new EOFException();
            }
            i2 += i3;
        }
        return bArr;
    }

    public final void ᛵᛱᛲᛴ(String str, int i, int i2) {
        char cCharAt;
        if (i < 0) {
            ᛱᛶᲁᛸ.ᛲᛲᛸᲈ(ᲁᛴᛸᛱ.ᲁᲈᛳᛸ(i, "beginIndex < 0: "));
            return;
        }
        if (i2 < i) {
            ᛱᛶᲁᛸ.ᛲᛲᛸᲈ(ᲁᛴᛸᛱ.ᛷᲈᛸᲀ(i2, i, "endIndex < beginIndex: ", " < "));
            return;
        }
        if (i2 > str.length()) {
            StringBuilder sb = ᲁᛴᛸᛱ.ᛵᛷᛶ("endIndex > string.length: ", i2, " > ");
            sb.append(str.length());
            throw new IllegalArgumentException(sb.toString().toString());
        }
        while (i < i2) {
            char cCharAt2 = str.charAt(i);
            if (cCharAt2 < 128) {
                ᛶᛳᲁ r2 = ᛳᲈᲁᛲ(1);
                byte[] bArr = r2.ᛶᛴᛵᲁ;
                int i3 = r2.ᲇᛲᛲᛳ - i;
                int iMin = Math.min(i2, 8192 - i3);
                int i4 = i + 1;
                bArr[i + i3] = (byte) cCharAt2;
                while (true) {
                    i = i4;
                    if (i >= iMin || (cCharAt = str.charAt(i)) >= 128) {
                        break;
                    }
                    i4 = i + 1;
                    bArr[i + i3] = (byte) cCharAt;
                }
                int i5 = r2.ᲇᛲᛲᛳ;
                int i6 = (i3 + i) - i5;
                r2.ᲇᛲᛲᛳ = i5 + i6;
                this.ᛲᛲᛸᲈ += (long) i6;
            } else {
                if (cCharAt2 < 2048) {
                    ᛶᛳᲁ r3 = ᛳᲈᲁᛲ(2);
                    byte[] bArr2 = r3.ᛶᛴᛵᲁ;
                    int i7 = r3.ᲇᛲᛲᛳ;
                    bArr2[i7] = (byte) ((cCharAt2 >> 6) | 192);
                    bArr2[i7 + 1] = (byte) ((cCharAt2 & '?') | 128);
                    r3.ᲇᛲᛲᛳ = i7 + 2;
                    this.ᛲᛲᛸᲈ += 2;
                } else if (55296 <= cCharAt2 && cCharAt2 < 56320) {
                    int i8 = i + 1;
                    char cCharAt3 = i8 < i2 ? str.charAt(i8) : (char) 0;
                    if (56320 > cCharAt3 || cCharAt3 >= 57344) {
                        ᲀᲈᛳᲁ(63);
                        i = i8;
                    } else {
                        int i9 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                        ᛶᛳᲁ r4 = ᛳᲈᲁᛲ(4);
                        byte[] bArr3 = r4.ᛶᛴᛵᲁ;
                        int i10 = r4.ᲇᛲᛲᛳ;
                        bArr3[i10] = (byte) ((i9 >> 18) | 240);
                        bArr3[i10 + 1] = (byte) (((i9 >> 12) & 63) | 128);
                        bArr3[i10 + 2] = (byte) (((i9 >> 6) & 63) | 128);
                        bArr3[i10 + 3] = (byte) ((i9 & 63) | 128);
                        r4.ᲇᛲᛲᛳ = i10 + 4;
                        this.ᛲᛲᛸᲈ += 4;
                        i += 2;
                    }
                } else if (56320 > cCharAt2 || cCharAt2 >= 57344) {
                    ᛶᛳᲁ r5 = ᛳᲈᲁᛲ(3);
                    byte[] bArr4 = r5.ᛶᛴᛵᲁ;
                    int i11 = r5.ᲇᛲᛲᛳ;
                    bArr4[i11] = (byte) ((cCharAt2 >> '\f') | 224);
                    bArr4[i11 + 1] = (byte) (((cCharAt2 >> 6) & 63) | 128);
                    bArr4[i11 + 2] = (byte) ((cCharAt2 & '?') | 128);
                    r5.ᲇᛲᛲᛳ = i11 + 3;
                    this.ᛲᛲᛸᲈ += 3;
                } else {
                    ᲀᲈᛳᲁ(63);
                }
                i++;
            }
        }
    }

    public final String ᛵᛷᛶ(long j, Charset charset) throws EOFException {
        if (j < 0 || j > 2147483647L) {
            ᛱᛶᲁᛸ.ᛴᛱᛲᛵ(j, "byteCount: ");
            return null;
        }
        if (this.ᛲᛲᛸᲈ < j) {
            throw new EOFException();
        }
        if (j == 0) {
            return "";
        }
        ᛶᛳᲁ r0 = this.ᛴᛱᛲᛵ;
        int i = r0.ᲈᛵᲇᛶ;
        if (((long) i) + j > r0.ᲇᛲᛲᛳ) {
            return new String(ᛴᛱᛲᛵ(j), charset);
        }
        int i2 = (int) j;
        String str = new String(r0.ᛶᛴᛵᲁ, i, i2, charset);
        int i3 = r0.ᲈᛵᲇᛶ + i2;
        r0.ᲈᛵᲇᛶ = i3;
        this.ᛲᛲᛸᲈ -= j;
        if (i3 == r0.ᲇᛲᛲᛳ) {
            this.ᛴᛱᛲᛵ = r0.ᛶᛴᛵᲁ();
            ᲀᛱᲀᛲ.ᛶᛴᛵᲁ(r0);
        }
        return str;
    }

    public final void ᛵᛸᛵᛴ(long j) {
        if (j == 0) {
            ᲀᲈᛳᲁ(48);
            return;
        }
        long j2 = (j >>> 1) | j;
        long j3 = j2 | (j2 >>> 2);
        long j4 = j3 | (j3 >>> 4);
        long j5 = j4 | (j4 >>> 8);
        long j6 = j5 | (j5 >>> 16);
        long j7 = j6 | (j6 >>> 32);
        long j8 = j7 - ((j7 >>> 1) & 6148914691236517205L);
        long j9 = ((j8 >>> 2) & 3689348814741910323L) + (j8 & 3689348814741910323L);
        long j10 = ((j9 >>> 4) + j9) & 1085102592571150095L;
        long j11 = j10 + (j10 >>> 8);
        long j12 = j11 + (j11 >>> 16);
        int i = (int) ((((j12 & 63) + ((j12 >>> 32) & 63)) + 3) / 4);
        ᛶᛳᲁ r2 = ᛳᲈᲁᛲ(i);
        byte[] bArr = r2.ᛶᛴᛵᲁ;
        int i2 = r2.ᲇᛲᛲᛳ;
        for (int i3 = (i2 + i) - 1; i3 >= i2; i3--) {
            bArr[i3] = ᲈᛵᲇᛶ.ᛶᛴᛵᲁ[(int) (15 & j)];
            j >>>= 4;
        }
        r2.ᲇᛲᛲᛳ += i;
        this.ᛲᛲᛸᲈ += (long) i;
    }

    public final ᲈᲇᛱᲈ ᛶᛱᛳᛸ(int i) {
        if (i == 0) {
            return ᲈᲇᛱᲈ.ᛸᛳᛱᛷ;
        }
        ᲁᛲᲇᛳ.ᛸᛲᛵᲁ(this.ᛲᛲᛸᲈ, 0L, i);
        ᛶᛳᲁ r0 = this.ᛴᛱᛲᛵ;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            int i5 = r0.ᲇᛲᛲᛳ;
            int i6 = r0.ᲈᛵᲇᛶ;
            if (i5 == i6) {
                throw new AssertionError("s.limit == s.pos");
            }
            i3 += i5 - i6;
            i4++;
            r0 = r0.ᛴᛱᛲᛵ;
        }
        byte[][] bArr = new byte[i4][];
        int[] iArr = new int[i4 << 1];
        ᛶᛳᲁ r7 = this.ᛴᛱᛲᛵ;
        int i7 = 0;
        while (i2 < i) {
            bArr[i7] = r7.ᛶᛴᛵᲁ;
            i2 += r7.ᲇᛲᛲᛳ - r7.ᲈᛵᲇᛶ;
            iArr[i7] = Math.min(i2, i);
            iArr[i7 + i4] = r7.ᲈᛵᲇᛶ;
            r7.ᛸᛲᛵᲁ = true;
            i7++;
            r7 = r7.ᛴᛱᛲᛵ;
        }
        return new ᛵᛱᛶᲇ(bArr, iArr);
    }

    @Override // yyds.ᛶᲇᲇᛲ
    public final void ᛶᛲᲁᲀ(long j, ᲀᛷᛴᛴ r13) {
        ᛶᛳᲁ r1;
        if (r13 == this) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("source == this");
            return;
        }
        ᲁᛲᲇᛳ.ᛸᛲᛵᲁ(r13.ᛲᛲᛸᲈ, 0L, j);
        while (j > 0) {
            ᛶᛳᲁ r0 = r13.ᛴᛱᛲᛵ;
            int i = r0.ᲇᛲᛲᛳ - r0.ᲈᛵᲇᛶ;
            if (j < i) {
                ᛶᛳᲁ r2 = this.ᛴᛱᛲᛵ;
                ᛶᛳᲁ r3 = r2 != null ? r2.ᛲᛲᛸᲈ : null;
                if (r3 != null && r3.ᲇᛸᛵᛶ) {
                    if ((((long) r3.ᲇᛲᛲᛳ) + j) - ((long) (r3.ᛸᛲᛵᲁ ? 0 : r3.ᲈᛵᲇᛶ)) <= 8192) {
                        r0.ᛸᛲᛵᲁ(r3, (int) j);
                        r13.ᛲᛲᛸᲈ -= j;
                        this.ᛲᛲᛸᲈ += j;
                        return;
                    }
                }
                int i2 = (int) j;
                if (i2 <= 0 || i2 > i) {
                    ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("byteCount out of range");
                    return;
                }
                if (i2 >= 1024) {
                    r1 = r0.ᲇᛲᛲᛳ();
                } else {
                    r1 = ᲀᛱᲀᛲ.ᲈᛵᲇᛶ();
                    byte[] bArr = r0.ᛶᛴᛵᲁ;
                    byte[] bArr2 = r1.ᛶᛴᛵᲁ;
                    int i3 = r0.ᲈᛵᲇᛶ;
                    ᲁᲇᲁᲈ.ᛳᲁᲇ(bArr, bArr2, 0, i3, i3 + i2, 2);
                }
                r1.ᲇᛲᛲᛳ = r1.ᲈᛵᲇᛶ + i2;
                r0.ᲈᛵᲇᛶ += i2;
                r0.ᛲᛲᛸᲈ.ᲈᛵᲇᛶ(r1);
                r13.ᛴᛱᛲᛵ = r1;
                r0 = r1;
            }
            long j2 = r0.ᲇᛲᛲᛳ - r0.ᲈᛵᲇᛶ;
            r13.ᛴᛱᛲᛵ = r0.ᛶᛴᛵᲁ();
            ᛶᛳᲁ r4 = this.ᛴᛱᛲᛵ;
            if (r4 == null) {
                this.ᛴᛱᛲᛵ = r0;
                r0.ᛲᛲᛸᲈ = r0;
                r0.ᛴᛱᛲᛵ = r0;
            } else {
                r4.ᛲᛲᛸᲈ.ᲈᛵᲇᛶ(r0);
                ᛶᛳᲁ r5 = r0.ᛲᛲᛸᲈ;
                if (r5 == r0) {
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("cannot compact");
                    return;
                } else if (r5.ᲇᛸᛵᛶ) {
                    int i4 = r0.ᲇᛲᛲᛳ - r0.ᲈᛵᲇᛶ;
                    if (i4 <= (8192 - r5.ᲇᛲᛲᛳ) + (r5.ᛸᛲᛵᲁ ? 0 : r5.ᲈᛵᲇᛶ)) {
                        r0.ᛸᛲᛵᲁ(r5, i4);
                        r0.ᛶᛴᛵᲁ();
                        ᲀᛱᲀᛲ.ᛶᛴᛵᲁ(r0);
                    }
                }
            }
            r13.ᛲᛲᛸᲈ -= j2;
            this.ᛲᛲᛸᲈ += j2;
            j -= j2;
        }
    }

    public final void ᛶᛲᲈᲈ(int i) {
        if (i < 128) {
            ᲀᲈᛳᲁ(i);
            return;
        }
        if (i < 2048) {
            ᛶᛳᲁ r3 = ᛳᲈᲁᛲ(2);
            byte[] bArr = r3.ᛶᛴᛵᲁ;
            int i2 = r3.ᲇᛲᛲᛳ;
            bArr[i2] = (byte) ((i >> 6) | 192);
            bArr[i2 + 1] = (byte) ((i & 63) | 128);
            r3.ᲇᛲᛲᛳ = i2 + 2;
            this.ᛲᛲᛸᲈ += 2;
            return;
        }
        if (55296 <= i && i < 57344) {
            ᲀᲈᛳᲁ(63);
            return;
        }
        if (i < 65536) {
            ᛶᛳᲁ r4 = ᛳᲈᲁᛲ(3);
            byte[] bArr2 = r4.ᛶᛴᛵᲁ;
            int i3 = r4.ᲇᛲᛲᛳ;
            bArr2[i3] = (byte) ((i >> 12) | 224);
            bArr2[i3 + 1] = (byte) (((i >> 6) & 63) | 128);
            bArr2[i3 + 2] = (byte) ((i & 63) | 128);
            r4.ᲇᛲᛲᛳ = i3 + 3;
            this.ᛲᛲᛸᲈ += 3;
            return;
        }
        if (i > 1114111) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Unexpected code point: 0x".concat(ᲁᛲᲇᛳ.ᲇᛵᲀᛷ(i)));
            return;
        }
        ᛶᛳᲁ r5 = ᛳᲈᲁᛲ(4);
        byte[] bArr3 = r5.ᛶᛴᛵᲁ;
        int i4 = r5.ᲇᛲᛲᛳ;
        bArr3[i4] = (byte) ((i >> 18) | 240);
        bArr3[i4 + 1] = (byte) (((i >> 12) & 63) | 128);
        bArr3[i4 + 2] = (byte) (((i >> 6) & 63) | 128);
        bArr3[i4 + 3] = (byte) ((i & 63) | 128);
        r5.ᲇᛲᛲᛳ = i4 + 4;
        this.ᛲᛲᛸᲈ += 4;
    }

    @Override // yyds.ᛳᛵᛳᲁ
    public final ᛳᲀᲁᛲ ᛶᛴᛵᲁ() {
        return ᛳᲀᲁᛲ.ᛸᛲᛵᲁ;
    }

    public final void ᛶᲈᛸ(long j) {
        boolean z;
        if (j == 0) {
            ᲀᲈᛳᲁ(48);
            return;
        }
        if (j < 0) {
            j = -j;
            if (j < 0) {
                ᛷᲀᛴᛱ("-9223372036854775808");
                return;
            }
            z = true;
        } else {
            z = false;
        }
        int iNumberOfLeadingZeros = ((64 - Long.numberOfLeadingZeros(j)) * 10) >>> 5;
        int i = iNumberOfLeadingZeros + (j > ᲈᛵᲇᛶ.ᲈᛵᲇᛶ[iNumberOfLeadingZeros] ? 1 : 0);
        if (z) {
            i++;
        }
        ᛶᛳᲁ r3 = ᛳᲈᲁᛲ(i);
        byte[] bArr = r3.ᛶᛴᛵᲁ;
        int i2 = r3.ᲇᛲᛲᛳ + i;
        while (j != 0) {
            i2--;
            bArr[i2] = ᲈᛵᲇᛶ.ᛶᛴᛵᲁ[(int) (j % 10)];
            j /= 10;
        }
        if (z) {
            bArr[i2 - 1] = 45;
        }
        r3.ᲇᛲᛲᛳ += i;
        this.ᛲᛲᛸᲈ += (long) i;
    }

    public final void ᛷᲀᛴᛱ(String str) {
        ᛵᛱᛲᛴ(str, 0, str.length());
    }

    @Override // yyds.ᲁᛱᲁᛴ
    public final int ᛷᲈᛸᲀ(ᛶᲈᛳ r4) throws EOFException {
        int i = ᲈᛵᲇᛶ.ᲈᛵᲇᛶ(this, r4, false);
        if (i == -1) {
            return -1;
        }
        ᛸᛴᲈᛳ(r4.ᛴᛱᛲᛵ[i].ᲈᛵᲇᛶ());
        return i;
    }

    public final long ᛸᛲᛵᲁ(ᲈᲇᛱᲈ r12) {
        int i;
        int i2;
        byte[] bArr = r12.ᛴᛱᛲᛵ;
        ᛶᛳᲁ r0 = this.ᛴᛱᛲᛵ;
        if (r0 == null) {
            return -1L;
        }
        long j = this.ᛲᛲᛸᲈ;
        long j2 = 0;
        if (j < 0) {
            while (j > 0) {
                r0 = r0.ᛲᛲᛸᲈ;
                j -= (long) (r0.ᲇᛲᛲᛳ - r0.ᲈᛵᲇᛶ);
            }
            if (bArr.length == 2) {
                byte b = bArr[0];
                byte b2 = bArr[1];
                while (j < this.ᛲᛲᛸᲈ) {
                    byte[] bArr2 = r0.ᛶᛴᛵᲁ;
                    i = (int) ((((long) r0.ᲈᛵᲇᛶ) + j2) - j);
                    int i3 = r0.ᲇᛲᛲᛳ;
                    while (true) {
                        if (i >= i3) {
                            j2 = ((long) (r0.ᲇᛲᛲᛳ - r0.ᲈᛵᲇᛶ)) + j;
                            r0 = r0.ᛴᛱᛲᛵ;
                            j = j2;
                        } else {
                            byte b3 = bArr2[i];
                            if (b3 == b || b3 == b2) {
                                i2 = r0.ᲈᛵᲇᛶ;
                            } else {
                                i++;
                            }
                        }
                    }
                }
                return -1L;
            }
            while (j < this.ᛲᛲᛸᲈ) {
                byte[] bArr3 = r0.ᛶᛴᛵᲁ;
                i = (int) ((((long) r0.ᲈᛵᲇᛶ) + j2) - j);
                int i4 = r0.ᲇᛲᛲᛳ;
                while (true) {
                    if (i < i4) {
                        byte b4 = bArr3[i];
                        int length = bArr.length;
                        int i5 = 0;
                        while (true) {
                            if (i5 >= length) {
                                i++;
                            } else if (b4 != bArr[i5]) {
                                i5++;
                            } else {
                                i2 = r0.ᲈᛵᲇᛶ;
                            }
                        }
                    } else {
                        j2 = ((long) (r0.ᲇᛲᛲᛳ - r0.ᲈᛵᲇᛶ)) + j;
                        r0 = r0.ᛴᛱᛲᛵ;
                        j = j2;
                    }
                }
            }
            return -1L;
        }
        j = 0;
        while (true) {
            long j3 = ((long) (r0.ᲇᛲᛲᛳ - r0.ᲈᛵᲇᛶ)) + j;
            if (j3 > 0) {
                break;
            }
            r0 = r0.ᛴᛱᛲᛵ;
            j = j3;
        }
        if (bArr.length == 2) {
            byte b5 = bArr[0];
            byte b6 = bArr[1];
            while (j < this.ᛲᛲᛸᲈ) {
                byte[] bArr4 = r0.ᛶᛴᛵᲁ;
                i = (int) ((((long) r0.ᲈᛵᲇᛶ) + j2) - j);
                int i6 = r0.ᲇᛲᛲᛳ;
                while (true) {
                    if (i >= i6) {
                        j2 = ((long) (r0.ᲇᛲᛲᛳ - r0.ᲈᛵᲇᛶ)) + j;
                        r0 = r0.ᛴᛱᛲᛵ;
                        j = j2;
                    } else {
                        byte b7 = bArr4[i];
                        if (b7 == b5 || b7 == b6) {
                            i2 = r0.ᲈᛵᲇᛶ;
                        } else {
                            i++;
                        }
                    }
                }
            }
            return -1L;
        }
        while (j < this.ᛲᛲᛸᲈ) {
            byte[] bArr5 = r0.ᛶᛴᛵᲁ;
            i = (int) ((((long) r0.ᲈᛵᲇᛶ) + j2) - j);
            int i7 = r0.ᲇᛲᛲᛳ;
            while (true) {
                if (i < i7) {
                    byte b8 = bArr5[i];
                    int length2 = bArr.length;
                    int i8 = 0;
                    while (true) {
                        if (i8 >= length2) {
                            i++;
                        } else if (b8 == bArr[i8]) {
                            i2 = r0.ᲈᛵᲇᛶ;
                        } else {
                            i8++;
                        }
                    }
                } else {
                    j2 = ((long) (r0.ᲇᛲᛲᛳ - r0.ᲈᛵᲇᛶ)) + j;
                    r0 = r0.ᛴᛱᛲᛵ;
                    j = j2;
                }
            }
        }
        return -1L;
        return ((long) (i - i2)) + j;
    }

    public final String ᛸᛳᛶᲁ() {
        return ᛵᛷᛶ(this.ᛲᛲᛸᲈ, ᛱᛶᛵᛷ.ᛶᛴᛵᲁ);
    }

    public final void ᛸᛴᲈᛳ(long j) throws EOFException {
        while (j > 0) {
            ᛶᛳᲁ r0 = this.ᛴᛱᛲᛵ;
            if (r0 == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j, r0.ᲇᛲᛲᛳ - r0.ᲈᛵᲇᛶ);
            long j2 = iMin;
            this.ᛲᛲᛸᲈ -= j2;
            j -= j2;
            int i = r0.ᲈᛵᲇᛶ + iMin;
            r0.ᲈᛵᲇᛶ = i;
            if (i == r0.ᲇᛲᛲᛳ) {
                this.ᛴᛱᛲᛵ = r0.ᛶᛴᛵᲁ();
                ᲀᛱᲀᛲ.ᛶᛴᛵᲁ(r0);
            }
        }
    }

    public final ᲈᲇᛱᲈ ᲀᛵᛵᲁ(long j) throws EOFException {
        if (j < 0 || j > 2147483647L) {
            ᛱᛶᲁᛸ.ᛴᛱᛲᛵ(j, "byteCount: ");
            return null;
        }
        if (this.ᛲᛲᛸᲈ < j) {
            throw new EOFException();
        }
        if (j < 4096) {
            return new ᲈᲇᛱᲈ(ᛴᛱᛲᛵ(j));
        }
        ᲈᲇᛱᲈ r0 = ᛶᛱᛳᛸ((int) j);
        ᛸᛴᲈᛳ(j);
        return r0;
    }

    public final void ᲀᲈᛳᲁ(int i) {
        ᛶᛳᲁ r0 = ᛳᲈᲁᛲ(1);
        byte[] bArr = r0.ᛶᛴᛵᲁ;
        int i2 = r0.ᲇᛲᛲᛳ;
        r0.ᲇᛲᛲᛳ = i2 + 1;
        bArr[i2] = (byte) i;
        this.ᛲᛲᛸᲈ++;
    }

    public final void ᲁᛱᲀᲈ(int i) {
        ᛶᛳᲁ r1 = ᛳᲈᲁᛲ(4);
        byte[] bArr = r1.ᛶᛴᛵᲁ;
        int i2 = r1.ᲇᛲᛲᛳ;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        bArr[i2 + 1] = (byte) ((i >>> 16) & 255);
        bArr[i2 + 2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 3] = (byte) (i & 255);
        r1.ᲇᛲᛲᛳ = i2 + 4;
        this.ᛲᛲᛸᲈ += 4;
    }

    public final long ᲁᛱᲇᛳ() throws EOFException {
        int i;
        if (this.ᛲᛲᛸᲈ == 0) {
            throw new EOFException();
        }
        int i2 = 0;
        boolean z = false;
        long j = 0;
        do {
            ᛶᛳᲁ r7 = this.ᛴᛱᛲᛵ;
            byte[] bArr = r7.ᛶᛴᛵᲁ;
            int i3 = r7.ᲈᛵᲇᛶ;
            int i4 = r7.ᲇᛲᛲᛳ;
            while (i3 < i4) {
                byte b = bArr[i3];
                if (b >= 48 && b <= 57) {
                    i = b - 48;
                } else if (b >= 97 && b <= 102) {
                    i = b - 87;
                } else {
                    if (b < 65 || b > 70) {
                        z = true;
                        if (i2 != 0) {
                            break;
                        }
                        char[] cArr = ᲀᛵᛴᛶ.ᛸᛲᛵᲁ;
                        throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(new String(new char[]{cArr[(b >> 4) & 15], cArr[b & 15]})));
                    }
                    i = b - 55;
                }
                if (((-1152921504606846976L) & j) != 0) {
                    ᲀᛷᛴᛴ r15 = new ᲀᛷᛴᛴ();
                    r15.ᛵᛸᛵᛴ(j);
                    r15.ᲀᲈᛳᲁ(b);
                    throw new NumberFormatException("Number too large: ".concat(r15.ᛸᛳᛶᲁ()));
                }
                j = (j << 4) | ((long) i);
                i3++;
                i2++;
            }
            if (i3 == i4) {
                this.ᛴᛱᛲᛵ = r7.ᛶᛴᛵᲁ();
                ᲀᛱᲀᛲ.ᛶᛴᛵᲁ(r7);
            } else {
                r7.ᲈᛵᲇᛶ = i3;
            }
            if (z) {
                break;
            }
        } while (this.ᛴᛱᛲᛵ != null);
        this.ᛲᛲᛸᲈ -= (long) i2;
        return j;
    }

    @Override // yyds.ᲁᛱᲁᛴ
    public final InputStream ᲁᛵᛵᛶ() {
        return new ᲇᛷᛴᛶ(this, (byte) 0);
    }

    @Override // yyds.ᲁᛱᲁᛴ
    public final boolean ᲁᲈᲁᛶ(long j) {
        return this.ᛲᛲᛸᲈ >= 1048577;
    }

    public final byte ᲇᛲᛲᛳ(long j) {
        ᲁᛲᲇᛳ.ᛸᛲᛵᲁ(this.ᛲᛲᛸᲈ, j, 1L);
        ᛶᛳᲁ r7 = this.ᛴᛱᛲᛵ;
        r7.getClass();
        long j2 = this.ᛲᛲᛸᲈ;
        if (j2 - j < j) {
            while (j2 > j) {
                r7 = r7.ᛲᛲᛸᲈ;
                j2 -= (long) (r7.ᲇᛲᛲᛳ - r7.ᲈᛵᲇᛶ);
            }
            return r7.ᛶᛴᛵᲁ[(int) ((((long) r7.ᲈᛵᲇᛶ) + j) - j2)];
        }
        long j3 = 0;
        while (true) {
            int i = r7.ᲇᛲᛲᛳ;
            int i2 = r7.ᲈᛵᲇᛶ;
            long j4 = ((long) (i - i2)) + j3;
            if (j4 > j) {
                return r7.ᛶᛴᛵᲁ[(int) ((((long) i2) + j) - j3)];
            }
            r7 = r7.ᛴᛱᛲᛵ;
            j3 = j4;
        }
    }

    public final void ᲇᛵᲀᛷ(ᛳᛵᛳᲁ r5) {
        while (r5.ᲈᛶᛱᛳ(8192L, this) != -1) {
        }
    }

    public final byte ᲇᛸᛵᛶ() throws EOFException {
        long j = this.ᛲᛲᛸᲈ;
        if (j == 0) {
            throw new EOFException();
        }
        ᛶᛳᲁ r2 = this.ᛴᛱᛲᛵ;
        int i = r2.ᲈᛵᲇᛶ;
        int i2 = r2.ᲇᛲᛲᛳ;
        int i3 = i + 1;
        byte b = r2.ᛶᛴᛵᲁ[i];
        this.ᛲᛲᛸᲈ = j - 1;
        if (i3 != i2) {
            r2.ᲈᛵᲇᛶ = i3;
            return b;
        }
        this.ᛴᛱᛲᛵ = r2.ᛶᛴᛵᲁ();
        ᲀᛱᲀᛲ.ᛶᛴᛵᲁ(r2);
        return b;
    }

    public final void ᲇᲀᛴᛸ(int i, byte[] bArr) {
        long j = i;
        ᲁᛲᲇᛳ.ᛸᛲᛵᲁ(bArr.length, 0L, j);
        int i2 = 0;
        while (i2 < i) {
            ᛶᛳᲁ r1 = ᛳᲈᲁᛲ(1);
            int iMin = Math.min(i - i2, 8192 - r1.ᲇᛲᛲᛳ);
            int i3 = i2 + iMin;
            ᲁᲇᲁᲈ.ᲇᛱᲈᛵ(bArr, r1.ᛶᛴᛵᲁ, r1.ᲇᛲᛲᛳ, i2, i3);
            r1.ᲇᛲᛲᛳ += iMin;
            i2 = i3;
        }
        this.ᛲᛲᛸᲈ += j;
    }

    public final short ᲇᲈᛱᛵ() throws EOFException {
        long j = this.ᛲᛲᛸᲈ;
        if (j < 2) {
            throw new EOFException();
        }
        ᛶᛳᲁ r4 = this.ᛴᛱᛲᛵ;
        int i = r4.ᲈᛵᲇᛶ;
        int i2 = r4.ᲇᛲᛲᛳ;
        if (i2 - i < 2) {
            return (short) (((ᲇᛸᛵᛶ() & 255) << 8) | (ᲇᛸᛵᛶ() & 255));
        }
        byte[] bArr = r4.ᛶᛴᛵᲁ;
        int i3 = i + 1;
        int i4 = (bArr[i] & 255) << 8;
        int i5 = i + 2;
        int i6 = i4 | (bArr[i3] & 255);
        this.ᛲᛲᛸᲈ = j - 2;
        if (i5 == i2) {
            this.ᛴᛱᛲᛵ = r4.ᛶᛴᛵᲁ();
            ᲀᛱᲀᛲ.ᛶᛴᛵᲁ(r4);
        } else {
            r4.ᲈᛵᲇᛶ = i5;
        }
        return (short) i6;
    }

    @Override // yyds.ᛷᛱᲀᛱ
    public final /* bridge */ /* synthetic */ ᛷᛱᲀᛱ ᲈᛴᛱᲇ(String str) {
        ᛷᲀᛴᛱ(str);
        return this;
    }

    public final boolean ᲈᛵᲇᛶ() {
        return this.ᛲᛲᛸᲈ == 0;
    }

    @Override // yyds.ᛳᛵᛳᲁ
    public final long ᲈᛶᛱᛳ(long j, ᲀᛷᛴᛴ r7) {
        if (j < 0) {
            ᛱᛶᲁᛸ.ᛴᛱᛲᛵ(j, "byteCount < 0: ");
            return 0L;
        }
        long j2 = this.ᛲᛲᛸᲈ;
        if (j2 == 0) {
            return -1L;
        }
        if (j > j2) {
            j = j2;
        }
        r7.ᛶᛲᲁᲀ(j, this);
        return j;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        ᛶᛳᲁ r0 = this.ᛴᛱᛲᛵ;
        if (r0 == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), r0.ᲇᛲᛲᛳ - r0.ᲈᛵᲇᛶ);
        byteBuffer.put(r0.ᛶᛴᛵᲁ, r0.ᲈᛵᲇᛶ, iMin);
        int i = r0.ᲈᛵᲇᛶ + iMin;
        r0.ᲈᛵᲇᛶ = i;
        this.ᛲᛲᛸᲈ -= (long) iMin;
        if (i == r0.ᲇᛲᛲᛳ) {
            this.ᛴᛱᛲᛵ = r0.ᛶᛴᛵᲁ();
            ᲀᛱᲀᛲ.ᛶᛴᛵᲁ(r0);
        }
        return iMin;
    }
}
