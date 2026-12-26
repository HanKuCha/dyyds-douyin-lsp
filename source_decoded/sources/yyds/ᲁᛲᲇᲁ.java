package yyds;

import android.view.View;
import com.android.NativeUtil;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛲᲇᲁ extends ᛳᛲᛴᲀ {
    public static final ᲁᛲᲇᲁ ᛲᛲᛸᲈ;
    public static final AtomicBoolean ᛷᲈᛸᲀ;
    public static final Set ᛸᛳᛱᛷ;
    public static final AtomicBoolean ᲀᛵᛵᲁ;
    public static final Set ᲁᲈᲁᛶ;

    public static native void ᛶᲈᛸ(View view, AtomicBoolean atomicBoolean, String str);

    public static native void ᲀᲈᛳᲁ(View view, Set set, ᛷᛲᲁᛶ r2, AtomicBoolean atomicBoolean, String str);

    @Override // yyds.ᛳᛲᛴᲀ
    public final native void ᛴᛱᛲᛵ();

    static {
        NativeUtil.classesInit0(52);
        ᛲᛲᛸᲈ = new ᲁᛲᲇᲁ();
        ᲁᲈᲁᛶ = Collections.newSetFromMap(new WeakHashMap());
        ᛸᛳᛱᛷ = Collections.newSetFromMap(new WeakHashMap());
        ᲀᛵᛵᲁ = new AtomicBoolean(false);
        ᛷᲈᛸᲀ = new AtomicBoolean(false);
    }
}
