package yyds;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.android.NativeUtil;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public final class ᛵᲈᲁᛴ extends ᛳᛲᛴᲀ {
    public static final ᛵᲈᲁᛴ ᛲᛲᛸᲈ;
    public static final ConcurrentHashMap.KeySetView ᛲᛴᲁᛷ;
    public static final Handler ᛲᲀᛳᛶ;
    public static final ConcurrentHashMap.KeySetView ᛳᲈᲁᛲ;
    public static final Map ᛵᛷᛶ;
    public static final Map ᛵᲇᛴᲇ;
    public static final Map ᛶᛱᛳᛸ;
    public static final ConcurrentHashMap.KeySetView ᛶᛲᲁᲀ;
    public static final ConcurrentHashMap.KeySetView ᛷᲈᛸᲀ;
    public static final ConcurrentHashMap.KeySetView ᛸᛳᛱᛷ;
    public static final Map ᛸᛳᛶᲁ;
    public static final Map ᛸᛴᲈᛳ;
    public static final ConcurrentHashMap.KeySetView ᲀᛵᛵᲁ;
    public static final ConcurrentHashMap.KeySetView ᲁᛱᲇᛳ;
    public static volatile boolean ᲁᛵᛵᛶ;
    public static final Map ᲁᛵᲀᛵ;
    public static final ConcurrentHashMap.KeySetView ᲁᲈᛳᛸ;
    public static final ConcurrentHashMap.KeySetView ᲁᲈᲁᛶ;
    public static final ᛷᲀᛲᛶ ᲇᲀᛴᛸ;
    public static final Map ᲇᲈᛱᛵ;
    public static final AtomicLong ᲇᲈᛷᲈ;
    public static final Map ᲈᛴᛱᲇ;
    public static final Map ᲈᛶᛱᛳ;

    static {
        NativeUtil.classesInit0(157);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1209063903334400L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1209334486274048L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1209592184311808L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1209854177316864L);
        ᛲᛲᛸᲈ = new ᛵᲈᲁᛴ();
        ᲁᲈᲁᛶ = ConcurrentHashMap.newKeySet();
        ᛸᛳᛱᛷ = ConcurrentHashMap.newKeySet();
        ᲀᛵᛵᲁ = ConcurrentHashMap.newKeySet();
        ᛷᲈᛸᲀ = ConcurrentHashMap.newKeySet();
        ᲁᲈᛳᛸ = ConcurrentHashMap.newKeySet();
        ᛶᛲᲁᲀ = ConcurrentHashMap.newKeySet();
        ᲁᛱᲇᛳ = ConcurrentHashMap.newKeySet();
        ᛲᛴᲁᛷ = ConcurrentHashMap.newKeySet();
        ᲇᲈᛱᛵ = ᲁᛲᲀᛸ.ᛴᛱᛲᛵ();
        ᛵᛷᛶ = ᲁᛲᲀᛸ.ᛴᛱᛲᛵ();
        ᛸᛳᛶᲁ = ᲁᛲᲀᛸ.ᛴᛱᛲᛵ();
        ᲁᛵᲀᛵ = ᲁᛲᲀᛸ.ᛴᛱᛲᛵ();
        ᲈᛶᛱᛳ = ᲁᛲᲀᛸ.ᛴᛱᛲᛵ();
        ᛵᲇᛴᲇ = ᲁᛲᲀᛸ.ᛴᛱᛲᛵ();
        ᛸᛴᲈᛳ = ᲁᛲᲀᛸ.ᛴᛱᛲᛵ();
        ᲈᛴᛱᲇ = ᲁᛲᲀᛸ.ᛴᛱᛲᛵ();
        ᛶᛱᛳᛸ = ᲁᛲᲀᛸ.ᛴᛱᛲᛵ();
        ᲇᲈᛷᲈ = new AtomicLong();
        ᛳᲈᲁᛲ = ConcurrentHashMap.newKeySet();
        ᛲᲀᛳᛶ = new Handler(Looper.getMainLooper());
        ᲇᲀᛴᛸ = new ᛷᲀᛲᛶ(new ᛸᛴᛴᲁ((byte) 6));
    }

    public static native ᛸᛶᲀᛷ ᛱᲀᛲᲀ(View view, boolean z);

    public static native void ᛲᛲᛱᲀ(View view, ᛵᛷᛱᛵ r1);

    public static native boolean ᛲᲁᛷᛶ(Float f);

    public static native void ᛳᛱᲈᛳ(Class cls, ᲀᛱᛷᛸ r1, String str, String str2);

    public static native void ᛳᛵᲀᛶ(View view, float f, boolean z);

    public static native View ᛳᲁᲇ(ViewGroup viewGroup);

    public static native Method ᛴᛸᲁᛷ(Class cls, ᲀᛸᲁᛱ r1);

    public static native void ᛵᛱᛲᛴ(ᛵᛷᛱᛵ r0);

    public static native void ᛵᛵᛴ(ᛵᛷᛱᛵ r0, boolean z, boolean z2, boolean z3, boolean z4);

    public static native void ᛵᛸᛵᛴ(ᛵᛷᛱᛵ r0, boolean z);

    public static native ImageView ᛶᛱᛸᛲ(ViewGroup viewGroup, ᲀᛸᲁᛱ r1);

    public static native ᛵᛷᛱᛵ ᛶᛲᲈᲈ(ViewGroup viewGroup, View view, ᲀᛱᛷᛸ r2);

    public static final native ImageView ᛶᛷᛷᛶ(ᛶᲀᛳᛲ r0, ViewGroup viewGroup);

    public static native void ᛶᲈᛸ(ViewGroup viewGroup, ᛵᛷᛱᛵ r1);

    public static native Class ᛷᲀᛴᛱ(Class cls);

    public static native boolean ᛷᲇᛲᛷ(View view, ImageView imageView);

    public static native Integer ᛸᛲᛱᲀ(View view, boolean z);

    public static native ᛵᛷᛱᛵ ᛸᛲᲁᲀ(View view);

    public static native ᲀᛱᛷᛸ ᛸᲀᲇᛲ(Object obj);

    public static native void ᛸᲁᲈᲀ(ᛵᛷᛱᛵ r0);

    public static native void ᲀᛱᛶ(Iterable iterable, String str, String str2, boolean z);

    public static native void ᲀᛷᛲᲈ(ᛵᛷᛱᛵ r0, String str);

    public static native ImageView ᲁᛱᲀᲈ(Object obj, Class cls);

    public static native ᲇᲀᛶᛲ ᲁᛳᛵᲀ(View view, ᲀᛱᛷᛸ r1);

    public static native void ᲇᛱᲈᛵ(ViewGroup viewGroup);

    public static native boolean ᲇᛳᛸᛱ(ᲀᛱᛷᛸ r0);

    public static native void ᲈᛴᛸᲀ(ViewGroup viewGroup, ᛵᛳᛸᲇ r1);

    @Override // yyds.ᛳᛲᛴᲀ
    public final native void ᛴᛱᛲᛵ();

    public final native ᛵᛷᛱᛵ ᛶᛵ(ImageView imageView);

    public final native boolean ᛶᛵᛵᛷ(ViewGroup viewGroup, ᲀᛱᛷᛸ r2, boolean z);

    public final native void ᛷᲀᛸᛶ(View view, ᲀᛱᛷᛸ r2);

    public final native void ᲀᲈᛳᲁ(ViewGroup viewGroup, ᲀᛱᛷᛸ r2, boolean z, boolean z2);

    public final native void ᲇᛴᲈᲈ(ViewGroup viewGroup, ᲀᛱᛷᛸ r2, ᛵᛳᛸᲇ r3);
}
