package yyds;

import android.content.Context;
import android.view.View;
import com.android.NativeUtil;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class ᛸᛳᛱᛸ extends ᛳᛲᛴᲀ {
    public static final ᛸᛳᛱᛸ ᛲᛲᛸᲈ;
    public static final List ᛷᲈᛸᲀ;
    public static final Map ᛸᛳᛱᛷ;
    public static final Map ᲀᛵᛵᲁ;
    public static volatile WeakReference ᲁᲈᛳᛸ;
    public static volatile boolean ᲁᲈᲁᛶ;

    static {
        NativeUtil.classesInit0(241);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1135727336755200L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1136109588844544L);
        ᛲᛲᛸᲈ = new ᛸᛳᛱᛸ();
        ᛸᛳᛱᛷ = ᲁᛲᲀᛸ.ᛴᛱᛲᛵ();
        ᲀᛵᛵᲁ = ᲁᛲᲀᛸ.ᛴᛱᛲᛵ();
        ᛷᲈᛸᲀ = Collections.synchronizedList(new ArrayList());
    }

    public static native boolean ᛵᛱᛲᛴ(View view, View view2);

    public static native void ᛵᛸᛵᛴ(Object obj, LinkedHashSet linkedHashSet);

    public static native void ᛶᛲᲈᲈ(Object obj);

    public static native int ᛶᛵ(View view, View view2);

    public static native void ᛶᲈᛸ(View view, AbstractCollection abstractCollection);

    public static native boolean ᛷᲀᛴᛱ(View view);

    public static native void ᲀᲈᛳᲁ(View view);

    public static native Object ᲁᛱᲀᲈ(Class cls);

    public static native void ᲇᛱᲈᛵ(View view);

    @Override // yyds.ᛳᛲᛴᲀ
    public final native void ᛴᛱᛲᛵ();

    public final native void ᲁᛳᛵᲀ(Context context, File file);
}
