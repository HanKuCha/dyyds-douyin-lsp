package yyds;

import android.os.Handler;
import android.os.Looper;
import com.android.NativeUtil;
import java.lang.reflect.Method;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public final class ᲈᛶᛱᲈ {
    public static volatile Object ᛴᛱᛲᛵ;
    public static final ᲈᛶᛱᲈ ᛶᛴᛵᲁ;
    public static final Object ᛸᛲᛵᲁ;
    public static final ExecutorService ᲇᛲᛲᛳ;
    public static volatile Class ᲇᛸᛵᛶ;
    public static final Handler ᲈᛵᲇᛶ;

    static {
        NativeUtil.classesInit0(282);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-721786978701312L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-721975957262336L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-722173525757952L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-722349619417088L);
        ᛶᛴᛵᲁ = new ᲈᛶᛱᲈ();
        ᲈᛵᲇᛶ = new Handler(Looper.getMainLooper());
        ᲇᛲᛲᛳ = Executors.newSingleThreadExecutor(new ᲇᛴᛵᛷ((byte) 3));
        ᛸᛲᛵᲁ = new Object();
    }

    public static native Object ᛶᛴᛵᲁ(Class cls);

    public static native String ᲇᛲᛲᛳ(Object obj, String str, String str2);

    public static native ᛸᛱᛵ ᲈᛵᲇᛶ(Method method, String str);
}
