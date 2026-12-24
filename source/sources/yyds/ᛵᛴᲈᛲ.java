package yyds;

import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CodingErrorAction;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛵᛴᲈᛲ {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public int ᲇᛲᛲᛳ;
    public byte[] ᲈᛵᲇᛶ;

    public ᛵᛴᲈᛲ(byte[] bArr, byte b) {
        this.ᛶᛴᛵᲁ = b;
        switch (b) {
            case 2:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-676341929742336L);
                this.ᲈᛵᲇᛶ = bArr;
                break;
            default:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-654325927383040L);
                this.ᲈᛵᲇᛶ = bArr;
                break;
        }
    }

    public final String toString() {
        switch (this.ᛶᛴᛵᲁ) {
            case 3:
                byte[] bArr = this.ᲈᛵᲇᛶ;
                int i = this.ᲇᛲᛲᛳ;
                byte b = bArr[i];
                StringBuilder sb = new StringBuilder(b << 1);
                for (int i2 = 0; i2 < b; i2++) {
                    int i3 = i2 << 1;
                    byte b2 = bArr[i + i3 + 1];
                    if (b2 == 0) {
                        sb.append('[');
                    } else if (b2 == 1) {
                        sb.append('.');
                    } else if (b2 == 2) {
                        sb.append('*');
                    } else {
                        if (b2 != 3) {
                            throw new AssertionError();
                        }
                        sb.append((int) bArr[i3 + i + 2]);
                        sb.append(';');
                    }
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public final void ᛲᛲᛸᲈ(int i) {
        int i2 = this.ᲇᛲᛲᛳ;
        int i3 = i2 + 1;
        if (i3 > this.ᲈᛵᲇᛶ.length) {
            ᲈᛵᲇᛶ(1);
        }
        this.ᲈᛵᲇᛶ[i2] = (byte) i;
        this.ᲇᛲᛲᛳ = i3;
    }

    public final void ᛴᛱᛲᛵ(int i, int i2, int i3) {
        int i4 = this.ᲇᛲᛲᛳ;
        int i5 = i4 + 5;
        if (i5 > this.ᲈᛵᲇᛶ.length) {
            ᲈᛵᲇᛶ(5);
        }
        byte[] bArr = this.ᲈᛵᲇᛶ;
        bArr[i4] = (byte) i;
        bArr[i4 + 1] = (byte) (i2 >>> 8);
        bArr[i4 + 2] = (byte) i2;
        bArr[i4 + 3] = (byte) (i3 >>> 8);
        bArr[i4 + 4] = (byte) i3;
        this.ᲇᛲᛲᛳ = i5;
    }

    public final byte[] ᛶᛲᲁᲀ() {
        int i = ᲁᲈᛳᛸ();
        if (i >= 0 && i <= 2097152) {
            byte[] bArr = this.ᲈᛵᲇᛶ;
            int length = bArr.length;
            int i2 = this.ᲇᛲᛲᛳ;
            if (i <= length - i2) {
                byte[] bArr2 = ᲁᲇᲁᲈ.ᛶᛱᛸᛲ(bArr, i2, i2 + i);
                this.ᲇᛲᛲᛳ += i;
                return bArr2;
            }
        }
        throw ᛸᛶᲁᛳ.ᛸᛲᛵᲁ();
    }

    public final void ᛶᛴᛵᲁ(String str, int i, int i2) {
        int length = str.length();
        int i3 = i;
        int i4 = i3;
        while (i3 < length) {
            char cCharAt = str.charAt(i3);
            if (cCharAt < 1 || cCharAt > 127) {
                i4 = cCharAt <= 2047 ? i4 + 2 : i4 + 3;
            } else {
                i4++;
            }
            i3++;
        }
        if (i4 > i2) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("UTF8 string too large");
            return;
        }
        int i5 = this.ᲇᛲᛲᛳ;
        int i6 = i5 - i;
        int i7 = i6 - 2;
        if (i7 >= 0) {
            byte[] bArr = this.ᲈᛵᲇᛶ;
            bArr[i7] = (byte) (i4 >>> 8);
            bArr[i6 - 1] = (byte) i4;
        }
        if ((i5 + i4) - i > this.ᲈᛵᲇᛶ.length) {
            ᲈᛵᲇᛶ(i4 - i);
        }
        int i8 = this.ᲇᛲᛲᛳ;
        while (i < length) {
            char cCharAt2 = str.charAt(i);
            if (cCharAt2 < 1 || cCharAt2 > 127) {
                byte[] bArr2 = this.ᲈᛵᲇᛶ;
                int i9 = i8 + 1;
                if (cCharAt2 <= 2047) {
                    bArr2[i8] = (byte) (((cCharAt2 >> 6) & 31) | 192);
                    i8 += 2;
                    bArr2[i9] = (byte) ((cCharAt2 & '?') | 128);
                } else {
                    bArr2[i8] = (byte) (((cCharAt2 >> '\f') & 15) | 224);
                    int i10 = i8 + 2;
                    bArr2[i9] = (byte) (((cCharAt2 >> 6) & 63) | 128);
                    i8 += 3;
                    bArr2[i10] = (byte) ((cCharAt2 & '?') | 128);
                }
            } else {
                this.ᲈᛵᲇᛶ[i8] = (byte) cCharAt2;
                i8++;
            }
            i++;
        }
        this.ᲇᛲᛲᛳ = i8;
    }

    public final int ᛷᲈᛸᲀ() {
        byte b;
        switch (this.ᛶᛴᛵᲁ) {
            case 1:
                int i = this.ᲇᛲᛲᛳ;
                byte[] bArr = this.ᲈᛵᲇᛶ;
                if (i >= bArr.length) {
                    throw ᛵᛲᛸᛴ.ᛶᛴᛵᲁ.ᛷᲈᛸᲀ();
                }
                this.ᲇᛲᛲᛳ = i + 1;
                b = bArr[i];
                break;
                break;
            default:
                int i2 = this.ᲇᛲᛲᛳ;
                byte[] bArr2 = this.ᲈᛵᲇᛶ;
                if (i2 >= bArr2.length) {
                    throw ᛸᛶᲁᛳ.ᛸᛲᛵᲁ();
                }
                this.ᲇᛲᛲᛳ = i2 + 1;
                b = bArr2[i2];
                break;
                break;
        }
        return b & 255;
    }

    public final void ᛸᛲᛵᲁ(int i, int i2) {
        int i3 = this.ᲇᛲᛲᛳ;
        int i4 = i3 + 4;
        if (i4 > this.ᲈᛵᲇᛶ.length) {
            ᲈᛵᲇᛶ(4);
        }
        byte[] bArr = this.ᲈᛵᲇᛶ;
        bArr[i3] = 15;
        bArr[i3 + 1] = (byte) i;
        bArr[i3 + 2] = (byte) (i2 >>> 8);
        bArr[i3 + 3] = (byte) i2;
        this.ᲇᛲᛲᛳ = i4;
    }

    public final void ᛸᛳᛱᛷ(int i) {
        int i2 = this.ᲇᛲᛲᛳ;
        int i3 = i2 + 4;
        if (i3 > this.ᲈᛵᲇᛶ.length) {
            ᲈᛵᲇᛶ(4);
        }
        byte[] bArr = this.ᲈᛵᲇᛶ;
        bArr[i2] = (byte) (i >>> 24);
        bArr[i2 + 1] = (byte) (i >>> 16);
        bArr[i2 + 2] = (byte) (i >>> 8);
        bArr[i2 + 3] = (byte) i;
        this.ᲇᛲᛲᛳ = i3;
    }

    public final void ᲀᛵᛵᲁ(int i) {
        int i2 = this.ᲇᛲᛲᛳ;
        int i3 = i2 + 2;
        if (i3 > this.ᲈᛵᲇᛶ.length) {
            ᲈᛵᲇᛶ(2);
        }
        byte[] bArr = this.ᲈᛵᲇᛶ;
        bArr[i2] = (byte) (i >>> 8);
        bArr[i2 + 1] = (byte) i;
        this.ᲇᛲᛲᛳ = i3;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Type inference failed for: r8v15, types: [byte[], java.io.Serializable] */
    public final Serializable ᲁᛱᲇᛳ(int i) {
        if (i > 32) {
            throw ᛸᛶᲁᛳ.ᛸᛲᛵᲁ();
        }
        long j = 0;
        int i2 = 0;
        switch (ᛷᲈᛸᲀ()) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return null;
            case 1:
                return Boolean.FALSE;
            case 2:
                return Boolean.TRUE;
            case 3:
                return Integer.valueOf(ᲁᲈᛳᛸ());
            case 4:
                while (i2 < 8) {
                    j = (j << 8) | ((long) ᛷᲈᛸᲀ());
                    i2++;
                }
                return Long.valueOf(j);
            case 5:
                while (i2 < 8) {
                    j = (j << 8) | ((long) ᛷᲈᛸᲀ());
                    i2++;
                }
                return Double.valueOf(Double.longBitsToDouble(j));
            case 6:
                byte[] bArr = ᛶᛲᲁᲀ();
                try {
                    CharsetDecoder charsetDecoderNewDecoder = ᛱᛶᛵᛷ.ᛶᛴᛵᲁ.newDecoder();
                    CodingErrorAction codingErrorAction = CodingErrorAction.REPORT;
                    return charsetDecoderNewDecoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction).decode(ByteBuffer.wrap(bArr)).toString();
                } catch (Exception unused) {
                    throw ᛸᛶᲁᛳ.ᛸᛲᛵᲁ();
                }
            case 7:
                return ᛶᛲᲁᲀ();
            case 8:
                int i3 = ᲁᲈᛳᛸ();
                if (i3 < 0 || i3 >= 10001) {
                    throw ᛸᛶᲁᛳ.ᛸᛲᛵᲁ();
                }
                ArrayList arrayList = new ArrayList(i3);
                while (i2 < i3) {
                    arrayList.add(ᲁᛱᲇᛳ(i + 1));
                    i2++;
                }
                return arrayList;
            case 9:
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                int i4 = ᲁᲈᛳᛸ();
                if (i4 < 0 || i4 >= 10001) {
                    throw ᛸᛶᲁᛳ.ᛸᛲᛵᲁ();
                }
                while (i2 < i4) {
                    int i5 = i + 1;
                    linkedHashMap.put(ᲁᛱᲇᛳ(i5), ᲁᛱᲇᛳ(i5));
                    i2++;
                }
                return linkedHashMap;
            case 10:
                int i6 = i + 1;
                return new ᲇᲀᛶᛲ(ᲁᛱᲇᛳ(i6), ᲁᛱᲇᛳ(i6));
            default:
                throw ᛸᛶᲁᛳ.ᛸᛲᛵᲁ();
        }
    }

    public final int ᲁᲈᛳᛸ() {
        return (ᛷᲈᛸᲀ() << 24) | (ᛷᲈᛸᲀ() << 16) | (ᛷᲈᛸᲀ() << 8) | ᛷᲈᛸᲀ();
    }

    public final void ᲁᲈᲁᛶ(byte[] bArr, int i, int i2) {
        if (this.ᲇᛲᛲᛳ + i2 > this.ᲈᛵᲇᛶ.length) {
            ᲈᛵᲇᛶ(i2);
        }
        if (bArr != null) {
            System.arraycopy(bArr, i, this.ᲈᛵᲇᛶ, this.ᲇᛲᛲᛳ, i2);
        }
        this.ᲇᛲᛲᛳ += i2;
    }

    public final void ᲇᛲᛲᛳ(int i, int i2) {
        int i3 = this.ᲇᛲᛲᛳ;
        int i4 = i3 + 2;
        if (i4 > this.ᲈᛵᲇᛶ.length) {
            ᲈᛵᲇᛶ(2);
        }
        byte[] bArr = this.ᲈᛵᲇᛶ;
        bArr[i3] = (byte) i;
        bArr[i3 + 1] = (byte) i2;
        this.ᲇᛲᛲᛳ = i4;
    }

    public final void ᲇᛸᛵᛶ(int i, int i2) {
        int i3 = this.ᲇᛲᛲᛳ;
        int i4 = i3 + 3;
        if (i4 > this.ᲈᛵᲇᛶ.length) {
            ᲈᛵᲇᛶ(3);
        }
        byte[] bArr = this.ᲈᛵᲇᛶ;
        bArr[i3] = (byte) i;
        bArr[i3 + 1] = (byte) (i2 >>> 8);
        bArr[i3 + 2] = (byte) i2;
        this.ᲇᛲᛲᛳ = i4;
    }

    public final void ᲈᛵᲇᛶ(int i) {
        int i2 = this.ᲇᛲᛲᛳ;
        byte[] bArr = this.ᲈᛵᲇᛶ;
        if (i2 > bArr.length) {
            throw new AssertionError("Internal error");
        }
        int length = bArr.length << 1;
        int i3 = i + i2;
        if (length <= i3) {
            length = i3;
        }
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, i2);
        this.ᲈᛵᲇᛶ = bArr2;
    }

    public ᛵᛴᲈᛲ() {
        this.ᛶᛴᛵᲁ = (byte) 0;
        this.ᲈᛵᲇᛶ = new byte[64];
    }

    public ᛵᛴᲈᛲ(int i, byte[] bArr) {
        this.ᛶᛴᛵᲁ = (byte) 3;
        this.ᲈᛵᲇᛶ = bArr;
        this.ᲇᛲᛲᛳ = i;
    }

    public /* synthetic */ ᛵᛴᲈᛲ(boolean z) {
        this.ᛶᛴᛵᲁ = (byte) 0;
    }
}
