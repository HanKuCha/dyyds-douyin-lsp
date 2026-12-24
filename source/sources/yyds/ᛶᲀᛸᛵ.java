package yyds;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.util.Log;
import java.io.File;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛶᲀᛸᛵ {
    public static final ᛶᲀᛸᛵ ᛶᛴᛵᲁ;

    static {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1424319074275328L);
        ᛶᛴᛵᲁ = new ᛶᲀᛸᛵ();
    }

    public static void ᛶᛴᛵᲁ(Bitmap bitmap, ᲁᲁᲁᲈ r11) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int[] iArr = new int[width];
        bitmap.setHasAlpha(true);
        int i = 0;
        while (i < height) {
            Bitmap bitmap2 = bitmap;
            bitmap2.getPixels(iArr, 0, width, 0, i, width, 1);
            for (int i2 = 0; i2 < width; i2++) {
                int i3 = r11.ᲇᛲᛲᛳ[(i * width) + i2] & 255;
                ᛶᛵᲀᛴ r6 = ᛶᛵᲀᛴ.ᛶᛴᛵᲁ;
                byte b = r11.ᛸᛲᛵᲁ;
                r6.getClass();
                int i4 = ᛲᛸᛸᛲ.ᛸᛲᛵᲁ(i3, 0, 255) - ᛲᛸᛸᛲ.ᛸᛲᛵᲁ(b, 0, 255);
                if (i4 < 0) {
                    i4 = 0;
                }
                iArr[i2] = (i4 << 24) | (iArr[i2] & 16777215);
            }
            bitmap2.setPixels(iArr, 0, width, 0, i, width, 1);
            i++;
            bitmap = bitmap2;
        }
    }

    public static ᲈᲀᛲᲀ ᲈᛵᲇᛶ(String str) {
        Bitmap bitmapDecodeBitmap;
        long j;
        ᲁᛷᛷᲁ r0;
        Object next;
        Object next2;
        Object next3;
        Object next4;
        Object next5;
        ᛸᛸᲁᛱ r1;
        Throwable th;
        Object next6;
        Object next7;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1423567454998528L);
        File file = new File(str);
        ᲇᛸᛳᲀ r3 = null;
        if (file.isFile()) {
            try {
                ImageDecoder.Source sourceCreateSource = ImageDecoder.createSource(file);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1423971181924352L);
                bitmapDecodeBitmap = ImageDecoder.decodeBitmap(sourceCreateSource, new ᲁᛲᲈᛳ());
            } catch (Throwable th2) {
                Log.w(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1424048491335680L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1424121505779712L) + file.getPath(), th2);
                bitmapDecodeBitmap = null;
            }
            if (bitmapDecodeBitmap != null) {
                ᛶᛴᲇᛵ r2 = new ᛶᛴᲇᛵ(str);
                String str2 = r2.ᛶᛴᛵᲁ;
                ᛳᲇᛵᛷ r5 = r2.ᛲᛲᛸᲈ();
                if (r5 == null) {
                    return new ᲈᲀᛲᲀ(bitmapDecodeBitmap, false, false);
                }
                if (!r5.ᲇᛲᛲᛳ) {
                    return new ᲈᲀᛲᲀ(bitmapDecodeBitmap, true, false);
                }
                try {
                    File file2 = new File(str2);
                    if (file2.isFile()) {
                        try {
                            RandomAccessFile randomAccessFile = new RandomAccessFile(file2, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1415441376874496L));
                            try {
                                Iterator it = ᛶᛴᲇᛵ.ᛲᛴᲁᛷ(randomAccessFile, 0L, randomAccessFile.length()).iterator();
                                do {
                                    if (!it.hasNext()) {
                                        next6 = null;
                                        break;
                                    }
                                    try {
                                        next6 = it.next();
                                    } catch (Throwable th3) {
                                        th = th3;
                                        j = 4;
                                        try {
                                            throw th;
                                        } catch (Throwable th4) {
                                            ᲀᛵᛴᛶ.ᛷᲈᛸᲀ(randomAccessFile, th);
                                            throw th4;
                                        }
                                    }
                                } while (!((ᛱᛷᛸᛳ) next6).ᛶᛴᛵᲁ.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1415449966809088L)));
                                ᛱᛷᛸᛳ r13 = (ᛱᛷᛸᛳ) next6;
                                if (r13 == null) {
                                    randomAccessFile.close();
                                    r0 = null;
                                    j = 4;
                                } else {
                                    j = 4;
                                    try {
                                        if (ᛶᛴᲇᛵ.ᛶᛴᛵᲁ(r13.ᛸᛲᛵᲁ, 4L, r13.ᲇᛸᛵᛶ)) {
                                            Iterator it2 = ᛶᛴᲇᛵ.ᛲᛴᲁᛷ(randomAccessFile, r13.ᛸᛲᛵᲁ + 4, r13.ᲇᛸᛵᛶ).iterator();
                                            do {
                                                if (!it2.hasNext()) {
                                                    next7 = null;
                                                    break;
                                                }
                                                next7 = it2.next();
                                            } while (!((ᛱᛷᛸᛳ) next7).ᛶᛴᛵᲁ.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1415471441645568L)));
                                            ᛱᛷᛸᛳ r10 = (ᛱᛷᛸᛳ) next7;
                                            if (r10 == null) {
                                                randomAccessFile.close();
                                            } else {
                                                r0 = ᛶᛴᲇᛵ.ᲁᲈᛳᛸ(randomAccessFile, r10);
                                                randomAccessFile.close();
                                            }
                                        } else {
                                            randomAccessFile.close();
                                        }
                                        r0 = null;
                                    } catch (Throwable th5) {
                                        th = th5;
                                        th = th;
                                        throw th;
                                    }
                                }
                            } catch (Throwable th6) {
                                th = th6;
                                j = 4;
                            }
                        } catch (Throwable unused) {
                        }
                    } else {
                        r0 = null;
                        j = 4;
                    }
                } catch (Throwable unused2) {
                    j = 4;
                }
                if (r0 != null) {
                    int i = r0.ᛶᛴᛵᲁ;
                    int i2 = r5.ᛶᛴᛵᲁ;
                    if (i == i2) {
                        int i3 = r5.ᲈᛵᲇᛶ;
                        if (i2 > 0 && i3 > 0 && i2 != i3) {
                            try {
                                File file3 = new File(str2);
                                if (file3.isFile()) {
                                    RandomAccessFile randomAccessFile2 = new RandomAccessFile(file3, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1415492916482048L));
                                    try {
                                        Iterator it3 = ᛶᛴᲇᛵ.ᛲᛴᲁᛷ(randomAccessFile2, 0L, randomAccessFile2.length()).iterator();
                                        do {
                                            if (!it3.hasNext()) {
                                                next = null;
                                                break;
                                            }
                                            next = it3.next();
                                        } while (!((ᛱᛷᛸᛳ) next).ᛶᛴᛵᲁ.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1415501506416640L)));
                                        ᛱᛷᛸᛳ r6 = (ᛱᛷᛸᛳ) next;
                                        if (r6 != null && ᛶᛴᲇᛵ.ᛶᛴᛵᲁ(r6.ᛸᛲᛵᲁ, 4L, r6.ᲇᛸᛵᛶ)) {
                                            List list = ᛶᛴᲇᛵ.ᛲᛴᲁᛷ(randomAccessFile2, r6.ᛸᛲᛵᲁ + j, r6.ᲇᛸᛵᛶ);
                                            Iterator it4 = list.iterator();
                                            do {
                                                if (!it4.hasNext()) {
                                                    next2 = null;
                                                    break;
                                                }
                                                next2 = it4.next();
                                            } while (!((ᛱᛷᛸᛳ) next2).ᛶᛴᛵᲁ.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1415522981253120L)));
                                            ᛱᛷᛸᛳ r8 = (ᛱᛷᛸᛳ) next2;
                                            if (r8 != null && ᛶᛴᲇᛵ.ᛸᛲᛵᲁ(randomAccessFile2, r8, i3)) {
                                                Iterator it5 = list.iterator();
                                                do {
                                                    if (!it5.hasNext()) {
                                                        next3 = null;
                                                        break;
                                                    }
                                                    next3 = it5.next();
                                                } while (!((ᛱᛷᛸᛳ) next3).ᛶᛴᛵᲁ.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1415544456089600L)));
                                                ᛱᛷᛸᛳ r9 = (ᛱᛷᛸᛳ) next3;
                                                if (r9 == null) {
                                                    randomAccessFile2.close();
                                                } else {
                                                    Iterator it6 = list.iterator();
                                                    do {
                                                        if (!it6.hasNext()) {
                                                            next4 = null;
                                                            break;
                                                        }
                                                        next4 = it6.next();
                                                    } while (!((ᛱᛷᛸᛳ) next4).ᛶᛴᛵᲁ.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1415565930926080L)));
                                                    ArrayList arrayList = ᛶᛴᲇᛵ.ᛷᲈᛸᲀ(randomAccessFile2, r9, i3, (ᛱᛷᛸᛳ) next4);
                                                    if (arrayList == null || arrayList.isEmpty()) {
                                                        randomAccessFile2.close();
                                                    } else {
                                                        Iterator it7 = list.iterator();
                                                        do {
                                                            if (!it7.hasNext()) {
                                                                next5 = null;
                                                                break;
                                                            }
                                                            next5 = it7.next();
                                                        } while (!((ᛱᛷᛸᛳ) next5).ᛶᛴᛵᲁ.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1415587405762560L)));
                                                        ᛱᛷᛸᛳ r7 = (ᛱᛷᛸᛳ) next5;
                                                        if (r7 == null || (r1 = ᛶᛴᲇᛵ.ᲀᛵᛵᲁ(randomAccessFile2, r7, i3, i2)) == null) {
                                                            randomAccessFile2.close();
                                                        } else {
                                                            ᲇᛸᛳᲀ r11 = new ᲇᛸᛳᲀ(i3, arrayList, r1.ᛶᛴᛵᲁ, r1.ᲈᛵᲇᛶ, r1.ᲇᛲᛲᛳ, r1.ᛸᛲᛵᲁ, r1.ᲇᛸᛵᛶ);
                                                            randomAccessFile2.close();
                                                            r3 = r11;
                                                        }
                                                    }
                                                }
                                            } else {
                                                randomAccessFile2.close();
                                            }
                                        } else {
                                            randomAccessFile2.close();
                                        }
                                    } catch (Throwable th7) {
                                        try {
                                            throw th7;
                                        } catch (Throwable th8) {
                                            ᲀᛵᛴᛶ.ᛷᲈᛸᲀ(randomAccessFile2, th7);
                                            throw th8;
                                        }
                                    }
                                }
                            } catch (Throwable unused3) {
                            }
                        }
                        if (r3 == null) {
                            return new ᲈᲀᛲᲀ(bitmapDecodeBitmap, true, false);
                        }
                        if (r3.ᲇᛲᛲᛳ != bitmapDecodeBitmap.getWidth() || r3.ᛸᛲᛵᲁ != bitmapDecodeBitmap.getHeight()) {
                            return new ᲈᲀᛲᲀ(bitmapDecodeBitmap, true, false);
                        }
                        try {
                            ᛶᛵᲀᛴ r4 = ᛶᛵᲀᛴ.ᛶᛴᛵᲁ;
                            int width = bitmapDecodeBitmap.getWidth();
                            int height = bitmapDecodeBitmap.getHeight();
                            r4.getClass();
                            ᲁᲁᲁᲈ r12 = ᛶᛵᲀᛴ.ᲈᛵᲇᛶ(file, r3, width, height);
                            if (r12 == null) {
                                return new ᲈᲀᛲᲀ(bitmapDecodeBitmap, true, false);
                            }
                            if (r12.ᛶᛴᛵᲁ == bitmapDecodeBitmap.getWidth() && r12.ᲈᛵᲇᛶ == bitmapDecodeBitmap.getHeight()) {
                                ᛶᛴᛵᲁ(bitmapDecodeBitmap, r12);
                                return new ᲈᲀᛲᲀ(bitmapDecodeBitmap, true, true);
                            }
                            Log.w(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1423610404671488L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1423683419115520L) + bitmapDecodeBitmap.getWidth() + 'x' + bitmapDecodeBitmap.getHeight() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1423777908396032L) + r12.ᛶᛴᛵᲁ + 'x' + r12.ᲈᛵᲇᛶ);
                            return new ᲈᲀᛲᲀ(bitmapDecodeBitmap, true, false);
                        } catch (Throwable th9) {
                            Log.w(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1423816563101696L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1423889577545728L), th9);
                            return new ᲈᲀᛲᲀ(bitmapDecodeBitmap, true, false);
                        }
                    }
                }
                return new ᲈᲀᛲᲀ(bitmapDecodeBitmap, true, false);
            }
        }
        return null;
    }
}
