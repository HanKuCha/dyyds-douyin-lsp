package yyds;

import android.app.Activity;
import com.android.NativeUtil;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ᛳᛱᲁᲀ extends ᛳᛲᛴᲀ {
    public static final ᛳᛱᲁᲀ ᛲᛲᛸᲈ;
    public static Method ᛸᛳᛱᛷ;
    public static Method ᲀᛵᛵᲁ;
    public static Method ᲁᲈᲁᛶ;

    static {
        NativeUtil.classesInit0(11);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1053053511274496L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1053109345849344L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1053324094214144L);
        ᛲᛲᛸᲈ = new ᛳᛱᲁᲀ();
    }

    public static native ArrayList ᛵᛱᛲᛴ(List list, ArrayList arrayList);

    public static native String ᛵᛸᛵᛴ(Object obj);

    public static final native boolean ᛶᲈᛸ(Method method, String str, Object[] objArr);

    public static native void ᛷᲀᛴᛱ(Activity activity, Object obj);

    public static native List ᲁᛱᲀᲈ(Object obj);

    public static native Object ᲇᛱᲈᛵ(Object obj, String str, Object... objArr);

    @Override // yyds.ᛳᛲᛴᲀ
    public final native void ᛴᛱᛲᛵ();

    public final native Object ᛶᛲᲈᲈ(Object obj);

    public final native ArrayList ᲀᲈᛳᲁ(List list);
}
