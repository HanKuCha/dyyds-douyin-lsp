package yyds;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.util.LruCache;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.android.NativeUtil;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class ᲁᛷᛸᲀ extends ᛳᛲᛴᲀ {
    public static final ᲁᛷᛸᲀ ᛲᛲᛸᲈ;
    public static final ConcurrentHashMap ᛲᛴᲁᛷ;
    public static volatile Field ᛲᲀᛳᛶ;
    public static volatile ᛸᲀᛷᛶ ᛳᲈᲁᛲ;
    public static final LruCache ᛵᛷᛶ;
    public static final ThreadLocal ᛵᲇᛴᲇ;
    public static volatile Method ᛶᛱᛳᛸ;
    public static final Map ᛶᛲᲁᲀ;
    public static final Map ᛷᲈᛸᲀ;
    public static final Map ᛸᛳᛱᛷ;
    public static final ᛵᛳᲀᲈ ᛸᛳᛶᲁ;
    public static final ThreadLocal ᛸᛴᲈᛳ;
    public static final Map ᲀᛵᛵᲁ;
    public static final ConcurrentHashMap.KeySetView ᲁᛱᲇᛳ;
    public static volatile Field ᲁᛵᛵᛶ;
    public static final ᛲᛳᲇᛷ ᲁᛵᲀᛵ;
    public static final Map ᲁᲈᛳᛸ;
    public static final Map ᲁᲈᲁᛶ;
    public static volatile boolean ᲇᲀᛴᛸ;
    public static final ConcurrentHashMap.KeySetView ᲇᲈᛱᛵ;
    public static volatile Method ᲇᲈᛷᲈ;
    public static volatile Method ᲈᛴᛱᲇ;
    public static final Handler ᲈᛶᛱᛳ;

    static {
        NativeUtil.classesInit0(27);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-974361120477184L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-974545804070912L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-974726192697344L);
        ᛲᛲᛸᲈ = new ᲁᛷᛸᲀ();
        ᲁᲈᲁᛶ = ᲁᛲᲀᛸ.ᛴᛱᛲᛵ();
        ᛸᛳᛱᛷ = ᲁᛲᲀᛸ.ᛴᛱᛲᛵ();
        ᲀᛵᛵᲁ = ᲁᛲᲀᛸ.ᛴᛱᛲᛵ();
        ᛷᲈᛸᲀ = ᲁᛲᲀᛸ.ᛴᛱᛲᛵ();
        ᲁᲈᛳᛸ = ᲁᛲᲀᛸ.ᛴᛱᛲᛵ();
        ᛶᛲᲁᲀ = ᲁᛲᲀᛸ.ᛴᛱᛲᛵ();
        ᲁᛱᲇᛳ = ConcurrentHashMap.newKeySet();
        ᛲᛴᲁᛷ = new ConcurrentHashMap();
        ᲇᲈᛱᛵ = ConcurrentHashMap.newKeySet();
        ᛵᛷᛶ = new LruCache(128);
        ᛸᛳᛶᲁ = new ᛵᛳᲀᲈ();
        ᲁᛵᲀᛵ = new ᛲᛳᲇᛷ();
        ᲈᛶᛱᛳ = new Handler(Looper.getMainLooper());
        ᛵᲇᛴᲇ = new ThreadLocal();
        ᛸᛴᲈᛳ = new ThreadLocal();
        Collections.synchronizedMap(new WeakHashMap());
    }

    public static native void ᛱᲀᛲᲀ(ImageView imageView, int i);

    public static native List ᛲᛲᛱᲀ(Object obj);

    public static native void ᛲᲁᛷᛶ(Object obj, String str, String str2);

    public static native boolean ᛳᛱᲈᛳ(int i);

    public static native void ᛳᛵᲀᛶ(ᛷᲈᛳᛸ r0, ImageView imageView, Drawable drawable, long j);

    public static native ImageView ᛳᲁᲇ(Object obj);

    public static native int ᛴᛸᲁᛷ();

    public static final native ArrayList ᛵᛱᛲᛴ(Class cls);

    public static native ᛷᲈᛳᛸ ᛵᛵᛴ(Object obj);

    public static native void ᛵᛸᛵᛴ(ImageView imageView, boolean z);

    public static native boolean ᛶᛱᛸᛲ(Object obj, String str);

    public static native void ᛶᛲᲈᲈ(ᛷᲈᛳᛸ r0);

    public static native int ᛶᛵ(Bitmap bitmap);

    public static native Object ᛶᛵᛵᛷ(Object obj, String str);

    public static native void ᛶᛷᛷᛶ(Object obj, ᛸᲀᛷᛶ r1, Object obj2);

    public static native boolean ᛶᲈᛸ(ViewGroup viewGroup, ᛷᲈᛳᛸ r1, ᛴᲇᲁᛳ r2, long j, int i);

    public static native void ᛷᲀᛴᛱ(Object obj);

    public static native void ᛷᲀᛸᛶ(ᛷᲈᛳᛸ r0, ImageView imageView, ᛸᛴᛵᲈ r2, String str, long j, int i);

    public static native void ᛷᲇᛲᛷ(String str, ᛵᛲᛸᛶ r1, int i, int i2, ᛳᲈᲇᛶ r4);

    public static native void ᛸᛲᛱᲀ(ImageView imageView);

    public static native boolean ᛸᛲᲁᲀ(Object obj, Class cls, ᲀᛸᲁᛱ r2);

    public static final native void ᛸᲀᲇᛲ();

    public static native String ᛸᲁᲈᲀ(Object obj, List list);

    public static native boolean ᲀᛱᛶ(ᛷᲈᛳᛸ r0, ImageView imageView, String str, long j, ᛷᲈᛱᛶ r5);

    public static native ᛸᛴᛵᲈ ᲀᛷᛲᲈ(Object obj);

    public static native boolean ᲀᲈᛳᲁ(ᲁᛷᛸᲀ r0, Object obj, ᛷᲈᛳᛸ r2, ᛸᲀᛷᛶ r3, String str, Object obj2, Object obj3, int i);

    public static native ᛴᲇᲁᛳ ᲁᛱᲀᲈ(ViewGroup viewGroup, String str);

    public static native Bitmap ᲁᛳᛵᲀ(Bitmap bitmap, String str);

    public static native int ᲇᛱᲈᛵ();

    public static native void ᲇᛳᛸᛱ(ᛷᲈᛳᛸ r0, ImageView imageView, ᛸᛴᛵᲈ r2, String str, long j);

    public static native void ᲇᛴᲈᲈ(ᛷᲈᛳᛸ r0, ImageView imageView, String str, long j);

    public static native List ᲈᛴᛸᲀ();

    @Override // yyds.ᛳᛲᛴᲀ
    public final native void ᛴᛱᛲᛵ();
}
