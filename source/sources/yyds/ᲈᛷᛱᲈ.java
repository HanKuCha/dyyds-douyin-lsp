package yyds;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.util.Log;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲈᛷᛱᲈ {
    static {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1414341865246720L);
    }

    /* JADX WARN: Code duplicated, block: B:110:0x027e  */
    /* JADX WARN: Code duplicated, block: B:112:0x029a  */
    /* JADX WARN: Code duplicated, block: B:136:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:138:0x041b  */
    /* JADX WARN: Code duplicated, block: B:140:0x042e  */
    /* JADX WARN: Code duplicated, block: B:141:0x0458  */
    /* JADX WARN: Code duplicated, block: B:143:0x046f  */
    /* JADX WARN: Code duplicated, block: B:145:0x048f  */
    /* JADX WARN: Code duplicated, block: B:148:0x04a0  */
    /* JADX WARN: Code duplicated, block: B:151:0x04ad  */
    /* JADX WARN: Code duplicated, block: B:37:0x00fc A[PHI: r14 r15 r16 r20
  0x00fc: PHI (r14v13 boolean) = 
  (r14v8 boolean)
  (r14v8 boolean)
  (r14v8 boolean)
  (r14v8 boolean)
  (r14v8 boolean)
  (r14v8 boolean)
  (r14v8 boolean)
  (r14v8 boolean)
  (r14v8 boolean)
  (r14v8 boolean)
  (r14v8 boolean)
  (r14v8 boolean)
  (r14v8 boolean)
  (r14v8 boolean)
  (r14v8 boolean)
  (r14v10 boolean)
  (r14v8 boolean)
 binds: [B:69:0x019d, B:71:0x01a3, B:73:0x01aa, B:86:0x01ea, B:42:0x011d, B:43:0x011f, B:45:0x0125, B:56:0x0164, B:58:0x016a, B:67:0x018c, B:66:0x0188, B:53:0x014f, B:40:0x010f, B:25:0x00d3, B:27:0x00d7, B:36:0x00f0, B:23:0x00c5] A[DONT_GENERATE, DONT_INLINE]
  0x00fc: PHI (r15v18 int) = 
  (r15v11 int)
  (r15v11 int)
  (r15v11 int)
  (r15v11 int)
  (r15v11 int)
  (r15v11 int)
  (r15v11 int)
  (r15v11 int)
  (r15v11 int)
  (r15v12 int)
  (r15v12 int)
  (r15v14 int)
  (r15v11 int)
  (r15v11 int)
  (r15v11 int)
  (r15v16 int)
  (r15v11 int)
 binds: [B:69:0x019d, B:71:0x01a3, B:73:0x01aa, B:86:0x01ea, B:42:0x011d, B:43:0x011f, B:45:0x0125, B:56:0x0164, B:58:0x016a, B:67:0x018c, B:66:0x0188, B:53:0x014f, B:40:0x010f, B:25:0x00d3, B:27:0x00d7, B:36:0x00f0, B:23:0x00c5] A[DONT_GENERATE, DONT_INLINE]
  0x00fc: PHI (r16v17 int) = 
  (r16v11 int)
  (r16v11 int)
  (r16v11 int)
  (r16v11 int)
  (r16v11 int)
  (r16v11 int)
  (r16v11 int)
  (r16v11 int)
  (r16v11 int)
  (r16v12 int)
  (r16v12 int)
  (r16v11 int)
  (r16v11 int)
  (r16v11 int)
  (r16v11 int)
  (r16v15 int)
  (r16v11 int)
 binds: [B:69:0x019d, B:71:0x01a3, B:73:0x01aa, B:86:0x01ea, B:42:0x011d, B:43:0x011f, B:45:0x0125, B:56:0x0164, B:58:0x016a, B:67:0x018c, B:66:0x0188, B:53:0x014f, B:40:0x010f, B:25:0x00d3, B:27:0x00d7, B:36:0x00f0, B:23:0x00c5] A[DONT_GENERATE, DONT_INLINE]
  0x00fc: PHI (r20v11 boolean) = 
  (r20v4 boolean)
  (r20v4 boolean)
  (r20v4 boolean)
  (r20v4 boolean)
  (r20v4 boolean)
  (r20v4 boolean)
  (r20v4 boolean)
  (r20v4 boolean)
  (r20v4 boolean)
  (r20v5 boolean)
  (r20v6 boolean)
  (r20v4 boolean)
  (r20v4 boolean)
  (r20v4 boolean)
  (r20v4 boolean)
  (r20v8 boolean)
  (r20v4 boolean)
 binds: [B:69:0x019d, B:71:0x01a3, B:73:0x01aa, B:86:0x01ea, B:42:0x011d, B:43:0x011f, B:45:0x0125, B:56:0x0164, B:58:0x016a, B:67:0x018c, B:66:0x0188, B:53:0x014f, B:40:0x010f, B:25:0x00d3, B:27:0x00d7, B:36:0x00f0, B:23:0x00c5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:43:0x011f  */
    /* JADX WARN: Instruction removed from duplicated block: B:136:0x03e9, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:140:0x042e, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r20v10 */
    public final ᛲᛶᲀᛱ ᛶᛴᛵᲁ(File file, File file2) throws IOException {
        String str;
        ᛳᛷᛵᛴ r13;
        boolean z;
        boolean z2;
        ArrayList arrayList;
        int i;
        byte[] bArr;
        Bitmap.Config config;
        int i2;
        Bitmap bitmapDecodeByteArray;
        Rect rect;
        Paint paint;
        int i3;
        int i4;
        long j;
        String absolutePath = file.getAbsolutePath();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1413100619698176L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1411889438920704L);
        File file3 = new File(absolutePath);
        int i5 = 1;
        if (!file3.exists() || file3.length() < 12) {
            str = absolutePath;
            r13 = null;
        } else {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file3, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1411928093626368L));
            int i6 = 4;
            try {
                byte[] bArr2 = new byte[4];
                randomAccessFile.readFully(bArr2);
                Charset charset = ᛱᛶᛵᛷ.ᛸᛲᛵᲁ;
                if (new String(bArr2, charset).equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1411936683560960L))) {
                    long j2 = ᲁᛲᲇᛳ.ᲁᛵᛵᛶ(randomAccessFile);
                    byte[] bArr3 = new byte[4];
                    randomAccessFile.readFully(bArr3);
                    if (new String(bArr3, charset).equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1411958158397440L))) {
                        ArrayList arrayList2 = new ArrayList();
                        long j3 = j2 + 12;
                        boolean z3 = 0;
                        int i7 = 0;
                        int i8 = 0;
                        int i9 = 0;
                        int i10 = 0;
                        boolean z4 = 0;
                        while (randomAccessFile.getFilePointer() < j3 && randomAccessFile.getFilePointer() + 8 <= randomAccessFile.length()) {
                            randomAccessFile.getFilePointer();
                            byte[] bArr4 = new byte[i6];
                            randomAccessFile.readFully(bArr4);
                            String str2 = new String(bArr4, ᛱᛶᛵᛷ.ᛸᛲᛵᲁ);
                            str = absolutePath;
                            try {
                                long j4 = ᲁᛲᲇᛳ.ᲁᛵᛵᛶ(randomAccessFile);
                                long filePointer = randomAccessFile.getFilePointer();
                                switch (str2.hashCode()) {
                                    case 2013713:
                                        j = j3;
                                        if (str2.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1412065532579840L)) && j4 >= 6) {
                                            i10 = ((randomAccessFile.readByte() & 255) << 24) | ((randomAccessFile.readByte() & 255) << 16) | ((randomAccessFile.readByte() & 255) << 8) | (randomAccessFile.readByte() & 255);
                                            i9 = ᲁᛲᲇᛳ.ᛳᲈᲁᛲ(randomAccessFile);
                                        }
                                        break;
                                    case 2013830:
                                        if (!str2.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1412022582906880L)) || j4 < 16 || j4 > 2147483647L) {
                                            j = j3;
                                        } else {
                                            int i11 = ᲁᛲᲇᛳ.ᛲᲀᛳᛶ(randomAccessFile) << 1;
                                            int i12 = ᲁᛲᲇᛳ.ᛲᲀᛳᛶ(randomAccessFile) << 1;
                                            int i13 = ᲁᛲᲇᛳ.ᛲᲀᛳᛶ(randomAccessFile) + 1;
                                            int i14 = ᲁᛲᲇᛳ.ᛲᲀᛳᛶ(randomAccessFile) + 1;
                                            int i15 = ᲁᛲᲇᛳ.ᛲᲀᛳᛶ(randomAccessFile);
                                            byte b = randomAccessFile.readByte();
                                            boolean z5 = (b & 1) != 0 ? i5 : 0;
                                            boolean z6 = (b & 2) != 0 ? i5 : 0;
                                            long j5 = filePointer + 16;
                                            int i16 = ((int) j4) - 16;
                                            int i17 = i15 <= 0 ? 100 : i15;
                                            if (i16 > 0) {
                                                j = j3;
                                                if (j5 + ((long) i16) <= randomAccessFile.length() && arrayList2.size() < 10000) {
                                                    arrayList2.add(new ᛸᲇᛲᲇ(i11, i12, i13, i14, i17, z6, z5, j5, i16));
                                                }
                                            } else {
                                                j = j3;
                                            }
                                        }
                                        break;
                                    case 2640674:
                                        if (!str2.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1412044057743360L))) {
                                            j = j3;
                                        } else if (z3 == 0 || !arrayList2.isEmpty()) {
                                            j = j3;
                                        } else {
                                            if (str2.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1412087007416320L)) && j4 >= 10) {
                                                randomAccessFile.skipBytes(3);
                                                randomAccessFile.skipBytes(3);
                                                int i18 = ᲁᛲᲇᛳ.ᛳᲈᲁᛲ(randomAccessFile) & 16383;
                                                int i19 = ᲁᛲᲇᛳ.ᛳᲈᲁᛲ(randomAccessFile) & 16383;
                                                if (i7 == 0) {
                                                    i7 = i18;
                                                }
                                                if (i8 == 0) {
                                                    j = j3;
                                                    i8 = i19;
                                                }
                                            } else if (str2.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1412108482252800L)) && j4 >= 5) {
                                                randomAccessFile.skipBytes(i5);
                                                int i20 = (int) ᲁᛲᲇᛳ.ᲁᛵᛵᛶ(randomAccessFile);
                                                int i21 = (i20 & 16383) + i5;
                                                int i22 = ((i20 >> 14) & 16383) + i5;
                                                if (i7 == 0) {
                                                    i7 = i21;
                                                }
                                                if (i8 == 0) {
                                                    i8 = i22;
                                                }
                                                z4 = ((i20 >> 28) & i5) != 0 ? i5 : 0;
                                            }
                                            j = j3;
                                        }
                                        break;
                                    case 2640718:
                                        if (str2.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1412001108070400L))) {
                                            if (z3 == 0) {
                                            }
                                            break;
                                        }
                                        j = j3;
                                        break;
                                    case 2640730:
                                        if (str2.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1411979633233920L)) && j4 >= 10) {
                                            byte b2 = randomAccessFile.readByte();
                                            randomAccessFile.skipBytes(3);
                                            z3 = (b2 & 2) != 0 ? i5 : 0;
                                            z4 = (b2 & 16) != 0 ? i5 : 0;
                                            i7 = ᲁᛲᲇᛳ.ᛲᲀᛳᛶ(randomAccessFile) + 1;
                                            i8 = ᲁᛲᲇᛳ.ᛲᲀᛳᛶ(randomAccessFile) + 1;
                                        }
                                        j = j3;
                                        break;
                                    default:
                                        j = j3;
                                        break;
                                }
                                randomAccessFile.seek(filePointer + j4 + (j4 % 2));
                                i6 = 4;
                                absolutePath = str;
                                j3 = j;
                                i5 = 1;
                                z3 = z3;
                                z4 = z4;
                            } catch (Throwable th) {
                                th = th;
                                try {
                                    th.printStackTrace();
                                    randomAccessFile.close();
                                    r13 = null;
                                    if (r13 == null) {
                                        return new ᛲᛶᲀᛱ(false, null, 0, 0, 0, false, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1413190814011392L), 62);
                                    }
                                    int i23 = r13.ᛸᛲᛵᲁ;
                                    ArrayList arrayList3 = r13.ᛴᛱᛲᛵ;
                                    if (r13.ᛶᛴᛵᲁ) {
                                    }
                                    return new ᛲᛶᲀᛱ(false, null, 0, 0, 0, false, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1413242353618944L), 62);
                                } catch (Throwable th2) {
                                    randomAccessFile.close();
                                    throw th2;
                                }
                            }
                        }
                        str = absolutePath;
                        r13 = new ᛳᛷᛵᛴ(z3, i7, i8, i9, i10, arrayList2, z4);
                        randomAccessFile.close();
                    }
                }
                randomAccessFile.close();
                str = absolutePath;
            } catch (Throwable th3) {
                th = th3;
                str = absolutePath;
            }
            r13 = null;
        }
        if (r13 == null) {
            return new ᛲᛶᲀᛱ(false, null, 0, 0, 0, false, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1413190814011392L), 62);
        }
        int i24 = r13.ᛸᛲᛵᲁ;
        ArrayList arrayList4 = r13.ᛴᛱᛲᛵ;
        if (r13.ᛶᛴᛵᲁ || arrayList4.isEmpty()) {
            return new ᛲᛶᲀᛱ(false, null, 0, 0, 0, false, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1413242353618944L), 62);
        }
        int i25 = r13.ᲈᛵᲇᛶ;
        int i26 = r13.ᲇᛲᛲᛳ;
        if (i25 <= 0 || i26 <= 0) {
            return new ᛲᛶᲀᛱ(false, null, 0, 0, 0, false, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1413345432834048L) + i25 + 'x' + i26, 62);
        }
        if (((long) i25) * ((long) i26) * ((long) arrayList4.size()) > 64000000) {
            StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1413384087539712L));
            sb.append(i25);
            sb.append('x');
            sb.append(i26);
            sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1413414152310784L));
            sb.append(arrayList4.size());
            return new ᛲᛶᲀᛱ(false, null, 0, 0, 0, false, ᲁᛴᛸᛱ.ᛶᛲᲁᲀ(-1413431332179968L, sb), 62);
        }
        Log.d(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1413530116427776L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1413611720806400L) + i25 + 'x' + i26 + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1413641785577472L) + arrayList4.size() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1413654670479360L) + r13.ᛲᛲᛸᲈ + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1413701915119616L) + i24);
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i25, i26, Bitmap.Config.ARGB_8888);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1413736274857984L);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint2 = new Paint(3);
        Paint paint3 = new Paint();
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        bitmapCreateBitmap.eraseColor(0);
        int size = arrayList4.size();
        int i27 = 0;
        while (i27 < size) {
            ᛸᲇᛲᲇ r3 = (ᛸᲇᛲᲇ) arrayList4.get(i27);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1412129957089280L);
            int i28 = r3.ᛸᛳᛱᛷ;
            if (i28 <= 0) {
                arrayList = arrayList4;
                i = i25;
            } else {
                arrayList = arrayList4;
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(new File(str), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1412172906762240L));
                i = i25;
                try {
                    randomAccessFile2.seek(r3.ᲁᲈᲁᛶ);
                    byte[] bArr5 = new byte[i28];
                    randomAccessFile2.readFully(bArr5);
                    bArr = ᲁᛲᲇᛳ.ᛵᛸᛵᛴ(bArr5, r3);
                    randomAccessFile2.close();
                } catch (Throwable th4) {
                    try {
                        th4.printStackTrace();
                        randomAccessFile2.close();
                        bArr = null;
                    } catch (Throwable th5) {
                        randomAccessFile2.close();
                        throw th5;
                    }
                }
                if (bArr == null) {
                    ᛴᲁᲀᛱ r0 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
                    String str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1413813584269312L) + i27 + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1413826469171200L);
                    r0.getClass();
                    ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(str3);
                    i2 = i;
                } else {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    config = Bitmap.Config.ARGB_8888;
                    options.inPreferredConfig = config;
                    i2 = i;
                    bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
                    if (bitmapDecodeByteArray == null) {
                        ᛴᲁᲀᛱ r1 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
                        String str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1413865123876864L) + i27 + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1413878008778752L);
                        r1.getClass();
                        ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(str4);
                    } else {
                        int i29 = r3.ᛶᛴᛵᲁ;
                        int i30 = r3.ᲈᛵᲇᛶ;
                        paint = paint3;
                        rect = new Rect(i29, i30, r3.ᲇᛲᛲᛳ + i29, r3.ᛸᛲᛵᲁ + i30);
                        if (r3.ᛴᛱᛲᛵ) {
                            i3 = i27;
                            canvas.drawRect(rect.left, rect.top, rect.right, rect.bottom, paint);
                            canvas.drawBitmap(bitmapDecodeByteArray, (Rect) null, rect, paint2);
                        } else {
                            i3 = i27;
                            canvas.drawBitmap(bitmapDecodeByteArray, (Rect) null, rect, paint2);
                        }
                        arrayList5.add(bitmapCreateBitmap.copy(config, false));
                        i4 = r3.ᲇᛸᛵᛶ;
                        if (i4 <= 0) {
                            i4 = 100;
                        }
                        arrayList6.add(Integer.valueOf(i4));
                        if (r3.ᛲᛲᛸᲈ) {
                            canvas.drawRect(rect.left, rect.top, rect.right, rect.bottom, paint);
                        }
                        bitmapDecodeByteArray.recycle();
                    }
                    i27 = i3 + 1;
                    paint3 = paint;
                    arrayList4 = arrayList;
                    i25 = i2;
                    i26 = i26;
                }
                paint = paint3;
                i3 = i27;
                i27 = i3 + 1;
                paint3 = paint;
                arrayList4 = arrayList;
                i25 = i2;
                i26 = i26;
            }
            bArr = null;
            if (bArr == null) {
                ᛴᲁᲀᛱ r2 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
                String str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1413813584269312L) + i27 + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1413826469171200L);
                r2.getClass();
                ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(str5);
                i2 = i;
            } else {
                BitmapFactory.Options options2 = new BitmapFactory.Options();
                config = Bitmap.Config.ARGB_8888;
                options2.inPreferredConfig = config;
                i2 = i;
                bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options2);
                if (bitmapDecodeByteArray == null) {
                    ᛴᲁᲀᛱ r4 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
                    String str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1413865123876864L) + i27 + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1413878008778752L);
                    r4.getClass();
                    ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(str6);
                } else {
                    int i210 = r3.ᛶᛴᛵᲁ;
                    int i31 = r3.ᲈᛵᲇᛶ;
                    paint = paint3;
                    rect = new Rect(i210, i31, r3.ᲇᛲᛲᛳ + i210, r3.ᛸᛲᛵᲁ + i31);
                    if (r3.ᛴᛱᛲᛵ) {
                        i3 = i27;
                        canvas.drawRect(rect.left, rect.top, rect.right, rect.bottom, paint);
                        canvas.drawBitmap(bitmapDecodeByteArray, (Rect) null, rect, paint2);
                    } else {
                        i3 = i27;
                        canvas.drawBitmap(bitmapDecodeByteArray, (Rect) null, rect, paint2);
                    }
                    arrayList5.add(bitmapCreateBitmap.copy(config, false));
                    i4 = r3.ᲇᛸᛵᛶ;
                    if (i4 <= 0) {
                        i4 = 100;
                    }
                    arrayList6.add(Integer.valueOf(i4));
                    if (r3.ᛲᛲᛸᲈ) {
                        canvas.drawRect(rect.left, rect.top, rect.right, rect.bottom, paint);
                    }
                    bitmapDecodeByteArray.recycle();
                }
                i27 = i3 + 1;
                paint3 = paint;
                arrayList4 = arrayList;
                i25 = i2;
                i26 = i26;
            }
            paint = paint3;
            i3 = i27;
            i27 = i3 + 1;
            paint3 = paint;
            arrayList4 = arrayList;
            i25 = i2;
            i26 = i26;
        }
        int i32 = i25;
        int i33 = i26;
        bitmapCreateBitmap.recycle();
        if (arrayList5.isEmpty()) {
            return new ᛲᛶᲀᛱ(false, null, 0, 0, 0, false, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1413916663484416L), 62);
        }
        Log.d(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1413959613157376L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1414041217536000L) + arrayList5.size() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1414058397405184L));
        Iterator it = arrayList5.iterator();
        while (true) {
            if (it.hasNext()) {
                Bitmap bitmap = (Bitmap) it.next();
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                int i34 = width * height;
                int[] iArr = new int[i34];
                bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
                int i35 = 0;
                for (int i36 = 0; i36 < i34; i36++) {
                    if (((iArr[i36] >> 24) & 255) < 128) {
                        i35++;
                    }
                }
                if (((double) i35) / ((double) i34) > 0.01d) {
                    z = true;
                }
            } else {
                z = false;
            }
        }
        Log.d(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1414079872241664L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1414161476620288L) + z + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1414217311195136L));
        int[] iArr2 = ᲈᛴᛱᛵ.ᲈᛸᲇᛴ(arrayList6);
        FileOutputStream fileOutputStream = new FileOutputStream(file2);
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(fileOutputStream, 65536);
        try {
            try {
                ᲁᲈᛷᲈ r6 = new ᲁᲈᛷᲈ(bufferedOutputStream);
                if (i24 >= 0) {
                    r6.ᛸᛲᛵᲁ = i24;
                }
                r6.ᛸᛳᛱᛷ = (byte) 10;
                r6.ᛷᲈᛸᲀ = z;
                if (z) {
                    r6.ᲀᛵᛵᲁ = 2;
                }
                ᲁᲈᛷᲈ.ᲈᛵᲇᛶ(r6, arrayList5);
                r6.ᛸᛲᛵᲁ();
                int size2 = arrayList5.size();
                int i37 = 0;
                while (i37 < size2) {
                    r6.ᲇᛸᛵᛶ = (i37 < 0 || i37 >= iArr2.length) ? 100 : iArr2[i37];
                    r6.ᛶᛴᛵᲁ((Bitmap) arrayList5.get(i37));
                    i37++;
                }
                BufferedOutputStream bufferedOutputStream2 = r6.ᛶᛴᛵᲁ;
                if (r6.ᛴᛱᛲᛵ) {
                    try {
                        bufferedOutputStream2.write(59);
                        bufferedOutputStream2.flush();
                        r6.ᛴᛱᛲᛵ = false;
                    } catch (Exception unused) {
                    }
                }
                try {
                    bufferedOutputStream.close();
                } catch (Exception unused2) {
                }
                try {
                    fileOutputStream.close();
                } catch (Exception unused3) {
                }
                z2 = true;
            } catch (Exception e) {
                ᛴᲁᲀᛱ r7 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
                String str7 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1414303210541056L);
                r7.getClass();
                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str7, e);
                try {
                    bufferedOutputStream.close();
                } catch (Exception unused4) {
                }
                try {
                    fileOutputStream.close();
                } catch (Exception unused5) {
                }
                z2 = false;
            }
            Iterator it2 = arrayList5.iterator();
            while (it2.hasNext()) {
                ((Bitmap) it2.next()).recycle();
            }
            if (z2 && file2.exists() && file2.length() != 0) {
                return new ᛲᛶᲀᛱ(true, file2.getPath(), arrayList5.size(), i32, i33, z, null, 64);
            }
            file2.delete();
            return new ᛲᛶᲀᛱ(false, null, 0, 0, 0, false, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1414264555835392L), 62);
        } catch (Throwable th6) {
            try {
                bufferedOutputStream.close();
            } catch (Exception unused6) {
            }
            try {
                fileOutputStream.close();
                throw th6;
            } catch (Exception unused7) {
                throw th6;
            }
        }
    }
}
