package yyds;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.media.Image;
import android.media.MediaFormat;
import android.media.MediaMetadataRetriever;
import android.util.Log;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛵᛷᛴ {
    static {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1422596792389632L);
    }

    public static Bitmap ᛴᛱᛲᛵ(Image image, ᛶᛷᛳᲈ r34) {
        int width;
        int height;
        int i;
        int i2;
        float[] fArr;
        float f;
        float f2;
        float f3;
        Rect cropRect = image.getCropRect();
        if (cropRect == null || cropRect.isEmpty()) {
            width = image.getWidth();
            height = image.getHeight();
            i = 0;
            i2 = 0;
        } else {
            i = cropRect.left;
            i2 = cropRect.top;
            width = cropRect.width();
            height = cropRect.height();
        }
        int i3 = height;
        int i4 = width;
        Image.Plane plane = image.getPlanes()[0];
        Image.Plane plane2 = image.getPlanes()[1];
        Image.Plane plane3 = image.getPlanes()[2];
        ByteBuffer buffer = plane.getBuffer();
        ByteBuffer buffer2 = plane2.getBuffer();
        ByteBuffer buffer3 = plane3.getBuffer();
        int rowStride = plane.getRowStride();
        int rowStride2 = plane2.getRowStride();
        int rowStride3 = plane3.getRowStride();
        int pixelStride = plane2.getPixelStride();
        int pixelStride2 = plane3.getPixelStride();
        int i5 = 0;
        int iLimit = buffer.limit();
        int iLimit2 = buffer2.limit();
        int iLimit3 = buffer3.limit();
        int i6 = r34.ᛶᛴᛵᲁ;
        int i7 = i;
        if (i6 != 1) {
            fArr = i6 != 6 ? new float[]{1.402f, 0.344136f, 0.714136f, 1.772f} : new float[]{1.4746f, 0.16455f, 0.57135f, 1.8814f};
        } else {
            fArr = new float[]{1.5748f, 0.1873f, 0.4681f, 1.8556f};
        }
        float f4 = fArr[0];
        float f5 = fArr[1];
        float f6 = fArr[2];
        float f7 = fArr[3];
        if (r34.ᲈᛵᲇᛶ == 2) {
            f = 16.0f;
            f3 = 1.1383928f;
            f2 = 1.1643835f;
        } else {
            f = 0.0f;
            f2 = 1.0f;
            f3 = 1.0f;
        }
        int[] iArr = new int[i4 * i3];
        int i8 = 0;
        while (i8 < i3) {
            int i9 = i8 + i2;
            int i10 = i9 * rowStride;
            int i11 = i9 / 2;
            int i12 = i11 * rowStride2;
            int i13 = i11 * rowStride3;
            int i14 = i8;
            int i15 = i5;
            while (i15 < i4) {
                int i16 = i15 + i7;
                int i17 = i15;
                int i18 = i10 + i16;
                int i19 = i16 / 2;
                float f8 = f;
                int i20 = (i19 * pixelStride) + i12;
                float f9 = f4;
                int i21 = (i19 * pixelStride2) + i13;
                int i22 = i2;
                float f10 = ((i18 < iLimit ? buffer.get(i18) & 255 : i5) - f8) * f2;
                float f11 = ((i20 < iLimit2 ? buffer2.get(i20) & 255 : 128) - 128) * f3;
                float f12 = ((i21 < iLimit3 ? buffer3.get(i21) & 255 : 128) - 128) * f3;
                int i23 = (int) ((f9 * f12) + f10);
                int i24 = (int) ((f10 - (f5 * f11)) - (f12 * f6));
                int i25 = (int) ((f11 * f7) + f10);
                int i26 = i5;
                iArr[(i14 * i4) + i17] = (ᛲᛸᛸᛲ.ᛸᛲᛵᲁ(i23, i26, 255) << 16) | (-16777216) | (ᛲᛸᛸᛲ.ᛸᛲᛵᲁ(i24, i26, 255) << 8) | ᛲᛸᛸᛲ.ᛸᛲᛵᲁ(i25, i26, 255);
                i15 = i17 + 1;
                i5 = i26;
                iLimit = iLimit;
                i2 = i22;
                f4 = f9;
                f = f8;
            }
            i8 = i14 + 1;
            i5 = i5;
            iLimit = iLimit;
            f = f;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i4, i3, Bitmap.Config.ARGB_8888);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1422399223894016L);
        bitmapCreateBitmap.setPixels(iArr, 0, i4, 0, 0, i4, i3);
        return bitmapCreateBitmap;
    }

    public static Bitmap ᛸᛲᛵᲁ(Image image, ᛶᛷᛳᲈ r5) {
        try {
            if (image.getFormat() == 35) {
                return ᛴᛱᛲᛵ(image, r5);
            }
            ᛴᲁᲀᛱ r6 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
            String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1422240310104064L) + image.getFormat();
            r6.getClass();
            ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(str);
            return null;
        } catch (Exception e) {
            Log.e(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1422287554744320L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1422369159122944L), e);
            return null;
        }
    }

    public static boolean ᲇᛲᛲᛳ(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Bitmap bitmap = (Bitmap) it.next();
            if (bitmap.hasAlpha()) {
                int width = bitmap.getWidth();
                int[] iArr = new int[width];
                int height = bitmap.getHeight();
                for (int i = 0; i < height; i++) {
                    bitmap.getPixels(iArr, 0, bitmap.getWidth(), 0, i, bitmap.getWidth(), 1);
                    for (int i2 = 0; i2 < width; i2++) {
                        if (((iArr[i2] >>> 24) & 255) < 128) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static ᛶᛷᛳᲈ ᲇᛸᛵᛶ(MediaFormat mediaFormat, int i, int i2) {
        int i3;
        int integer;
        int integer2 = -1;
        if (mediaFormat != null) {
            try {
                integer = mediaFormat.getInteger(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1422124345987072L));
            } catch (Exception unused) {
                integer = -1;
            }
            try {
                integer2 = mediaFormat.getInteger(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1422188770496512L));
            } catch (Exception unused2) {
            }
            i3 = integer2;
            integer2 = integer;
        } else {
            i3 = -1;
        }
        if (integer2 <= 0) {
            integer2 = (i2 >= 720 || i >= 1280) ? 1 : 2;
        }
        if (i3 <= 0) {
            i3 = 2;
        }
        return new ᛶᛷᛳᲈ(integer2, i3);
    }

    /* JADX WARN: Code duplicated, block: B:97:0x01d3  */
    public final ᲀᛳᛱᛸ ᛶᛴᛵᲁ(String str, File file, ArrayList arrayList) {
        ᲀᛳᛱᛸ r17;
        Bitmap frameAtIndex;
        long j;
        int iIntValue;
        Integer num;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                ᛶᛴᲇᛵ r6 = new ᛶᛴᲇᛵ(str);
                ᲇᛱᲀᲇ r7 = r6.ᲇᛸᛵᛶ();
                int iIntValue2 = 1;
                long j2 = 64000000;
                long j3 = 0;
                int iIntValue3 = 0;
                try {
                    if ((r7 != null ? r7.ᛶᛴᛵᲁ : 1) <= 1 && r6.ᛲᛲᛸᲈ() != null) {
                        ᛶᲀᛸᛵ.ᛶᛴᛵᲁ.getClass();
                        ᲈᲀᛲᲀ r1 = ᛶᲀᛸᛵ.ᲈᛵᲇᛶ(str);
                        if (r1 != null) {
                            boolean z = r1.ᲇᛲᛲᛳ;
                            Bitmap bitmap = r1.ᛶᛴᛵᲁ;
                            if (z) {
                                if (((long) bitmap.getWidth()) * ((long) bitmap.getHeight()) > 64000000) {
                                    bitmap.recycle();
                                    arrayList.add(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1421192338083840L));
                                    try {
                                        mediaMetadataRetriever.release();
                                    } catch (Exception unused) {
                                    }
                                    return null;
                                }
                                if (r7 != null) {
                                    int[] iArr = (int[]) r7.ᲈᛵᲇᛶ;
                                    Integer numValueOf = iArr.length == 0 ? null : Integer.valueOf(iArr[0]);
                                    if (numValueOf != null) {
                                        iIntValue3 = numValueOf.intValue();
                                    }
                                }
                                int i = iIntValue3;
                                try {
                                    boolean z2 = ᲈᛵᲇᛶ(Collections.singletonList(bitmap), new int[]{i < 20 ? 100 : i}, file);
                                    bitmap.recycle();
                                    if (z2 && file.exists() && file.length() != 0) {
                                        ᲀᛳᛱᛸ r5 = new ᲀᛳᛱᛸ(file.getPath(), 1, 8, null, true);
                                        try {
                                            mediaMetadataRetriever.release();
                                        } catch (Exception unused2) {
                                        }
                                        return r5;
                                    }
                                    file.delete();
                                    arrayList.add(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1421346956906496L));
                                    try {
                                        mediaMetadataRetriever.release();
                                    } catch (Exception unused3) {
                                    }
                                    return null;
                                } catch (Throwable th) {
                                    bitmap.recycle();
                                    throw th;
                                }
                            }
                            bitmap.recycle();
                        }
                        arrayList.add(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1421063489064960L));
                        try {
                            mediaMetadataRetriever.release();
                        } catch (Exception unused4) {
                        }
                        return null;
                    }
                    r17 = null;
                    mediaMetadataRetriever.setDataSource(str);
                    String strExtractMetadata = mediaMetadataRetriever.extractMetadata(27);
                    if (strExtractMetadata != null && (num = ᲇᛱᛴᛱ.ᲁᛳᛵᲀ(strExtractMetadata)) != null) {
                        iIntValue2 = num.intValue();
                    }
                    if (iIntValue2 <= 0) {
                        arrayList.add(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1421432856252416L));
                        try {
                            mediaMetadataRetriever.release();
                        } catch (Exception unused5) {
                        }
                        return null;
                    }
                    String str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1421505870696448L) + iIntValue2;
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                    if (str2.length() != 0) {
                        int length = str2.length();
                        int i2 = 0;
                        while (i2 < length) {
                            int i3 = i2 + 2000;
                            if (i3 > length) {
                                i3 = length;
                            }
                            String strSubstring = str2.substring(i2, i3);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                            i2 = i3;
                        }
                    }
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    long width = 0;
                    int i4 = 0;
                    while (true) {
                        if (i4 >= iIntValue2) {
                            long j4 = j3;
                            if (arrayList2.isEmpty()) {
                                arrayList.add(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1421724914028544L));
                                break;
                            }
                            int size = arrayList2.size();
                            try {
                                boolean z3 = ᲈᛵᲇᛶ(arrayList2, ᲈᛴᛱᛵ.ᲈᛸᲇᛴ(arrayList3), file);
                                Iterator it = arrayList2.iterator();
                                while (it.hasNext()) {
                                    ((Bitmap) it.next()).recycle();
                                }
                                if (!z3 || !file.exists() || file.length() == j4) {
                                    file.delete();
                                    arrayList.add(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1421815108341760L));
                                    break;
                                }
                                ᲀᛳᛱᛸ r8 = new ᲀᛳᛱᛸ(file.getPath(), size, 8, null, true);
                                try {
                                    mediaMetadataRetriever.release();
                                } catch (Exception unused6) {
                                }
                                return r8;
                            } catch (Throwable th2) {
                                Iterator it2 = arrayList2.iterator();
                                while (it2.hasNext()) {
                                    ((Bitmap) it2.next()).recycle();
                                }
                                throw th2;
                            }
                        }
                        try {
                            try {
                                frameAtIndex = mediaMetadataRetriever.getImageAtIndex(i4);
                            } catch (Exception unused7) {
                                frameAtIndex = null;
                            }
                        } catch (Exception unused8) {
                            frameAtIndex = mediaMetadataRetriever.getFrameAtIndex(i4);
                        }
                        if (frameAtIndex != null) {
                            j = j2;
                            width = (((long) frameAtIndex.getWidth()) * ((long) frameAtIndex.getHeight())) + width;
                            if (width > j) {
                                frameAtIndex.recycle();
                                Iterator it3 = arrayList2.iterator();
                                while (it3.hasNext()) {
                                    ((Bitmap) it3.next()).recycle();
                                }
                                arrayList.add(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1421570295205888L));
                                break;
                            }
                            arrayList2.add(frameAtIndex);
                            if (r7 != null) {
                                int[] iArr2 = (int[]) r7.ᲈᛵᲇᛶ;
                                Integer numValueOf2 = (i4 < 0 || i4 >= iArr2.length) ? null : Integer.valueOf(iArr2[i4]);
                                if (numValueOf2 != null) {
                                    iIntValue = numValueOf2.intValue();
                                } else {
                                    iIntValue = 0;
                                }
                            } else {
                                iIntValue = 0;
                            }
                            if (iIntValue < 20) {
                                iIntValue = 100;
                            }
                            arrayList3.add(Integer.valueOf(iIntValue));
                        } else {
                            j = j2;
                        }
                        i4++;
                        j2 = j;
                        j3 = j3;
                    }
                    try {
                        mediaMetadataRetriever.release();
                    } catch (Exception unused9) {
                    }
                    return r17;
                } catch (Exception e) {
                    e = e;
                    Log.e(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1421901007687680L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1421982612066304L), e);
                    arrayList.add(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1422047036575744L) + e.getClass().getSimpleName() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1422111461085184L) + e.getMessage());
                    file.delete();
                }
            } catch (Throwable th3) {
                try {
                    mediaMetadataRetriever.release();
                } catch (Exception unused10) {
                }
                throw th3;
            }
        } catch (Exception e2) {
            e = e2;
            r17 = null;
        }
    }

    public final boolean ᲈᛵᲇᛶ(List list, int[] iArr, File file) {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(fileOutputStream, 65536);
        boolean z = false;
        try {
            try {
                ᛵᛱᲈᛵ r1 = new ᛵᛱᲈᛵ(bufferedOutputStream);
                BufferedOutputStream bufferedOutputStream2 = r1.ᛶᛴᛵᲁ;
                r1.ᲁᲈᲁᛶ = (byte) 10;
                boolean z2 = ᲇᛲᛲᛳ(list);
                r1.ᲀᛵᛵᲁ = z2;
                if (z2) {
                    r1.ᛸᛳᛱᛷ = 2;
                }
                ᛵᛱᲈᛵ.ᲈᛵᲇᛶ(r1, list);
                try {
                    byte[] bytes = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1423219562647552L).getBytes(ᛱᛶᛵᛷ.ᛶᛴᛵᲁ);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1423507325456384L);
                    bufferedOutputStream2.write(bytes);
                    r1.ᲇᛸᛵᛶ = true;
                    int size = list.size();
                    int i = 0;
                    while (true) {
                        if (i < size) {
                            r1.ᛸᛲᛵᲁ = (i < 0 || i >= iArr.length) ? 100 : iArr[i];
                            if (r1.ᛶᛴᛵᲁ((Bitmap) list.get(i))) {
                                i++;
                            }
                            return false;
                        }
                        if (r1.ᲇᛸᛵᛶ) {
                            try {
                                bufferedOutputStream2.write(59);
                                bufferedOutputStream2.flush();
                                r1.ᲇᛸᛵᛶ = false;
                                r1.ᛴᛱᛲᛵ = true;
                                z = true;
                            } catch (Exception unused) {
                            }
                        }
                        return z;
                    }
                } catch (Exception unused2) {
                }
            } catch (Exception e) {
                Log.e(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1422476533305344L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1422558137683968L), e);
            }
        } finally {
            try {
                bufferedOutputStream.close();
            } catch (Exception unused3) {
            }
            try {
                fileOutputStream.close();
            } catch (Exception unused4) {
            }
        }
    }
}
