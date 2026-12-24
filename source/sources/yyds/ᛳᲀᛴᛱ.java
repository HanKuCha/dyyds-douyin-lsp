package yyds;

import com.android.NativeUtil;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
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

    public ᛳᲀᛴᛱ(Field field, ArrayList arrayList, Method method, Method method2, Method method3, Method method4, Method method5) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1312314917130240L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1312375046672384L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1312452356083712L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1312516780593152L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1312568320200704L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1312615564840960L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1312705759154176L);
        this.ᛶᛴᛵᲁ = field;
        this.ᲈᛵᲇᛶ = arrayList;
        this.ᲇᛲᛲᛳ = method;
        this.ᛸᛲᛵᲁ = method2;
        this.ᲇᛸᛵᛶ = method3;
        this.ᛴᛱᛲᛵ = method4;
        this.ᛲᛲᛸᲈ = method5;
    }

    public final native boolean equals(Object obj);

    public final native int hashCode();

    public final native String toString();
}
