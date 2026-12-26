package yyds;

import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ᲈᲇᛱᲈ implements Serializable, Comparable {
    public static final ᲈᲇᛱᲈ ᛸᛳᛱᛷ = new ᲈᲇᛱᲈ(new byte[0]);
    public transient int ᛲᛲᛸᲈ;
    public final byte[] ᛴᛱᛲᛵ;
    public transient String ᲁᲈᲁᛶ;

    public ᲈᲇᛱᲈ(byte[] bArr) {
        this.ᛴᛱᛲᛵ = bArr;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        ᲈᲇᛱᲈ r8 = (ᲈᲇᛱᲈ) obj;
        int i = ᲈᛵᲇᛶ();
        int i2 = r8.ᲈᛵᲇᛶ();
        int iMin = Math.min(i, i2);
        for (int i3 = 0; i3 < iMin; i3++) {
            int i4 = ᲇᛸᛵᛶ(i3) & 255;
            int i5 = r8.ᲇᛸᛵᛶ(i3) & 255;
            if (i4 != i5) {
                return i4 < i5 ? -1 : 1;
            }
        }
        if (i == i2) {
            return 0;
        }
        return i < i2 ? -1 : 1;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ᲈᲇᛱᲈ) {
            ᲈᲇᛱᲈ r4 = (ᲈᲇᛱᲈ) obj;
            int i = r4.ᲈᛵᲇᛶ();
            byte[] bArr = this.ᛴᛱᛲᛵ;
            if (i == bArr.length && r4.ᛴᛱᛲᛵ(0, 0, bArr.length, bArr)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i = this.ᛲᛲᛸᲈ;
        if (i != 0) {
            return i;
        }
        int iHashCode = Arrays.hashCode(this.ᛴᛱᛲᛵ);
        this.ᛲᛲᛸᲈ = iHashCode;
        return iHashCode;
    }

    /* JADX WARN: Code duplicated, block: B:163:0x019a A[EDGE_INSN: B:163:0x019a->B:164:0x019b BREAK  A[LOOP:0: B:7:0x000e->B:224:0x000e]] */
    public String toString() {
        byte b;
        int i;
        ᲈᲇᛱᲈ r0 = this;
        byte[] bArr = r0.ᛴᛱᛲᛵ;
        if (bArr.length == 0) {
            return "[size=0]";
        }
        int length = bArr.length;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        loop0: while (i2 < length) {
            byte b2 = bArr[i2];
            if (b2 < 0) {
                if ((b2 >> 5) != -2) {
                    if ((b2 >> 4) != -2) {
                        if ((b2 >> 3) != -2) {
                            if (i4 == 64) {
                                break;
                            }
                            i3 = -1;
                            break;
                        }
                        int i5 = i2 + 3;
                        if (length > i5) {
                            byte b3 = bArr[i2 + 1];
                            if ((b3 & 192) != 128) {
                                if (i4 == 64) {
                                    break;
                                }
                                i3 = -1;
                                break;
                            }
                            byte b4 = bArr[i2 + 2];
                            if ((b4 & 192) != 128) {
                                if (i4 == 64) {
                                    break;
                                }
                                i3 = -1;
                                break;
                            }
                            byte b5 = bArr[i5];
                            if ((b5 & 192) != 128) {
                                if (i4 == 64) {
                                    break;
                                }
                                i3 = -1;
                                break;
                            }
                            int i6 = (((b5 ^ 3678080) ^ (b4 << 6)) ^ (b3 << 12)) ^ (b2 << 18);
                            if (i6 <= 1114111) {
                                if (55296 <= i6 && i6 < 57344) {
                                    if (i4 == 64) {
                                        break;
                                    }
                                    i3 = -1;
                                    break;
                                }
                                if (i6 >= 65536) {
                                    i = i4 + 1;
                                    if (i4 != 64) {
                                        if ((i6 != 10 && i6 != 13 && ((i6 >= 0 && i6 < 32) || (127 <= i6 && i6 < 160))) || i6 == 65533) {
                                            i3 = -1;
                                            break;
                                        }
                                        i3 += i6 < 65536 ? 1 : 2;
                                        i2 += 4;
                                        i4 = i;
                                    } else {
                                        break;
                                    }
                                } else {
                                    if (i4 == 64) {
                                        break;
                                    }
                                    i3 = -1;
                                    break;
                                }
                            } else {
                                if (i4 == 64) {
                                    break;
                                }
                                i3 = -1;
                                break;
                            }
                        } else {
                            if (i4 == 64) {
                                break;
                            }
                            i3 = -1;
                            break;
                        }
                    } else {
                        int i7 = i2 + 2;
                        if (length > i7) {
                            byte b6 = bArr[i2 + 1];
                            if ((b6 & 192) != 128) {
                                if (i4 == 64) {
                                    break;
                                }
                                i3 = -1;
                                break;
                            }
                            byte b7 = bArr[i7];
                            if ((b7 & 192) != 128) {
                                if (i4 == 64) {
                                    break;
                                }
                                i3 = -1;
                                break;
                            }
                            int i8 = ((b7 ^ (-123008)) ^ (b6 << 6)) ^ (b2 << 12);
                            if (i8 >= 2048) {
                                if (55296 <= i8 && i8 < 57344) {
                                    if (i4 == 64) {
                                        break;
                                    }
                                    i3 = -1;
                                    break;
                                }
                                i = i4 + 1;
                                if (i4 != 64) {
                                    if ((i8 != 10 && i8 != 13 && ((i8 >= 0 && i8 < 32) || (127 <= i8 && i8 < 160))) || i8 == 65533) {
                                        i3 = -1;
                                        break;
                                    }
                                    i3 += i8 < 65536 ? 1 : 2;
                                    i2 += 3;
                                    i4 = i;
                                } else {
                                    break;
                                }
                            } else {
                                if (i4 == 64) {
                                    break;
                                }
                                i3 = -1;
                                break;
                            }
                        } else {
                            if (i4 == 64) {
                                break;
                            }
                            i3 = -1;
                            break;
                        }
                    }
                } else {
                    int i9 = i2 + 1;
                    if (length > i9) {
                        byte b8 = bArr[i9];
                        if ((b8 & 192) != 128) {
                            if (i4 == 64) {
                                break;
                            }
                            i3 = -1;
                            break;
                        }
                        int i10 = (b8 ^ 3968) ^ (b2 << 6);
                        if (i10 >= 128) {
                            i = i4 + 1;
                            if (i4 != 64) {
                                if ((i10 != 10 && i10 != 13 && ((i10 >= 0 && i10 < 32) || (127 <= i10 && i10 < 160))) || i10 == 65533) {
                                    i3 = -1;
                                    break;
                                }
                                i3 += i10 < 65536 ? 1 : 2;
                                i2 += 2;
                                i4 = i;
                            } else {
                                break;
                            }
                        } else {
                            if (i4 == 64) {
                                break;
                            }
                            i3 = -1;
                            break;
                        }
                    } else {
                        if (i4 == 64) {
                            break;
                        }
                        i3 = -1;
                        break;
                    }
                }
            } else {
                int i11 = i4 + 1;
                if (i4 != 64) {
                    if ((b2 == 10 || b2 == 13 || ((b2 < 0 || b2 >= 32) && (127 > b2 || b2 >= 160))) && b2 != 65533) {
                        i3 += b2 < 65536 ? 1 : 2;
                        i2++;
                        while (true) {
                            i4 = i11;
                            if (i2 < length && (b = bArr[i2]) >= 0) {
                                i2++;
                                i11 = i4 + 1;
                                if (i4 == 64) {
                                    break loop0;
                                }
                                if ((b == 10 || b == 13 || ((b < 0 || b >= 32) && (127 > b || b >= 160))) && b != 65533) {
                                    i3 += b < 65536 ? 1 : 2;
                                }
                            }
                        }
                    }
                    i3 = -1;
                    break;
                }
                break;
            }
        }
        if (i3 != -1) {
            String str = r0.ᛷᲈᛸᲀ();
            String str2 = ᲇᛱᛴᛱ.ᛶᛲᲈᲈ(ᲇᛱᛴᛱ.ᛶᛲᲈᲈ(ᲇᛱᛴᛱ.ᛶᛲᲈᲈ(str.substring(0, i3), "\\", "\\\\"), "\n", "\\n"), "\r", "\\r");
            if (i3 >= str.length()) {
                return "[text=" + str2 + ']';
            }
            return "[size=" + bArr.length + " text=" + str2 + "…]";
        }
        if (bArr.length <= 64) {
            return "[hex=" + r0.ᲇᛲᛲᛳ() + ']';
        }
        StringBuilder sb = new StringBuilder("[size=");
        sb.append(bArr.length);
        sb.append(" hex=");
        if (64 > bArr.length) {
            ᛱᛶᲁᛸ.ᛲᛲᛸᲈ(ᲁᛸᛵᛴ.ᲁᲈᲁᛶ(new StringBuilder("endIndex > length("), bArr.length, ')'));
            return null;
        }
        if (64 != bArr.length) {
            r0 = new ᲈᲇᛱᲈ(ᲁᲇᲁᲈ.ᛶᛱᛸᛲ(bArr, 0, 64));
        }
        sb.append(r0.ᲇᛲᛲᛳ());
        sb.append("…]");
        return sb.toString();
    }

    public boolean ᛲᛲᛸᲈ(ᲈᲇᛱᲈ r2, int i) {
        return r2.ᛴᛱᛲᛵ(0, 0, i, this.ᛴᛱᛲᛵ);
    }

    public boolean ᛴᛱᛲᛵ(int i, int i2, int i3, byte[] bArr) {
        if (i >= 0) {
            byte[] bArr2 = this.ᛴᛱᛲᛵ;
            if (i <= bArr2.length - i3 && i2 >= 0 && i2 <= bArr.length - i3) {
                for (int i4 = 0; i4 < i3; i4++) {
                    if (bArr2[i4 + i] == bArr[i4 + i2]) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public String ᛶᛴᛵᲁ() {
        byte[] bArr = ᛶᛴᛵᲁ.ᛶᛴᛵᲁ;
        byte[] bArr2 = this.ᛴᛱᛲᛵ;
        byte[] bArr3 = new byte[((bArr2.length + 2) / 3) << 2];
        int length = bArr2.length - (bArr2.length % 3);
        int i = 0;
        int i2 = 0;
        while (i < length) {
            byte b = bArr2[i];
            int i3 = i + 2;
            byte b2 = bArr2[i + 1];
            i += 3;
            byte b3 = bArr2[i3];
            bArr3[i2] = bArr[(b & 255) >> 2];
            bArr3[i2 + 1] = bArr[((b & 3) << 4) | ((b2 & 255) >> 4)];
            int i4 = i2 + 3;
            bArr3[i2 + 2] = bArr[((b2 & 15) << 2) | ((b3 & 255) >> 6)];
            i2 += 4;
            bArr3[i4] = bArr[b3 & 63];
        }
        int length2 = bArr2.length - length;
        if (length2 == 1) {
            byte b4 = bArr2[i];
            bArr3[i2] = bArr[(b4 & 255) >> 2];
            bArr3[i2 + 1] = bArr[(b4 & 3) << 4];
            bArr3[i2 + 2] = 61;
            bArr3[i2 + 3] = 61;
        } else if (length2 == 2) {
            int i5 = i + 1;
            byte b5 = bArr2[i];
            byte b6 = bArr2[i5];
            bArr3[i2] = bArr[(b5 & 255) >> 2];
            bArr3[i2 + 1] = bArr[((b5 & 3) << 4) | ((b6 & 255) >> 4)];
            bArr3[i2 + 2] = bArr[(b6 & 15) << 2];
            bArr3[i2 + 3] = 61;
        }
        return new String(bArr3, ᛱᛶᛵᛷ.ᛶᛴᛵᲁ);
    }

    public final String ᛷᲈᛸᲀ() {
        String str = this.ᲁᲈᲁᛶ;
        if (str != null) {
            return str;
        }
        String str2 = new String(ᛸᛲᛵᲁ(), ᛱᛶᛵᛷ.ᛶᛴᛵᲁ);
        this.ᲁᲈᲁᛶ = str2;
        return str2;
    }

    public byte[] ᛸᛲᛵᲁ() {
        return this.ᛴᛱᛲᛵ;
    }

    public ᲈᲇᛱᲈ ᛸᛳᛱᛷ(int i, int i2) {
        if (i < 0) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("beginIndex < 0");
            return null;
        }
        byte[] bArr = this.ᛴᛱᛲᛵ;
        if (i2 > bArr.length) {
            ᛱᛶᲁᛸ.ᛲᛲᛸᲈ(ᲁᛸᛵᛴ.ᲁᲈᲁᛶ(new StringBuilder("endIndex > length("), bArr.length, ')'));
            return null;
        }
        if (i2 - i >= 0) {
            return (i == 0 && i2 == bArr.length) ? this : new ᲈᲇᛱᲈ(ᲁᲇᲁᲈ.ᛶᛱᛸᛲ(bArr, i, i2));
        }
        ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("endIndex < beginIndex");
        return null;
    }

    public ᲈᲇᛱᲈ ᲀᛵᛵᲁ() {
        int i = 0;
        while (true) {
            byte[] bArr = this.ᛴᛱᛲᛵ;
            if (i >= bArr.length) {
                return this;
            }
            byte b = bArr[i];
            if (b >= 65 && b <= 90) {
                byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                bArrCopyOf[i] = (byte) (b + 32);
                for (int i2 = i + 1; i2 < bArrCopyOf.length; i2++) {
                    byte b2 = bArrCopyOf[i2];
                    if (b2 >= 65 && b2 <= 90) {
                        bArrCopyOf[i2] = (byte) (b2 + 32);
                    }
                }
                return new ᲈᲇᛱᲈ(bArrCopyOf);
            }
            i++;
        }
    }

    public void ᲁᲈᛳᛸ(ᲀᛷᛴᛴ r1, int i) {
        r1.ᲇᲀᛴᛸ(i, this.ᛴᛱᛲᛵ);
    }

    public String ᲁᲈᲁᛶ(Charset charset) {
        return new String(this.ᛴᛱᛲᛵ, charset);
    }

    public String ᲇᛲᛲᛳ() {
        byte[] bArr = this.ᛴᛱᛲᛵ;
        char[] cArr = new char[bArr.length << 1];
        int i = 0;
        for (byte b : bArr) {
            int i2 = i + 1;
            char[] cArr2 = ᲀᛵᛴᛶ.ᛸᛲᛵᲁ;
            cArr[i] = cArr2[(b >> 4) & 15];
            i += 2;
            cArr[i2] = cArr2[b & 15];
        }
        return new String(cArr);
    }

    public byte ᲇᛸᛵᛶ(int i) {
        return this.ᛴᛱᛲᛵ[i];
    }

    public int ᲈᛵᲇᛶ() {
        return this.ᛴᛱᛲᛵ.length;
    }
}
