package yyds;

import android.content.Context;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ImageDecoder;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import android.util.Size;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collection;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛷᛷᛵᛶ {
    public static final CopyOnWriteArraySet ᛲᛲᛸᲈ;
    public static final EnumMap ᛴᛱᛲᛵ;
    public static final long[] ᛸᛲᛵᲁ;
    public static final Handler ᛸᛳᛱᛷ;
    public static final ᛲᲁᲇᛱ ᲀᛵᛵᲁ;
    public static final CopyOnWriteArraySet ᲁᲈᲁᛶ;
    public static final Object[] ᲇᛲᛲᛳ;
    public static final EnumMap ᲇᛸᛵᛶ;
    public static final ᛷᛷᛵᛶ ᛶᛴᛵᲁ = new ᛷᛷᛵᛶ();
    public static final Object ᲈᛵᲇᛶ = new Object();

    static {
        int i = ᲇᲈᲁᲈ.ᛵᛷᛶ.ᛶᛴᛵᲁ();
        Object[] objArr = new Object[i];
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = new Object();
        }
        ᲇᛲᛲᛳ = objArr;
        ᛸᛲᛵᲁ = new long[ᲇᲈᲁᲈ.ᛵᛷᛶ.ᛶᛴᛵᲁ()];
        ᲇᛸᛵᛶ = new EnumMap(ᲇᲈᲁᲈ.class);
        ᛴᛱᛲᛵ = new EnumMap(ᲇᲈᲁᲈ.class);
        ᛲᛲᛸᲈ = new CopyOnWriteArraySet();
        ᲁᲈᲁᛶ = new CopyOnWriteArraySet();
        ᛸᛳᛱᛷ = new Handler(Looper.getMainLooper());
        ᛸᛶᲇᲇ r0 = ᲈᛳᛷᛷ.ᛸᛲᛵᲁ();
        ᛳᛶᲈᲇ r1 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
        ᲀᛵᛵᲁ = ᲀᛷᛷᛱ.ᛶᛴᛵᲁ(ᛸᲁᛴᛵ.ᲇᛵᲀᛷ(r0, ᛷᲀᛸᛱ.ᛲᛲᛸᲈ));
    }

    public static ᛱᲁᛱᛱ ᛲᛲᛸᲈ(byte[] bArr) {
        AnimatedImageDrawable animatedImageDrawable = ᲇᛸᛵᛶ(bArr);
        if (animatedImageDrawable != null) {
            return new ᛸᲇᲈᲈ(bArr, animatedImageDrawable.getConstantState());
        }
        Bitmap bitmap = ᛴᛱᛲᛵ(32768, bArr);
        if (bitmap != null) {
            return new ᲈᛴᛱᛸ(bitmap);
        }
        ᛱᛶᲁᛸ.ᛸᛳᛱᛷ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-630712197189632L));
        return null;
    }

    public static Drawable ᛲᛴᲁᛷ(Resources resources, ᲇᲈᲁᲈ r7) {
        boolean z;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-629608390594560L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-629651340267520L);
        String str = ᲁᛵᲀᛵ(r7);
        Object obj = ᲈᛵᲇᛶ;
        synchronized (obj) {
            EnumMap enumMap = ᲇᛸᛵᛶ;
            ᛶᲈᲇᛵ r3 = (ᛶᲈᲇᛵ) enumMap.get(r7);
            if (r3 != null) {
                if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r3.ᛶᛴᛵᲁ, str)) {
                    r3 = null;
                }
                if (r3 != null) {
                    ᛱᲁᛱᛱ r8 = r3.ᲈᛵᲇᛶ;
                    return r8 != null ? ᲇᲈᛱᛵ(r8, resources) : null;
                }
            }
            if (!ᲁᲈᛳᛸ(r7)) {
                synchronized (obj) {
                    enumMap.put(r7, new ᛶᲈᲇᛵ(str, null));
                }
                return null;
            }
            synchronized (obj) {
                EnumMap enumMap2 = ᛴᛱᛲᛵ;
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(enumMap2.get(r7), str)) {
                    z = false;
                } else {
                    enumMap2.put(r7, str);
                    z = true;
                }
            }
            if (!z) {
                return null;
            }
            ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᲀᛵᛵᲁ, new ᛷᲁᛷᛷ(r7, str, null, (byte) 5));
            return null;
        }
    }

    public static Bitmap ᛴᛱᛲᛵ(int i, byte[] bArr) {
        Rect rect;
        Bitmap bitmapCreateBitmap;
        BitmapFactory.Options options = new BitmapFactory.Options();
        boolean z = true;
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        int i2 = options.outWidth;
        if (1 > i2 || i2 > i) {
            ᛱᛶᲁᛸ.ᛲᛲᛸᲈ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-631231888232448L));
            return null;
        }
        int i3 = options.outHeight;
        if (1 > i3 || i3 > i) {
            ᛱᛶᲁᛸ.ᛲᛲᛸᲈ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-631317787578368L));
            return null;
        }
        int i4 = 1;
        while (true) {
            if (options.outWidth / i4 <= 384 && options.outHeight / i4 <= 384) {
                break;
            }
            i4 <<= 1;
        }
        BitmapFactory.Options options2 = new BitmapFactory.Options();
        options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
        options2.inSampleSize = i4;
        options2.inScaled = false;
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options2);
        if (bitmapDecodeByteArray == null) {
            return null;
        }
        int width = bitmapDecodeByteArray.getWidth();
        int height = bitmapDecodeByteArray.getHeight();
        int i5 = width * height;
        int[] iArr = new int[i5];
        bitmapDecodeByteArray.getPixels(iArr, 0, width, 0, 0, width, height);
        int i6 = -1;
        int i7 = -1;
        int i8 = 0;
        int i9 = 0;
        int i10 = width;
        int i11 = height;
        while (i8 < i5) {
            int i12 = i9 + 1;
            if ((iArr[i8] >>> 24) > 4) {
                int i13 = i9 % width;
                int i14 = i9 / width;
                if (i13 < i10) {
                    i10 = i13;
                }
                if (i13 > i6) {
                    i6 = i13;
                }
                if (i14 < i11) {
                    i11 = i14;
                }
                if (i14 > i7) {
                    i7 = i14;
                }
            }
            i8++;
            i9 = i12;
        }
        if (i6 < i10 || i7 < i11) {
            rect = new Rect(0, 0, width, height);
        } else {
            int i15 = i10 - 1;
            if (i15 < 0) {
                i15 = 0;
            }
            int i16 = i11 - 1;
            if (i16 < 0) {
                i16 = 0;
            }
            int i17 = i6 + 2;
            if (i17 <= width) {
                width = i17;
            }
            int i18 = i7 + 2;
            if (i18 <= height) {
                height = i18;
            }
            rect = new Rect(i15, i16, width, height);
        }
        int i19 = rect.left;
        int i20 = rect.top;
        int width2 = bitmapDecodeByteArray.getWidth() - rect.right;
        int height2 = bitmapDecodeByteArray.getHeight() - rect.bottom;
        int i21 = new ᲁᛴᛲᲇ(9, 11, 1).ᛲᛲᛸᲈ;
        if ((i19 > i21 || 9 > i19 || width2 > i21 || 9 > width2 || Math.abs(i20 - height2) > 1) && (i20 > i21 || 9 > i20 || height2 > i21 || 9 > height2 || Math.abs(i19 - width2) > 1)) {
            z = false;
        }
        if (bitmapDecodeByteArray.getWidth() == 192 && bitmapDecodeByteArray.getHeight() == 192 && bitmapDecodeByteArray.getConfig() == Bitmap.Config.ARGB_8888 && z) {
            bitmapDecodeByteArray.setDensity(0);
            bitmapCreateBitmap = bitmapDecodeByteArray;
        } else {
            bitmapCreateBitmap = Bitmap.createBitmap(192, 192, Bitmap.Config.ARGB_8888);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-631403686924288L);
            bitmapCreateBitmap.setDensity(0);
            bitmapCreateBitmap.eraseColor(0);
            float fMin = Math.min(172.0f / rect.width(), 172.0f / rect.height());
            float fWidth = rect.width() * fMin;
            float fHeight = rect.height() * fMin;
            float f = (192.0f - fWidth) / 2.0f;
            float f2 = (192.0f - fHeight) / 2.0f;
            new Canvas(bitmapCreateBitmap).drawBitmap(bitmapDecodeByteArray, rect, new RectF(f, f2, fWidth + f, fHeight + f2), new Paint(7));
        }
        if (bitmapCreateBitmap != bitmapDecodeByteArray && !bitmapDecodeByteArray.isRecycled()) {
            bitmapDecodeByteArray.recycle();
        }
        return bitmapCreateBitmap;
    }

    public static String ᛵᛷᛶ() {
        String string = UUID.randomUUID().toString();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-631480996335616L);
        return string;
    }

    public static void ᛵᲇᛴᲇ(Context context, Uri uri) {
        Object objValueOf;
        long j;
        String type = context.getContentResolver().getType(uri);
        if (type != null && !ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(type, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-630437319282688L), false)) {
            ᛱᛶᲁᛸ.ᛲᛲᛸᲈ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-630467384053760L));
            return;
        }
        try {
            Cursor cursorQuery = context.getContentResolver().query(uri, new String[]{ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-630501743792128L)}, null, null, null);
            if (cursorQuery != null) {
                try {
                    j = (!cursorQuery.moveToFirst() || cursorQuery.isNull(0)) ? -1L : cursorQuery.getLong(0);
                    cursorQuery.close();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        ᲀᛵᛴᛶ.ᛷᲈᛸᲀ(cursorQuery, th);
                        throw th2;
                    }
                }
            } else {
                j = -1;
            }
            objValueOf = Long.valueOf(j);
        } catch (Throwable th3) {
            objValueOf = new ᛴᲇᛴᛶ(th3);
        }
        if (objValueOf instanceof ᛴᲇᛴᛶ) {
            objValueOf = -1L;
        }
        long jLongValue = ((Number) objValueOf).longValue();
        if (jLongValue <= 0 || jLongValue <= 20971520) {
            return;
        }
        ᛱᛶᲁᛸ.ᛲᛲᛸᲈ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-630527513595904L));
    }

    public static void ᛶᛴᛵᲁ(ᲀᛸᲁᛱ r2) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-629750124515328L);
        ᲁᲈᲁᛶ.add(r2);
    }

    public static void ᛷᲈᛸᲀ(ᛵᲈᲈᛷ r4) {
        if (ᛸᛲᛵᲁ[((ᲇᲈᲁᲈ) r4.ᲈᛵᲇᛶ).ordinal()] != r4.ᛶᛴᛵᲁ || !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(ᲁᛵᲀᛵ((ᲇᲈᲁᲈ) r4.ᲈᛵᲇᛶ), (String) r4.ᲇᛲᛲᛳ)) {
            throw new ᲁᛲᲁᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-655275115155456L));
        }
    }

    public static boolean ᛸᛲᛵᲁ(ᲇᲈᲁᲈ r7) throws Throwable {
        boolean z;
        boolean z2;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-630317060198400L);
        synchronized (ᲇᛲᛲᛳ[r7.ordinal()]) {
            long[] jArr = ᛸᛲᛵᲁ;
            int iOrdinal = r7.ordinal();
            jArr[iOrdinal] = jArr[iOrdinal] + 1;
            z = ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(ᛸᛳᛶᲁ(r7));
            z2 = !z;
            if (!z) {
                ᛸᛴᲈᛳ(r7, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-630338535034880L));
            }
            ᲈᛴᛱᲇ(r7, ᛵᛷᛶ());
            synchronized (ᲈᛵᲇᛶ) {
                ᲇᛸᛵᛶ.remove(r7);
            }
        }
        if (!z) {
            ᛷᲀᛴᛱ r0 = new ᛷᲀᛴᛱ(r7, (byte) 8);
            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(Looper.myLooper(), Looper.getMainLooper())) {
                r0.ᲈᛵᲇᛶ();
                return z2;
            }
            ᛸᛳᛱᛷ.post(new ᛵᲈᛸᛱ(r0, (byte) 1));
        }
        return z2;
    }

    public static ᛱᲁᛱᛱ ᛸᛳᛱᛷ(byte[] bArr) {
        AnimatedImageDrawable animatedImageDrawable = ᲇᛸᛵᛶ(bArr);
        if (animatedImageDrawable != null) {
            return new ᛸᲇᲈᲈ(bArr, animatedImageDrawable.getConstantState());
        }
        byte[] bArr2 = {-119, 80, 78, 71, 13, 10, 26, 10};
        if (bArr.length >= 8) {
            Iterable iterable = new ᲁᛴᛲᲇ(0, 7, 1);
            if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                Iterator it = iterable.iterator();
                while (true) {
                    ᲈᲈᛵᛱ r2 = (ᲈᲈᛵᛱ) it;
                    if (!r2.ᲁᲈᲁᛶ) {
                        break;
                    }
                    int iNextInt = r2.nextInt();
                    if (bArr[iNextInt] == bArr2[iNextInt]) {
                    }
                }
            }
            Bitmap bitmap = ᛴᛱᛲᛵ(512, bArr);
            if (bitmap != null) {
                return new ᲈᛴᛱᛸ(bitmap);
            }
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-630862521044992L));
            return null;
        }
        ᛱᛶᲁᛸ.ᛲᛲᛸᲈ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-630776621699072L));
        return null;
    }

    public static String ᛸᛳᛶᲁ(ᲇᲈᲁᲈ r2) {
        switch (r2.ordinal()) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                return (String) ᛷᛸᛵᛴ.ᲀᛵᛵᲁ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[7]);
            case 1:
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                return (String) ᛷᛸᛵᛴ.ᛷᲈᛸᲀ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[8]);
            case 2:
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                return (String) ᛷᛸᛵᛴ.ᲁᲈᛳᛸ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[9]);
            case 3:
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                return (String) ᛷᛸᛵᛴ.ᛶᛲᲁᲀ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[10]);
            case 4:
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                return (String) ᛷᛸᛵᛴ.ᲁᛱᲇᛳ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[11]);
            case 5:
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                return (String) ᛷᛸᛵᛴ.ᛲᛴᲁᛷ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[12]);
            case 6:
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                return (String) ᛷᛸᛵᛴ.ᲇᲈᛱᛵ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[13]);
            default:
                ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                return null;
        }
    }

    public static void ᛸᛴᲈᛳ(ᲇᲈᲁᲈ r2, String str) {
        switch (r2.ordinal()) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-14045087797248L);
                ᛷᛸᛵᛴ.ᲀᛵᛵᲁ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[7], str);
                break;
            case 1:
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-14079447535616L);
                ᛷᛸᛵᛴ.ᛷᲈᛸᲀ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[8], str);
                break;
            case 2:
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-14113807273984L);
                ᛷᛸᛵᛴ.ᲁᲈᛳᛸ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[9], str);
                break;
            case 3:
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-14148167012352L);
                ᛷᛸᛵᛴ.ᛶᛲᲁᲀ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[10], str);
                break;
            case 4:
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-14182526750720L);
                ᛷᛸᛵᛴ.ᲁᛱᲇᛳ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[11], str);
                break;
            case 5:
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-14216886489088L);
                ᛷᛸᛵᛴ.ᛲᛴᲁᛷ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[12], str);
                break;
            case 6:
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-14251246227456L);
                ᛷᛸᛵᛴ.ᲇᲈᛱᛵ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[13], str);
                break;
            default:
                ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                break;
        }
    }

    public static void ᲀᛵᛵᲁ(ᛵᲈᲈᛷ r2) {
        synchronized (ᲇᛲᛲᛳ[((ᲇᲈᲁᲈ) r2.ᲈᛵᲇᛶ).ordinal()]) {
            ᛷᲈᛸᲀ(r2);
        }
    }

    public static String ᲁᛵᲀᛵ(ᲇᲈᲁᲈ r2) {
        switch (r2.ordinal()) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                return (String) ᛷᛸᛵᛴ.ᛵᛷᛶ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[14]);
            case 1:
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                return (String) ᛷᛸᛵᛴ.ᛸᛳᛶᲁ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[15]);
            case 2:
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                return (String) ᛷᛸᛵᛴ.ᲁᛵᲀᛵ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[16]);
            case 3:
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                return (String) ᛷᛸᛵᛴ.ᲈᛶᛱᛳ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[17]);
            case 4:
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                return (String) ᛷᛸᛵᛴ.ᛵᲇᛴᲇ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[18]);
            case 5:
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                return (String) ᛷᛸᛵᛴ.ᛸᛴᲈᛳ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[19]);
            case 6:
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                return (String) ᛷᛸᛵᛴ.ᲈᛴᛱᲇ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[20]);
            default:
                ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                return null;
        }
    }

    public static boolean ᲁᲈᛳᛸ(ᲇᲈᲁᲈ r2) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-629561145954304L);
        return !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(ᛸᛳᛶᲁ(r2));
    }

    public static ᛱᲁᛱᛱ ᲁᲈᲁᛶ(String str) {
        Object obj;
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str) || str.length() > 6000000) {
            return null;
        }
        try {
            byte[] bArrDecode = Base64.decode(str, 2);
            int length = bArrDecode.length;
            if (1 > length || length >= 4194305) {
                throw new IllegalArgumentException(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-630351419936768L).toString());
            }
            obj = ᛸᛳᛱᛷ(bArrDecode);
            return (ᛱᲁᛱᛱ) (obj instanceof ᛴᲇᛴᛶ ? null : obj);
        } catch (Throwable th) {
            obj = new ᛴᲇᛴᛶ(th);
        }
    }

    public static void ᲇᛲᛲᛳ(ᲇᲈᲁᲈ r6) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-629848908763136L);
        synchronized (ᲇᛲᛲᛳ[r6.ordinal()]) {
            long[] jArr = ᛸᛲᛵᲁ;
            int iOrdinal = r6.ordinal();
            jArr[iOrdinal] = jArr[iOrdinal] + 1;
        }
    }

    public static AnimatedImageDrawable ᲇᛸᛵᛶ(byte[] bArr) {
        byte b;
        if ((bArr.length < 6 || bArr[0] != 71 || bArr[1] != 73 || bArr[2] != 70 || bArr[3] != 56 || (((b = bArr[4]) != 55 && b != 57) || bArr[5] != 97)) && (bArr.length < 12 || bArr[0] != 82 || bArr[1] != 73 || bArr[2] != 70 || bArr[3] != 70 || bArr[8] != 87 || bArr[9] != 69 || bArr[10] != 66 || bArr[11] != 80)) {
            return null;
        }
        final ᲇᲇᛱᛱ r0 = new ᲇᲇᛱᛱ();
        try {
            ImageDecoder.Source sourceCreateSource = ImageDecoder.createSource(ByteBuffer.wrap(bArr));
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-630926945554432L);
            Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(sourceCreateSource, new ImageDecoder.OnHeaderDecodedListener() { // from class: yyds.ᲈᛷᛵᲇ
                @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
                public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
                    int width;
                    int height;
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-631541125877760L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-631575485616128L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-631596960452608L);
                    Size size = imageInfo.getSize();
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-631652795027456L);
                    boolean zIsAnimated = imageInfo.isAnimated();
                    r0.ᛴᛱᛲᛵ = zIsAnimated;
                    if (!zIsAnimated || (1 <= (width = size.getWidth()) && width <= 512 && 1 <= (height = size.getHeight()) && height <= 512)) {
                        imageDecoder.setAllocator(1);
                        return;
                    }
                    throw new IllegalArgumentException((ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-631708629602304L) + 512 + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-631755874242560L)).toString());
                }
            });
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-631004254965760L);
            if (drawableDecodeDrawable instanceof AnimatedImageDrawable) {
                return (AnimatedImageDrawable) drawableDecodeDrawable;
            }
            return null;
        } catch (Throwable th) {
            if (r0.ᛴᛱᛲᛵ) {
                throw new IllegalArgumentException(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-631090154311680L), th);
            }
            return null;
        }
    }

    public static Drawable ᲇᲈᛱᛵ(ᛱᲁᛱᛱ r2, Resources resources) {
        Drawable drawableNewDrawable;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-631158873788416L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-631188938559488L);
        if (r2 instanceof ᲈᛴᛱᛸ) {
            return new BitmapDrawable(resources, ((ᲈᛴᛱᛸ) r2).ᛶᛴᛵᲁ).mutate();
        }
        if (!(r2 instanceof ᛸᲇᲈᲈ)) {
            ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
            return null;
        }
        ᛸᲇᲈᲈ r3 = (ᛸᲇᲈᲈ) r2;
        Drawable.ConstantState constantState = r3.ᲈᛵᲇᛶ;
        if (((constantState == null || (drawableNewDrawable = constantState.newDrawable(resources)) == null) && (drawableNewDrawable = ᲇᛸᛵᛶ(r3.ᛶᛴᛵᲁ)) == null) || !(drawableNewDrawable instanceof AnimatedImageDrawable)) {
            return null;
        }
        drawableNewDrawable.mutate();
        ((AnimatedImageDrawable) drawableNewDrawable).start();
        return drawableNewDrawable;
    }

    public static void ᲈᛴᛱᲇ(ᲇᲈᲁᲈ r2, String str) {
        switch (r2.ordinal()) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-14285605965824L);
                ᛷᛸᛵᛴ.ᛵᛷᛶ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[14], str);
                break;
            case 1:
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-14319965704192L);
                ᛷᛸᛵᛴ.ᛸᛳᛶᲁ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[15], str);
                break;
            case 2:
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-14354325442560L);
                ᛷᛸᛵᛴ.ᲁᛵᲀᛵ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[16], str);
                break;
            case 3:
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-14388685180928L);
                ᛷᛸᛵᛴ.ᲈᛶᛱᛳ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[17], str);
                break;
            case 4:
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-14423044919296L);
                ᛷᛸᛵᛴ.ᛵᲇᛴᲇ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[18], str);
                break;
            case 5:
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-14457404657664L);
                ᛷᛸᛵᛴ.ᛸᛴᲈᛳ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[19], str);
                break;
            case 6:
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-14491764396032L);
                ᛷᛸᛵᛴ.ᲈᛴᛱᲇ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[20], str);
                break;
            default:
                ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                break;
        }
    }

    public static ᛵᲈᲈᛷ ᲈᛵᲇᛶ(ᲇᲈᲁᲈ r7) {
        ᛵᲈᲈᛷ r2;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-629827433926656L);
        synchronized (ᲇᛲᛲᛳ[r7.ordinal()]) {
            long[] jArr = ᛸᛲᛵᲁ;
            int iOrdinal = r7.ordinal();
            long j = jArr[iOrdinal] + 1;
            jArr[iOrdinal] = j;
            String str = ᛵᛷᛶ();
            ᲈᛴᛱᲇ(r7, str);
            synchronized (ᲈᛵᲇᛶ) {
                ᲇᛸᛵᛶ.remove(r7);
            }
            r2 = new ᛵᲈᲈᛷ(r7, j, str);
        }
        return r2;
    }

    public static byte[] ᲈᛶᛱᛳ(Context context, Uri uri) throws IOException {
        InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
        if (inputStreamOpenInputStream == null) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-630579053203456L));
            return null;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[16384];
            long j = 0;
            while (true) {
                int i = inputStreamOpenInputStream.read(bArr);
                if (i < 0) {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    inputStreamOpenInputStream.close();
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-630673542483968L);
                    return byteArray;
                }
                j += (long) i;
                if (j > 20971520) {
                    throw new IllegalArgumentException(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-630622002876416L).toString());
                }
                byteArrayOutputStream.write(bArr, 0, i);
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                ᲀᛵᛴᛶ.ᛷᲈᛸᲀ(inputStreamOpenInputStream, th);
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object ᛶᛲᲁᲀ(Context context, Uri uri, ᛵᲈᲈᛷ r11, ᲀᛶᛲᲀ r12) {
        ᛶᲇᛶᛷ r0;
        if (r12 instanceof ᛶᲇᛶᛷ) {
            r0 = (ᛶᲇᛶᛷ) r12;
            int i = r0.ᛷᲈᛸᲀ;
            if ((i & Integer.MIN_VALUE) != 0) {
                r0.ᛷᲈᛸᲀ = i - Integer.MIN_VALUE;
            } else {
                r0 = new ᛶᲇᛶᛷ(this, r12);
            }
        } else {
            r0 = new ᛶᲇᛶᛷ(this, r12);
        }
        Object obj = r0.ᛸᛳᛱᛷ;
        int i2 = r0.ᛷᲈᛸᲀ;
        if (i2 == 0) {
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            ᛳᛶᲈᲇ r8 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
            ᛷᲀᛸᛱ r9 = ᛷᲀᛸᛱ.ᛲᛲᛸᲈ;
            ᛱᛲᛵᲀ r2 = new ᛱᛲᛵᲀ((Object) r11, context, uri, (ᛲᛲᛷ) null, (byte) 4);
            r0.ᛷᲈᛸᲀ = 1;
            obj = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r9, r2, r0);
            ᛱᲇᛶ r10 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
            if (obj == r10) {
                return r10;
            }
        } else {
            if (i2 != 1) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-629870383599616L));
                return null;
            }
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        }
        return ((ᲈᲈᲇᛲ) obj).ᛴᛱᛲᛵ;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object ᲁᛱᲇᛳ(Context context, Uri uri, ᲀᛶᛲᲀ r7) {
        ᛵᛱᛵᲇ r0;
        if (r7 instanceof ᛵᛱᛵᲇ) {
            r0 = (ᛵᛱᛵᲇ) r7;
            int i = r0.ᛷᲈᛸᲀ;
            if ((i & Integer.MIN_VALUE) != 0) {
                r0.ᛷᲈᛸᲀ = i - Integer.MIN_VALUE;
            } else {
                r0 = new ᛵᛱᛵᲇ(this, r7);
            }
        } else {
            r0 = new ᛵᛱᛵᲇ(this, r7);
        }
        Object obj = r0.ᛸᛳᛱᛷ;
        int i2 = r0.ᛷᲈᛸᲀ;
        ᛲᛲᛷ r2 = null;
        if (i2 == 0) {
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            ᛳᛶᲈᲇ r4 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
            ᛷᲀᛸᛱ r5 = ᛷᲀᛸᛱ.ᛲᛲᛸᲈ;
            ᛶᛵᛱᛶ r8 = new ᛶᛵᛱᛶ(context, uri, r2, (byte) 2);
            r0.ᛷᲈᛸᲀ = 1;
            obj = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r5, r8, r0);
            ᛱᲇᛶ r6 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
            if (obj == r6) {
                return r6;
            }
        } else {
            if (i2 != 1) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-630076542029824L));
                return null;
            }
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        }
        return ((ᲈᲈᲇᛲ) obj).ᛴᛱᛲᛵ;
    }
}
