package yyds;

import com.android.NativeUtil;
import io.github.libxposed.api.XposedInterface;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᲁᲀᛴ extends ᛳᛲᛴᲀ {
    public static final ᲁᲁᲀᛴ ᛲᛲᛸᲈ;

    public static void ᲀᲈᛳᲁ(Method method, Object obj, ArrayList arrayList) {
        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
        XposedInterface.Invoker type = ᛴᲁᲀᛱ.ᛲᛴᲁᛷ().getInvoker(method).setType(XposedInterface.Invoker.Type.ORIGIN);
        Object[] array = arrayList.toArray(new Object[0]);
        type.invoke(obj, Arrays.copyOf(array, array.length));
    }

    @Override // yyds.ᛳᛲᛴᲀ
    public final native void ᛴᛱᛲᛵ();

    static {
        NativeUtil.classesInit0(178);
        ᛲᛲᛸᲈ = new ᲁᲁᲀᛴ();
    }
}
