package yyds;

import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ᲈᛶᛱᛶ extends InputStream implements DataInput {
    public ByteOrder ᛲᛲᛸᲈ;
    public final DataInputStream ᛴᛱᛲᛵ;
    public byte[] ᛸᛳᛱᛷ;
    public int ᲁᲈᲁᛶ;
    public static final ByteOrder ᲀᛵᛵᲁ = ByteOrder.LITTLE_ENDIAN;
    public static final ByteOrder ᛷᲈᛸᲀ = ByteOrder.BIG_ENDIAN;

    public ᲈᛶᛱᛶ(InputStream inputStream, int i) {
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        this.ᛲᛲᛸᲈ = byteOrder;
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        this.ᛴᛱᛲᛵ = dataInputStream;
        dataInputStream.mark(0);
        this.ᲁᲈᲁᛶ = 0;
        this.ᛲᛲᛸᲈ = byteOrder;
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.ᛴᛱᛲᛵ.available();
    }

    @Override // java.io.InputStream
    public final void mark(int i) {
        throw new UnsupportedOperationException("Mark is currently unsupported");
    }

    @Override // java.io.InputStream
    public final int read() {
        this.ᲁᲈᲁᛶ++;
        return this.ᛴᛱᛲᛵ.read();
    }

    @Override // java.io.DataInput
    public final boolean readBoolean() {
        this.ᲁᲈᲁᛶ++;
        return this.ᛴᛱᛲᛵ.readBoolean();
    }

    @Override // java.io.DataInput
    public final byte readByte() throws IOException {
        this.ᲁᲈᲁᛶ++;
        int i = this.ᛴᛱᛲᛵ.read();
        if (i >= 0) {
            return (byte) i;
        }
        throw new EOFException();
    }

    @Override // java.io.DataInput
    public final char readChar() {
        this.ᲁᲈᲁᛶ += 2;
        return this.ᛴᛱᛲᛵ.readChar();
    }

    @Override // java.io.DataInput
    public final double readDouble() {
        return Double.longBitsToDouble(readLong());
    }

    @Override // java.io.DataInput
    public final float readFloat() {
        return Float.intBitsToFloat(readInt());
    }

    @Override // java.io.DataInput
    public final void readFully(byte[] bArr) throws IOException {
        this.ᲁᲈᲁᛶ += bArr.length;
        this.ᛴᛱᛲᛵ.readFully(bArr);
    }

    @Override // java.io.DataInput
    public final int readInt() throws IOException {
        this.ᲁᲈᲁᛶ += 4;
        DataInputStream dataInputStream = this.ᛴᛱᛲᛵ;
        int i = dataInputStream.read();
        int i2 = dataInputStream.read();
        int i3 = dataInputStream.read();
        int i4 = dataInputStream.read();
        if ((i | i2 | i3 | i4) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.ᛲᛲᛸᲈ;
        if (byteOrder == ᲀᛵᛵᲁ) {
            return (i4 << 24) + (i3 << 16) + (i2 << 8) + i;
        }
        if (byteOrder == ᛷᲈᛸᲀ) {
            return (i << 24) + (i2 << 16) + (i3 << 8) + i4;
        }
        ᛶᲀᲁᛲ.ᛵᛷᛶ(this.ᛲᛲᛸᲈ, "Invalid byte order: ");
        return 0;
    }

    @Override // java.io.DataInput
    public final String readLine() {
        Log.d("ExifInterface", "Currently unsupported");
        return null;
    }

    @Override // java.io.DataInput
    public final long readLong() throws IOException {
        this.ᲁᲈᲁᛶ += 8;
        DataInputStream dataInputStream = this.ᛴᛱᛲᛵ;
        int i = dataInputStream.read();
        int i2 = dataInputStream.read();
        int i3 = dataInputStream.read();
        int i4 = dataInputStream.read();
        int i5 = dataInputStream.read();
        int i6 = dataInputStream.read();
        int i7 = dataInputStream.read();
        int i8 = dataInputStream.read();
        if ((i | i2 | i3 | i4 | i5 | i6 | i7 | i8) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.ᛲᛲᛸᲈ;
        if (byteOrder == ᲀᛵᛵᲁ) {
            return (((long) i8) << 56) + (((long) i7) << 48) + (((long) i6) << 40) + (((long) i5) << 32) + (((long) i4) << 24) + (((long) i3) << 16) + (((long) i2) << 8) + ((long) i);
        }
        if (byteOrder == ᛷᲈᛸᲀ) {
            return (((long) i) << 56) + (((long) i2) << 48) + (((long) i3) << 40) + (((long) i4) << 32) + (((long) i5) << 24) + (((long) i6) << 16) + (((long) i7) << 8) + ((long) i8);
        }
        ᛶᲀᲁᛲ.ᛵᛷᛶ(this.ᛲᛲᛸᲈ, "Invalid byte order: ");
        return 0L;
    }

    @Override // java.io.DataInput
    public final short readShort() throws IOException {
        this.ᲁᲈᲁᛶ += 2;
        DataInputStream dataInputStream = this.ᛴᛱᛲᛵ;
        int i = dataInputStream.read();
        int i2 = dataInputStream.read();
        if ((i | i2) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.ᛲᛲᛸᲈ;
        if (byteOrder == ᲀᛵᛵᲁ) {
            return (short) ((i2 << 8) + i);
        }
        if (byteOrder == ᛷᲈᛸᲀ) {
            return (short) ((i << 8) + i2);
        }
        ᛶᲀᲁᛲ.ᛵᛷᛶ(this.ᛲᛲᛸᲈ, "Invalid byte order: ");
        return (short) 0;
    }

    @Override // java.io.DataInput
    public final String readUTF() {
        this.ᲁᲈᲁᛶ += 2;
        return this.ᛴᛱᛲᛵ.readUTF();
    }

    @Override // java.io.DataInput
    public final int readUnsignedByte() {
        this.ᲁᲈᲁᛶ++;
        return this.ᛴᛱᛲᛵ.readUnsignedByte();
    }

    @Override // java.io.DataInput
    public final int readUnsignedShort() throws IOException {
        this.ᲁᲈᲁᛶ += 2;
        DataInputStream dataInputStream = this.ᛴᛱᛲᛵ;
        int i = dataInputStream.read();
        int i2 = dataInputStream.read();
        if ((i | i2) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.ᛲᛲᛸᲈ;
        if (byteOrder == ᲀᛵᛵᲁ) {
            return (i2 << 8) + i;
        }
        if (byteOrder == ᛷᲈᛸᲀ) {
            return (i << 8) + i2;
        }
        ᛶᲀᲁᛲ.ᛵᛷᛶ(this.ᛲᛲᛸᲈ, "Invalid byte order: ");
        return 0;
    }

    @Override // java.io.InputStream
    public final void reset() {
        throw new UnsupportedOperationException("Reset is currently unsupported");
    }

    @Override // java.io.DataInput
    public final int skipBytes(int i) {
        throw new UnsupportedOperationException("skipBytes is currently unsupported");
    }

    public final void ᲈᛵᲇᛶ(int i) throws IOException {
        int i2 = 0;
        while (i2 < i) {
            int i3 = i - i2;
            DataInputStream dataInputStream = this.ᛴᛱᛲᛵ;
            int iSkip = (int) dataInputStream.skip(i3);
            if (iSkip <= 0) {
                if (this.ᛸᛳᛱᛷ == null) {
                    this.ᛸᛳᛱᛷ = new byte[8192];
                }
                iSkip = dataInputStream.read(this.ᛸᛳᛱᛷ, 0, Math.min(8192, i3));
                if (iSkip == -1) {
                    throw new EOFException(ᲁᛴᛸᛱ.ᲁᛱᲇᛳ("Reached EOF while skipping ", i, " bytes."));
                }
            }
            i2 += iSkip;
        }
        this.ᲁᲈᲁᛶ += i2;
    }

    @Override // java.io.DataInput
    public final void readFully(byte[] bArr, int i, int i2) throws IOException {
        this.ᲁᲈᲁᛶ += i2;
        this.ᛴᛱᛲᛵ.readFully(bArr, i, i2);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.ᛴᛱᛲᛵ.read(bArr, i, i2);
        this.ᲁᲈᲁᛶ += i3;
        return i3;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ᲈᛶᛱᛶ(InputStream inputStream) {
        this(inputStream, 0);
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
    }

    public ᲈᛶᛱᛶ(byte[] bArr) {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        this(byteArrayInputStream, 0);
    }
}
