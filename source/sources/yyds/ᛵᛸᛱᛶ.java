package yyds;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.NativeUtil;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class ᛵᛸᛱᛶ extends ᛳᛲᛴᲀ {
    public static final ᛵᛸᛱᛶ ᛲᛲᛸᲈ;
    public static volatile Method ᛲᛴᲁᛷ;
    public static volatile Field ᛵᛷᛶ;
    public static volatile int ᛶᛲᲁᲀ;
    public static final Map ᛷᲈᛸᲀ;
    public static final ᛵᛶᛱᛱ ᛸᛳᛱᛷ;
    public static final ThreadLocal ᛸᛳᛶᲁ;
    public static final Map ᲀᛵᛵᲁ;
    public static volatile Method ᲁᛱᲇᛳ;
    public static final Map ᲁᲈᛳᛸ;
    public static final Set ᲁᲈᲁᛶ;
    public static volatile Method ᲇᲈᛱᛵ;

    static {
        NativeUtil.classesInit0(196);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-987907447328768L);
        ᛲᛲᛸᲈ = new ᛵᛸᛱᛶ();
        ᲁᲈᲁᛶ = ᛱᛲᛷᲀ.ᲁᛵᛵᛶ(50, 100, 150, 200);
        ᛸᛳᛱᛷ = new ᛵᛶᛱᛱ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-988066361118720L));
        ᲀᛵᛵᲁ = ᲁᛲᲀᛸ.ᛴᛱᛲᛵ();
        ᛷᲈᛸᲀ = ᲁᛲᲀᛸ.ᛴᛱᛲᛵ();
        ᲁᲈᛳᛸ = ᲁᛲᲀᛸ.ᛴᛱᛲᛵ();
        ᛶᛲᲁᲀ = Integer.MIN_VALUE;
        ᛸᛳᛶᲁ = ThreadLocal.withInitial(new ᛵᲈᛱᛸ((byte) 3));
    }

    public static final native void ᛵᛱᛲᛴ(LinkedHashMap linkedHashMap, View view);

    public static native void ᛵᛸᛵᛴ(LinearLayout linearLayout, LinearLayout linearLayout2);

    public static native void ᛶᛲᲈᲈ(ᲇᛲᲁᲀ r0);

    public static native ViewGroup.LayoutParams ᛶᲈᛸ(ViewGroup.LayoutParams layoutParams);

    public static native Integer ᛷᲀᛴᛱ();

    public static native void ᲀᲈᛳᲁ(View view, Object obj, int i);

    public static native TextView ᲁᛱᲀᲈ(TextView textView, String str);

    public static native void ᲁᛳᛵᲀ(Object obj, View view, ᛵᲇᲇᛳ r2);

    public static native void ᲇᛱᲈᛵ(Object obj, boolean z);

    @Override // yyds.ᛳᛲᛴᲀ
    public final native void ᛴᛱᛲᛵ();
}
