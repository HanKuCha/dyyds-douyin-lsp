package yyds;

import com.android.NativeUtil;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛷᛱᲇ {
    public final Method ᛶᛴᛵᲁ;
    public final ᛳᛵᛴ ᲇᛲᛲᛳ;
    public final Object ᲈᛵᲇᛶ;

    static {
        NativeUtil.classesInit0(78);
    }

    public final native boolean equals(Object obj);

    public final native int hashCode();

    public final native String toString();

    public ᛴᛷᛱᲇ(Method method, Object obj, ᛳᛵᛴ r5) {
        this.ᛶᛴᛵᲁ = method;
        this.ᲈᛵᲇᛶ = obj;
        this.ᲇᛲᛲᛳ = r5;
    }
}
