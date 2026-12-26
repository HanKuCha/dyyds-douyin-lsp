package yyds;

import com.android.NativeUtil;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᲀᛴᛱ {
    public final Method ᛲᛲᛸᲈ;
    public final Method ᛴᛱᛲᛵ;
    public final Field ᛶᛴᛵᲁ;
    public final Method ᛸᛲᛵᲁ;
    public final Method ᲇᛲᛲᛳ;
    public final Method ᲇᛸᛵᛶ;
    public final ArrayList ᲈᛵᲇᛶ;

    static {
        NativeUtil.classesInit0(144);
    }

    public final native boolean equals(Object obj);

    public final native int hashCode();

    public final native String toString();

    public ᛳᲀᛴᛱ(Field field, ArrayList arrayList, Method method, Method method2, Method method3, Method method4, Method method5) {
        this.ᛶᛴᛵᲁ = field;
        this.ᲈᛵᲇᛶ = arrayList;
        this.ᲇᛲᛲᛳ = method;
        this.ᛸᛲᛵᲁ = method2;
        this.ᲇᛸᛵᛶ = method3;
        this.ᛴᛱᛲᛵ = method4;
        this.ᛲᛲᛸᲈ = method5;
    }
}
