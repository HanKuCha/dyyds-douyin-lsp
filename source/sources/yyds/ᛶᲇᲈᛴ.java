package yyds;

import com.android.NativeUtil;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class ᛶᲇᲈᛴ extends ᛳᛲᛴᲀ {
    public static final AtomicBoolean ᛱᛸᛷᛸ;
    public static final ᛶᲇᲈᛴ ᛲᛲᛸᲈ;
    public static final AtomicBoolean ᛲᛴᲁᛷ;
    public static final ConcurrentHashMap.KeySetView ᛲᲀᛳᛶ;
    public static final ConcurrentHashMap ᛳᲈᲁᛲ;
    public static final ᛷᲀᛲᛶ ᛵᛱᛲᛴ;
    public static final AtomicBoolean ᛵᛷᛶ;
    public static final AtomicBoolean ᛵᛸᛵᛴ;
    public static final WeakHashMap ᛵᲇᛴᲇ;
    public static final ThreadLocal ᛶᛱᛳᛸ;
    public static final AtomicBoolean ᛶᛲᲁᲀ;
    public static final AtomicBoolean ᛶᲈᛸ;
    public static final ThreadLocal ᛷᲀᛴᛱ;
    public static double ᛷᲈᛸᲀ;
    public static final Object ᛸᛳᛱᛷ;
    public static final WeakHashMap ᛸᛳᛶᲁ;
    public static final Object ᛸᛴᲈᛳ;
    public static long ᲀᛵᛵᲁ;
    public static final AtomicBoolean ᲀᲈᛳᲁ;
    public static final AtomicBoolean ᲁᛱᲀᲈ;
    public static final AtomicBoolean ᲁᛱᲇᛳ;
    public static final AtomicBoolean ᲁᛵᛵᛶ;
    public static final Object ᲁᛵᲀᛵ;
    public static final ThreadLocal ᲁᲈᛳᛸ;
    public static final WeakHashMap ᲁᲈᲁᛶ;
    public static final AtomicBoolean ᲇᛵᲀᛷ;
    public static final AtomicBoolean ᲇᲀᛴᛸ;
    public static final AtomicBoolean ᲇᲈᛱᛵ;
    public static final AtomicReference ᲇᲈᛷᲈ;
    public static final ᛷᲀᛲᛶ ᲈᛴᛱᲇ;
    public static final ConcurrentHashMap.KeySetView ᲈᛶᛱᛳ;

    static {
        NativeUtil.classesInit0(107);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1093864290521088L);
        ᛲᛲᛸᲈ = new ᛶᲇᲈᛴ();
        ᲁᲈᲁᛶ = new WeakHashMap();
        ᛸᛳᛱᛷ = new Object();
        ᛷᲈᛸᲀ = ThreadLocalRandom.current().nextDouble(360.0d);
        ᲁᲈᛳᛸ = ThreadLocal.withInitial(new ᛵᲈᛱᛸ((byte) 0));
        ᛶᛲᲁᲀ = new AtomicBoolean(false);
        ᲁᛱᲇᛳ = new AtomicBoolean(false);
        ᛲᛴᲁᛷ = new AtomicBoolean(false);
        ᲇᲈᛱᛵ = new AtomicBoolean(false);
        ᛵᛷᛶ = new AtomicBoolean(false);
        ᛸᛳᛶᲁ = new WeakHashMap();
        ᲁᛵᲀᛵ = new Object();
        ᲈᛶᛱᛳ = ConcurrentHashMap.newKeySet();
        ᛵᲇᛴᲇ = new WeakHashMap();
        ᛸᛴᲈᛳ = new Object();
        ᲈᛴᛱᲇ = new ᛷᲀᛲᛶ(new ᛶᲇᲁᲇ((byte) 29));
        ᛶᛱᛳᛸ = ThreadLocal.withInitial(new ᛵᲈᛱᛸ((byte) 1));
        ᲇᲈᛷᲈ = new AtomicReference();
        ᛳᲈᲁᛲ = new ConcurrentHashMap();
        ᛲᲀᛳᛶ = ConcurrentHashMap.newKeySet();
        ᲁᛵᛵᛶ = new AtomicBoolean(false);
        ᲇᲀᛴᛸ = new AtomicBoolean(false);
        ᛱᛸᛷᛸ = new AtomicBoolean(false);
        ᲇᛵᲀᛷ = new AtomicBoolean(false);
        ᲀᲈᛳᲁ = new AtomicBoolean(false);
        ᛶᲈᛸ = new AtomicBoolean(false);
        ᛵᛸᛵᛴ = new AtomicBoolean(false);
        ᲁᛱᲀᲈ = new AtomicBoolean(false);
        ᛷᲀᛴᛱ = ThreadLocal.withInitial(new ᛵᲈᛱᛸ((byte) 2));
        ᛵᛱᛲᛴ = new ᛷᲀᛲᛶ(new ᛸᛴᛴᲁ((byte) 0));
    }

    public static native void ᛳᛱᲈᛳ(String str, Throwable th);

    public static native Object ᛴᛸᲁᛷ(Object obj, Class cls);

    public static native Object ᛵᛱᛲᛴ(int i, Object obj);

    public static native boolean ᛵᛸᛵᛴ(Object obj);

    public static native Object ᛶᛱᛸᛲ(int i, Object obj);

    public static native boolean ᛶᛲᲈᲈ(Object obj, ᛳᛵᛴ r1);

    public static native Method ᛶᛵ(Object obj);

    public static native boolean ᛶᛷᛷᛶ(Object obj);

    public static native ᛶᛱᛸᲇ ᛶᲈᛸ(Class cls);

    public static native ᲈᲈᛱᛱ ᛷᲀᛴᛱ(Class cls);

    public static native boolean ᛷᲀᛸᛶ(int i, Object obj);

    public static native Object ᛷᲇᛲᛷ(Object obj, ᲀᛸᲁᛱ r1);

    public static native boolean ᛸᛲᲁᲀ(Object obj);

    public static native void ᲀᛱᛶ();

    public static native ᛶᛱᛸᲇ ᲀᲈᛳᲁ(Class cls);

    public static native ᛳᛵᛴ ᲁᛱᲀᲈ(Object obj);

    public static native Object ᲁᛳᛵᲀ(Object obj);

    public static native Object ᲇᛱᲈᛵ(Object obj, ᛳᛵᛴ r1);

    public final native void ᛳᲁᲇ(Method method);

    @Override // yyds.ᛳᛲᛴᲀ
    public final native void ᛴᛱᛲᛵ();

    public final native ᛶᲀᲇᲁ ᲇᛳᛸᛱ(Class cls, ArrayList arrayList);
}
