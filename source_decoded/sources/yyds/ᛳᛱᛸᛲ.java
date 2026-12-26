package yyds;

import com.android.NativeUtil;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛱᛸᛲ extends ᛳᛲᛴᲀ {
    public static final ᛳᛱᛸᛲ ᛲᛲᛸᲈ;
    public static volatile WeakReference ᛶᛲᲁᲀ;
    public static final ᛵᛶᛱᛱ ᛷᲈᛸᲀ;
    public static final ᛵᛶᛱᛱ ᛸᛳᛱᛷ;
    public static final ᛵᛶᛱᛱ ᲀᛵᛵᲁ;
    public static Method ᲁᛱᲇᛳ;
    public static final LinkedHashMap ᲁᲈᛳᛸ;
    public static final LinkedHashMap ᲁᲈᲁᛶ;

    static {
        NativeUtil.classesInit0(219);
        ᛲᛲᛸᲈ = new ᛳᛱᛸᛲ();
        ᲁᲈᲁᛶ = new LinkedHashMap();
        ᛸᛳᛱᛷ = new ᛵᛶᛱᛱ("tabTitle=([^,]+)");
        ᲀᛵᛵᲁ = new ᛵᛶᛱᛱ("tabId=([^,]+)");
        ᛷᲈᛸᲀ = new ᛵᛶᛱᛱ("tabType=([^,]+)");
        ᲁᲈᛳᛸ = new LinkedHashMap();
    }

    public static native void ᛵᛸᛵᛴ(ᛳᛱᛸᛲ r0, Object obj, LinkedHashMap linkedHashMap, String str);

    public static native Object ᛶᲈᛸ(Object obj, Method method);

    public static native Field ᛷᲀᛴᛱ(Field field);

    public static native void ᲀᲈᛳᲁ(Object obj, Field field, Field field2);

    public static native String ᲁᛱᲀᲈ(Field field, Object obj);

    @Override // yyds.ᛳᛲᛴᲀ
    public final native void ᛴᛱᛲᛵ();
}
