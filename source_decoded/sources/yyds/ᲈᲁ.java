package yyds;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.charset.Charset;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.zip.CRC32;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᲁ {
    public static final byte[] ᛸᛲᛵᲁ;
    public static final byte[] ᲇᛲᛲᛳ;
    public static final byte[] ᲇᛸᛵᛶ;
    public static final ᲈᲁ ᛶᛴᛵᲁ = new ᲈᲁ();
    public static final byte[] ᲈᛵᲇᛶ = {-66, 122, -49, -53, -105, -87, 66, -24, -100, 113, -103, -108, -111, -29, -81, -84};

    public static int ᛲᛲᛸᲈ(int i, byte[] bArr) {
        return ((bArr[i] & 127) << 21) | ((bArr[i + 1] & 127) << 14) | ((bArr[i + 2] & 127) << 7) | (bArr[i + 3] & 127);
    }

    public static ᲈᛵᲇᲈ ᛲᛴᲁᛷ(File file, ᛴᛲᲀᲈ r25) {
        ᲈᛵᲇᲈ r0;
        ᲈᲁ r1 = ᛶᛴᛵᲁ;
        ᛳᲀᛲᛸ.ᛶᛴᛵᲁ.getClass();
        byte[] bArr = ᛳᲀᛲᛸ.ᛶᛴᛵᲁ(r25);
        if (bArr == null) {
            return ᲈᛵᲇᲈ.ᲁᲈᲁᛶ;
        }
        Charset charset = ᛱᛶᛵᛷ.ᛸᛲᛵᲁ;
        byte[] bytes = "XML:com.adobe.xmp".getBytes(charset);
        int length = bytes.length + 5 + bArr.length;
        byte[] bArr2 = new byte[length];
        ᲁᲇᲁᲈ.ᛳᲁᲇ(bytes, bArr2, 0, 0, 0, 12);
        bArr2[bytes.length] = 0;
        bArr2[bytes.length + 1] = 0;
        bArr2[bytes.length + 2] = 0;
        bArr2[bytes.length + 3] = 0;
        bArr2[bytes.length + 4] = 0;
        ᲁᲇᲁᲈ.ᛳᲁᲇ(bArr, bArr2, bytes.length + 5, 0, 0, 12);
        byte[] bytes2 = "iTXt".getBytes(charset);
        CRC32 crc32 = new CRC32();
        crc32.update(bytes2);
        crc32.update(bArr2);
        byte[] bArr3 = new byte[length + 12];
        ᛷᲈᛸᲀ(bArr3, 0, length);
        ᲁᲇᲁᲈ.ᛳᲁᲇ(bytes2, bArr3, 4, 0, 0, 12);
        ᲁᲇᲁᲈ.ᛳᲁᲇ(bArr2, bArr3, 8, 0, 0, 12);
        ᛷᲈᛸᲀ(bArr3, length + 8, (int) crc32.getValue());
        File file2 = ᛸᛳᛱᛷ(file);
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                byte[] bArr4 = ᲇᛸᛵᛶ;
                byte[] bArr5 = new byte[bArr4.length];
                r1.getClass();
                if (ᲇᛸᛵᛶ(fileInputStream, bArr5) && Arrays.equals(bArr5, bArr4)) {
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    try {
                        fileOutputStream.write(bArr5);
                        boolean z = false;
                        while (true) {
                            byte[] bArr6 = new byte[8];
                            if (!ᲇᛸᛵᛶ(fileInputStream, bArr6)) {
                                r0 = ᲈᛵᲇᲈ.ᲁᲈᲁᛶ;
                                fileOutputStream.close();
                                fileInputStream.close();
                                break;
                            }
                            long j = ((long) ᛴᛱᛲᛵ(0, bArr6)) & 4294967295L;
                            if (j > 268435456) {
                                r0 = ᲈᛵᲇᲈ.ᲁᲈᲁᛶ;
                                fileOutputStream.close();
                                fileInputStream.close();
                                break;
                            }
                            Charset charset2 = ᛱᛶᛵᛷ.ᛸᛲᛵᲁ;
                            String str = new String(bArr6, 4, 4, charset2);
                            if (str.equals("IDAT") && !z) {
                                fileOutputStream.write(bArr3);
                                z = true;
                            }
                            if (str.equals("IEND")) {
                                if (!z) {
                                    fileOutputStream.write(bArr3);
                                }
                                fileOutputStream.write(bArr6);
                                if (!ᲈᛵᲇᛶ(fileInputStream, fileOutputStream, j + 4)) {
                                    r0 = ᲈᛵᲇᲈ.ᲁᲈᲁᛶ;
                                    fileOutputStream.close();
                                    fileInputStream.close();
                                    break;
                                }
                                ᛲᛸᛸᛲ.ᛸᛳᛱᛷ(fileInputStream, fileOutputStream, 65536);
                                fileOutputStream.close();
                                fileInputStream.close();
                                if (!ᲇᛲᛲᛳ(file2, file)) {
                                    r0 = ᲈᛵᲇᲈ.ᛸᛳᛱᛷ;
                                    break;
                                }
                                r0 = ᲈᛵᲇᲈ.ᛴᛱᛲᛵ;
                                break;
                            }
                            if (!str.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-925909594411008L)) || j > 4194304) {
                                fileOutputStream.write(bArr6);
                                if (!ᲈᛵᲇᛶ(fileInputStream, fileOutputStream, j)) {
                                    r0 = ᲈᛵᲇᲈ.ᲁᲈᲁᛶ;
                                    fileOutputStream.close();
                                    fileInputStream.close();
                                    break;
                                }
                                if (!ᲈᛵᲇᛶ(fileInputStream, fileOutputStream, 4L)) {
                                    r0 = ᲈᛵᲇᲈ.ᲁᲈᲁᛶ;
                                    fileOutputStream.close();
                                    fileInputStream.close();
                                    break;
                                }
                            } else {
                                int i = (int) j;
                                byte[] bArr7 = new byte[i];
                                if (!ᲇᛸᛵᛶ(fileInputStream, bArr7)) {
                                    r0 = ᲈᛵᲇᲈ.ᲁᲈᲁᛶ;
                                    fileOutputStream.close();
                                    fileInputStream.close();
                                    break;
                                }
                                byte[] bArr8 = new byte[4];
                                if (!ᲇᛸᛵᛶ(fileInputStream, bArr8)) {
                                    r0 = ᲈᛵᲇᲈ.ᲁᲈᲁᛶ;
                                    fileOutputStream.close();
                                    fileInputStream.close();
                                    break;
                                }
                                byte[] bytes3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-925931069247488L).getBytes(charset2);
                                if (i < bytes3.length + 1 || !Arrays.equals(ᲁᲇᲁᲈ.ᛶᛱᛸᛲ(bArr7, 0, bytes3.length), bytes3) || bArr7[bytes3.length] != 0) {
                                    fileOutputStream.write(bArr6);
                                    fileOutputStream.write(bArr7);
                                    fileOutputStream.write(bArr8);
                                } else if (!z) {
                                    fileOutputStream.write(bArr3);
                                    z = true;
                                }
                            }
                        }
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            ᲀᛵᛴᛶ.ᛷᲈᛸᲀ(fileOutputStream, th);
                            throw th2;
                        }
                    }
                } else {
                    r0 = ᲈᛵᲇᲈ.ᲁᲈᲁᛶ;
                    fileInputStream.close();
                }
                file2.delete();
                return r0;
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    ᲀᛵᛴᛶ.ᛷᲈᛸᲀ(fileInputStream, th3);
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            file2.delete();
            throw th5;
        }
    }

    public static int ᛴᛱᛲᛵ(int i, byte[] bArr) {
        return ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8) | (bArr[i + 3] & 255);
    }

    /* JADX WARN: Code duplicated, block: B:62:0x0103 A[Catch: all -> 0x0215, TryCatch #1 {all -> 0x0215, blocks: (B:7:0x001b, B:9:0x0025, B:13:0x002d, B:16:0x004e, B:18:0x0052, B:20:0x0056, B:23:0x0068, B:25:0x006e, B:27:0x0072, B:29:0x0076, B:33:0x008c, B:35:0x0098, B:39:0x009f, B:40:0x00ae, B:42:0x00b2, B:44:0x00b6, B:46:0x00c5, B:49:0x00d0, B:51:0x00d3, B:56:0x00e9, B:58:0x00ed, B:59:0x00f0, B:62:0x0103, B:64:0x0112, B:47:0x00ca, B:68:0x011e, B:69:0x0128, B:71:0x012e, B:72:0x0137, B:73:0x0143, B:75:0x0149, B:76:0x0153, B:87:0x01ad, B:97:0x01bd, B:98:0x01c0, B:99:0x01c1, B:102:0x01c7, B:105:0x01cd, B:109:0x01df, B:77:0x017f, B:83:0x019f, B:85:0x01a8, B:86:0x01ab, B:94:0x01b8, B:95:0x01bb), top: B:121:0x001b, inners: #4 }] */
    public static ᲈᛵᲇᲈ ᛶᛲᲁᲀ(File file, ᛴᛲᲀᲈ r31) throws IOException {
        int i;
        boolean zEquals;
        ᛳᲀᛲᛸ.ᛶᛴᛵᲁ.getClass();
        byte[] bArr = ᛳᲀᛲᛸ.ᛶᛴᛵᲁ(r31);
        if (bArr == null) {
            return ᲈᛵᲇᲈ.ᲁᲈᲁᛶ;
        }
        byte[] bArr2 = new byte[10];
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
        try {
            if (randomAccessFile.length() < 10) {
                ᲈᛵᲇᲈ r0 = ᲈᛵᲇᲈ.ᲁᲈᲁᛶ;
                randomAccessFile.close();
                return r0;
            }
            randomAccessFile.seek(0L);
            randomAccessFile.readFully(bArr2);
            byte b = bArr2[0];
            byte b2 = 73;
            ᲈᲁ r19 = ᛶᛴᛵᲁ;
            int i2 = 0;
            int i3 = 4;
            if (b != 73 || bArr2[1] != 68 || bArr2[2] != 51) {
                r19.getClass();
                byte[] bArr3 = ᲁᲇᲁᲈ.ᛸᲁᲈᲀ(ᛶᛴᛵᲁ(4, bArr), new byte[128]);
                byte[] bArr4 = {73, 68, 51, 4, 0, 0, 0, 0, 0, 0};
                ᲇᲈᛱᛵ(bArr4, 6, bArr3.length);
                ᲈᛵᲇᲈ r1 = ᛸᛲᛵᲁ(file, ᲁᲇᲁᲈ.ᛸᲁᲈᲀ(bArr4, bArr3));
                randomAccessFile.close();
                return r1;
            }
            int i4 = bArr2[3] & 255;
            int i5 = bArr2[4] & 255;
            byte b3 = bArr2[5];
            if (3 > i4 || i4 >= 5) {
                ᲈᛵᲇᲈ r2 = ᲈᛵᲇᲈ.ᲁᲈᲁᛶ;
                randomAccessFile.close();
                return r2;
            }
            if ((b3 & 128) != 0 || (b3 & 64) != 0 || (b3 & 16) != 0) {
                ᲈᛵᲇᲈ r3 = ᲈᛵᲇᲈ.ᲁᲈᲁᛶ;
                randomAccessFile.close();
                return r3;
            }
            r19.getClass();
            char c = 3;
            long j = ᛲᛲᛸᲈ(6, bArr2);
            if (j <= 0 || j > 33554432) {
                ᲈᛵᲇᲈ r4 = ᲈᛵᲇᲈ.ᲁᲈᲁᛶ;
                randomAccessFile.close();
                return r4;
            }
            long j2 = j + 10;
            if (j2 > randomAccessFile.length()) {
                ᲈᛵᲇᲈ r5 = ᲈᛵᲇᲈ.ᲁᲈᲁᛶ;
                randomAccessFile.close();
                return r5;
            }
            int i6 = (int) j;
            byte[] bArr5 = new byte[i6];
            randomAccessFile.seek(10L);
            randomAccessFile.readFully(bArr5);
            ArrayList arrayList = new ArrayList();
            int i7 = 0;
            while (true) {
                int i8 = i7 + 10;
                if (i8 > i6 || bArr5[i7] == 0) {
                    break;
                }
                char c2 = c;
                byte b4 = b2;
                String str = new String(bArr5, i7, i3, ᛱᛶᛵᛷ.ᛸᛲᛵᲁ);
                int i9 = i7 + 4;
                int i10 = i4 == i3 ? ᛲᛲᛸᲈ(i9, bArr5) : ᛴᛱᛲᛵ(i9, bArr5);
                if (i10 < 0 || (i = i10 + i8) > i6) {
                    ᲈᛵᲇᲈ r6 = ᲈᛵᲇᲈ.ᲁᲈᲁᛶ;
                    randomAccessFile.close();
                    return r6;
                }
                int i11 = i3;
                if (str.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-926296141467648L))) {
                    if (i8 >= i) {
                        zEquals = false;
                        break;
                    }
                    int i12 = i8;
                    while (true) {
                        if (i12 >= i) {
                            zEquals = false;
                            break;
                        }
                        if (bArr5[i12] == 0) {
                            zEquals = new String(bArr5, i8, i12 - i8, ᛱᛶᛵᛷ.ᛸᛲᛵᲁ).equals("XMP");
                            break;
                        }
                        i12++;
                    }
                    if (!zEquals) {
                        arrayList.add(ᲁᲇᲁᲈ.ᛶᛱᛸᛲ(bArr5, i7, i));
                    }
                } else {
                    arrayList.add(ᲁᲇᲁᲈ.ᛶᛱᛸᛲ(bArr5, i7, i));
                }
                i7 = i;
                c = c2;
                b2 = b4;
                i3 = i11;
            }
            char c3 = c;
            int i13 = i3;
            byte b5 = b2;
            byte[] bArr6 = ᛶᛴᛵᲁ(i4, bArr);
            Iterator it = arrayList.iterator();
            int length = 0;
            while (it.hasNext()) {
                length += ((byte[]) it.next()).length;
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(length + bArr6.length + 128);
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                byteArrayOutputStream.write((byte[]) it2.next());
            }
            byteArrayOutputStream.write(bArr6);
            byteArrayOutputStream.write(new byte[128]);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byte[] bArr7 = new byte[10];
            bArr7[0] = b5;
            bArr7[1] = 68;
            bArr7[2] = 51;
            bArr7[c3] = (byte) i4;
            bArr7[i13] = (byte) i5;
            bArr7[5] = (byte) (b3 & 32);
            ᲇᲈᛱᛵ(bArr7, 6, byteArray.length);
            File file2 = ᛸᛳᛱᛷ(file);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                try {
                    fileOutputStream.write(bArr7);
                    fileOutputStream.write(byteArray);
                    randomAccessFile.seek(j2);
                    byte[] bArr8 = new byte[65536];
                    while (true) {
                        int i14 = randomAccessFile.read(bArr8);
                        if (i14 < 0) {
                            break;
                        }
                        fileOutputStream.write(bArr8, i2, i14);
                        i2 = 0;
                        file2.delete();
                        throw th;
                    }
                    fileOutputStream.close();
                    ᲈᛵᲇᲈ r7 = ᲇᛲᛲᛳ(file2, file) ? ᲈᛵᲇᲈ.ᛴᛱᛲᛵ : ᲈᛵᲇᲈ.ᛸᛳᛱᛷ;
                    file2.delete();
                    randomAccessFile.close();
                    return r7;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        ᲀᛵᛴᛶ.ᛷᲈᛸᲀ(fileOutputStream, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                file2.delete();
                throw th3;
            }
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                ᲀᛵᛴᛶ.ᛷᲈᛸᲀ(randomAccessFile, th4);
                throw th5;
            }
        }
    }

    public static void ᛷᲈᛸᲀ(byte[] bArr, int i, int i2) {
        bArr[i] = (byte) (i2 >>> 24);
        bArr[i + 1] = (byte) (i2 >>> 16);
        bArr[i + 2] = (byte) (i2 >>> 8);
        bArr[i + 3] = (byte) i2;
    }

    public static ᲈᛵᲇᲈ ᛸᛲᛵᲁ(File file, byte[] bArr) {
        File file2 = ᛸᛳᛱᛷ(file);
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                try {
                    fileOutputStream.write(bArr);
                    ᛲᛸᛸᛲ.ᛸᛳᛱᛷ(fileInputStream, fileOutputStream, 65536);
                    fileOutputStream.close();
                    fileInputStream.close();
                    ᲈᛵᲇᲈ r3 = ᲇᛲᛲᛳ(file2, file) ? ᲈᛵᲇᲈ.ᛴᛱᛲᛵ : ᲈᛵᲇᲈ.ᛸᛳᛱᛷ;
                    file2.delete();
                    return r3;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        ᲀᛵᛴᛶ.ᛷᲈᛸᲀ(fileOutputStream, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    ᲀᛵᛴᛶ.ᛷᲈᛸᲀ(fileInputStream, th3);
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            file2.delete();
            throw th5;
        }
    }

    public static File ᛸᛳᛱᛷ(File file) {
        File parentFile = file.getAbsoluteFile().getParentFile();
        if (parentFile == null) {
            parentFile = file.getAbsoluteFile();
        }
        StringBuilder sb = new StringBuilder(".");
        sb.append(file.getName());
        sb.append(".xmp-");
        long jNanoTime = System.nanoTime();
        ᛶᛸᛵᛶ.ᲀᛵᛵᲁ(36);
        sb.append(Long.toString(jNanoTime, 36));
        return new File(parentFile, sb.toString());
    }

    public static ᲈᛵᲇᲈ ᲁᛱᲇᛳ(File file, ᛴᛲᲀᲈ r20) throws IOException {
        ᛱᲁᲈᛲ r3;
        ᛳᲀᛲᛸ.ᛶᛴᛵᲁ.getClass();
        byte[] bArr = ᛳᲀᛲᛸ.ᛶᛴᛵᲁ(r20);
        if (bArr == null) {
            return ᲈᛵᲇᲈ.ᲁᲈᲁᛶ;
        }
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
        try {
            long length = randomAccessFile.length();
            long j = 0;
            while (true) {
                if (j >= length) {
                    r3 = j == length ? ᛱᲁᲈᛲ.ᛴᛱᛲᛵ : ᛱᲁᲈᛲ.ᲁᲈᲁᛶ;
                    randomAccessFile.close();
                    break;
                }
                long j2 = 8;
                if (j + 8 <= length) {
                    randomAccessFile.seek(j);
                    ᛶᛴᛵᲁ.getClass();
                    long j3 = ᲁᲈᲁᛶ(randomAccessFile);
                    byte[] bArr2 = new byte[4];
                    randomAccessFile.readFully(bArr2);
                    if (j3 != 0) {
                        if (j3 == 1) {
                            if (j + 16 <= length) {
                                long j4 = ᲁᲈᲁᛶ(randomAccessFile);
                                long j5 = ᲁᲈᲁᛶ(randomAccessFile);
                                if ((j4 & 2147483648L) == 0) {
                                    j3 = j5 | (j4 << 32);
                                    j2 = 16;
                                    if (j3 >= j2) {
                                    }
                                    r3 = ᛱᲁᲈᛲ.ᲁᲈᲁᛶ;
                                    randomAccessFile.close();
                                    break;
                                }
                                r3 = ᛱᲁᲈᛲ.ᲁᲈᲁᛶ;
                                randomAccessFile.close();
                                break;
                            }
                            r3 = ᛱᲁᲈᛲ.ᲁᲈᲁᛶ;
                            randomAccessFile.close();
                            break;
                        }
                        if (j3 >= j2 || j3 > length - j) {
                            r3 = ᛱᲁᲈᛲ.ᲁᲈᲁᛶ;
                            randomAccessFile.close();
                            break;
                        }
                        if (Arrays.equals(bArr2, ᲇᛲᛲᛳ)) {
                            if (j3 < 16 + j2) {
                                r3 = ᛱᲁᲈᛲ.ᲁᲈᲁᛶ;
                                randomAccessFile.close();
                                break;
                            }
                            randomAccessFile.seek(j2 + j);
                            byte[] bArr3 = new byte[16];
                            randomAccessFile.readFully(bArr3);
                            if (Arrays.equals(bArr3, ᲈᛵᲇᛶ)) {
                                r3 = ᛱᲁᲈᛲ.ᛲᛲᛸᲈ;
                                randomAccessFile.close();
                                break;
                            }
                        }
                        j += j3;
                    } else {
                        r3 = ᛱᲁᲈᛲ.ᲁᲈᲁᛶ;
                        randomAccessFile.close();
                        break;
                    }
                } else {
                    r3 = ᛱᲁᲈᛲ.ᲁᲈᲁᛶ;
                    randomAccessFile.close();
                    break;
                }
            }
            int iOrdinal = r3.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal == 1 || iOrdinal == 2) {
                    return ᲈᛵᲇᲈ.ᲁᲈᲁᛶ;
                }
                ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                return null;
            }
            int length2 = bArr.length + 24;
            byte[] bArr4 = new byte[length2];
            ᛷᲈᛸᲀ(bArr4, 0, length2);
            ᲁᲇᲁᲈ.ᛳᲁᲇ(ᲇᛲᛲᛳ, bArr4, 4, 0, 0, 12);
            ᲁᲇᲁᲈ.ᛳᲁᲇ(ᲈᛵᲇᛶ, bArr4, 8, 0, 0, 12);
            ᲁᲇᲁᲈ.ᛳᲁᲇ(bArr, bArr4, 24, 0, 0, 12);
            FileOutputStream fileOutputStream = new FileOutputStream(file, true);
            try {
                fileOutputStream.write(bArr4);
                fileOutputStream.flush();
                fileOutputStream.getFD().sync();
                fileOutputStream.close();
                return ᲈᛵᲇᲈ.ᛴᛱᛲᛵ;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    ᲀᛵᛴᛶ.ᛷᲈᛸᲀ(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                ᲀᛵᛴᛶ.ᛷᲈᛸᲀ(randomAccessFile, th3);
                throw th4;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0192  */
    /* JADX WARN: Code duplicated, block: B:102:0x019d  */
    /* JADX WARN: Code duplicated, block: B:106:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:107:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:109:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:111:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:116:0x01f6 A[Catch: all -> 0x0247, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0247, blocks: (B:113:0x01e6, B:116:0x01f6, B:135:0x0232, B:129:0x0224, B:143:0x0243, B:144:0x0246, B:141:0x0241, B:114:0x01eb, B:119:0x01fd, B:121:0x0205, B:124:0x020d, B:126:0x0215, B:127:0x0217, B:134:0x022f), top: B:170:0x01e6, inners: #1, #5 }] */
    /* JADX WARN: Code duplicated, block: B:119:0x01fd A[Catch: all -> 0x023f, TRY_ENTER, TryCatch #5 {all -> 0x023f, blocks: (B:114:0x01eb, B:119:0x01fd, B:121:0x0205, B:124:0x020d, B:126:0x0215, B:127:0x0217, B:134:0x022f), top: B:173:0x01eb, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:121:0x0205 A[Catch: all -> 0x023f, TryCatch #5 {all -> 0x023f, blocks: (B:114:0x01eb, B:119:0x01fd, B:121:0x0205, B:124:0x020d, B:126:0x0215, B:127:0x0217, B:134:0x022f), top: B:173:0x01eb, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:124:0x020d A[Catch: all -> 0x023f, TryCatch #5 {all -> 0x023f, blocks: (B:114:0x01eb, B:119:0x01fd, B:121:0x0205, B:124:0x020d, B:126:0x0215, B:127:0x0217, B:134:0x022f), top: B:173:0x01eb, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:127:0x0217 A[Catch: all -> 0x023f, TRY_LEAVE, TryCatch #5 {all -> 0x023f, blocks: (B:114:0x01eb, B:119:0x01fd, B:121:0x0205, B:124:0x020d, B:126:0x0215, B:127:0x0217, B:134:0x022f), top: B:173:0x01eb, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:129:0x0224 A[Catch: all -> 0x0247, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0247, blocks: (B:113:0x01e6, B:116:0x01f6, B:135:0x0232, B:129:0x0224, B:143:0x0243, B:144:0x0246, B:141:0x0241, B:114:0x01eb, B:119:0x01fd, B:121:0x0205, B:124:0x020d, B:126:0x0215, B:127:0x0217, B:134:0x022f), top: B:170:0x01e6, inners: #1, #5 }] */
    /* JADX WARN: Code duplicated, block: B:132:0x022b  */
    /* JADX WARN: Code duplicated, block: B:156:0x0259  */
    /* JADX WARN: Code duplicated, block: B:157:0x025c  */
    /* JADX WARN: Code duplicated, block: B:177:0x0224 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:178:0x022d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:179:0x0215 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x010e  */
    /* JADX WARN: Code duplicated, block: B:68:0x0119  */
    /* JADX WARN: Code duplicated, block: B:70:0x011c  */
    /* JADX WARN: Code duplicated, block: B:72:0x0123  */
    /* JADX WARN: Code duplicated, block: B:74:0x012e  */
    /* JADX WARN: Code duplicated, block: B:76:0x0131  */
    /* JADX WARN: Code duplicated, block: B:78:0x0134  */
    /* JADX WARN: Code duplicated, block: B:92:0x0156  */
    /* JADX WARN: Code duplicated, block: B:94:0x0166  */
    /* JADX WARN: Code duplicated, block: B:96:0x018c  */
    /* JADX WARN: Code duplicated, block: B:98:0x018f  */
    /* JADX WARN: Instruction removed from duplicated block: B:94:0x0166, please report this as an issue */
    public static ᲈᛵᲇᲈ ᲁᲈᛳᛸ(File file, ᛴᛲᲀᲈ r29) throws IOException {
        ᲁᛲᛷᲈ r11;
        ᲁᛲᛷᲈ r1;
        byte[] bArr;
        boolean z;
        byte[] bytes;
        byte[] bArr2;
        int length;
        int i;
        byte[] bArr3;
        long j;
        long j2;
        File file2;
        FileInputStream fileInputStream;
        FileOutputStream fileOutputStream;
        long j3;
        byte[] bArr4;
        long jSkip;
        int i2;
        String str;
        String str2;
        Charset charset;
        int i3;
        int i4;
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
        try {
            long length2 = randomAccessFile.length();
            byte[] bArr5 = ᛸᛲᛵᲁ;
            long j4 = 0;
            int i5 = 1;
            if (length2 >= 4) {
                randomAccessFile.seek(0L);
                if (randomAccessFile.readUnsignedByte() == 255) {
                    int i6 = 216;
                    if (randomAccessFile.readUnsignedByte() == 216) {
                        long j5 = 2;
                        while (true) {
                            if (j5 + 2 <= length2) {
                                randomAccessFile.seek(j5);
                                if (randomAccessFile.readUnsignedByte() != 255) {
                                    randomAccessFile.close();
                                } else {
                                    int unsignedByte = randomAccessFile.readUnsignedByte();
                                    while (true) {
                                        long j6 = j5;
                                        if (unsignedByte == 255) {
                                            j5 = j6 + 1;
                                            if (j6 + 2 >= length2) {
                                                randomAccessFile.close();
                                            } else {
                                                unsignedByte = randomAccessFile.readUnsignedByte();
                                            }
                                        } else {
                                            if (unsignedByte == i5 || (208 <= unsignedByte && unsignedByte < i6)) {
                                                i5 = i5;
                                                j4 = j4;
                                                j5 = j6 + 2;
                                            } else if (unsignedByte == i6 || unsignedByte == 217 || unsignedByte == 218) {
                                                r11 = new ᲁᛲᛷᲈ(2L, 2L, null);
                                                randomAccessFile.close();
                                            } else {
                                                long j7 = j6 + 4;
                                                if (j7 > length2) {
                                                    randomAccessFile.close();
                                                } else {
                                                    long j8 = j6 + 2;
                                                    randomAccessFile.seek(j8);
                                                    i5 = i5;
                                                    int unsignedShort = randomAccessFile.readUnsignedShort();
                                                    if (unsignedShort < 2) {
                                                        randomAccessFile.close();
                                                        j4 = j4;
                                                    } else {
                                                        j4 = j4;
                                                        long j9 = j8 + ((long) unsignedShort);
                                                        if (j9 > length2) {
                                                            randomAccessFile.close();
                                                        } else {
                                                            if (unsignedByte == 225) {
                                                                long j10 = j9 - j7;
                                                                if (j10 >= bArr5.length) {
                                                                    randomAccessFile.seek(j7);
                                                                    byte[] bArr6 = new byte[bArr5.length];
                                                                    randomAccessFile.readFully(bArr6);
                                                                    if (Arrays.equals(bArr6, bArr5)) {
                                                                        byte[] bArr7 = new byte[(int) (j10 - ((long) bArr5.length))];
                                                                        randomAccessFile.readFully(bArr7);
                                                                        ᲁᛲᛷᲈ r19 = new ᲁᛲᛷᲈ(j6, j9, bArr7);
                                                                        randomAccessFile.close();
                                                                        r1 = r19;
                                                                    }
                                                                }
                                                            }
                                                            j5 = j9;
                                                        }
                                                    }
                                                }
                                            }
                                            i5 = i5;
                                            j4 = j4;
                                            i6 = 216;
                                        }
                                    }
                                }
                            } else {
                                r11 = new ᲁᛲᛷᲈ(2L, 2L, null);
                                randomAccessFile.close();
                            }
                            r1 = r11;
                        }
                    } else {
                        i5 = 1;
                        j4 = 0;
                        randomAccessFile.close();
                    }
                    r1 = null;
                } else {
                    i5 = 1;
                    j4 = 0;
                    randomAccessFile.close();
                    r1 = null;
                }
                if (r1 == null) {
                    return ᲈᛵᲇᲈ.ᲁᲈᲁᛶ;
                }
                bArr = r1.ᲇᛲᛲᛳ;
                z = false;
                if (bArr != null) {
                    ᛳᲀᛲᛸ.ᛶᛴᛵᲁ.getClass();
                    str = ᛳᲀᛲᛸ.ᲈᛵᲇᛶ(r29);
                    if (str == null) {
                        return ᲈᛵᲇᲈ.ᲁᲈᲁᛶ;
                    }
                    if (bArr.length >= 2) {
                        i4 = bArr[0] & 255;
                        int i7 = bArr[i5] & 255;
                        if ((i4 == 254 || i7 != 255) && !((i4 == 255 && i7 == 254) || (bArr.length >= 4 && i4 == 0 && i7 == 0 && (bArr[2] & 255) == 254 && (bArr[3] & 255) == 255))) {
                            charset = ᛱᛶᛵᛷ.ᛶᛴᛵᲁ;
                            str2 = new String(bArr, charset);
                            i3 = ᛷᛶᲈᛳ.ᛸᲁᲈᲀ(str2, 6, "</rdf:RDF>");
                            if (i3 >= 0) {
                                bytes = (str2.substring(0, i3) + str + '\n' + str2.substring(i3)).getBytes(charset);
                                if (bytes.length > 61440) {
                                    bytes = null;
                                }
                            } else {
                                bytes = null;
                            }
                        } else {
                            bytes = null;
                        }
                    } else {
                        charset = ᛱᛶᛵᛷ.ᛶᛴᛵᲁ;
                        str2 = new String(bArr, charset);
                        i3 = ᛷᛶᲈᛳ.ᛸᲁᲈᲀ(str2, 6, "</rdf:RDF>");
                        if (i3 >= 0) {
                            bytes = (str2.substring(0, i3) + str + '\n' + str2.substring(i3)).getBytes(charset);
                            if (bytes.length > 61440) {
                                bytes = null;
                            }
                        } else {
                            bytes = null;
                        }
                    }
                    if (bytes == null) {
                        return ᲈᛵᲇᲈ.ᲁᲈᲁᛶ;
                    }
                } else {
                    ᛳᲀᛲᛸ.ᛶᛴᛵᲁ.getClass();
                    bytes = ᛳᲀᛲᛸ.ᛶᛴᛵᲁ(r29);
                    if (bytes == null) {
                        return ᲈᛵᲇᲈ.ᲁᲈᲁᛶ;
                    }
                }
                bArr2 = bytes;
                length = bArr5.length + bArr2.length;
                i = length + 2;
                if (i > 65535) {
                    bArr3 = null;
                } else {
                    byte[] bArr8 = new byte[length + 4];
                    bArr8[0] = -1;
                    bArr8[i5] = -31;
                    bArr8[2] = (byte) (i >>> 8);
                    bArr8[3] = (byte) i;
                    ᲁᲇᲁᲈ.ᛳᲁᲇ(bArr5, bArr8, 4, 0, 0, 12);
                    ᲁᲇᲁᲈ.ᛳᲁᲇ(bArr2, bArr8, bArr5.length + 4, 0, 0, 12);
                    bArr3 = bArr8;
                }
                if (bArr3 == null) {
                    return ᲈᛵᲇᲈ.ᲁᲈᲁᛶ;
                }
                j = r1.ᛶᛴᛵᲁ;
                j2 = r1.ᲈᛵᲇᛶ;
                file2 = ᛸᛳᛱᛷ(file);
                try {
                    fileInputStream = new FileInputStream(file);
                    try {
                        fileOutputStream = new FileOutputStream(file2);
                        try {
                            ᛶᛴᛵᲁ.getClass();
                            if (ᲈᛵᲇᛶ(fileInputStream, fileOutputStream, j)) {
                                fileOutputStream.write(bArr3);
                                j3 = j2 - j;
                                if (j3 >= j4) {
                                    bArr4 = new byte[8192];
                                    while (true) {
                                        if (j3 > j4) {
                                            jSkip = fileInputStream.skip(j3);
                                            if (jSkip <= j4) {
                                                i2 = fileInputStream.read(bArr4, 0, (int) Math.min(8192L, j3));
                                                if (i2 < 0) {
                                                    fileOutputStream.close();
                                                    fileInputStream.close();
                                                } else {
                                                    jSkip = i2;
                                                }
                                            }
                                            j3 -= jSkip;
                                        } else {
                                            ᛲᛸᛸᛲ.ᛸᛳᛱᛷ(fileInputStream, fileOutputStream, 65536);
                                            fileOutputStream.close();
                                            fileInputStream.close();
                                            z = ᲇᛲᛲᛳ(file2, file);
                                        }
                                    }
                                } else {
                                    fileOutputStream.close();
                                    fileInputStream.close();
                                }
                            } else {
                                fileOutputStream.close();
                                fileInputStream.close();
                            }
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                ᲀᛵᛴᛶ.ᛷᲈᛸᲀ(fileOutputStream, th);
                                throw th2;
                            }
                        }
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            ᲀᛵᛴᛶ.ᛷᲈᛸᲀ(fileInputStream, th3);
                            throw th4;
                        }
                    }
                } catch (Exception unused) {
                } catch (Throwable th5) {
                    file2.delete();
                    throw th5;
                }
                file2.delete();
                return z ? ᲈᛵᲇᲈ.ᛴᛱᛲᛵ : ᲈᛵᲇᲈ.ᛸᛳᛱᛷ;
            }
            randomAccessFile.close();
            i5 = i5;
            j4 = j4;
            r1 = null;
            if (r1 == null) {
                return ᲈᛵᲇᲈ.ᲁᲈᲁᛶ;
            }
            bArr = r1.ᲇᛲᛲᛳ;
            z = false;
            if (bArr != null) {
                ᛳᲀᛲᛸ.ᛶᛴᛵᲁ.getClass();
                str = ᛳᲀᛲᛸ.ᲈᛵᲇᛶ(r29);
                if (str == null) {
                    return ᲈᛵᲇᲈ.ᲁᲈᲁᛶ;
                }
                if (bArr.length >= 2) {
                    i4 = bArr[0] & 255;
                    int i8 = bArr[i5] & 255;
                    if (i4 == 254) {
                        charset = ᛱᛶᛵᛷ.ᛶᛴᛵᲁ;
                        str2 = new String(bArr, charset);
                        i3 = ᛷᛶᲈᛳ.ᛸᲁᲈᲀ(str2, 6, "</rdf:RDF>");
                        if (i3 >= 0) {
                            bytes = (str2.substring(0, i3) + str + '\n' + str2.substring(i3)).getBytes(charset);
                            if (bytes.length > 61440) {
                            }
                        }
                    } else {
                        charset = ᛱᛶᛵᛷ.ᛶᛴᛵᲁ;
                        str2 = new String(bArr, charset);
                        i3 = ᛷᛶᲈᛳ.ᛸᲁᲈᲀ(str2, 6, "</rdf:RDF>");
                        if (i3 >= 0) {
                            bytes = (str2.substring(0, i3) + str + '\n' + str2.substring(i3)).getBytes(charset);
                            if (bytes.length > 61440) {
                            }
                        }
                    }
                    bytes = null;
                } else {
                    charset = ᛱᛶᛵᛷ.ᛶᛴᛵᲁ;
                    str2 = new String(bArr, charset);
                    i3 = ᛷᛶᲈᛳ.ᛸᲁᲈᲀ(str2, 6, "</rdf:RDF>");
                    if (i3 >= 0) {
                        bytes = (str2.substring(0, i3) + str + '\n' + str2.substring(i3)).getBytes(charset);
                        if (bytes.length > 61440) {
                            bytes = null;
                        }
                    } else {
                        bytes = null;
                    }
                }
                if (bytes == null) {
                    return ᲈᛵᲇᲈ.ᲁᲈᲁᛶ;
                }
            } else {
                ᛳᲀᛲᛸ.ᛶᛴᛵᲁ.getClass();
                bytes = ᛳᲀᛲᛸ.ᛶᛴᛵᲁ(r29);
                if (bytes == null) {
                    return ᲈᛵᲇᲈ.ᲁᲈᲁᛶ;
                }
            }
            bArr2 = bytes;
            length = bArr5.length + bArr2.length;
            i = length + 2;
            if (i > 65535) {
                bArr3 = null;
            } else {
                byte[] bArr9 = new byte[length + 4];
                bArr9[0] = -1;
                bArr9[i5] = -31;
                bArr9[2] = (byte) (i >>> 8);
                bArr9[3] = (byte) i;
                ᲁᲇᲁᲈ.ᛳᲁᲇ(bArr5, bArr9, 4, 0, 0, 12);
                ᲁᲇᲁᲈ.ᛳᲁᲇ(bArr2, bArr9, bArr5.length + 4, 0, 0, 12);
                bArr3 = bArr9;
            }
            if (bArr3 == null) {
                return ᲈᛵᲇᲈ.ᲁᲈᲁᛶ;
            }
            j = r1.ᛶᛴᛵᲁ;
            j2 = r1.ᲈᛵᲇᛶ;
            file2 = ᛸᛳᛱᛷ(file);
            fileInputStream = new FileInputStream(file);
            fileOutputStream = new FileOutputStream(file2);
            ᛶᛴᛵᲁ.getClass();
            if (ᲈᛵᲇᛶ(fileInputStream, fileOutputStream, j)) {
                fileOutputStream.close();
                fileInputStream.close();
            } else {
                fileOutputStream.write(bArr3);
                j3 = j2 - j;
                if (j3 >= j4) {
                    bArr4 = new byte[8192];
                    while (true) {
                        if (j3 > j4) {
                            jSkip = fileInputStream.skip(j3);
                            if (jSkip <= j4) {
                                i2 = fileInputStream.read(bArr4, 0, (int) Math.min(8192L, j3));
                                if (i2 < 0) {
                                    fileOutputStream.close();
                                    fileInputStream.close();
                                } else {
                                    jSkip = i2;
                                }
                            }
                            j3 -= jSkip;
                        } else {
                            ᛲᛸᛸᛲ.ᛸᛳᛱᛷ(fileInputStream, fileOutputStream, 65536);
                            fileOutputStream.close();
                            fileInputStream.close();
                            z = ᲇᛲᛲᛳ(file2, file);
                        }
                    }
                } else {
                    fileOutputStream.close();
                    fileInputStream.close();
                }
            }
            file2.delete();
            if (z) {
            }
        } catch (Throwable th6) {
            try {
                throw th6;
            } catch (Throwable th7) {
                ᲀᛵᛴᛶ.ᛷᲈᛸᲀ(randomAccessFile, th6);
                throw th7;
            }
        }
    }

    public static long ᲁᲈᲁᛶ(RandomAccessFile randomAccessFile) {
        return (((long) randomAccessFile.readUnsignedByte()) << 24) | (((long) randomAccessFile.readUnsignedByte()) << 16) | (((long) randomAccessFile.readUnsignedByte()) << 8) | ((long) randomAccessFile.readUnsignedByte());
    }

    public static boolean ᲇᛲᛲᛳ(File file, File file2) {
        try {
            try {
                Files.move(file.toPath(), file2.toPath(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
            } catch (AtomicMoveNotSupportedException unused) {
                Files.move(file.toPath(), file2.toPath(), StandardCopyOption.REPLACE_EXISTING);
            }
            return true;
        } catch (Exception unused2) {
            return false;
        }
    }

    public static boolean ᲇᛸᛵᛶ(FileInputStream fileInputStream, byte[] bArr) throws IOException {
        int i = 0;
        while (i < bArr.length) {
            int i2 = fileInputStream.read(bArr, i, bArr.length - i);
            if (i2 < 0) {
                return false;
            }
            i += i2;
        }
        return true;
    }

    public static void ᲇᲈᛱᛵ(byte[] bArr, int i, int i2) {
        bArr[i] = (byte) ((i2 >>> 21) & 127);
        bArr[i + 1] = (byte) ((i2 >>> 14) & 127);
        bArr[i + 2] = (byte) ((i2 >>> 7) & 127);
        bArr[i + 3] = (byte) (i2 & 127);
    }

    public static boolean ᲈᛵᲇᛶ(FileInputStream fileInputStream, FileOutputStream fileOutputStream, long j) throws IOException {
        if (j >= 0) {
            byte[] bArr = new byte[65536];
            while (j > 0) {
                int i = fileInputStream.read(bArr, 0, (int) Math.min(65536L, j));
                if (i >= 0) {
                    fileOutputStream.write(bArr, 0, i);
                    j -= (long) i;
                }
            }
            return true;
        }
        return false;
    }

    public static byte[] ᛶᛴᛵᲁ(int i, byte[] bArr) {
        Charset charset = ᛱᛶᛵᛷ.ᛸᛲᛵᲁ;
        byte[] bytes = "XMP\u0000".getBytes(charset);
        int length = bytes.length + bArr.length;
        byte[] bArr2 = new byte[length];
        ᲁᲇᲁᲈ.ᛳᲁᲇ(bytes, bArr2, 0, 0, 0, 12);
        ᲁᲇᲁᲈ.ᛳᲁᲇ(bArr, bArr2, bytes.length, 0, 0, 12);
        byte[] bArr3 = new byte[length + 10];
        ᲁᲇᲁᲈ.ᛳᲁᲇ("PRIV".getBytes(charset), bArr3, 0, 0, 0, 12);
        if (i == 4) {
            ᲇᲈᛱᛵ(bArr3, 4, length);
        } else {
            ᛷᲈᛸᲀ(bArr3, 4, length);
        }
        bArr3[8] = 0;
        bArr3[9] = 0;
        ᲁᲇᲁᲈ.ᛳᲁᲇ(bArr2, bArr3, 10, 0, 0, 12);
        return bArr3;
    }

    static {
        Charset charset = ᛱᛶᛵᛷ.ᛸᛲᛵᲁ;
        ᲇᛲᛲᛳ = "uuid".getBytes(charset);
        ᛸᛲᛵᲁ = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(charset);
        ᲇᛸᛵᛶ = new byte[]{-119, 80, 78, 71, 13, 10, 26, 10};
    }

    public static ᲈᛵᲇᲈ ᲀᛵᛵᲁ(File file, ᛴᛲᲀᲈ r9) {
        if (file.isFile() && file.length() >= 12) {
            if (!r9.ᛶᛴᛵᲁ()) {
                return ᲈᛵᲇᲈ.ᲁᲈᲁᛶ;
            }
            byte[] bArr = new byte[12];
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    ᛶᛴᛵᲁ.getClass();
                    int i = 0;
                    while (i < 12) {
                        int i2 = fileInputStream.read(bArr, i, 12 - i);
                        if (i2 < 0) {
                            break;
                        }
                        i += i2;
                    }
                    fileInputStream.close();
                    if (i < 4) {
                        return ᲈᛵᲇᲈ.ᲁᲈᲁᛶ;
                    }
                    try {
                        if (bArr[4] == 102 && bArr[5] == 116 && bArr[6] == 121 && bArr[7] == 112) {
                            return ᲁᛱᲇᛳ(file, r9);
                        }
                        if (bArr[0] == -1 && bArr[1] == -40) {
                            return ᲁᲈᛳᛸ(file, r9);
                        }
                        byte[] bArr2 = ᲇᛸᛵᛶ;
                        if (12 >= bArr2.length && Arrays.equals(ᲁᲇᲁᲈ.ᛶᛱᛸᛲ(bArr, 0, bArr2.length), bArr2)) {
                            return ᛲᛴᲁᛷ(file, r9);
                        }
                        if ((bArr[0] == 73 && bArr[1] == 68 && bArr[2] == 51) || (ᛷᛶᲈᛳ.ᛶᛱᲇᛶ(file.getName(), '.', "").equalsIgnoreCase("mp3") && bArr[0] == -1 && (bArr[1] & 224) == 224)) {
                            return ᛶᛲᲁᲀ(file, r9);
                        }
                        return ᲈᛵᲇᲈ.ᛲᛲᛸᲈ;
                    } catch (Exception unused) {
                        return ᲈᛵᲇᲈ.ᛸᛳᛱᛷ;
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        ᲀᛵᛴᛶ.ᛷᲈᛸᲀ(fileInputStream, th);
                        throw th2;
                    }
                }
            } catch (Exception unused2) {
                return ᲈᛵᲇᲈ.ᛸᛳᛱᛷ;
            }
        }
        return ᲈᛵᲇᲈ.ᲁᲈᲁᛶ;
    }
}
