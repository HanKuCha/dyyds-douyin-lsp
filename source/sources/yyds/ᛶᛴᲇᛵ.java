package yyds;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛶᛴᲇᛵ {
    public final String ᛶᛴᛵᲁ;

    static {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1416339025039360L);
    }

    public ᛶᛴᲇᛵ(String str) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1415106369425408L);
        this.ᛶᛴᛵᲁ = str;
    }

    public static List ᛲᛴᲁᛷ(RandomAccessFile randomAccessFile, long j, long j2) throws IOException {
        long j3;
        if (j >= 0 && j2 >= j && j2 <= randomAccessFile.length()) {
            ArrayList arrayList = new ArrayList();
            long j4 = j;
            while (ᛶᛴᛵᲁ(j4, 8L, j2)) {
                if (arrayList.size() < 100000) {
                    randomAccessFile.seek(j4);
                    byte[] bArr = new byte[8];
                    if (randomAccessFile.read(bArr) != 8) {
                        break;
                    }
                    ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, 0, 4);
                    ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
                    long j5 = ((long) byteBufferWrap.order(byteOrder).getInt()) & 4294967295L;
                    String str = new String(bArr, 4, 4, ᛱᛶᛵᛷ.ᛸᛲᛵᲁ);
                    if (j5 != 1) {
                        if (j5 == 0) {
                            j5 = j2 - j4;
                        }
                        j3 = 8;
                    } else {
                        if (!ᛶᛴᛵᲁ(j4, 16L, j2)) {
                            break;
                        }
                        byte[] bArr2 = new byte[8];
                        if (randomAccessFile.read(bArr2) != 8) {
                            break;
                        }
                        j5 = ByteBuffer.wrap(bArr2).order(byteOrder).getLong();
                        j3 = 16;
                    }
                    long j6 = j5;
                    if (j6 < j3 || j6 > j2 - j4) {
                        break;
                    }
                    long j7 = j3;
                    long j8 = j4;
                    long j9 = j8 + j6;
                    arrayList.add(new ᛱᛷᛸᛳ(str, j8, j6, j7 + j8, j9));
                    j4 = j9;
                }
            }
            return arrayList;
        }
        return ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
    }

    public static LinkedHashSet ᛴᛱᛲᛵ(RandomAccessFile randomAccessFile, ᛱᛷᛸᛳ r23, int i, int i2) throws IOException {
        int i3;
        Integer num;
        if (!ᛶᛴᛵᲁ(r23.ᛸᛲᛵᲁ, 8L, r23.ᲇᛸᛵᛶ)) {
            return null;
        }
        randomAccessFile.seek(r23.ᛸᛲᛵᲁ);
        int unsignedByte = randomAccessFile.readUnsignedByte();
        int unsignedByte2 = (randomAccessFile.readUnsignedByte() << 16) | (randomAccessFile.readUnsignedByte() << 8) | randomAccessFile.readUnsignedByte();
        if (unsignedByte == 0) {
            i3 = 2;
        } else {
            if (unsignedByte != 1) {
                return null;
            }
            i3 = 4;
        }
        int i4 = (unsignedByte2 & 1) != 0 ? 2 : 1;
        int i5 = i4 == 2 ? 32767 : 127;
        long j = ((long) randomAccessFile.readInt()) & 4294967295L;
        if (j > 100000) {
            return null;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int i6 = (int) j;
        for (int i7 = 0; i7 < i6; i7++) {
            if (!ᛶᛴᛵᲁ(randomAccessFile.getFilePointer(), ((long) i3) + 1, r23.ᲇᛸᛵᛶ) || (num = ᲇᲈᛱᛵ(randomAccessFile, i3)) == null) {
                return null;
            }
            int iIntValue = num.intValue();
            int unsignedByte3 = randomAccessFile.readUnsignedByte();
            if (!ᛶᛴᛵᲁ(randomAccessFile.getFilePointer(), ((long) unsignedByte3) * ((long) i4), r23.ᲇᛸᛵᛶ)) {
                return null;
            }
            for (int i8 = 0; i8 < unsignedByte3; i8++) {
                int unsignedShort = (i4 == 2 ? randomAccessFile.readUnsignedShort() : randomAccessFile.readUnsignedByte()) & i5;
                if (unsignedShort > i) {
                    return null;
                }
                if (iIntValue == i2 && unsignedShort != 0) {
                    linkedHashSet.add(Integer.valueOf(unsignedShort));
                }
            }
        }
        return linkedHashSet;
    }

    public static Long ᛵᛷᛶ(RandomAccessFile randomAccessFile, int i, long j) {
        long j2 = 0;
        if (i == 0) {
            return 0L;
        }
        if (1 > i || i >= 9 || !ᛶᛴᛵᲁ(randomAccessFile.getFilePointer(), i, j)) {
            return null;
        }
        for (int i2 = 0; i2 < i; i2++) {
            long unsignedByte = randomAccessFile.readUnsignedByte();
            if (j2 > (Long.MAX_VALUE - unsignedByte) / 256) {
                return null;
            }
            j2 = (j2 << 8) + unsignedByte;
        }
        return Long.valueOf(j2);
    }

    public static LinkedHashSet ᛶᛲᲁᲀ(RandomAccessFile randomAccessFile, ᛱᛷᛸᛳ r25, int i, LinkedHashSet linkedHashSet) throws IOException {
        int i2;
        Integer num;
        if (!ᛶᛴᛵᲁ(r25.ᛸᛲᛵᲁ, 8L, r25.ᲇᛸᛵᛶ)) {
            return null;
        }
        randomAccessFile.seek(r25.ᛸᛲᛵᲁ);
        int unsignedByte = randomAccessFile.readUnsignedByte();
        int unsignedByte2 = (randomAccessFile.readUnsignedByte() << 16) | (randomAccessFile.readUnsignedByte() << 8) | randomAccessFile.readUnsignedByte();
        if (unsignedByte == 0) {
            i2 = 2;
        } else {
            if (unsignedByte != 1) {
                return null;
            }
            i2 = 4;
        }
        int i3 = (unsignedByte2 & 1) != 0 ? 2 : 1;
        int i4 = i3 == 2 ? 32767 : 127;
        long j = ((long) randomAccessFile.readInt()) & 4294967295L;
        if (j > 100000) {
            return null;
        }
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        int i5 = (int) j;
        int i6 = 0;
        while (i6 < i5) {
            int i7 = i4;
            if (!ᛶᛴᛵᲁ(randomAccessFile.getFilePointer(), ((long) i2) + 1, r25.ᲇᛸᛵᛶ) || (num = ᲇᲈᛱᛵ(randomAccessFile, i2)) == null) {
                return null;
            }
            int unsignedByte3 = randomAccessFile.readUnsignedByte();
            if (!ᛶᛴᛵᲁ(randomAccessFile.getFilePointer(), ((long) unsignedByte3) * ((long) i3), r25.ᲇᛸᛵᛶ)) {
                return null;
            }
            boolean z = false;
            for (int i8 = 0; i8 < unsignedByte3; i8++) {
                int unsignedShort = (i3 == 2 ? randomAccessFile.readUnsignedShort() : randomAccessFile.readUnsignedByte()) & i7;
                if (unsignedShort > i) {
                    return null;
                }
                if (linkedHashSet.contains(Integer.valueOf(unsignedShort))) {
                    z = true;
                }
            }
            if (z) {
                linkedHashSet2.add(num);
            }
            i6++;
            i4 = i7;
        }
        return linkedHashSet2;
    }

    public static boolean ᛶᛴᛵᲁ(long j, long j2, long j3) {
        return j >= 0 && j2 >= 0 && j <= j3 && j2 <= j3 - j;
    }

    public static ArrayList ᛷᲈᛸᲀ(RandomAccessFile randomAccessFile, ᛱᛷᛸᛳ r37, int i, ᛱᛷᛸᛳ r39) throws IOException {
        long unsignedShort;
        Integer num;
        int i2;
        int unsignedShort2;
        ArrayList arrayList;
        Long l;
        char c;
        long j;
        Long lValueOf;
        RandomAccessFile randomAccessFile2 = randomAccessFile;
        ᛱᛷᛸᛳ r1 = r37;
        long j2 = r1.ᛸᛲᛵᲁ;
        long j3 = r1.ᲇᛸᛵᛶ;
        if (ᛶᛴᛵᲁ(j2, 6L, j3)) {
            randomAccessFile2.seek(r1.ᛸᛲᛵᲁ);
            int unsignedByte = randomAccessFile2.readUnsignedByte();
            int unsignedByte2 = (randomAccessFile2.readUnsignedByte() << 16) | (randomAccessFile2.readUnsignedByte() << 8) | randomAccessFile2.readUnsignedByte();
            if (unsignedByte >= 0 && unsignedByte < 3 && unsignedByte2 == 0) {
                int unsignedByte3 = randomAccessFile2.readUnsignedByte();
                int i3 = unsignedByte3 >>> 4;
                int i4 = unsignedByte3 & 15;
                int unsignedByte4 = randomAccessFile2.readUnsignedByte();
                int i5 = unsignedByte4 >>> 4;
                int i6 = unsignedByte4 & 15;
                int i7 = 2;
                if (unsignedByte != 1 && unsignedByte != 2) {
                    if (i6 != 0) {
                        return null;
                    }
                    i6 = 0;
                }
                if (!ᛱᛲᛷᲀ.ᲁᛵᛵᛶ(0, 4, 8).contains(Integer.valueOf(i3)) || !ᛱᛲᛷᲀ.ᲁᛵᛵᛶ(4, 8).contains(Integer.valueOf(i4)) || !ᛱᛲᛷᲀ.ᲁᛵᛵᛶ(0, 4, 8).contains(Integer.valueOf(i5)) || !ᛱᛲᛷᲀ.ᲁᛵᛵᛶ(0, 4, 8).contains(Integer.valueOf(i6))) {
                    return null;
                }
                if (unsignedByte < 2) {
                    if (!ᛶᛴᛵᲁ(randomAccessFile2.getFilePointer(), 2L, r1.ᲇᛸᛵᛶ)) {
                        return null;
                    }
                    unsignedShort = randomAccessFile2.readUnsignedShort();
                } else {
                    if (!ᛶᛴᛵᲁ(randomAccessFile2.getFilePointer(), 4L, r1.ᲇᛸᛵᛶ)) {
                        return null;
                    }
                    unsignedShort = ((long) randomAccessFile2.readInt()) & 4294967295L;
                }
                if (unsignedShort > 100000) {
                    return null;
                }
                int i8 = (int) unsignedShort;
                int i9 = 0;
                while (i9 < i8) {
                    int i10 = unsignedByte < i7 ? i7 : 4;
                    int i11 = i4;
                    if (!ᛶᛴᛵᲁ(randomAccessFile2.getFilePointer(), i10, r1.ᲇᛸᛵᛶ) || (num = ᲇᲈᛱᛵ(randomAccessFile2, i10)) == null) {
                        return null;
                    }
                    int iIntValue = num.intValue();
                    if (unsignedByte != 1 && unsignedByte != 2) {
                        i2 = 0;
                    } else {
                        if (!ᛶᛴᛵᲁ(randomAccessFile2.getFilePointer(), 2L, r1.ᲇᛸᛵᛶ)) {
                            return null;
                        }
                        int unsignedShort3 = randomAccessFile2.readUnsignedShort();
                        if ((65520 & unsignedShort3) != 0) {
                            return null;
                        }
                        i2 = unsignedShort3 & 15;
                    }
                    if (!ᛶᛴᛵᲁ(randomAccessFile2.getFilePointer(), 2L, r1.ᲇᛸᛵᛶ)) {
                        return null;
                    }
                    int unsignedShort4 = randomAccessFile2.readUnsignedShort();
                    Long l2 = ᛵᛷᛶ(randomAccessFile2, i5, j3);
                    if (l2 == null) {
                        return null;
                    }
                    long jLongValue = l2.longValue();
                    int i12 = i8;
                    int i13 = i9;
                    if (!ᛶᛴᛵᲁ(randomAccessFile2.getFilePointer(), 2L, r1.ᲇᛸᛵᛶ) || (unsignedShort2 = randomAccessFile2.readUnsignedShort()) > 100000) {
                        return null;
                    }
                    boolean z = iIntValue == i;
                    if (!z) {
                        arrayList = null;
                    } else {
                        if (unsignedShort4 != 0) {
                            return null;
                        }
                        arrayList = new ArrayList(unsignedShort2);
                    }
                    int i14 = 0;
                    while (i14 < unsignedShort2) {
                        if ((i6 > 0 && ᛵᛷᛶ(randomAccessFile2, i6, j3) == null) || (l = ᛵᛷᛶ(randomAccessFile2, i3, j3)) == null) {
                            return null;
                        }
                        long jLongValue2 = l.longValue();
                        int i15 = i14;
                        i11 = i11;
                        Long l3 = ᛵᛷᛶ(randomAccessFile2, i11, j3);
                        if (l3 == null) {
                            return null;
                        }
                        long jLongValue3 = l3.longValue();
                        if (!z) {
                            i11 = i11;
                        } else {
                            if (jLongValue3 <= 0) {
                                return null;
                            }
                            if (i2 == 0) {
                                c = 1;
                                j = 0;
                            } else {
                                if (i2 != 1 || r39 == null) {
                                    return null;
                                }
                                c = 1;
                                j = r39.ᛸᛲᛵᲁ;
                            }
                            long[] jArr = new long[3];
                            jArr[0] = j;
                            jArr[c] = jLongValue;
                            jArr[2] = jLongValue2;
                            int i16 = 0;
                            long j4 = 0;
                            while (true) {
                                if (i16 >= 3) {
                                    lValueOf = Long.valueOf(j4);
                                    break;
                                }
                                long j5 = jArr[i16];
                                if (j5 < 0 || j4 > Long.MAX_VALUE - j5) {
                                    lValueOf = null;
                                    break;
                                }
                                j4 += j5;
                                i16++;
                            }
                            if (lValueOf == null) {
                                return null;
                            }
                            long jLongValue4 = lValueOf.longValue();
                            if (!ᛶᛴᛵᲁ(jLongValue4, jLongValue3, i2 == 1 ? r39.ᲇᛸᛵᛶ : randomAccessFile.length())) {
                                return null;
                            }
                            arrayList.add(new ᲇᲀᛳᛳ(jLongValue4, jLongValue3));
                        }
                        i14 = i15 + 1;
                        randomAccessFile2 = randomAccessFile;
                        r39 = r39;
                        unsignedShort2 = unsignedShort2;
                    }
                    if (z) {
                        return arrayList;
                    }
                    i9 = i13 + 1;
                    randomAccessFile2 = randomAccessFile;
                    r1 = r37;
                    i4 = i11;
                    i7 = 2;
                    i8 = i12;
                }
                return null;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x009e  */
    /* JADX WARN: Code duplicated, block: B:30:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:32:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:39:0x00de  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:62:0x0138 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x0138 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x0138 A[SYNTHETIC] */
    public static boolean ᛸᛲᛵᲁ(RandomAccessFile randomAccessFile, ᛱᛷᛸᛳ r19, int i) throws IOException {
        long unsignedShort;
        int unsignedByte;
        int i2;
        Integer num;
        if (ᛶᛴᛵᲁ(r19.ᛸᛲᛵᲁ, 6L, r19.ᲇᛸᛵᛶ)) {
            randomAccessFile.seek(r19.ᛸᛲᛵᲁ);
            int unsignedByte2 = randomAccessFile.readUnsignedByte();
            if (((randomAccessFile.readUnsignedByte() << 16) | (randomAccessFile.readUnsignedByte() << 8) | randomAccessFile.readUnsignedByte()) == 0) {
                if (unsignedByte2 == 0) {
                    unsignedShort = randomAccessFile.readUnsignedShort();
                } else if (unsignedByte2 == 1 && ᛶᛴᛵᲁ(randomAccessFile.getFilePointer(), 4L, r19.ᲇᛸᛵᛶ)) {
                    unsignedShort = ((long) randomAccessFile.readInt()) & 4294967295L;
                }
                if (unsignedShort <= 100000) {
                    List<ᛱᛷᛸᛳ> list = ᛲᛴᲁᛷ(randomAccessFile, randomAccessFile.getFilePointer(), r19.ᲇᛸᛵᛶ);
                    if (list.size() == ((int) unsignedShort)) {
                        if (list.isEmpty()) {
                            boolean z = false;
                            for (ᛱᛷᛸᛳ r5 : list) {
                                if (ᛶᛴᛵᲁ(r5.ᛸᛲᛵᲁ, 4L, r5.ᲇᛸᛵᛶ)) {
                                    randomAccessFile.seek(r5.ᛸᛲᛵᲁ);
                                    unsignedByte = randomAccessFile.readUnsignedByte();
                                    if ((((randomAccessFile.readUnsignedByte() << 16) | (randomAccessFile.readUnsignedByte() << 8) | randomAccessFile.readUnsignedByte()) & 16777214) != 0) {
                                        if (unsignedByte != 0) {
                                            i2 = 2;
                                            if (!ᛶᛴᛵᲁ(randomAccessFile.getFilePointer(), ((long) i2) + 2, r5.ᲇᛸᛵᛶ)) {
                                            }
                                        } else {
                                            i2 = 2;
                                            if (!ᛶᛴᛵᲁ(randomAccessFile.getFilePointer(), ((long) i2) + 2, r5.ᲇᛸᛵᛶ)) {
                                            }
                                        }
                                    }
                                }
                            }
                            return z;
                        }
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            if (!((ᛱᛷᛸᛳ) it.next()).ᛶᛴᛵᲁ.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1415608880599040L))) {
                            }
                        }
                        boolean z2 = false;
                        while (r1.hasNext()) {
                            if (ᛶᛴᛵᲁ(r5.ᛸᛲᛵᲁ, 4L, r5.ᲇᛸᛵᛶ)) {
                                randomAccessFile.seek(r5.ᛸᛲᛵᲁ);
                                unsignedByte = randomAccessFile.readUnsignedByte();
                                if ((((randomAccessFile.readUnsignedByte() << 16) | (randomAccessFile.readUnsignedByte() << 8) | randomAccessFile.readUnsignedByte()) & 16777214) != 0) {
                                    if (unsignedByte != 0 || unsignedByte == 1 || unsignedByte == 2) {
                                        i2 = 2;
                                    } else if (unsignedByte == 3) {
                                        i2 = 4;
                                    }
                                    if (!ᛶᛴᛵᲁ(randomAccessFile.getFilePointer(), ((long) i2) + 2, r5.ᲇᛸᛵᛶ) && (num = ᲇᲈᛱᛵ(randomAccessFile, i2)) != null) {
                                        int iIntValue = num.intValue();
                                        int unsignedShort2 = randomAccessFile.readUnsignedShort();
                                        if (iIntValue == i) {
                                            if (2 <= unsignedByte && unsignedByte < 4 && ᛶᛴᛵᲁ(randomAccessFile.getFilePointer(), 4L, r5.ᲇᛸᛵᛶ)) {
                                                byte[] bArr = new byte[4];
                                                randomAccessFile.readFully(bArr);
                                                if (!z2 && unsignedShort2 == 0 && new String(bArr, ᛱᛶᛵᛷ.ᛸᛲᛵᲁ).equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1415630355435520L))) {
                                                    z2 = true;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        return z2;
                    }
                }
            }
        }
        return false;
    }

    public static LinkedHashSet ᛸᛳᛱᛷ(RandomAccessFile randomAccessFile, ᛱᛷᛸᛳ r22, int i) throws IOException {
        int i2;
        int unsignedShort;
        long j = r22.ᛸᛲᛵᲁ;
        if (!ᛶᛴᛵᲁ(j, 4L, r22.ᲇᛸᛵᛶ)) {
            return null;
        }
        randomAccessFile.seek(j);
        int unsignedByte = randomAccessFile.readUnsignedByte();
        randomAccessFile.skipBytes(3);
        if (unsignedByte == 0) {
            i2 = 2;
        } else {
            if (unsignedByte != 1) {
                return null;
            }
            i2 = 4;
        }
        List<ᛱᛷᛸᛳ> list = ᛲᛴᲁᛷ(randomAccessFile, j + 4, r22.ᲇᛸᛵᛶ);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (ᛱᛷᛸᛳ r3 : list) {
            if (r3.ᛶᛴᛵᲁ.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1415651830272000L))) {
                long j2 = i2;
                if (!ᛶᛴᛵᲁ(r3.ᛸᛲᛵᲁ, 2 + j2, r3.ᲇᛸᛵᛶ)) {
                    return null;
                }
                randomAccessFile.seek(r3.ᛸᛲᛵᲁ);
                Integer num = ᲇᲈᛱᛵ(randomAccessFile, i2);
                if (num == null || (unsignedShort = randomAccessFile.readUnsignedShort()) > 100000) {
                    return null;
                }
                if (!ᛶᛴᛵᲁ(randomAccessFile.getFilePointer(), ((long) unsignedShort) * j2, r3.ᲇᛸᛵᛶ)) {
                    return null;
                }
                boolean z = false;
                for (int i3 = 0; i3 < unsignedShort; i3++) {
                    Integer num2 = ᲇᲈᛱᛵ(randomAccessFile, i2);
                    if (num2 == null) {
                        return null;
                    }
                    if (num2.intValue() == i) {
                        z = true;
                    }
                }
                if (z) {
                    linkedHashSet.add(num);
                }
            }
        }
        return linkedHashSet;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:129:0x0339  */
    /* JADX WARN: Code duplicated, block: B:153:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:180:0x0469  */
    /* JADX WARN: Code duplicated, block: B:54:0x0134  */
    /* JADX WARN: Multi-variable type inference failed */
    public static ᛸᛸᲁᛱ ᲀᛵᛵᲁ(RandomAccessFile randomAccessFile, ᛱᛷᛸᛳ r23, int i, int i2) throws IOException {
        Object next;
        int i3;
        ᛸᛸᲁᛱ r24;
        ᲇᲀᛶᛲ r6;
        ᲇᲀᛶᛲ r5;
        Object str;
        Object objValueOf;
        Object obj;
        int i4;
        List list = ᛲᛴᲁᛷ(randomAccessFile, r23.ᛸᛲᛵᲁ, r23.ᲇᛸᛵᛶ);
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((ᛱᛷᛸᛳ) next).ᛶᛴᛵᲁ.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1415759204454400L)));
        ᛱᛷᛸᛳ r3 = (ᛱᛷᛸᛳ) next;
        if (r3 != null) {
            List list2 = ᛲᛴᲁᛷ(randomAccessFile, r3.ᛸᛲᛵᲁ, r3.ᲇᛸᛵᛶ);
            if (!list2.isEmpty()) {
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (((ᛱᛷᛸᛳ) obj2).ᛶᛴᛵᲁ.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1415780679290880L))) {
                        arrayList.add(obj2);
                    }
                }
                if (!arrayList.isEmpty()) {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        LinkedHashSet linkedHashSet2 = ᛴᛱᛲᛵ(randomAccessFile, (ᛱᛷᛸᛳ) it2.next(), list2.size(), i);
                        if (linkedHashSet2 != null) {
                            linkedHashSet.addAll(linkedHashSet2);
                        }
                    }
                    LinkedHashSet linkedHashSet3 = new LinkedHashSet();
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        LinkedHashSet linkedHashSet4 = ᛴᛱᛲᛵ(randomAccessFile, (ᛱᛷᛸᛳ) it3.next(), list2.size(), i2);
                        if (linkedHashSet4 != null) {
                            linkedHashSet3.addAll(linkedHashSet4);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it4 = linkedHashSet.iterator();
                    while (it4.hasNext()) {
                        ᛱᛷᛸᛳ r7 = (ᛱᛷᛸᛳ) ᲈᛴᛱᛵ.ᛸᛲᛱᲀ(((Number) it4.next()).intValue() - 1, list2);
                        if (r7 == null || !r7.ᛶᛴᛵᲁ.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1415802154127360L))) {
                            r7 = null;
                        }
                        if (r7 != null) {
                            arrayList2.add(r7);
                        }
                    }
                    if (arrayList2.size() == 1) {
                        ᛱᛷᛸᛳ r8 = (ᛱᛷᛸᛳ) ᲈᛴᛱᛵ.ᛳᛶᲇᛵ(arrayList2);
                        if (ᛶᛴᛵᲁ(r8.ᛸᛲᛵᲁ, 23L, r8.ᲇᛸᛵᛶ)) {
                            long j = r8.ᲇᛸᛵᛶ;
                            long j2 = r8.ᛸᛲᛵᲁ;
                            long j3 = j - j2;
                            if (23 > j3 || j3 >= 262145) {
                                i3 = 1;
                                r24 = null;
                                r6 = r24;
                                break;
                            }
                            int i5 = (int) j3;
                            byte[] bArr = new byte[i5];
                            randomAccessFile.seek(j2);
                            randomAccessFile.readFully(bArr);
                            if (bArr[0] == 1) {
                                int i6 = bArr[16] & 3;
                                int i7 = bArr[17] & 7;
                                int i8 = bArr[18] & 7;
                                if (i6 == 1 && i7 == 0 && i8 == 0) {
                                    int i9 = (bArr[21] & 3) + 1;
                                    int i10 = bArr[22] & 255;
                                    r24 = null;
                                    ᲇᲀᛶᛲ[] r4 = {new ᲇᲀᛶᛲ(32, new ArrayList()), new ᲇᲀᛶᛲ(33, new ArrayList()), new ᲇᲀᛶᛲ(34, new ArrayList())};
                                    LinkedHashMap linkedHashMap = new LinkedHashMap(ᛲᲈᛴᛵ.ᛷᲈᛸᲀ(3));
                                    ᛲᲈᛴᛵ.ᛸᛳᛶᲁ(linkedHashMap, r4);
                                    int i11 = 23;
                                    i3 = 1;
                                    int i12 = 0;
                                    int i13 = 0;
                                    int i14 = 0;
                                    loop5: while (true) {
                                        if (i12 >= i10) {
                                            int i15 = i9;
                                            if (i11 == i5) {
                                                Collection collectionValues = linkedHashMap.values();
                                                if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                                                    Iterator it5 = collectionValues.iterator();
                                                    while (true) {
                                                        if (it5.hasNext()) {
                                                            if (((List) it5.next()).isEmpty()) {
                                                            }
                                                        }
                                                    }
                                                }
                                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i14);
                                                for (int i16 = 32; i16 < 35; i16++) {
                                                    for (byte[] bArr2 : (List) ᛲᲈᛴᛵ.ᛲᛲᛸᲈ(linkedHashMap, Integer.valueOf(i16))) {
                                                        byteArrayOutputStream.write(new byte[]{0, 0, 0, 1});
                                                        byteArrayOutputStream.write(bArr2);
                                                    }
                                                }
                                                r6 = new ᲇᲀᛶᛲ(Integer.valueOf(i15), byteArrayOutputStream.toByteArray());
                                                break;
                                            }
                                        } else if (i11 <= i5 - 3) {
                                            byte b = bArr[i11];
                                            if ((b & 64) == 0) {
                                                int i17 = b & 63;
                                                int i18 = ((bArr[i11 + 1] & 255) << 8) | (bArr[i11 + 2] & 255);
                                                i11 += 3;
                                                if (i13 <= 256 - i18) {
                                                    i13 += i18;
                                                    int i19 = 0;
                                                    while (true) {
                                                        if (i19 < i18) {
                                                            int i20 = i9;
                                                            if (i11 <= i5 - 2) {
                                                                int i21 = ((bArr[i11] & 255) << 8) | (bArr[i11 + 1] & 255);
                                                                int i22 = i11 + 2;
                                                                int i23 = i12;
                                                                if (i21 >= 2 && i22 <= i5 - i21 && ((bArr[i22] >>> 1) & 63) == i17) {
                                                                    if (32 > i17 || i17 >= 35) {
                                                                        i4 = i21;
                                                                    } else if (i14 <= 262140 - i21) {
                                                                        i4 = i21;
                                                                        ((List) ᛲᲈᛴᛵ.ᛲᛲᛸᲈ(linkedHashMap, Integer.valueOf(i17))).add(ᲁᲇᲁᲈ.ᛶᛱᛸᛲ(bArr, i22, i22 + i4));
                                                                        i14 = i21 + 4 + i14;
                                                                    }
                                                                    i11 = i22 + i4;
                                                                    i19++;
                                                                    i9 = i20;
                                                                    i12 = i23;
                                                                }
                                                            }
                                                        } else {
                                                            i12++;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    i3 = 1;
                                    r24 = null;
                                }
                                r6 = r24;
                                break;
                            } else {
                                i3 = 1;
                                r24 = null;
                                r6 = 0;
                            }
                        } else {
                            i3 = 1;
                            r24 = null;
                            r6 = 0;
                        }
                        if (r6 == 0) {
                            return r24;
                        }
                        LinkedHashSet linkedHashSet5 = ᛱᛲᛷᲀ.ᛲᲀᛳᛶ(linkedHashSet, linkedHashSet3);
                        if (!linkedHashSet5.isEmpty()) {
                            Iterator it6 = linkedHashSet5.iterator();
                            while (it6.hasNext()) {
                                int iIntValue = ((Number) it6.next()).intValue();
                                Set set = ᛱᛲᛷᲀ.ᲁᛵᛵᛶ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1415823628963840L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1415845103800320L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1415866578636800L));
                                ᛱᛷᛸᛳ r9 = (ᛱᛷᛸᛳ) ᲈᛴᛱᛵ.ᛸᛲᛱᲀ(iIntValue - 1, list2);
                                if (ᲈᛴᛱᛵ.ᲀᛱᛶ(set, r9 != null ? r9.ᛶᛴᛵᲁ : r24)) {
                                    return r24;
                                }
                            }
                        }
                        ArrayList arrayList3 = new ArrayList();
                        Iterator it7 = linkedHashSet.iterator();
                        while (it7.hasNext()) {
                            ᛱᛷᛸᛳ r10 = (ᛱᛷᛸᛳ) ᲈᛴᛱᛵ.ᛸᛲᛱᲀ(((Number) it7.next()).intValue() - 1, list2);
                            if (r10 != null) {
                                boolean zEquals = r10.ᛶᛴᛵᲁ.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1415888053473280L));
                                obj = r10;
                                if (!zEquals) {
                                    obj = r24;
                                }
                            } else {
                                obj = r24;
                            }
                            if (obj != null) {
                                arrayList3.add(obj);
                            }
                        }
                        if (arrayList3.size() != i3) {
                            return r24;
                        }
                        ᛱᛷᛸᛳ r1 = (ᛱᛷᛸᛳ) ᲈᛴᛱᛵ.ᛳᛶᲇᛵ(arrayList3);
                        if (ᛶᛴᛵᲁ(r1.ᛸᛲᛵᲁ, 12L, r1.ᲇᛸᛵᛶ)) {
                            randomAccessFile.seek(r1.ᛸᛲᛵᲁ);
                            if (randomAccessFile.readInt() == 0) {
                                long j4 = ((long) randomAccessFile.readInt()) & 4294967295L;
                                Object objValueOf2 = (1 > j4 || j4 >= 2147483648L) ? r24 : Integer.valueOf((int) j4);
                                if (objValueOf2 != null) {
                                    long j5 = ((long) randomAccessFile.readInt()) & 4294967295L;
                                    Object objValueOf3 = (1 > j5 || j5 >= 2147483648L) ? r24 : Integer.valueOf((int) j5);
                                    if (objValueOf3 != null) {
                                        r5 = new ᲇᲀᛶᛲ(objValueOf2, objValueOf3);
                                    } else {
                                        r5 = r24;
                                    }
                                } else {
                                    r5 = r24;
                                }
                            } else {
                                r5 = r24;
                            }
                        } else {
                            r5 = r24;
                        }
                        if (r5 == 0) {
                            return r24;
                        }
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1415909528309760L);
                        Boolean bool = r24;
                        for (Object obj3 : linkedHashSet) {
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1415969657851904L);
                            ᛱᛷᛸᛳ r11 = (ᛱᛷᛸᛳ) ᲈᛴᛱᛵ.ᛸᛲᛱᲀ(((Number) obj3).intValue() - 1, list2);
                            if (r11 == null) {
                                return r24;
                            }
                            long j6 = r11.ᛸᛲᛵᲁ;
                            if (r11.ᛶᛴᛵᲁ.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1416012607524864L))) {
                                if (ᛶᛴᛵᲁ(r11.ᛸᛲᛵᲁ, 4L, r11.ᲇᛸᛵᛶ)) {
                                    randomAccessFile.seek(j6);
                                    byte[] bArr3 = new byte[4];
                                    randomAccessFile.readFully(bArr3);
                                    str = new String(bArr3, ᛱᛶᛵᛷ.ᛸᛲᛵᲁ);
                                } else {
                                    str = r24;
                                }
                                if (str == null) {
                                    return r24;
                                }
                                if (str.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1416034082361344L))) {
                                    if (ᛶᛴᛵᲁ(r11.ᛸᛲᛵᲁ, 11L, r11.ᲇᛸᛵᛶ)) {
                                        randomAccessFile.seek(j6);
                                        byte[] bArr4 = new byte[4];
                                        if (randomAccessFile.read(bArr4) == 4 && new String(bArr4, ᛱᛶᛵᛷ.ᛸᛲᛵᲁ).equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1416055557197824L))) {
                                            randomAccessFile.skipBytes(6);
                                            objValueOf = Boolean.valueOf((randomAccessFile.readUnsignedByte() & 128) != 0);
                                        } else {
                                            objValueOf = r24;
                                        }
                                    } else {
                                        objValueOf = r24;
                                    }
                                    if (objValueOf == null) {
                                        return r24;
                                    }
                                    if (bool != 0 && !bool.equals(objValueOf)) {
                                        return r24;
                                    }
                                    bool = objValueOf;
                                } else {
                                    continue;
                                }
                            }
                        }
                        return new ᛸᛸᲁᛱ(((Number) r5.ᛴᛱᛲᛵ).intValue(), ((Number) r5.ᛲᛲᛸᲈ).intValue(), ((Number) r6.ᛴᛱᛲᛵ).intValue(), (byte[]) r6.ᛲᛲᛸᲈ, bool);
                    }
                }
            }
        }
        return null;
    }

    public static ᲇᲀᛶᛲ ᲁᛱᲇᛳ(RandomAccessFile randomAccessFile, ᛱᛷᛸᛳ r3) throws IOException {
        randomAccessFile.seek(r3.ᛸᛲᛵᲁ);
        int i = randomAccessFile.readByte() & 255;
        randomAccessFile.skipBytes(3);
        if (i == 0) {
            randomAccessFile.skipBytes(20);
        } else {
            randomAccessFile.skipBytes(32);
        }
        randomAccessFile.skipBytes(8);
        randomAccessFile.skipBytes(4);
        randomAccessFile.skipBytes(4);
        randomAccessFile.skipBytes(36);
        return new ᲇᲀᛶᛲ(Integer.valueOf(randomAccessFile.readInt() >> 16), Integer.valueOf(randomAccessFile.readInt() >> 16));
    }

    public static ᲁᛷᛷᲁ ᲁᲈᛳᛸ(RandomAccessFile randomAccessFile, ᛱᛷᛸᛳ r8) throws IOException {
        int i;
        Integer num;
        if (!ᛶᛴᛵᲁ(r8.ᛸᛲᛵᲁ, 4L, r8.ᲇᛸᛵᛶ)) {
            return null;
        }
        randomAccessFile.seek(r8.ᛸᛲᛵᲁ);
        int unsignedByte = randomAccessFile.readUnsignedByte();
        randomAccessFile.skipBytes(3);
        if (unsignedByte == 0) {
            i = 2;
        } else {
            if (unsignedByte != 1) {
                return null;
            }
            i = 4;
        }
        long filePointer = randomAccessFile.getFilePointer();
        if (!ᛶᛴᛵᲁ(filePointer, i, r8.ᲇᛸᛵᛶ) || (num = ᲇᲈᛱᛵ(randomAccessFile, i)) == null) {
            return null;
        }
        return new ᲁᛷᛷᲁ(num.intValue(), i, filePointer);
    }

    public static ᛶᲁᲁᛱ ᲁᲈᲁᛶ(RandomAccessFile randomAccessFile, ᛱᛷᛸᛳ r20) throws IOException {
        Object next;
        ᛷᛴᛳᛳ r8;
        List list = ᛲᛴᲁᛷ(randomAccessFile, r20.ᛸᛲᛵᲁ, r20.ᲇᛸᛵᛶ);
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((ᛱᛷᛸᛳ) next).ᛶᛴᛵᲁ.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1415694779944960L)));
        ᛱᛷᛸᛳ r3 = (ᛱᛷᛸᛳ) next;
        if (r3 != null) {
            ArrayList<ᛱᛷᛸᛳ> arrayList = new ArrayList();
            for (Object obj : list) {
                if (((ᛱᛷᛸᛳ) obj).ᛶᛴᛵᲁ.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1415716254781440L))) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                List list2 = ᛲᛴᲁᛷ(randomAccessFile, r3.ᛸᛲᛵᲁ, r3.ᲇᛸᛵᛶ);
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                int i = 0;
                for (Object obj2 : list2) {
                    int i2 = i + 1;
                    if (i < 0) {
                        ᛸᲁᛴᛵ.ᛵᛱᛲᛴ();
                        throw null;
                    }
                    ᛱᛷᛸᛳ r9 = (ᛱᛷᛸᛳ) obj2;
                    if (r9.ᛶᛴᛵᲁ.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1415737729617920L))) {
                        byte[] bytes = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1416077032034304L).getBytes(ᛱᛶᛵᛷ.ᛸᛲᛵᲁ);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1416192996151296L);
                        if (ᛶᛴᛵᲁ(r9.ᛸᛲᛵᲁ, 5 + ((long) bytes.length), r9.ᲇᛸᛵᛶ)) {
                            randomAccessFile.seek(r9.ᛸᛲᛵᲁ);
                            int unsignedByte = randomAccessFile.readUnsignedByte();
                            randomAccessFile.skipBytes(3);
                            if (unsignedByte == 0) {
                                int length = bytes.length;
                                int i3 = 0;
                                while (true) {
                                    if (i3 >= length) {
                                        if (randomAccessFile.readUnsignedByte() == 0) {
                                            if (randomAccessFile.getFilePointer() != r9.ᲇᛸᛵᛶ) {
                                                r8 = ᛷᛴᛳᛳ.ᲁᲈᲁᛶ;
                                                break;
                                            }
                                            r8 = ᛷᛴᛳᛳ.ᛲᛲᛸᲈ;
                                            break;
                                        }
                                        r8 = ᛷᛴᛳᛳ.ᛴᛱᛲᛵ;
                                        break;
                                    }
                                    if (randomAccessFile.readUnsignedByte() != (bytes[i3] & 255)) {
                                        r8 = ᛷᛴᛳᛳ.ᛴᛱᛲᛵ;
                                        break;
                                    }
                                    i3++;
                                }
                            } else {
                                r8 = ᛷᛴᛳᛳ.ᛴᛱᛲᛵ;
                            }
                        } else {
                            r8 = ᛷᛴᛳᛳ.ᛴᛱᛲᛵ;
                        }
                        int iOrdinal = r8.ordinal();
                        if (iOrdinal == 0) {
                            continue;
                        } else if (iOrdinal == 1) {
                            linkedHashSet.add(Integer.valueOf(i2));
                        } else {
                            if (iOrdinal != 2) {
                                ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                                return null;
                            }
                            linkedHashSet.add(Integer.valueOf(i2));
                            linkedHashSet2.add(Integer.valueOf(i2));
                        }
                    }
                    i = i2;
                }
                if (linkedHashSet.isEmpty()) {
                    ᛳᛳᛸᛴ r1 = ᛳᛳᛸᛴ.ᛴᛱᛲᛵ;
                    return new ᛶᲁᲁᛱ(r1, r1);
                }
                LinkedHashSet linkedHashSet3 = new LinkedHashSet();
                LinkedHashSet linkedHashSet4 = new LinkedHashSet();
                for (ᛱᛷᛸᛳ r10 : arrayList) {
                    LinkedHashSet linkedHashSet5 = ᛶᛲᲁᲀ(randomAccessFile, r10, list2.size(), linkedHashSet);
                    if (linkedHashSet5 != null) {
                        linkedHashSet3.addAll(linkedHashSet5);
                        if (!linkedHashSet2.isEmpty()) {
                            LinkedHashSet linkedHashSet6 = ᛶᛲᲁᲀ(randomAccessFile, r10, list2.size(), linkedHashSet2);
                            if (linkedHashSet6 != null) {
                                linkedHashSet4.addAll(linkedHashSet6);
                            }
                        }
                    }
                }
                return new ᛶᲁᲁᛱ(linkedHashSet3, linkedHashSet4);
            }
        }
        return null;
    }

    public static boolean ᲇᛲᛲᛳ(RandomAccessFile randomAccessFile, ᛱᛷᛸᛳ r7) throws IOException {
        Object obj;
        Object next;
        Iterator it = ᛲᛴᲁᛷ(randomAccessFile, r7.ᛸᛲᛵᲁ, r7.ᲇᛸᛵᛶ).iterator();
        do {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((ᛱᛷᛸᛳ) next).ᛶᛴᛵᲁ.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1416253125693440L)));
        ᛱᛷᛸᛳ r0 = (ᛱᛷᛸᛳ) next;
        if (r0 == null) {
            return false;
        }
        for (Object obj2 : ᛲᛴᲁᛷ(randomAccessFile, r0.ᛸᛲᛵᲁ, r0.ᲇᛸᛵᛶ)) {
            if (((ᛱᛷᛸᛳ) obj2).ᛶᛴᛵᲁ.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1416274600529920L))) {
                obj = obj2;
                break;
            }
        }
        ᛱᛷᛸᛳ r1 = (ᛱᛷᛸᛳ) obj;
        if (r1 == null) {
            return false;
        }
        randomAccessFile.seek(r1.ᛸᛲᛵᲁ + 8);
        byte[] bArr = new byte[4];
        if (randomAccessFile.read(bArr) < 4) {
            return false;
        }
        String str = new String(bArr, ᛱᛶᛵᛷ.ᛸᛲᛵᲁ);
        return str.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1416296075366400L)) || str.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1416317550202880L));
    }

    public static Integer ᲇᲈᛱᛵ(RandomAccessFile randomAccessFile, int i) {
        long unsignedShort;
        if (i == 2) {
            unsignedShort = randomAccessFile.readUnsignedShort();
        } else {
            if (i != 4) {
                return null;
            }
            unsignedShort = ((long) randomAccessFile.readInt()) & 4294967295L;
        }
        if (1 > unsignedShort || unsignedShort >= 2147483648L) {
            return null;
        }
        return Integer.valueOf((int) unsignedShort);
    }

    public static Boolean ᲈᛵᲇᛶ(RandomAccessFile randomAccessFile, ᛱᛷᛸᛳ r22, int i, int i2) throws IOException {
        int i3;
        long j = r22.ᛸᛲᛵᲁ;
        if (!ᛶᛴᛵᲁ(j, 4L, r22.ᲇᛸᛵᛶ)) {
            return null;
        }
        randomAccessFile.seek(j);
        int unsignedByte = randomAccessFile.readUnsignedByte();
        randomAccessFile.skipBytes(3);
        if (unsignedByte == 0) {
            i3 = 2;
        } else {
            if (unsignedByte != 1) {
                return null;
            }
            i3 = 4;
        }
        for (ᛱᛷᛸᛳ r4 : ᛲᛴᲁᛷ(randomAccessFile, j + 4, r22.ᲇᛸᛵᛶ)) {
            if (r4.ᛶᛴᛵᲁ.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1415673305108480L))) {
                long j2 = i3;
                if (!ᛶᛴᛵᲁ(r4.ᛸᛲᛵᲁ, 2 + j2, r4.ᲇᛸᛵᛶ)) {
                    return null;
                }
                randomAccessFile.seek(r4.ᛸᛲᛵᲁ);
                Integer num = ᲇᲈᛱᛵ(randomAccessFile, i3);
                if (num == null) {
                    return null;
                }
                int iIntValue = num.intValue();
                int unsignedShort = randomAccessFile.readUnsignedShort();
                if (unsignedShort > 100000) {
                    return null;
                }
                if (!ᛶᛴᛵᲁ(randomAccessFile.getFilePointer(), ((long) unsignedShort) * j2, r4.ᲇᛸᛵᛶ)) {
                    return null;
                }
                for (int i4 = 0; i4 < unsignedShort; i4++) {
                    Integer num2 = ᲇᲈᛱᛵ(randomAccessFile, i3);
                    if (num2 == null) {
                        return null;
                    }
                    int iIntValue2 = num2.intValue();
                    if ((iIntValue == i && iIntValue2 == i2) || (iIntValue == i2 && iIntValue2 == i)) {
                        return Boolean.TRUE;
                    }
                }
            }
        }
        return Boolean.FALSE;
    }

    public final ᛳᲇᛵᛷ ᛲᛲᛸᲈ() {
        Object next;
        Object next2;
        Object next3;
        Object next4;
        Object next5;
        try {
            File file = new File(this.ᛶᛴᛵᲁ);
            if (file.isFile()) {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1415346887593984L));
                try {
                    Iterator it = ᛲᛴᲁᛷ(randomAccessFile, 0L, randomAccessFile.length()).iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!((ᛱᛷᛸᛳ) next).ᛶᛴᛵᲁ.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1415355477528576L)));
                    ᛱᛷᛸᛳ r2 = (ᛱᛷᛸᛳ) next;
                    if (r2 == null) {
                        randomAccessFile.close();
                        return null;
                    }
                    if (!ᛶᛴᛵᲁ(r2.ᛸᛲᛵᲁ, 4L, r2.ᲇᛸᛵᛶ)) {
                        randomAccessFile.close();
                        return null;
                    }
                    List list = ᛲᛴᲁᛷ(randomAccessFile, r2.ᛸᛲᛵᲁ + 4, r2.ᲇᛸᛵᛶ);
                    Iterator it2 = list.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it2.next();
                    } while (!((ᛱᛷᛸᛳ) next2).ᛶᛴᛵᲁ.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1415376952365056L)));
                    ᛱᛷᛸᛳ r3 = (ᛱᛷᛸᛳ) next2;
                    if (r3 == null) {
                        randomAccessFile.close();
                        return null;
                    }
                    ᲁᛷᛷᲁ r4 = ᲁᲈᛳᛸ(randomAccessFile, r3);
                    Integer numValueOf = r4 != null ? Integer.valueOf(r4.ᛶᛴᛵᲁ) : null;
                    if (numValueOf == null) {
                        randomAccessFile.close();
                        return null;
                    }
                    int iIntValue = numValueOf.intValue();
                    Iterator it3 = list.iterator();
                    do {
                        if (!it3.hasNext()) {
                            next3 = null;
                            break;
                        }
                        next3 = it3.next();
                    } while (!((ᛱᛷᛸᛳ) next3).ᛶᛴᛵᲁ.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1415398427201536L)));
                    ᛱᛷᛸᛳ r5 = (ᛱᛷᛸᛳ) next3;
                    if (r5 == null) {
                        randomAccessFile.close();
                        return null;
                    }
                    LinkedHashSet linkedHashSet = ᛸᛳᛱᛷ(randomAccessFile, r5, iIntValue);
                    if (linkedHashSet == null) {
                        randomAccessFile.close();
                        return null;
                    }
                    if (linkedHashSet.isEmpty()) {
                        randomAccessFile.close();
                        return null;
                    }
                    Iterator it4 = list.iterator();
                    do {
                        if (!it4.hasNext()) {
                            next4 = null;
                            break;
                        }
                        next4 = it4.next();
                    } while (!((ᛱᛷᛸᛳ) next4).ᛶᛴᛵᲁ.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1415419902038016L)));
                    ᛱᛷᛸᛳ r6 = (ᛱᛷᛸᛳ) next4;
                    if (r6 == null) {
                        randomAccessFile.close();
                        return null;
                    }
                    ᛶᲁᲁᛱ r0 = ᲁᲈᲁᛶ(randomAccessFile, r6);
                    if (r0 == null) {
                        randomAccessFile.close();
                        return null;
                    }
                    Iterator it5 = linkedHashSet.iterator();
                    do {
                        if (!it5.hasNext()) {
                            next5 = null;
                            break;
                        }
                        next5 = it5.next();
                    } while (!r0.ᛶᛴᛵᲁ.contains(Integer.valueOf(((Number) next5).intValue())));
                    Integer num = (Integer) next5;
                    if (num == null) {
                        randomAccessFile.close();
                        return null;
                    }
                    int iIntValue2 = num.intValue();
                    ᛳᲇᛵᛷ r7 = new ᛳᲇᛵᛷ(iIntValue, iIntValue2, !r0.ᲈᛵᲇᛶ.contains(num) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(ᲈᛵᲇᛶ(randomAccessFile, r5, iIntValue, iIntValue2), Boolean.FALSE));
                    randomAccessFile.close();
                    return r7;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        ᲀᛵᛴᛶ.ᛷᲈᛸᲀ(randomAccessFile, th);
                        throw th2;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [yyds.ᛶᛳᛲᲇ] */
    /* JADX WARN: Type inference failed for: r0v16, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v19, types: [java.util.ArrayList] */
    public final ᲇᛱᲀᲇ ᲇᛸᛵᛶ() {
        ᲇᛱᲀᲇ r18;
        Object next;
        Object next2;
        Object next3;
        int iIntValue;
        int iIntValue2;
        Object next4;
        Object next5;
        long j;
        Object next6;
        Object next7;
        Object next8;
        Object next9;
        File file = new File(this.ᛶᛴᛵᲁ);
        if (!file.exists()) {
            return null;
        }
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1415145024131072L));
        try {
            Iterator it = ᛲᛴᲁᛷ(randomAccessFile, 0L, randomAccessFile.length()).iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((ᛱᛷᛸᛳ) next).ᛶᛴᛵᲁ.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1415153614065664L)));
            ᛱᛷᛸᛳ r3 = (ᛱᛷᛸᛳ) next;
            if (r3 != null) {
                List list = ᛲᛴᲁᛷ(randomAccessFile, r3.ᛸᛲᛵᲁ, r3.ᲇᛸᛵᛶ);
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (((ᛱᛷᛸᛳ) obj).ᛶᛴᛵᲁ.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1415175088902144L))) {
                        arrayList.add(obj);
                    }
                }
                if (!arrayList.isEmpty()) {
                    Iterator it2 = arrayList.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it2.next();
                    } while (!ᲇᛲᛲᛳ(randomAccessFile, (ᛱᛷᛸᛳ) next2));
                    ᛱᛷᛸᛳ r4 = (ᛱᛷᛸᛳ) next2;
                    if (r4 == null) {
                        r4 = (ᛱᛷᛸᛳ) ᲈᛴᛱᛵ.ᲀᛷᛲᲈ(arrayList);
                    }
                    List list2 = ᛲᛴᲁᛷ(randomAccessFile, r4.ᛸᛲᛵᲁ, r4.ᲇᛸᛵᛶ);
                    Iterator it3 = list2.iterator();
                    do {
                        if (!it3.hasNext()) {
                            next3 = null;
                            break;
                        }
                        next3 = it3.next();
                    } while (!((ᛱᛷᛸᛳ) next3).ᛶᛴᛵᲁ.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1415196563738624L)));
                    ᛱᛷᛸᛳ r5 = (ᛱᛷᛸᛳ) next3;
                    if (r5 != null) {
                        ᲇᲀᛶᛲ r6 = ᲁᛱᲇᛳ(randomAccessFile, r5);
                        iIntValue2 = ((Number) r6.ᛴᛱᛲᛵ).intValue();
                        iIntValue = ((Number) r6.ᛲᛲᛸᲈ).intValue();
                    } else {
                        iIntValue = 0;
                        iIntValue2 = 0;
                    }
                    Iterator it4 = list2.iterator();
                    do {
                        if (!it4.hasNext()) {
                            next4 = null;
                            break;
                        }
                        next4 = it4.next();
                    } while (!((ᛱᛷᛸᛳ) next4).ᛶᛴᛵᲁ.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1415218038575104L)));
                    ᛱᛷᛸᛳ r8 = (ᛱᛷᛸᛳ) next4;
                    if (r8 != null) {
                        List list3 = ᛲᛴᲁᛷ(randomAccessFile, r8.ᛸᛲᛵᲁ, r8.ᲇᛸᛵᛶ);
                        Iterator it5 = list3.iterator();
                        do {
                            if (!it5.hasNext()) {
                                next5 = null;
                                break;
                            }
                            next5 = it5.next();
                        } while (!((ᛱᛷᛸᛳ) next5).ᛶᛴᛵᲁ.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1415239513411584L)));
                        ᛱᛷᛸᛳ r9 = (ᛱᛷᛸᛳ) next5;
                        if (r9 != null) {
                            randomAccessFile.seek(r9.ᛸᛲᛵᲁ);
                            int i = randomAccessFile.readByte() & 255;
                            randomAccessFile.skipBytes(3);
                            if (i == 0) {
                                randomAccessFile.skipBytes(8);
                            } else {
                                randomAccessFile.skipBytes(16);
                            }
                            j = ((long) randomAccessFile.readInt()) & 4294967295L;
                        } else {
                            j = 1000;
                        }
                        Iterator it6 = list3.iterator();
                        do {
                            if (!it6.hasNext()) {
                                next6 = null;
                                break;
                            }
                            next6 = it6.next();
                        } while (!((ᛱᛷᛸᛳ) next6).ᛶᛴᛵᲁ.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1415260988248064L)));
                        ᛱᛷᛸᛳ r12 = (ᛱᛷᛸᛳ) next6;
                        if (r12 != null) {
                            r18 = null;
                            try {
                                Iterator it7 = ᛲᛴᲁᛷ(randomAccessFile, r12.ᛸᛲᛵᲁ, r12.ᲇᛸᛵᛶ).iterator();
                                do {
                                    if (!it7.hasNext()) {
                                        next7 = null;
                                        break;
                                    }
                                    next7 = it7.next();
                                } while (!((ᛱᛷᛸᛳ) next7).ᛶᛴᛵᲁ.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1415282463084544L)));
                                ᛱᛷᛸᛳ r7 = (ᛱᛷᛸᛳ) next7;
                                if (r7 != null) {
                                    List list4 = ᛲᛴᲁᛷ(randomAccessFile, r7.ᛸᛲᛵᲁ, r7.ᲇᛸᛵᛶ);
                                    Iterator it8 = list4.iterator();
                                    do {
                                        if (!it8.hasNext()) {
                                            next8 = null;
                                            break;
                                        }
                                        next8 = it8.next();
                                    } while (!((ᛱᛷᛸᛳ) next8).ᛶᛴᛵᲁ.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1415303937921024L)));
                                    ᛱᛷᛸᛳ r13 = (ᛱᛷᛸᛳ) next8;
                                    if (r13 != null) {
                                        randomAccessFile.seek(r13.ᛸᛲᛵᲁ);
                                        randomAccessFile.skipBytes(4);
                                        randomAccessFile.readInt();
                                        int i2 = randomAccessFile.readInt();
                                        if (i2 > 0 && i2 <= 100000) {
                                            Iterator it9 = list4.iterator();
                                            do {
                                                if (!it9.hasNext()) {
                                                    next9 = null;
                                                    break;
                                                }
                                                next9 = it9.next();
                                            } while (!((ᛱᛷᛸᛳ) next9).ᛶᛴᛵᲁ.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1415325412757504L)));
                                            ᛱᛷᛸᛳ r14 = (ᛱᛷᛸᛳ) next9;
                                            ?? arrayList2 = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
                                            if (r14 != null) {
                                                randomAccessFile.seek(r14.ᛸᛲᛵᲁ);
                                                randomAccessFile.skipBytes(4);
                                                int i3 = randomAccessFile.readInt();
                                                if (i3 >= 0 && i3 <= 100000) {
                                                    arrayList2 = new ArrayList();
                                                    for (int i4 = 0; i4 < i3; i4++) {
                                                        arrayList2.add(new ᲇᲀᛶᛲ(Integer.valueOf(randomAccessFile.readInt()), Integer.valueOf(randomAccessFile.readInt())));
                                                    }
                                                }
                                            }
                                            int[] iArr = new int[i2];
                                            if (j > 0) {
                                                int i5 = 0;
                                                loop11: for (ᲇᲀᛶᛲ r10 : arrayList2) {
                                                    int iIntValue3 = ((Number) r10.ᛴᛱᛲᛵ).intValue();
                                                    int iIntValue4 = ((Number) r10.ᛲᛲᛸᲈ).intValue();
                                                    if (iIntValue3 > 0) {
                                                        int i6 = (int) ((((long) iIntValue4) * 1000) / j);
                                                        for (int i7 = 0; i7 < iIntValue3; i7++) {
                                                            if (i5 >= i2) {
                                                                break loop11;
                                                            }
                                                            iArr[i5] = i6;
                                                            i5++;
                                                        }
                                                    }
                                                }
                                            }
                                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1418409199276032L);
                                            ᲇᛱᲀᲇ r0 = new ᲇᛱᲀᲇ();
                                            r0.ᛶᛴᛵᲁ = i2;
                                            r0.ᲈᛵᲇᛶ = iArr;
                                            r0.ᲇᛲᛲᛳ = iIntValue2;
                                            r0.ᛸᛲᛵᲁ = iIntValue;
                                            randomAccessFile.close();
                                            return r0;
                                        }
                                    }
                                }
                            } catch (Throwable th) {
                                th = th;
                                try {
                                    th.printStackTrace();
                                } finally {
                                    randomAccessFile.close();
                                }
                            }
                            return r18;
                        }
                    }
                }
            }
            randomAccessFile.close();
            return null;
        } catch (Throwable th2) {
            th = th2;
            r18 = null;
        }
    }
}
