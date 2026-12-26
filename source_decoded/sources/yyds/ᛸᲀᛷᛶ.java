package yyds;

import com.android.NativeUtil;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᲀᛷᛶ {
    public final Field ᛶᛴᛵᲁ;
    public final Method ᲇᛲᛲᛳ;
    public final Field ᲈᛵᲇᛶ;

    static {
        NativeUtil.classesInit0(104);
    }

    public final native boolean equals(Object obj);

    public final native int hashCode();

    public final native String toString();

    public ᛸᲀᛷᛶ(Field field, Field field2, Method method) {
        this.ᛶᛴᛵᲁ = field;
        this.ᲈᛵᲇᛶ = field2;
        this.ᲇᛲᛲᛳ = method;
    }
}
