package yyds;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛸᲀᲁ extends OutputStream {
    public byte[] ᛲᛲᛸᲈ;
    public final FileOutputStream ᛴᛱᛲᛵ;
    public int ᛸᛳᛱᛷ;
    public final ᛶᛸᲀᲀ ᲁᲈᲁᛶ;

    public ᲇᛸᲀᲁ(FileOutputStream fileOutputStream, ᛶᛸᲀᲀ r3) {
        this.ᛴᛱᛲᛵ = fileOutputStream;
        this.ᲁᲈᲁᛶ = r3;
        this.ᛲᛲᛸᲈ = (byte[]) r3.ᲇᛲᛲᛳ(byte[].class, 65536);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        FileOutputStream fileOutputStream = this.ᛴᛱᛲᛵ;
        try {
            flush();
            fileOutputStream.close();
            byte[] bArr = this.ᛲᛲᛸᲈ;
            if (bArr != null) {
                this.ᲁᲈᲁᛶ.ᛲᛲᛸᲈ(bArr);
                this.ᛲᛲᛸᲈ = null;
            }
        } catch (Throwable th) {
            fileOutputStream.close();
            throw th;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() throws IOException {
        int i = this.ᛸᛳᛱᛷ;
        FileOutputStream fileOutputStream = this.ᛴᛱᛲᛵ;
        if (i > 0) {
            fileOutputStream.write(this.ᛲᛲᛸᲈ, 0, i);
            this.ᛸᛳᛱᛷ = 0;
        }
        fileOutputStream.flush();
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) throws IOException {
        int i3 = 0;
        do {
            int i4 = i2 - i3;
            int i5 = i + i3;
            int i6 = this.ᛸᛳᛱᛷ;
            FileOutputStream fileOutputStream = this.ᛴᛱᛲᛵ;
            if (i6 == 0 && i4 >= this.ᛲᛲᛸᲈ.length) {
                fileOutputStream.write(bArr, i5, i4);
                return;
            }
            int iMin = Math.min(i4, this.ᛲᛲᛸᲈ.length - i6);
            System.arraycopy(bArr, i5, this.ᛲᛲᛸᲈ, this.ᛸᛳᛱᛷ, iMin);
            int i7 = this.ᛸᛳᛱᛷ + iMin;
            this.ᛸᛳᛱᛷ = i7;
            i3 += iMin;
            byte[] bArr2 = this.ᛲᛲᛸᲈ;
            if (i7 == bArr2.length && i7 > 0) {
                fileOutputStream.write(bArr2, 0, i7);
                this.ᛸᛳᛱᛷ = 0;
            }
        } while (i3 < i2);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public final void write(int i) throws IOException {
        byte[] bArr = this.ᛲᛲᛸᲈ;
        int i2 = this.ᛸᛳᛱᛷ;
        int i3 = i2 + 1;
        this.ᛸᛳᛱᛷ = i3;
        bArr[i2] = (byte) i;
        if (i3 != bArr.length || i3 <= 0) {
            return;
        }
        this.ᛴᛱᛲᛵ.write(bArr, 0, i3);
        this.ᛸᛳᛱᛷ = 0;
    }
}
