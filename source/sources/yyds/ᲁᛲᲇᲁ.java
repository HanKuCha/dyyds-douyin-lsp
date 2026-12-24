package yyds;

import android.view.View;
import com.android.NativeUtil;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class ᲁᛲᲇᲁ extends ᛳᛲᛴᲀ {
    public static final ᲁᛲᲇᲁ ᛲᛲᛸᲈ;
    public static final AtomicBoolean ᛷᲈᛸᲀ;
    public static final Set ᛸᛳᛱᛷ;
    public static final AtomicBoolean ᲀᛵᛵᲁ;
    public static final Set ᲁᲈᲁᛶ;

    static {
        NativeUtil.classesInit0(52);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1303952615804928L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1304081464823808L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1304128709464064L);
        ᛲᛲᛸᲈ = new ᲁᛲᲇᲁ();
        ᲁᲈᲁᛶ = Collections.newSetFromMap(new WeakHashMap());
        ᛸᛳᛱᛷ = Collections.newSetFromMap(new WeakHashMap());
        ᲀᛵᛵᲁ = new AtomicBoolean(false);
        ᛷᲈᛸᲀ = new AtomicBoolean(false);
    }

    public static native void ᛶᲈᛸ(View view, AtomicBoolean atomicBoolean, String str);

    public static native void ᲀᲈᛳᲁ(View view, Set set, ᛷᛲᲁᛶ r2, AtomicBoolean atomicBoolean, String str);

    @Override // yyds.ᛳᛲᛴᲀ
    public final native void ᛴᛱᛲᛵ();
}
