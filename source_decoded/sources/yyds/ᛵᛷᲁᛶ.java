package yyds;

import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛷᲁᛶ {
    public final int ᛶᛴᛵᲁ;
    public final byte[] ᛸᛲᛵᲁ;
    public final long ᲇᛲᛲᛳ;
    public final int ᲈᛵᲇᛶ;

    public ᛵᛷᲁᛶ(long j, byte[] bArr, int i, int i2) {
        this.ᛶᛴᛵᲁ = i;
        this.ᲈᛵᲇᛶ = i2;
        this.ᲇᛲᛲᛳ = j;
        this.ᛸᛲᛵᲁ = bArr;
    }

    public static ᛵᛷᲁᛶ ᛶᛴᛵᲁ(long j, ByteOrder byteOrder) {
        long[] jArr = {j};
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[ᲈᛱᛳ.ᲇᲀᛴᛸ[4]]);
        byteBufferWrap.order(byteOrder);
        byteBufferWrap.putInt((int) jArr[0]);
        return new ᛵᛷᲁᛶ(byteBufferWrap.array(), 4, 1);
    }

    public static ᛵᛷᲁᛶ ᲇᛲᛲᛳ(int i, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[ᲈᛱᛳ.ᲇᲀᛴᛸ[3]]);
        byteBufferWrap.order(byteOrder);
        byteBufferWrap.putShort((short) new int[]{i}[0]);
        return new ᛵᛷᲁᛶ(byteBufferWrap.array(), 3, 1);
    }

    public static ᛵᛷᲁᛶ ᲈᛵᲇᛶ(ᲈᛴᛲᛱ r4, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[ᲈᛱᛳ.ᲇᲀᛴᛸ[5]]);
        byteBufferWrap.order(byteOrder);
        ᲈᛴᛲᛱ r5 = new ᲈᛴᛲᛱ[]{r4}[0];
        byteBufferWrap.putInt((int) r5.ᛶᛴᛵᲁ);
        byteBufferWrap.putInt((int) r5.ᲈᛵᲇᛶ);
        return new ᛵᛷᲁᛶ(byteBufferWrap.array(), 5, 1);
    }

    public final String toString() {
        return "(" + ᲈᛱᛳ.ᲁᛵᛵᛶ[this.ᛶᛴᛵᲁ] + ", data length:" + this.ᛸᛲᛵᲁ.length + ")";
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0131 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0105: MOVE (r3 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]) (LINE:262), block:B:72:0x0105 */
    /* JADX WARN: Type inference failed for: r13v14, types: [int[]] */
    /* JADX WARN: Type inference failed for: r13v15, types: [long[]] */
    /* JADX WARN: Type inference failed for: r13v16, types: [yyds.ᲈᛴᛲᛱ[]] */
    /* JADX WARN: Type inference failed for: r13v17, types: [int[]] */
    /* JADX WARN: Type inference failed for: r13v18, types: [int[]] */
    /* JADX WARN: Type inference failed for: r13v19, types: [yyds.ᲈᛴᛲᛱ[]] */
    /* JADX WARN: Type inference failed for: r13v20, types: [double[]] */
    /* JADX WARN: Type inference failed for: r13v21, types: [java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r13v22, types: [double[]] */
    public final Serializable ᛲᛲᛸᲈ(ByteOrder byteOrder) throws Throwable {
        ᲈᛶᛱᛶ r4;
        InputStream inputStream;
        String str;
        byte b;
        ?? r13;
        byte[] bArr = this.ᛸᛲᛵᲁ;
        InputStream inputStream2 = null;
        try {
            try {
                r4 = new ᲈᛶᛱᛶ(bArr);
                try {
                    r4.ᛲᛲᛸᲈ = byteOrder;
                    int i = this.ᛶᛴᛵᲁ;
                    int length = 0;
                    int i2 = this.ᲈᛵᲇᛶ;
                    switch (i) {
                        case 1:
                        case 6:
                            if (bArr.length != 1 || (b = bArr[0]) < 0 || b > 1) {
                                str = new String(bArr, ᲈᛱᛳ.ᛶᛲᲈᲈ);
                                try {
                                    r4.close();
                                    return str;
                                } catch (IOException e) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e);
                                    return str;
                                }
                            }
                            String str2 = new String(new char[]{(char) (b + 48)});
                            try {
                                r4.close();
                                return str2;
                            } catch (IOException e2) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e2);
                                return str2;
                            }
                        case 2:
                        case 7:
                            if (i2 >= ᲈᛱᛳ.ᛱᛸᛷᛸ.length) {
                                int i3 = 0;
                                while (true) {
                                    byte[] bArr2 = ᲈᛱᛳ.ᛱᛸᛷᛸ;
                                    if (i3 >= bArr2.length) {
                                        length = bArr2.length;
                                    } else if (bArr[i3] == bArr2[i3]) {
                                        i3++;
                                    }
                                }
                            }
                            StringBuilder sb = new StringBuilder();
                            while (length < i2) {
                                byte b2 = bArr[length];
                                if (b2 == 0) {
                                    str = sb.toString();
                                    r4.close();
                                    return str;
                                }
                                if (b2 >= 32) {
                                    sb.append((char) b2);
                                } else {
                                    sb.append('?');
                                }
                                length++;
                            }
                            str = sb.toString();
                            r4.close();
                            return str;
                        case 3:
                            r13 = new int[i2];
                            while (length < i2) {
                                r13[length] = r4.readUnsignedShort();
                                length++;
                            }
                            try {
                                r4.close();
                                return r13;
                            } catch (IOException e3) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e3);
                                return r13;
                            }
                        case 4:
                            r13 = new long[i2];
                            while (length < i2) {
                                r13[length] = ((long) r4.readInt()) & 4294967295L;
                                length++;
                            }
                            r4.close();
                            return r13;
                        case 5:
                            r13 = new ᲈᛴᛲᛱ[i2];
                            while (length < i2) {
                                r13[length] = new ᲈᛴᛲᛱ(((long) r4.readInt()) & 4294967295L, ((long) r4.readInt()) & 4294967295L);
                                length++;
                            }
                            r4.close();
                            return r13;
                        case 8:
                            r13 = new int[i2];
                            while (length < i2) {
                                r13[length] = r4.readShort();
                                length++;
                            }
                            r4.close();
                            return r13;
                        case 9:
                            r13 = new int[i2];
                            while (length < i2) {
                                r13[length] = r4.readInt();
                                length++;
                            }
                            r4.close();
                            return r13;
                        case 10:
                            r13 = new ᲈᛴᛲᛱ[i2];
                            while (length < i2) {
                                r13[length] = new ᲈᛴᛲᛱ(r4.readInt(), r4.readInt());
                                length++;
                            }
                            r4.close();
                            return r13;
                        case 11:
                            r13 = new double[i2];
                            while (length < i2) {
                                r13[length] = r4.readFloat();
                                length++;
                            }
                            r4.close();
                            return r13;
                        case 12:
                            r13 = new double[i2];
                            while (length < i2) {
                                r13[length] = r4.readDouble();
                                length++;
                            }
                            r4.close();
                            return r13;
                        default:
                            try {
                                r4.close();
                                return null;
                            } catch (IOException e4) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e4);
                                return null;
                            }
                    }
                } catch (IOException e5) {
                    e = e5;
                    Log.w("ExifInterface", "IOException occurred during reading a value", e);
                    if (r4 != null) {
                        try {
                            r4.close();
                        } catch (IOException e6) {
                            Log.e("ExifInterface", "IOException occurred while closing InputStream", e6);
                        }
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                inputStream2 = inputStream;
                if (inputStream2 != null) {
                    try {
                        inputStream2.close();
                    } catch (IOException e7) {
                        Log.e("ExifInterface", "IOException occurred while closing InputStream", e7);
                    }
                }
                throw th;
            }
        } catch (IOException e8) {
            e = e8;
            r4 = null;
        } catch (Throwable th2) {
            th = th2;
            if (inputStream2 != null) {
                inputStream2.close();
            }
            throw th;
        }
    }

    public final String ᛴᛱᛲᛵ(ByteOrder byteOrder) throws Throwable {
        Object obj = ᛲᛲᛸᲈ(byteOrder);
        if (obj == null) {
            return null;
        }
        if (obj instanceof String) {
            return (String) obj;
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            while (i < jArr.length) {
                sb.append(jArr[i]);
                i++;
                if (i != jArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            while (i < iArr.length) {
                sb.append(iArr[i]);
                i++;
                if (i != iArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            while (i < dArr.length) {
                sb.append(dArr[i]);
                i++;
                if (i != dArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        if (!(obj instanceof ᲈᛴᛲᛱ[])) {
            return null;
        }
        ᲈᛴᛲᛱ[] r5 = (ᲈᛴᛲᛱ[]) obj;
        while (i < r5.length) {
            sb.append(r5[i].ᛶᛴᛵᲁ);
            sb.append('/');
            sb.append(r5[i].ᲈᛵᲇᛶ);
            i++;
            if (i != r5.length) {
                sb.append(",");
            }
        }
        return sb.toString();
    }

    public final double ᛸᛲᛵᲁ(ByteOrder byteOrder) throws Throwable {
        Object obj = ᛲᛲᛸᲈ(byteOrder);
        if (obj == null) {
            throw new NumberFormatException("NULL can't be converted to a double value");
        }
        if (obj instanceof String) {
            return Double.parseDouble((String) obj);
        }
        if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            if (jArr.length == 1) {
                return jArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            if (iArr.length == 1) {
                return iArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            if (dArr.length == 1) {
                return dArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (!(obj instanceof ᲈᛴᛲᛱ[])) {
            throw new NumberFormatException("Couldn't find a double value");
        }
        ᲈᛴᛲᛱ[] r3 = (ᲈᛴᛲᛱ[]) obj;
        if (r3.length != 1) {
            throw new NumberFormatException("There are more than one component");
        }
        ᲈᛴᛲᛱ r4 = r3[0];
        return r4.ᛶᛴᛵᲁ / r4.ᲈᛵᲇᛶ;
    }

    public final int ᲇᛸᛵᛶ(ByteOrder byteOrder) throws Throwable {
        Object obj = ᛲᛲᛸᲈ(byteOrder);
        if (obj == null) {
            throw new NumberFormatException("NULL can't be converted to a integer value");
        }
        if (obj instanceof String) {
            return Integer.parseInt((String) obj);
        }
        if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            if (jArr.length == 1) {
                return (int) jArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (!(obj instanceof int[])) {
            throw new NumberFormatException("Couldn't find a integer value");
        }
        int[] iArr = (int[]) obj;
        if (iArr.length == 1) {
            return iArr[0];
        }
        throw new NumberFormatException("There are more than one component");
    }

    public ᛵᛷᲁᛶ(byte[] bArr, int i, int i2) {
        this(-1L, bArr, i, i2);
    }
}
