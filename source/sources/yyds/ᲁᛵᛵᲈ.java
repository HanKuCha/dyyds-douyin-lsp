package yyds;

import com.android.NativeUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class ᲁᛵᛵᲈ extends ᛳᛲᛴᲀ {
    public static final ᲁᛵᛵᲈ ᛲᛲᛸᲈ;
    public static final ᛷᲀᛲᛶ ᛲᛴᲁᛷ;
    public static final ᛷᲀᛲᛶ ᛵᛷᛶ;
    public static final ᛷᲀᛲᛶ ᛵᲇᛴᲇ;
    public static final Map ᛶᛲᲁᲀ;
    public static final Set ᛷᲈᛸᲀ;
    public static final Set ᛸᛳᛱᛷ;
    public static final ᛷᲀᛲᛶ ᛸᛳᛶᲁ;
    public static final Set ᲀᛵᛵᲁ;
    public static final Map ᲁᛱᲇᛳ;
    public static final ᛷᲀᛲᛶ ᲁᛵᲀᛵ;
    public static final AtomicBoolean ᲁᲈᛳᛸ;
    public static final Set ᲁᲈᲁᛶ;
    public static final ᛷᲀᛲᛶ ᲇᲈᛱᛵ;
    public static final ᛷᲀᛲᛶ ᲈᛶᛱᛳ;

    static {
        NativeUtil.classesInit0(296);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1289534410592256L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1289611720003584L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1289830763335680L);
        ᛲᛲᛸᲈ = new ᲁᛵᛵᲈ();
        ᲁᲈᲁᛶ = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
        ᛸᛳᛱᛷ = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
        ᲀᛵᛵᲁ = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
        ᛷᲈᛸᲀ = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
        ᲁᲈᛳᛸ = new AtomicBoolean(false);
        ᛶᛲᲁᲀ = ᲁᛲᲀᛸ.ᛴᛱᛲᛵ();
        ᲁᛱᲇᛳ = ᲁᛲᲀᛸ.ᛴᛱᛲᛵ();
        ᛲᛴᲁᛷ = new ᛷᲀᛲᛶ(new ᛸᛴᛴᲁ((byte) 27));
        ᲇᲈᛱᛵ = new ᛷᲀᛲᛶ(new ᛸᛴᛴᲁ((byte) 28));
        ᛵᛷᛶ = new ᛷᲀᛲᛶ(new ᛸᛴᛴᲁ((byte) 29));
        ᛸᛳᛶᲁ = new ᛷᲀᛲᛶ(new ᲁᛲᛷᲁ((byte) 0));
        ᲁᛵᲀᛵ = new ᛷᲀᛲᛶ(new ᲁᛲᛷᲁ((byte) 1));
        ᲈᛶᛱᛳ = new ᛷᲀᛲᛶ(new ᲁᛲᛷᲁ((byte) 2));
        ᛵᲇᛴᲇ = new ᛷᲀᛲᛶ(new ᲁᛲᛷᲁ((byte) 3));
    }

    public static native List ᛲᲁᛷᛶ(Object obj);

    public static native boolean ᛳᛱᲈᛳ(String str);

    public static native ArrayList ᛵᛱᛲᛴ(JSONObject jSONObject);

    public static native void ᛵᛸᛵᛴ(JSONObject jSONObject, LinkedHashMap linkedHashMap, int i);

    public static final native void ᛶᛲᲈᲈ(ᛶᲀᛳᛲ r0, JSONObject jSONObject, int i);

    public static native ᛸᛴᛵᲈ ᛶᛷᛷᛶ(JSONObject jSONObject);

    public static native String ᛷᲀᛴᛱ(Object obj);

    public static native boolean ᛷᲀᛸᛶ(String str);

    public static native String ᛷᲇᛲᛷ(Object obj);

    public static native Object ᛸᛲᲁᲀ(Object obj, String str);

    public static final native void ᛸᲁᲈᲀ(ᲀᛴᛳᛷ r0, ᲀᛴᛳᛷ r1, JSONObject jSONObject, int i);

    public static native JSONObject ᲀᛱᛶ(Object obj);

    public static native ᛱᲁᛱᛸ ᲀᛷᛲᲈ(Object obj);

    public static native void ᲀᲈᛳᲁ(ArrayList arrayList, String str, Object obj);

    public static native void ᲁᛱᲀᲈ(JSONObject jSONObject, String str, ArrayList arrayList, int i);

    public static native String ᲁᛳᛵᲀ(Object obj);

    public static native String ᲇᛳᛸᛱ(String str);

    public final native void ᛳᲁᲇ(ClassLoader classLoader, ᲁᛷᲁᛳ r2, ᲁᛷᲁᛳ r3, String str);

    @Override // yyds.ᛳᛲᛴᲀ
    public final native void ᛴᛱᛲᛵ();

    public final native void ᛴᛸᲁᛷ(Class cls);

    public final native void ᛶᛱᛸᛲ(Class cls);

    public final native void ᛶᛵ(ClassLoader classLoader);

    public final native ᛶᛷᛶᛸ ᛶᲈᛸ(Object obj);

    public final native String ᲇᛱᲈᛵ(Object... objArr);
}
