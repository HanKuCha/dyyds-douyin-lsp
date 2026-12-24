package yyds;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.android.NativeUtil;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class ᛵᛷ extends ᛳᛲᛴᲀ {
    public static final ᛵᛷ ᛲᛲᛸᲈ;
    public static volatile Method ᛶᛲᲁᲀ;
    public static final WeakHashMap ᛷᲈᛸᲀ;
    public static final WeakHashMap ᛸᛳᛱᛷ;
    public static final WeakHashMap ᲀᛵᛵᲁ;
    public static volatile Method ᲁᛱᲇᛳ;
    public static final ThreadLocal ᲁᲈᛳᛸ;
    public static final WeakHashMap ᲁᲈᲁᛶ;

    static {
        NativeUtil.classesInit0(8);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1228094903422976L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1228352601460736L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1228713378713600L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1229048386162688L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1229409163415552L);
        ᛲᛲᛸᲈ = new ᛵᛷ();
        ᲁᲈᲁᛶ = new WeakHashMap();
        ᛸᛳᛱᛷ = new WeakHashMap();
        ᲀᛵᛵᲁ = new WeakHashMap();
        ᛷᲈᛸᲀ = new WeakHashMap();
        ᲁᲈᛳᛸ = new ThreadLocal();
    }

    public static native ᲇᛶᛱ ᛳᛱᲈᛳ(Activity activity);

    public static native void ᛳᲁᲇ(ᲇᛶᛱ r0);

    public static native Boolean ᛴᛸᲁᛷ(Object obj);

    public static native Aweme ᛵᛱᛲᛴ(Object obj, int i, Set set);

    public static native ᛲᛴᲁᲁ ᛵᛸᛵᛴ(ᲇᛶᛱ r0, FrameLayout frameLayout);

    public static native void ᛶᛱᛸᛲ(ᲇᛶᛱ r0, ᛲᛴᲁᲁ r1);

    public static native TextView ᛶᛲᲈᲈ(Activity activity);

    public static native void ᛶᛵ(Activity activity, ᲇᛶᛱ r1, boolean z);

    public static native void ᛶᛷᛷᛶ(ᲇᛶᛱ r0);

    public static native void ᛶᲈᛸ(Activity activity, TextView textView, int i, Boolean bool);

    public static native View ᛷᲀᛴᛱ(Activity activity);

    public static native void ᛷᲀᛸᛶ(ᲇᛶᛱ r0);

    public static native int ᛸᛲᲁᲀ(Activity activity, int i, int i2);

    public static native void ᲀᛱᛶ(ᲇᛶᛱ r0, boolean z);

    public static native void ᲀᲈᛳᲁ(ᲇᛶᛱ r0);

    public static native int ᲁᛱᲀᲈ(Context context, int i);

    public static native List ᲁᛳᛵᲀ(Object obj);

    public static native String ᲇᛱᲈᛵ(Object obj);

    public static native void ᲇᛳᛸᛱ(Activity activity, int i, Boolean bool);

    @Override // yyds.ᛳᛲᛴᲀ
    public final native void ᛴᛱᛲᛵ();
}
