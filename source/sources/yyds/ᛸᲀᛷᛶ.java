package yyds;

import com.android.NativeUtil;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class ᛸᲀᛷᛶ {
    public final Field ᛶᛴᛵᲁ;
    public final Method ᲇᛲᛲᛳ;
    public final Field ᲈᛵᲇᛶ;

    static {
        NativeUtil.classesInit0(104);
    }

    public ᛸᲀᛷᛶ(Field field, Field field2, Method method) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1262106749440000L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1262149699112960L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1262201238720512L);
        this.ᛶᛴᛵᲁ = field;
        this.ᲈᛵᲇᛶ = field2;
        this.ᲇᛲᛲᛳ = method;
    }

    public final native boolean equals(Object obj);

    public final native int hashCode();

    public final native String toString();
}
