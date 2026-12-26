package yyds;

import com.android.NativeUtil;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᲇᛳᛳ extends ᛳᛲᛴᲀ {
    public static final ᛴᲇᛳᛳ ᛲᛲᛸᲈ;
    public static final ᛷᲀᛲᛶ ᛶᛲᲁᲀ;
    public static final ᛷᲀᛲᛶ ᛷᲈᛸᲀ;
    public static final Set ᛸᛳᛱᛷ;
    public static final AtomicBoolean ᲀᛵᛵᲁ;
    public static final ᛷᲀᛲᛶ ᲁᲈᛳᛸ;
    public static final Set ᲁᲈᲁᛶ;

    static {
        NativeUtil.classesInit0(226);
        ᛲᛲᛸᲈ = new ᛴᲇᛳᛳ();
        ᲁᲈᲁᛶ = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
        ᛸᛳᛱᛷ = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
        ᲀᛵᛵᲁ = new AtomicBoolean(false);
        ᛷᲈᛸᲀ = new ᛷᲀᛲᛶ(new ᲁᛲᛷᲁ((byte) 4));
        ᲁᲈᛳᛸ = new ᛷᲀᛲᛶ(new ᲁᛲᛷᲁ((byte) 5));
        ᛶᛲᲁᲀ = new ᛷᲀᛲᛶ(new ᲁᛲᛷᲁ((byte) 6));
    }

    public static native void ᲀᲈᛳᲁ(List list, ᲁᛷᲁᛳ r1, ᲁᛷᲁᛳ r2, ClassLoader classLoader, String str);

    @Override // yyds.ᛳᛲᛴᲀ
    public final native void ᛴᛱᛲᛵ();
}
