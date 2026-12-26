package yyds;

import com.android.NativeUtil;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᲈ {
    public final Object ᛶᛴᛵᲁ;
    public final Object ᲇᛲᛲᛳ;
    public final Field ᲈᛵᲇᛶ;

    static {
        NativeUtil.classesInit0(204);
    }

    public ᛳᲈ(Object obj, Field field, Object obj2) {
        this.ᛶᛴᛵᲁ = obj;
        this.ᲈᛵᲇᛶ = field;
        this.ᲇᛲᛲᛳ = obj2;
    }

    public final native boolean equals(Object obj);

    public final native int hashCode();

    public final native String toString();
}
