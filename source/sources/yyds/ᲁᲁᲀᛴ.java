package yyds;

import com.android.NativeUtil;
import io.github.libxposed.api.XposedInterface;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class ᲁᲁᲀᛴ extends ᛳᛲᛴᲀ {
    public static final ᲁᲁᲀᛴ ᛲᛲᛸᲈ;

    static {
        NativeUtil.classesInit0(178);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1213526374354944L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1213543554224128L);
        ᛲᛲᛸᲈ = new ᲁᲁᲀᛴ();
    }

    public static void ᲀᲈᛳᲁ(Method method, Object obj, ArrayList arrayList) {
        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
        XposedInterface.Invoker type = ᛴᲁᲀᛱ.ᛲᛴᲁᛷ().getInvoker(method).setType(XposedInterface.Invoker.Type.ORIGIN);
        Object[] array = arrayList.toArray(new Object[0]);
        type.invoke(obj, Arrays.copyOf(array, array.length));
    }

    @Override // yyds.ᛳᛲᛴᲀ
    public final native void ᛴᛱᛲᛵ();
}
