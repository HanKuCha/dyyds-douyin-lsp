package yyds;

import android.os.Handler;
import android.os.Looper;
import com.android.NativeUtil;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class ᛲᛷᲇᛸ extends ᛳᛲᛴᲀ {
    public static final ᛲᛷᲇᛸ ᛲᛲᛸᲈ;
    public static volatile Method ᛷᲈᛸᲀ;
    public static final WeakHashMap ᛸᛳᛱᛷ;
    public static final ThreadLocal ᲀᛵᛵᲁ;
    public static volatile ᛳᲀᲁᛳ ᲁᲈᛳᛸ;
    public static final Handler ᲁᲈᲁᛶ;

    static {
        NativeUtil.classesInit0(289);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1217782686945280L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1217877176225792L);
        ᛲᛲᛸᲈ = new ᛲᛷᲇᛸ();
        ᲁᲈᲁᛶ = new Handler(Looper.getMainLooper());
        ᛸᛳᛱᛷ = new WeakHashMap();
        ᲀᛵᛵᲁ = new ThreadLocal();
    }

    public static native boolean ᛵᛸᛵᛴ(Object obj);

    public static native void ᛶᲈᛸ(Object obj, Method method, ArrayList arrayList, int i);

    public static native int ᲀᲈᛳᲁ(Object obj);

    public static native boolean ᲁᛱᲀᲈ(ArrayList arrayList);

    @Override // yyds.ᛳᛲᛴᲀ
    public final native void ᛴᛱᛲᛵ();
}
