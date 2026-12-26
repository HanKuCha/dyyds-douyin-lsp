package yyds;

import com.android.NativeUtil;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛲᲇᛸ {
    public final Method ᛶᛴᛵᲁ;
    public final Method ᲇᛲᛲᛳ;
    public final Method ᲈᛵᲇᛶ;

    static {
        NativeUtil.classesInit0(156);
    }

    public final native boolean equals(Object obj);

    public final native int hashCode();

    public final native String toString();

    public ᛳᛲᲇᛸ(Method method, Method method2, Method method3) {
        this.ᛶᛴᛵᲁ = method;
        this.ᲈᛵᲇᛶ = method2;
        this.ᲇᛲᛲᛳ = method3;
    }
}
