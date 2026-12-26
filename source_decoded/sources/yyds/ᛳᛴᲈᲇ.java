package yyds;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.graphics.Matrix;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.concurrent.locks.Lock;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛴᲈᲇ {
    public static final ArrayDeque ᛷᲈᛸᲀ;
    public static final ᛸᲈᛴᛸ ᛸᛳᛱᛷ;
    public static final ᛶᲀᲇᛶ ᲀᛵᛵᲁ;
    public static final ᛸᲈᛴᛸ ᲁᲈᲁᛶ;
    public final ᲇᛷᛴᛴ ᛶᛴᛵᲁ;
    public final ArrayList ᛸᛲᛵᲁ;
    public final ᛶᛸᲀᲀ ᲇᛲᛲᛳ;
    public final ᛱᛷᛷᲇ ᲇᛸᛵᛶ = ᛱᛷᛷᲇ.ᛶᛴᛵᲁ();
    public final DisplayMetrics ᲈᛵᲇᛶ;
    public static final ᛸᲈᛴᛸ ᛴᛱᛲᛵ = ᛸᲈᛴᛸ.ᛶᛴᛵᲁ(ᛴᲈᛲᛳ.ᲁᲈᲁᛶ, "com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat");
    public static final ᛸᲈᛴᛸ ᛲᛲᛸᲈ = new ᛸᲈᛴᛸ("com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace", null, ᛸᲈᛴᛸ.ᲇᛸᛵᛶ);

    static {
        ᲁᛲᛷᲇ r0 = ᲁᛲᛷᲇ.ᲈᛵᲇᛶ;
        Boolean bool = Boolean.FALSE;
        ᲁᲈᲁᛶ = ᛸᲈᛴᛸ.ᛶᛴᛵᲁ(bool, "com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize");
        ᛸᛳᛱᛷ = ᛸᲈᛴᛸ.ᛶᛴᛵᲁ(bool, "com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode");
        Collections.unmodifiableSet(new HashSet(Arrays.asList("image/vnd.wap.wbmp", "image/x-ico")));
        ᲀᛵᛵᲁ = new ᛶᲀᲇᛶ((byte) 27);
        Collections.unmodifiableSet(EnumSet.of(ImageHeaderParser$ImageType.JPEG, ImageHeaderParser$ImageType.PNG_A, ImageHeaderParser$ImageType.PNG));
        ᛷᲈᛸᲀ = new ArrayDeque(0);
    }

    public ᛳᛴᲈᲇ(ArrayList arrayList, DisplayMetrics displayMetrics, ᲇᛷᛴᛴ r4, ᛶᛸᲀᲀ r5) {
        this.ᛸᛲᛵᲁ = arrayList;
        ᲀᛵᛴᛶ.ᲀᛵᛵᲁ(displayMetrics, "Argument must not be null");
        this.ᲈᛵᲇᛶ = displayMetrics;
        ᲀᛵᛴᛶ.ᲀᛵᛵᲁ(r4, "Argument must not be null");
        this.ᛶᛴᛵᲁ = r4;
        ᲀᛵᛴᛶ.ᲀᛵᛵᲁ(r5, "Argument must not be null");
        this.ᲇᛲᛲᛳ = r5;
    }

    public static void ᛴᛱᛲᛵ(BitmapFactory.Options options) {
        options.inTempStorage = null;
        options.inDither = false;
        options.inScaled = false;
        options.inSampleSize = 1;
        options.inPreferredConfig = null;
        options.inJustDecodeBounds = false;
        options.inDensity = 0;
        options.inTargetDensity = 0;
        options.inPreferredColorSpace = null;
        options.outColorSpace = null;
        options.outConfig = null;
        options.outWidth = 0;
        options.outHeight = 0;
        options.outMimeType = null;
        options.inBitmap = null;
        options.inMutable = true;
    }

    public static String ᛸᛲᛵᲁ(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return "[" + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig() + (" (" + bitmap.getAllocationByteCount() + ")");
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:?, code lost:
    
        throw r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap ᲇᛲᛲᛳ(ᛸᲀᲈᛷ r5, BitmapFactory.Options options, ᛳᛳᛵᛴ r7, ᲇᛷᛴᛴ r8) {
        if (!options.inJustDecodeBounds) {
            r7.ᲇᲈᛱᛵ();
            switch (r5.ᛴᛱᛲᛵ) {
                case 24:
                    ᛸᛵᲀᛷ r1 = (ᛸᛵᲀᛷ) ((ᛷᛲᛴᛵ) r5.ᲁᲈᲁᛶ).ᛲᛲᛸᲈ;
                    synchronized (r1) {
                        r1.ᲁᲈᲁᛶ = r1.ᛴᛱᛲᛵ.length;
                        break;
                    }
                    break;
            }
        }
        int i = options.outWidth;
        int i2 = options.outHeight;
        String str = options.outMimeType;
        Lock lock = ᲇᲀᲇᛳ.ᛸᛲᛵᲁ;
        lock.lock();
        try {
            try {
                Bitmap bitmap = r5.ᛶᛲᲁᲀ(options);
                lock.unlock();
                return bitmap;
            } catch (IllegalArgumentException e) {
                IOException iOException = ᲇᛸᛵᛶ(e, i, i2, str, options);
                if (Log.isLoggable("Downsampler", 3)) {
                    Log.d("Downsampler", "Failed to decode with inBitmap, trying again without Bitmap re-use", iOException);
                }
                Bitmap bitmap2 = options.inBitmap;
                if (bitmap2 == null) {
                    throw iOException;
                }
                try {
                    r8.ᲇᛸᛵᛶ(bitmap2);
                    options.inBitmap = null;
                    Bitmap bitmap3 = ᲇᛲᛲᛳ(r5, options, r7, r8);
                    ᲇᲀᲇᛳ.ᛸᛲᛵᲁ.unlock();
                    return bitmap3;
                } catch (IOException unused) {
                    throw iOException;
                }
            }
        } catch (Throwable th) {
            ᲇᲀᲇᛳ.ᛸᛲᛵᲁ.unlock();
            throw th;
        }
    }

    public static IOException ᲇᛸᛵᛶ(IllegalArgumentException illegalArgumentException, int i, int i2, String str, BitmapFactory.Options options) {
        return new IOException("Exception decoding bitmap, outWidth: " + i + ", outHeight: " + i2 + ", outMimeType: " + str + ", inBitmap: " + ᛸᛲᛵᲁ(options.inBitmap), illegalArgumentException);
    }

    public final ᛷᛸᲇᲇ ᛶᛴᛵᲁ(ᛸᲀᲈᛷ r15, int i, int i2, ᛲᛷᛴᛶ r18, ᛳᛳᛵᛴ r19) {
        ArrayDeque arrayDeque;
        BitmapFactory.Options options;
        byte[] bArr = (byte[]) this.ᲇᛲᛲᛳ.ᲇᛲᛲᛳ(byte[].class, 65536);
        synchronized (ᛳᛴᲈᲇ.class) {
            arrayDeque = ᛷᲈᛸᲀ;
            synchronized (arrayDeque) {
                try {
                    options = (BitmapFactory.Options) arrayDeque.poll();
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (options == null) {
                options = new BitmapFactory.Options();
                ᛴᛱᛲᛵ(options);
            }
        }
        options.inTempStorage = bArr;
        ᛴᲈᛲᛳ r5 = (ᛴᲈᛲᛳ) r18.ᲇᛲᛲᛳ(ᛴᛱᛲᛵ);
        ᛳᲁᛳᛱ r6 = (ᛳᲁᛳᛱ) r18.ᲇᛲᛲᛳ(ᛲᛲᛸᲈ);
        ᲁᛲᛷᲇ r4 = (ᲁᛲᛷᲇ) r18.ᲇᛲᛲᛳ(ᲁᛲᛷᲇ.ᛲᛲᛸᲈ);
        boolean zBooleanValue = ((Boolean) r18.ᲇᛲᛲᛳ(ᲁᲈᲁᛶ)).booleanValue();
        ᛸᲈᛴᛸ r2 = ᛸᛳᛱᛷ;
        try {
            ᛷᛸᲇᲇ r0 = ᛷᛸᲇᲇ.ᲇᛲᛲᛳ(ᲈᛵᲇᛶ(r15, options, r4, r5, r6, r18.ᲇᛲᛲᛳ(r2) != null && ((Boolean) r18.ᲇᛲᛲᛳ(r2)).booleanValue(), i, i2, zBooleanValue, r19), this.ᛶᛴᛵᲁ);
            ᛴᛱᛲᛵ(options);
            synchronized (arrayDeque) {
                arrayDeque.offer(options);
            }
            return r0;
        } finally {
            ᛴᛱᛲᛵ(options);
            ArrayDeque arrayDeque2 = ᛷᲈᛸᲀ;
            synchronized (arrayDeque2) {
                arrayDeque2.offer(options);
                this.ᲇᛲᛲᛳ.ᛲᛲᛸᲈ(bArr);
            }
        }
    }

    public final Bitmap ᲈᛵᲇᛶ(ᛸᲀᲈᛷ r44, BitmapFactory.Options options, ᲁᛲᛷᲇ r46, ᛴᲈᛲᛳ r47, ᛳᲁᛳᛱ r48, boolean z, int i, int i2, boolean z2, ᛳᛳᛵᛴ r53) throws Throwable {
        long j;
        String str;
        int i3;
        int i4;
        boolean z3;
        int i5;
        int iRound;
        String str2;
        int i6;
        boolean zHasAlpha;
        int i7;
        Bitmap bitmap;
        ColorSpace colorSpace;
        Bitmap.Config config;
        int i8;
        int i9;
        int iFloor;
        int iFloor2;
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        options.inJustDecodeBounds = true;
        ᲇᛷᛴᛴ r13 = this.ᛶᛴᛵᲁ;
        ᲇᛲᛲᛳ(r44, options, r53, r13);
        options.inJustDecodeBounds = false;
        int[] iArr = {options.outWidth, options.outHeight};
        int i10 = iArr[0];
        int i11 = iArr[1];
        String str3 = options.outMimeType;
        boolean z4 = (i10 == -1 || i11 == -1) ? false : z;
        ᛸᛵᲀᛷ r20 = null;
        switch (r44.ᛴᛱᛲᛵ) {
            case 23:
                j = jElapsedRealtimeNanos;
                str = str3;
                ArrayList arrayList = (ArrayList) r44.ᛲᛲᛸᲈ;
                ByteBuffer byteBuffer = ᛲᛱᛱᲀ.ᲇᛲᛲᛳ((ByteBuffer) r44.ᲁᲈᲁᛶ);
                ᛶᛸᲀᲀ r10 = (ᛶᛸᲀᲀ) r44.ᛸᛳᛱᛷ;
                if (byteBuffer == null) {
                    i3 = -1;
                } else {
                    int size = arrayList.size();
                    int i12 = 0;
                    while (true) {
                        if (i12 >= size) {
                            i3 = -1;
                        } else {
                            ArrayList arrayList2 = arrayList;
                            try {
                                i3 = ((ᲇᛷᲁᛴ) arrayList.get(i12)).ᛸᛲᛵᲁ(byteBuffer, r10);
                                ᛶᛸᲀᲀ r24 = r10;
                                if (i3 == -1) {
                                    i12++;
                                    arrayList = arrayList2;
                                    r10 = r24;
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                }
                break;
            case 24:
                j = jElapsedRealtimeNanos;
                str = str3;
                ArrayList arrayList3 = (ArrayList) r44.ᛸᛳᛱᛷ;
                ᛸᛵᲀᛷ r6 = (ᛸᛵᲀᛷ) ((ᛷᛲᛴᛵ) r44.ᲁᲈᲁᛶ).ᛲᛲᛸᲈ;
                r6.reset();
                i3 = ᲁᛲᲇᛳ.ᛷᲈᛸᲀ(arrayList3, r6, (ᛶᛸᲀᲀ) r44.ᛲᛲᛸᲈ);
                break;
            default:
                ArrayList arrayList4 = (ArrayList) r44.ᛲᛲᛸᲈ;
                j = jElapsedRealtimeNanos;
                com.bumptech.glide.load.data.ᛶᛴᛵᲁ r11 = (com.bumptech.glide.load.data.ᛶᛴᛵᲁ) r44.ᛸᛳᛱᛷ;
                ᛶᛸᲀᲀ r12 = (ᛶᛸᲀᲀ) r44.ᲁᲈᲁᛶ;
                int size2 = arrayList4.size();
                str = str3;
                int i13 = 0;
                while (true) {
                    if (i13 >= size2) {
                        i3 = -1;
                    } else {
                        ArrayList arrayList5 = arrayList4;
                        ᲇᛷᲁᛴ r0 = (ᲇᛷᲁᛴ) arrayList4.get(i13);
                        int i14 = size2;
                        try {
                            int i15 = i13;
                            ᛸᛵᲀᛷ r14 = new ᛸᛵᲀᛷ(new FileInputStream(r11.ᛶᛴᛵᲁ().getFileDescriptor()), r12);
                            try {
                                i3 = r0.ᲇᛸᛵᛶ(r14, r12);
                                r14.ᲇᛲᛲᛳ();
                                r11.ᛶᛴᛵᲁ();
                                if (i3 == -1) {
                                    i13 = i15 + 1;
                                    size2 = i14;
                                    arrayList4 = arrayList5;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                r20 = r14;
                                if (r20 != null) {
                                    r20.ᲇᛲᛲᛳ();
                                }
                                r11.ᛶᛴᛵᲁ();
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    }
                    break;
                }
                break;
        }
        int i16 = i3;
        switch (i16) {
            case 3:
            case 4:
                i4 = 180;
                break;
            case 5:
            case 6:
                i4 = 90;
                break;
            case 7:
            case 8:
                i4 = 270;
                break;
            default:
                i4 = 0;
                break;
        }
        switch (i16) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                z3 = true;
                break;
            default:
                z3 = false;
                break;
        }
        if (i == Integer.MIN_VALUE) {
            if (i4 != 90) {
                i5 = 270;
                if (i4 != 270) {
                    iRound = i10;
                }
            } else {
                i5 = 270;
            }
            iRound = i11;
        } else {
            i5 = 270;
            iRound = i;
        }
        int iRound2 = i2 == Integer.MIN_VALUE ? (i4 == 90 || i4 == i5) ? i10 : i11 : i2;
        ImageHeaderParser$ImageType imageHeaderParser$ImageType = r44.ᲁᛵᲀᛵ();
        String str4 = ", density: ";
        boolean z5 = z3;
        if (i10 <= 0 || i11 <= 0) {
            str2 = ", target density: ";
            i6 = i11;
            if (Log.isLoggable("Downsampler", 3)) {
                Log.d("Downsampler", "Unable to determine dimensions for: " + imageHeaderParser$ImageType + " with target [" + iRound + "x" + iRound2 + "]");
            }
        } else {
            if (i4 == 90 || i4 == 270) {
                i8 = i11;
                i9 = i10;
            } else {
                i9 = i11;
                i8 = i10;
            }
            float f = r46.ᲈᛵᲇᛶ(i8, i9, iRound, iRound2);
            if (f <= 0.0f) {
                throw new IllegalArgumentException("Cannot scale with factor: " + f + " from: " + r46 + ", source: [" + i10 + "x" + i11 + "], target: [" + iRound + "x" + iRound2 + "]");
            }
            int i17 = r46.ᛶᛴᛵᲁ(i8, i9, iRound, iRound2);
            if (i17 == 0) {
                ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Cannot round with null rounding");
                return null;
            }
            int i18 = i4;
            float f2 = i8;
            int i19 = i8;
            int i20 = (int) (((double) (f * f2)) + 0.5d);
            float f3 = i9;
            int i21 = i19 / i20;
            int i22 = i9 / ((int) (((double) (f * f3)) + 0.5d));
            int iMax = Math.max(1, Integer.highestOneBit(i17 == 1 ? Math.max(i21, i22) : Math.min(i21, i22)));
            if (i17 == 1 && iMax < 1.0f / f) {
                iMax <<= 1;
            }
            options.inSampleSize = iMax;
            if (imageHeaderParser$ImageType == ImageHeaderParser$ImageType.JPEG) {
                float fMin = Math.min(iMax, 8);
                iFloor = (int) Math.ceil(f2 / fMin);
                iFloor2 = (int) Math.ceil(f3 / fMin);
                int i23 = iMax / 8;
                if (i23 > 0) {
                    iFloor /= i23;
                    iFloor2 /= i23;
                }
            } else if (imageHeaderParser$ImageType == ImageHeaderParser$ImageType.PNG || imageHeaderParser$ImageType == ImageHeaderParser$ImageType.PNG_A) {
                float f4 = iMax;
                iFloor = (int) Math.floor(f2 / f4);
                iFloor2 = (int) Math.floor(f3 / f4);
            } else if (imageHeaderParser$ImageType.isWebp()) {
                float f5 = iMax;
                iFloor = Math.round(f2 / f5);
                iFloor2 = Math.round(f3 / f5);
            } else if (i19 % iMax == 0 && i9 % iMax == 0) {
                int i24 = i9 / iMax;
                iFloor = i19 / iMax;
                iFloor2 = i24;
            } else {
                options.inJustDecodeBounds = true;
                ᲇᛲᛲᛳ(r44, options, r53, r13);
                options.inJustDecodeBounds = false;
                int[] iArr2 = {options.outWidth, options.outHeight};
                int i25 = iArr2[0];
                iFloor2 = iArr2[1];
                iFloor = i25;
            }
            double d = r46.ᲈᛵᲇᛶ(iFloor, iFloor2, iRound, iRound2);
            int iRound3 = (int) Math.round((d <= 1.0d ? d : 1.0d / d) * 2.147483647E9d);
            int i26 = (int) ((((double) iRound3) * d) + 0.5d);
            options.inTargetDensity = (int) (((d / ((double) (i26 / iRound3))) * ((double) i26)) + 0.5d);
            int iRound4 = (int) Math.round((d <= 1.0d ? d : 1.0d / d) * 2.147483647E9d);
            options.inDensity = iRound4;
            int i27 = options.inTargetDensity;
            if (i27 <= 0 || iRound4 <= 0 || i27 == iRound4) {
                options.inTargetDensity = 0;
                options.inDensity = 0;
            } else {
                options.inScaled = true;
            }
            if (Log.isLoggable("Downsampler", 2)) {
                StringBuilder sb = new StringBuilder("Calculate scaling, source: [");
                sb.append(i10);
                sb.append("x");
                i6 = i11;
                sb.append(i6);
                sb.append("], degreesToRotate: ");
                sb.append(i18);
                sb.append(", target: [");
                sb.append(iRound);
                sb.append("x");
                sb.append(iRound2);
                sb.append("], power of two scaled: [");
                sb.append(iFloor);
                sb.append("x");
                sb.append(iFloor2);
                sb.append("], exact scale factor: ");
                sb.append(f);
                sb.append(", power of 2 sample size: ");
                sb.append(iMax);
                sb.append(", adjusted scale factor: ");
                sb.append(d);
                str2 = ", target density: ";
                sb.append(str2);
                sb.append(options.inTargetDensity);
                str4 = ", density: ";
                sb.append(str4);
                sb.append(options.inDensity);
                Log.v("Downsampler", sb.toString());
            } else {
                str4 = str4;
                str2 = ", target density: ";
                i6 = i11;
            }
        }
        if (this.ᲇᛸᛵᛶ.ᲈᛵᲇᛶ(iRound, iRound2, z4, z5)) {
            options.inPreferredConfig = Bitmap.Config.HARDWARE;
            options.inMutable = false;
        } else if (r47 != ᛴᲈᛲᛳ.ᛴᛱᛲᛵ) {
            try {
                zHasAlpha = r44.ᲁᛵᲀᛵ().hasAlpha();
            } catch (IOException e) {
                if (Log.isLoggable("Downsampler", 3)) {
                    Log.d("Downsampler", "Cannot determine whether the image has alpha or not from header, format " + r47, e);
                }
                zHasAlpha = false;
            }
            Bitmap.Config config2 = zHasAlpha ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565;
            options.inPreferredConfig = config2;
            if (config2 == Bitmap.Config.RGB_565) {
                options.inDither = true;
            }
        } else {
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
        }
        if (i10 < 0 || i6 < 0 || !z2) {
            int i28 = options.inTargetDensity;
            float f6 = (i28 <= 0 || (i7 = options.inDensity) <= 0 || i28 == i7) ? 1.0f : i28 / i7;
            int i29 = options.inSampleSize;
            float f7 = i29;
            int iCeil = (int) Math.ceil(i10 / f7);
            int iCeil2 = (int) Math.ceil(i6 / f7);
            iRound = Math.round(iCeil * f6);
            iRound2 = Math.round(iCeil2 * f6);
            if (Log.isLoggable("Downsampler", 2)) {
                Log.v("Downsampler", "Calculated target [" + iRound + "x" + iRound2 + "] for source [" + i10 + "x" + i6 + "], sampleSize: " + i29 + ", targetDensity: " + options.inTargetDensity + str4 + options.inDensity + ", density multiplier: " + f6);
            }
        }
        if (iRound > 0 && iRound2 > 0 && (config = options.inPreferredConfig) != Bitmap.Config.HARDWARE) {
            Bitmap.Config config3 = options.outConfig;
            if (config3 != null) {
                config = config3;
            }
            options.inBitmap = r13.ᛶᛴᛵᲁ(iRound, iRound2, config);
        }
        if (r48 != null) {
            options.inPreferredColorSpace = ColorSpace.get((r48 == ᛳᲁᛳᛱ.ᛴᛱᛲᛵ && (colorSpace = options.outColorSpace) != null && colorSpace.isWideGamut()) ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB);
        }
        Bitmap bitmapCreateBitmap = ᲇᛲᛲᛳ(r44, options, r53, r13);
        r53.ᛸᛳᛱᛷ(bitmapCreateBitmap, r13);
        if (bitmapCreateBitmap != null && i10 > 0 && i6 > 0 && Log.isLoggable("GlideMemoryTracking", 3)) {
            ᲀᛵᛴᛶ.ᛲᲀᛳᛶ("Downsampler", r46.getClass().getSimpleName(), bitmapCreateBitmap, i10, i6);
        }
        if (Log.isLoggable("Downsampler", 2)) {
            Log.v("Downsampler", "Decoded " + ᛸᛲᛵᲁ(bitmapCreateBitmap) + " from [" + i10 + "x" + i6 + "] " + str + " with inBitmap " + ᛸᛲᛵᲁ(options.inBitmap) + " for [" + i + "x" + i2 + "], sample size: " + options.inSampleSize + str4 + options.inDensity + str2 + options.inTargetDensity + ", thread: " + Thread.currentThread().getName() + ", duration: " + ᛸᲁᛴᛵ.ᛲᛴᲁᛷ(j));
        }
        if (bitmapCreateBitmap == null) {
            return null;
        }
        bitmapCreateBitmap.setDensity(this.ᲈᛵᲇᛶ.densityDpi);
        switch (i16) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                Matrix matrix = new Matrix();
                switch (i16) {
                    case 2:
                        matrix.setScale(-1.0f, 1.0f);
                        break;
                    case 3:
                        matrix.setRotate(180.0f);
                        break;
                    case 4:
                        matrix.setRotate(180.0f);
                        matrix.postScale(-1.0f, 1.0f);
                        break;
                    case 5:
                        matrix.setRotate(90.0f);
                        matrix.postScale(-1.0f, 1.0f);
                        break;
                    case 6:
                        matrix.setRotate(90.0f);
                        break;
                    case 7:
                        matrix.setRotate(-90.0f);
                        matrix.postScale(-1.0f, 1.0f);
                        break;
                    case 8:
                        matrix.setRotate(-90.0f);
                        break;
                }
                bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), matrix, true);
                bitmap = bitmapCreateBitmap;
                break;
            default:
                bitmap = bitmapCreateBitmap;
                break;
        }
        if (!bitmap.equals(bitmapCreateBitmap)) {
            r13.ᲇᛸᛵᛶ(bitmap);
        }
        return bitmapCreateBitmap;
    }
}
