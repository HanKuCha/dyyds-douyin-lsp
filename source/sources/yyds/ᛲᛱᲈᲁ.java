package yyds;

import android.content.Context;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛲᛱᲈᲁ {
    public static ᛳᛶᛴᛵ ᛸᛲᛵᲁ;
    public static final ᛲᲁᲇᛱ ᲁᲈᲁᛶ;
    public static long ᲇᛲᛲᛳ;
    public static String ᲇᛸᛵᛶ;
    public static final ᛲᛱᲈᲁ ᛶᛴᛵᲁ = new ᛲᛱᲈᲁ();
    public static final Object ᲈᛵᲇᛶ = new Object();
    public static final CopyOnWriteArraySet ᛴᛱᛲᛵ = new CopyOnWriteArraySet();
    public static final Handler ᛲᛲᛸᲈ = new Handler(Looper.getMainLooper());

    static {
        ᛸᛶᲇᲇ r0 = ᲈᛳᛷᛷ.ᛸᛲᛵᲁ();
        ᛳᛶᲈᲇ r1 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
        ᲁᲈᲁᛶ = ᲀᛷᛷᛱ.ᛶᛴᛵᲁ(ᛸᲁᛴᛵ.ᲇᛵᲀᛷ(r0, ᛷᲀᛸᛱ.ᛲᛲᛸᲈ));
    }

    public static byte[] ᛲᛲᛸᲈ(Context context, Uri uri) throws IOException {
        InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
        if (inputStreamOpenInputStream == null) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-650554946097152L));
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
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-650649435377664L);
                    return byteArray;
                }
                j += (long) i;
                if (j > 20971520) {
                    throw new IllegalArgumentException(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-650597895770112L).toString());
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

    public static void ᛴᛱᛲᛵ() {
        ᲁᲁᛸᛳ r0 = new ᲁᲁᛸᛳ((byte) 4);
        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(Looper.myLooper(), Looper.getMainLooper())) {
            r0.run();
        } else {
            ᛲᛲᛸᲈ.post(r0);
        }
    }

    public static Bitmap ᛶᛴᛵᲁ(byte[] bArr) {
        int i;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        int i2 = options.outWidth;
        if (1 > i2 || i2 >= 32769 || 1 > (i = options.outHeight) || i >= 32769) {
            ᛱᛶᲁᛸ.ᛲᛲᛸᲈ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-650688090083328L));
            return null;
        }
        int i3 = 1;
        while (true) {
            if (options.outWidth / i3 <= 2160 && options.outHeight / i3 <= 3840) {
                break;
            }
            i3 <<= 1;
        }
        int length = bArr.length;
        BitmapFactory.Options options2 = new BitmapFactory.Options();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        options2.inPreferredConfig = config;
        options2.inSampleSize = i3;
        options2.inScaled = false;
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, length, options2);
        if (bitmapDecodeByteArray == null) {
            return null;
        }
        float fMin = Math.min(1.0f, Math.min(1080.0f / bitmapDecodeByteArray.getWidth(), 1920.0f / bitmapDecodeByteArray.getHeight()));
        int width = (int) (bitmapDecodeByteArray.getWidth() * fMin);
        if (width < 1) {
            width = 1;
        }
        int height = (int) (bitmapDecodeByteArray.getHeight() * fMin);
        int i4 = height >= 1 ? height : 1;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, i4, config);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-650765399494656L);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(-16777216);
        canvas.drawBitmap(bitmapDecodeByteArray, new Rect(0, 0, bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight()), new RectF(0.0f, 0.0f, width, i4), new Paint(7));
        if (bitmapDecodeByteArray != bitmapCreateBitmap && !bitmapDecodeByteArray.isRecycled()) {
            bitmapDecodeByteArray.recycle();
        }
        bitmapCreateBitmap.setDensity(0);
        return bitmapCreateBitmap;
    }

    public static void ᲁᲈᲁᛶ(Context context, Uri uri) {
        Object objValueOf;
        long j;
        String type = context.getContentResolver().getType(uri);
        if (type != null && !ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(type, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-650413212176384L), false)) {
            ᛱᛶᲁᛸ.ᛲᛲᛸᲈ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-650443276947456L));
            return;
        }
        try {
            Cursor cursorQuery = context.getContentResolver().query(uri, new String[]{ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-650477636685824L)}, null, null, null);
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
        ᛱᛶᲁᛸ.ᛲᛲᛸᲈ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-650503406489600L));
    }

    public static void ᲇᛲᛲᛳ(ᛱᛴᛳᛴ r4) {
        if (ᲇᛲᛲᛳ == r4.ᲈᛵᲇᛶ) {
            ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ((String) ᛷᛸᛵᛴ.ᛶᛲᲈᲈ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[35]), (String) r4.ᲇᛲᛲᛳ)) {
                return;
            }
        }
        throw new ᛶᛴᲁᛷ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-823577703616512L));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Drawable ᲇᛸᛵᛶ(Resources resources) {
        byte b;
        boolean z;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-649996600348672L);
        ᛷᛸᛵᛴ r0 = ᛷᛸᛵᛴ.ᛶᛴᛵᲁ;
        r0.getClass();
        String str = (String) ᛷᛸᛵᛴ.ᛶᛲᲈᲈ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[35]);
        Object obj = ᲈᛵᲇᛶ;
        synchronized (obj) {
            ᛳᛶᛴᛵ r3 = ᛸᛲᛵᲁ;
            Object[] objArr = 0;
            if (r3 != null) {
                if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r3.ᛶᛴᛵᲁ, str)) {
                    r3 = null;
                }
                if (r3 != null) {
                    Bitmap bitmap = r3.ᲈᛵᲇᛶ;
                    return bitmap != null ? new BitmapDrawable(resources, bitmap).mutate() : null;
                }
            }
            r0.getClass();
            if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(ᛷᛸᛵᛴ.ᛲᛱᛴᛸ())) {
                synchronized (obj) {
                    ᛸᛲᛵᲁ = new ᛳᛶᛴᛵ(null, str);
                    ᲇᛸᛵᛶ = null;
                }
                return null;
            }
            synchronized (obj) {
                b = 0;
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(ᲇᛸᛵᛶ, str)) {
                    z = false;
                } else {
                    ᲇᛸᛵᛶ = str;
                    z = true;
                }
            }
            if (!z) {
                return null;
            }
            ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᲁᲈᲁᛶ, new ᲀᛸᲈᲁ(str, objArr == true ? 1 : 0, b));
            return null;
        }
    }

    public static byte[] ᲈᛵᲇᛶ(Bitmap bitmap) throws IOException {
        int[] iArr = {88, 82, 76, 70, 62, 54, 46};
        for (int i = 0; i < 7; i++) {
            int i2 = iArr[i];
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                if (!bitmap.compress(Bitmap.CompressFormat.JPEG, i2, byteArrayOutputStream)) {
                    throw new IllegalStateException(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-650842708905984L).toString());
                }
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
                if (byteArray.length <= 2000000) {
                    return byteArray;
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    ᲀᛵᛴᛶ.ᛷᲈᛸᲀ(byteArrayOutputStream, th);
                    throw th2;
                }
            }
        }
        ᛱᛶᲁᛸ.ᛸᛳᛱᛷ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-650872773677056L));
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object ᛸᛲᛵᲁ(Context context, Uri uri, ᛱᛴᛳᛴ r11, ᲀᛶᛲᲀ r12) {
        ᲁᲈᲇᛲ r0;
        if (r12 instanceof ᲁᲈᲇᛲ) {
            r0 = (ᲁᲈᲇᛲ) r12;
            int i = r0.ᛷᲈᛸᲀ;
            if ((i & Integer.MIN_VALUE) != 0) {
                r0.ᛷᲈᛸᲀ = i - Integer.MIN_VALUE;
            } else {
                r0 = new ᲁᲈᲇᛲ(this, r12);
            }
        } else {
            r0 = new ᲁᲈᲇᛲ(this, r12);
        }
        Object obj = r0.ᛸᛳᛱᛷ;
        int i2 = r0.ᛷᲈᛸᲀ;
        if (i2 == 0) {
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            ᛳᛶᲈᲇ r8 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
            ᛷᲀᛸᛱ r9 = ᛷᲀᛸᛱ.ᛲᛲᛸᲈ;
            ᛱᛲᛵᲀ r2 = new ᛱᛲᛵᲀ((Object) r11, context, uri, (ᛲᛲᛷ) null, (byte) 3);
            r0.ᛷᲈᛸᲀ = 1;
            obj = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r9, r2, r0);
            ᛱᲇᛶ r10 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
            if (obj == r10) {
                return r10;
            }
        } else {
            if (i2 != 1) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-650116859432960L));
                return null;
            }
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        }
        return ((ᲈᲈᲇᛲ) obj).ᛴᛱᛲᛵ;
    }
}
