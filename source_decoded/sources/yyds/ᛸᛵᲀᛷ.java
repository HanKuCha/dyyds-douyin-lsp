package yyds;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛵᲀᛷ extends FilterInputStream {
    public int ᛲᛲᛸᲈ;
    public volatile byte[] ᛴᛱᛲᛵ;
    public final ᛶᛸᲀᲀ ᛷᲈᛸᲀ;
    public int ᛸᛳᛱᛷ;
    public int ᲀᛵᛵᲁ;
    public int ᲁᲈᲁᛶ;

    public ᛸᛵᲀᛷ(InputStream inputStream, ᛶᛸᲀᲀ r3) {
        super(inputStream);
        this.ᛸᛳᛱᛷ = -1;
        this.ᛷᲈᛸᲀ = r3;
        this.ᛴᛱᛲᛵ = (byte[]) r3.ᲇᛲᛲᛳ(byte[].class, 65536);
    }

    public static void ᛸᛲᛵᲁ() throws IOException {
        throw new IOException("BufferedInputStream is closed");
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int available() {
        InputStream inputStream;
        inputStream = ((FilterInputStream) this).in;
        if (this.ᛴᛱᛲᛵ == null || inputStream == null) {
            ᛸᛲᛵᲁ();
            throw null;
        }
        return (this.ᛲᛲᛸᲈ - this.ᲀᛵᛵᲁ) + inputStream.available();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.ᛴᛱᛲᛵ != null) {
            this.ᛷᲈᛸᲀ.ᛲᛲᛸᲈ(this.ᛴᛱᛲᛵ);
            this.ᛴᛱᛲᛵ = null;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        ((FilterInputStream) this).in = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void mark(int i) {
        this.ᲁᲈᲁᛶ = Math.max(this.ᲁᲈᲁᛶ, i);
        this.ᛸᛳᛱᛷ = this.ᲀᛵᛵᲁ;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return true;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read(byte[] bArr, int i, int i2) {
        int i3;
        int i4;
        byte[] bArr2 = this.ᛴᛱᛲᛵ;
        if (bArr2 == null) {
            ᛸᛲᛵᲁ();
            throw null;
        }
        if (i2 == 0) {
            return 0;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream == null) {
            ᛸᛲᛵᲁ();
            throw null;
        }
        int i5 = this.ᲀᛵᛵᲁ;
        int i6 = this.ᛲᛲᛸᲈ;
        if (i5 < i6) {
            int i7 = i6 - i5;
            if (i7 >= i2) {
                i7 = i2;
            }
            System.arraycopy(bArr2, i5, bArr, i, i7);
            this.ᲀᛵᛵᲁ += i7;
            if (i7 == i2 || inputStream.available() == 0) {
                return i7;
            }
            i += i7;
            i3 = i2 - i7;
        } else {
            i3 = i2;
        }
        while (true) {
            if (this.ᛸᛳᛱᛷ == -1 && i3 >= bArr2.length) {
                i4 = inputStream.read(bArr, i, i3);
                if (i4 == -1) {
                    return i3 != i2 ? i2 - i3 : -1;
                }
            } else {
                if (ᲈᛵᲇᛶ(inputStream, bArr2) == -1) {
                    return i3 != i2 ? i2 - i3 : -1;
                }
                if (bArr2 != this.ᛴᛱᛲᛵ && (bArr2 = this.ᛴᛱᛲᛵ) == null) {
                    ᛸᛲᛵᲁ();
                    throw null;
                }
                int i8 = this.ᛲᛲᛸᲈ;
                int i9 = this.ᲀᛵᛵᲁ;
                i4 = i8 - i9;
                if (i4 >= i3) {
                    i4 = i3;
                }
                System.arraycopy(bArr2, i9, bArr, i, i4);
                this.ᲀᛵᛵᲁ += i4;
            }
            i3 -= i4;
            if (i3 == 0) {
                return i2;
            }
            if (inputStream.available() == 0) {
                return i2 - i3;
            }
            i += i4;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void reset() {
        if (this.ᛴᛱᛲᛵ == null) {
            throw new IOException("Stream is closed");
        }
        int i = this.ᛸᛳᛱᛷ;
        if (-1 == i) {
            throw new ᛸᛷᛷᛳ("Mark has been invalidated, pos: " + this.ᲀᛵᛵᲁ + " markLimit: " + this.ᲁᲈᲁᛶ);
        }
        this.ᲀᛵᛵᲁ = i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized long skip(long j) {
        if (j < 1) {
            return 0L;
        }
        byte[] bArr = this.ᛴᛱᛲᛵ;
        if (bArr == null) {
            ᛸᛲᛵᲁ();
            throw null;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream == null) {
            ᛸᛲᛵᲁ();
            throw null;
        }
        int i = this.ᛲᛲᛸᲈ;
        int i2 = this.ᲀᛵᛵᲁ;
        if (i - i2 >= j) {
            this.ᲀᛵᛵᲁ = (int) (((long) i2) + j);
            return j;
        }
        long j2 = ((long) i) - ((long) i2);
        this.ᲀᛵᛵᲁ = i;
        if (this.ᛸᛳᛱᛷ == -1 || j > this.ᲁᲈᲁᛶ) {
            long jSkip = inputStream.skip(j - j2);
            if (jSkip > 0) {
                this.ᛸᛳᛱᛷ = -1;
            }
            return j2 + jSkip;
        }
        if (ᲈᛵᲇᛶ(inputStream, bArr) == -1) {
            return j2;
        }
        int i3 = this.ᛲᛲᛸᲈ;
        int i4 = this.ᲀᛵᛵᲁ;
        if (i3 - i4 >= j - j2) {
            this.ᲀᛵᛵᲁ = (int) ((((long) i4) + j) - j2);
            return j;
        }
        long j3 = (j2 + ((long) i3)) - ((long) i4);
        this.ᲀᛵᛵᲁ = i3;
        return j3;
    }

    public final synchronized void ᲇᛲᛲᛳ() {
        if (this.ᛴᛱᛲᛵ != null) {
            this.ᛷᲈᛸᲀ.ᛲᛲᛸᲈ(this.ᛴᛱᛲᛵ);
            this.ᛴᛱᛲᛵ = null;
        }
    }

    public final int ᲈᛵᲇᛶ(InputStream inputStream, byte[] bArr) throws IOException {
        int i = this.ᛸᛳᛱᛷ;
        if (i != -1) {
            int i2 = this.ᲀᛵᛵᲁ - i;
            int i3 = this.ᲁᲈᲁᛶ;
            if (i2 < i3) {
                if (i == 0 && i3 > bArr.length && this.ᛲᛲᛸᲈ == bArr.length) {
                    int length = bArr.length << 1;
                    if (length <= i3) {
                        i3 = length;
                    }
                    byte[] bArr2 = (byte[]) this.ᛷᲈᛸᲀ.ᲇᛲᛲᛳ(byte[].class, i3);
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    this.ᛴᛱᛲᛵ = bArr2;
                    this.ᛷᲈᛸᲀ.ᛲᛲᛸᲈ(bArr);
                    bArr = bArr2;
                } else if (i > 0) {
                    System.arraycopy(bArr, i, bArr, 0, bArr.length - i);
                }
                int i4 = this.ᲀᛵᛵᲁ - this.ᛸᛳᛱᛷ;
                this.ᲀᛵᛵᲁ = i4;
                this.ᛸᛳᛱᛷ = 0;
                this.ᛲᛲᛸᲈ = 0;
                int i5 = inputStream.read(bArr, i4, bArr.length - i4);
                int i6 = this.ᲀᛵᛵᲁ;
                if (i5 > 0) {
                    i6 += i5;
                }
                this.ᛲᛲᛸᲈ = i6;
                return i5;
            }
        }
        int i7 = inputStream.read(bArr);
        if (i7 > 0) {
            this.ᛸᛳᛱᛷ = -1;
            this.ᲀᛵᛵᲁ = 0;
            this.ᛲᛲᛸᲈ = i7;
        }
        return i7;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read() {
        byte[] bArr = this.ᛴᛱᛲᛵ;
        InputStream inputStream = ((FilterInputStream) this).in;
        if (bArr != null && inputStream != null) {
            if (this.ᲀᛵᛵᲁ >= this.ᛲᛲᛸᲈ && ᲈᛵᲇᛶ(inputStream, bArr) == -1) {
                return -1;
            }
            if (bArr != this.ᛴᛱᛲᛵ && (bArr = this.ᛴᛱᛲᛵ) == null) {
                ᛸᛲᛵᲁ();
                throw null;
            }
            int i = this.ᛲᛲᛸᲈ;
            int i2 = this.ᲀᛵᛵᲁ;
            if (i - i2 <= 0) {
                return -1;
            }
            this.ᲀᛵᛵᲁ = i2 + 1;
            return bArr[i2] & 255;
        }
        ᛸᛲᛵᲁ();
        throw null;
    }
}
