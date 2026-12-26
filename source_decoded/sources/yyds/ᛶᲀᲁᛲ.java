package yyds;

import android.graphics.Bitmap;
import android.os.Build;
import android.util.Log;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛶᲀᲁᛲ implements ᲇᛸᲀᛸ, ᛳᛵᲇᛳ, ᛲᛸᛸᛸ {
    public static /* synthetic */ void ᛲᛲᛸᲈ(Object obj, Object obj2, Object obj3, Throwable th) {
        StringBuilder sb = new StringBuilder();
        sb.append(obj);
        sb.append(obj2);
        sb.append(obj3);
        throw new IllegalStateException(sb.toString(), th);
    }

    public static /* synthetic */ void ᛲᛴᲁᛷ(Object obj) {
        throw new IllegalStateException(obj.toString());
    }

    public static /* synthetic */ void ᛲᲀᛳᛶ(Object obj, String str) throws FileNotFoundException {
        throw new FileNotFoundException(str + obj);
    }

    public static /* synthetic */ void ᛳᲈᲁᛲ(Object obj, String str) {
        throw new IllegalStateException((str + obj).toString());
    }

    public static /* synthetic */ void ᛴᛱᛲᛵ(Object obj, Object obj2) {
        throw new ᛲᛲᛴᛱ("can not map a " + obj + ((Object) " to ") + obj2);
    }

    public static /* synthetic */ void ᛵᛷᛶ(Object obj, String str) throws IOException {
        throw new IOException(str + obj);
    }

    public static /* synthetic */ void ᛵᲇᛴᲇ(Object obj, String str) {
        throw new IllegalStateException(str + obj);
    }

    public static /* synthetic */ void ᛶᛱᛳᛸ(Object obj, String str) {
        throw new IllegalStateException((str + obj).toString());
    }

    public static /* synthetic */ void ᛶᛲᲁᲀ(String str, Object obj, Throwable th) {
        throw new RuntimeException(str + obj, th);
    }

    public static /* synthetic */ void ᛷᲈᛸᲀ(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3);
    }

    public static /* synthetic */ void ᛸᛲᛵᲁ(int i, String str) {
        throw new IllegalStateException((str + i).toString());
    }

    public static /* synthetic */ void ᛸᛳᛱᛷ(Object obj, String str, Object obj2) {
        throw new IllegalStateException(str + obj + obj2);
    }

    public static /* synthetic */ void ᛸᛳᛶᲁ(Object obj, String str, Object obj2) {
        throw new IllegalArgumentException(str + obj + obj2);
    }

    public static /* synthetic */ void ᛸᛴᲈᛳ(Object obj, String str, Object obj2) {
        throw new IllegalArgumentException((str + obj + obj2).toString());
    }

    public static /* synthetic */ void ᲀᛵᛵᲁ(String str) throws IOException {
        throw new IOException(str);
    }

    public static /* synthetic */ void ᲁᛱᲇᛳ() {
        throw new NoSuchElementException();
    }

    public static /* synthetic */ void ᲁᛵᲀᛵ(String str) {
        throw new NoSuchElementException(str);
    }

    public static /* synthetic */ void ᲁᲈᛳᛸ(String str, Object obj, Object obj2, Object obj3, Object obj4) {
        throw new IllegalArgumentException((str + obj + obj2 + obj3 + obj4).toString());
    }

    public static /* synthetic */ void ᲁᲈᲁᛶ(Object obj, String str) {
        throw new IllegalArgumentException(str + obj);
    }

    public static /* synthetic */ void ᲇᛸᛵᛶ(Object obj) {
        throw new IllegalStateException(obj.toString());
    }

    public static /* synthetic */ void ᲇᲈᛱᛵ(Object obj, Object obj2) {
        throw new IllegalStateException(("network interceptor " + obj + obj2).toString());
    }

    public static /* synthetic */ void ᲇᲈᛷᲈ(Object obj, String str) {
        throw new IllegalArgumentException(str + obj);
    }

    public static /* synthetic */ void ᲈᛴᛱᲇ(Object obj, String str) {
        throw new IllegalStateException(str + obj);
    }

    public static /* synthetic */ void ᲈᛵᲇᛶ() {
        throw new ᲀᛸᛳᲀ();
    }

    public static /* synthetic */ void ᲈᛶᛱᛳ() {
        throw new IllegalArgumentException();
    }

    @Override // yyds.ᲇᛸᲀᛸ
    public final Object get() {
        boolean z = false;
        if (Build.VERSION.SDK_INT == 34) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ALPHA_8);
            Bitmap bitmapCopy = bitmapCreateBitmap.copy(Bitmap.Config.HARDWARE, false);
            bitmapCreateBitmap.recycle();
            z = bitmapCopy == null;
            if (Log.isLoggable("GainmapWorkaroundCalc", 2)) {
                Log.v("GainmapWorkaroundCalc", "calculateNeedsGainmapDecodeWorkaround=" + z);
            }
            if (bitmapCopy != null) {
                bitmapCopy.recycle();
            }
        }
        return Boolean.valueOf(z);
    }

    @Override // yyds.ᛳᛵᲇᛳ
    public final double ᛶᛴᛵᲁ(double d) {
        return d;
    }

    @Override // yyds.ᛲᛸᛸᛸ
    public final float ᲇᛲᛲᛳ(float f) {
        return (float) Math.sin((float) ((((double) f) * 3.141592653589793d) / 2.0d));
    }
}
