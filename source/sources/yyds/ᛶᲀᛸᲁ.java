package yyds;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.android.NativeUtil;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class ᛶᲀᛸᲁ extends ᛳᛲᛴᲀ {
    public static long ᛱᛸᛷᛸ;
    public static final ᛶᲀᛸᲁ ᛲᛲᛸᲈ;
    public static WeakReference ᛲᛴᲁᛷ;
    public static int ᛲᲀᛳᛶ;
    public static Method ᛲᲁᛷᛶ;
    public static Field ᛳᛱᲈᛳ;
    public static Method ᛳᲁᲇ;
    public static long ᛳᲈᲁᛲ;
    public static ᲇᲁᛶᛷ ᛴᛸᲁᛷ;
    public static Boolean ᛵᛱᛲᛴ;
    public static WeakReference ᛵᛷᛶ;
    public static String ᛵᛸᛵᛴ;
    public static long ᛵᲇᛴᲇ;
    public static ᛲᲇᛱᛶ ᛶᛱᛳᛸ;
    public static Method ᛶᛱᛸᛲ;
    public static final WeakHashMap ᛶᛲᲁᲀ;
    public static long ᛶᛲᲈᲈ;
    public static ᲇᛳᛱᲀ ᛶᛵ;
    public static Method ᛶᛷᛷᛶ;
    public static String ᛶᲈᛸ;
    public static List ᛷᲀᛴᛱ;
    public static Field ᛷᲀᛸᛶ;
    public static Field ᛷᲇᛲᛷ;
    public static final WeakHashMap ᛷᲈᛸᲀ;
    public static final ᲈᛳᲈᛳ ᛸᛲᛱᲀ;
    public static Method ᛸᛲᲁᲀ;
    public static final ArrayList ᛸᛳᛱᛷ;
    public static final LinkedHashSet ᛸᛳᛶᲁ;
    public static long ᛸᛴᲈᛳ;
    public static final ᲈᛳᲈᛳ ᛸᲀᲇᛲ;
    public static Method ᛸᲁᲈᲀ;
    public static Method ᲀᛱᛶ;
    public static final WeakHashMap ᲀᛵᛵᲁ;
    public static Method ᲀᛷᛲᲈ;
    public static String ᲀᲈᛳᲁ;
    public static int ᲁᛱᲀᲈ;
    public static WeakReference ᲁᛱᲇᛳ;
    public static WeakReference ᲁᛳᛵᲀ;
    public static boolean ᲁᛵᛵᛶ;
    public static boolean ᲁᛵᲀᛵ;
    public static final WeakHashMap ᲁᲈᛳᛸ;
    public static final Handler ᲁᲈᲁᛶ;
    public static ᛸᛱᲀᛲ ᲇᛱᲈᛵ;
    public static Field ᲇᛳᛸᛱ;
    public static long ᲇᛵᲀᛷ;
    public static int ᲇᲀᛴᛸ;
    public static WeakReference ᲇᲈᛱᛵ;
    public static ᛱᛵᛸᛷ ᲇᲈᛷᲈ;
    public static ᛲᲇᛱᛶ ᲈᛴᛱᲇ;
    public static Method ᲈᛴᛸᲀ;
    public static int ᲈᛶᛱᛳ;

    static {
        NativeUtil.classesInit0(273);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-995827367022592L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-996097949962240L);
        ᛲᛲᛸᲈ = new ᛶᲀᛸᲁ();
        ᲁᲈᲁᛶ = new Handler(Looper.getMainLooper());
        ᛸᛳᛱᛷ = new ArrayList();
        ᲀᛵᛵᲁ = new WeakHashMap();
        ᛷᲈᛸᲀ = new WeakHashMap();
        ᲁᲈᛳᛸ = new WeakHashMap();
        ᛶᛲᲁᲀ = new WeakHashMap();
        ᲁᛱᲇᛳ = new WeakReference(null);
        ᛲᛴᲁᛷ = new WeakReference(null);
        ᲇᲈᛱᛵ = new WeakReference(null);
        ᛵᛷᛶ = new WeakReference(null);
        ᛸᛳᛶᲁ = new LinkedHashSet();
        ᲈᛶᛱᛳ = -1;
        ᲁᛱᲀᲈ = -1;
        ᛷᲀᛴᛱ = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
        ᲁᛳᛵᲀ = new WeakReference(null);
        ᛸᛲᛱᲀ = new ᲈᛳᲈᛳ((byte) 2);
        ᛸᲀᲇᛲ = new ᲈᛳᲈᛳ((byte) 3);
    }

    public static native ᛱᛱᛵᛵ ᛲᲁᛷᛶ(Object obj);

    public static native Field ᛳᛱᲈᛳ(ᛱᲀᛳᲀ r0, String str);

    public static native boolean ᛳᲁᲇ(ViewGroup viewGroup);

    public static native ImageView ᛴᛸᲁᛷ(ViewGroup viewGroup);

    public static native ViewParent ᛵᛱᛲᛴ(ViewGroup viewGroup);

    public static native void ᛵᛸᛵᛴ(String str);

    public static native ᛶᛷᛳᲀ ᛶᛱᛸᛲ(Object obj, boolean z);

    public static native ᲁᲇᲁᛷ ᛶᛲᲈᲈ(View view);

    public static native ViewGroup ᛶᛵ(Object obj);

    public static native ᛱᛵᛸᛷ ᛶᛷᛷᛶ(ViewGroup viewGroup);

    public static native void ᛶᲈᛸ(ᛶᛷᛳᲀ r0);

    public static final native void ᛷᲀᛴᛱ(LinkedHashSet linkedHashSet, Class cls);

    public static native Method ᛷᲀᛸᛶ(ᲁᛷᲁᛳ r0, String str);

    public static native void ᛷᲇᛲᛷ(ᲈᛲᲈᛸ r0);

    public static /* synthetic */ void ᛸᛲᛱᲀ(ᛶᲀᛸᲁ r1, ᲈᛲᲈᛸ r2, int i) {
        boolean z = (i & 1) == 0;
        if ((i & 2) != 0) {
            r2 = ᲈᛲᲈᛸ.ᛴᛱᛲᛵ;
        }
        r1.getClass();
        ᲈᛴᛸᲀ(z, r2);
    }

    public static native ᛲᛵᛸᛸ ᛸᛲᲁᲀ(Object obj);

    public static native void ᛸᲀᲇᛲ(Object obj, boolean z);

    public static native void ᲀᛱᛶ();

    public static native void ᲀᛷᛲᲈ(ᛱᛱᛵᛵ r0, String str);

    public static native String ᲀᲈᛳᲁ(Object obj);

    public static native Method ᲁᛱᲀᲈ(ViewParent viewParent);

    public static native LinearLayout ᲁᛳᛵᲀ(ViewGroup viewGroup);

    public static native void ᲇᛱᲈᛵ(String str);

    public static native void ᲇᛳᛸᛱ();

    public static native void ᲈᛴᛸᲀ(boolean z, ᲈᛲᲈᛸ r1);

    @Override // yyds.ᛳᛲᛴᲀ
    public final native void ᛴᛱᛲᛵ();

    public final native void ᛸᲁᲈᲀ(ᛱᛱᛵᛵ r1, ᲁᲇᲁᛷ r2);

    public final native void ᲇᛴᲈᲈ(Object obj, Object obj2);
}
