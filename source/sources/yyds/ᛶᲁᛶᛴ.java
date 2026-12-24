package yyds;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.android.NativeUtil;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class ᛶᲁᛶᛴ extends ᛳᛲᛴᲀ {
    public static final ᛶᲁᛶᛴ ᛲᛲᛸᲈ;
    public static final ᛷᲀᛲᛶ ᛲᛴᲁᛷ;
    public static final Handler ᛶᛲᲁᲀ;
    public static final Map ᛷᲈᛸᲀ;
    public static final Set ᛸᛳᛱᛷ;
    public static final Map ᲀᛵᛵᲁ;
    public static final ᛷᲀᛲᛶ ᲁᛱᲇᛳ;
    public static final Set ᲁᲈᛳᛸ;
    public static final Map ᲁᲈᲁᛶ;

    static {
        NativeUtil.classesInit0(268);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1308599770419200L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1308758684209152L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1308810223816704L);
        ᛲᛲᛸᲈ = new ᛶᲁᛶᛴ();
        String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1308990612443136L);
        ᛵᛴᛶᛲ r1 = ᛵᛴᛶᛲ.ᛴᛱᛲᛵ;
        ᲇᲀᛶᛲ r2 = new ᲇᲀᛶᛲ(str, r1);
        ᲇᲀᛶᛲ r3 = new ᲇᲀᛶᛲ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1309304145055744L), r1);
        ᲇᲀᛶᛲ r4 = new ᲇᲀᛶᛲ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1309583317929984L), ᛵᛴᛶᛲ.ᛲᛲᛸᲈ);
        ᲇᲀᛶᛲ r5 = new ᲇᲀᛶᛲ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1309956980084736L), ᛵᛴᛶᛲ.ᲁᲈᲁᛶ);
        String str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1310343527141376L);
        ᛵᛴᛶᛲ r6 = ᛵᛴᛶᛲ.ᛸᛳᛱᛷ;
        ᲁᲈᲁᛶ = ᛲᲈᛴᛵ.ᲁᲈᛳᛸ(r2, r3, r4, r5, new ᲇᲀᛶᛲ(str2, r6), new ᲇᲀᛶᛲ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1310661354721280L), r6), new ᲇᲀᛶᛲ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1310987772235776L), ᛵᛴᛶᛲ.ᲀᛵᛵᲁ));
        ᛸᛳᛱᛷ = ᛱᛲᛷᲀ.ᲁᛵᛵᛶ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1311301304848384L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1311644902232064L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1311979909681152L));
        ᲀᛵᛵᲁ = ᲁᛲᲀᛸ.ᛴᛱᛲᛵ();
        ᛷᲈᛸᲀ = ᲁᛲᲀᛸ.ᛴᛱᛲᛵ();
        ᲁᲈᛳᛸ = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
        ᛶᛲᲁᲀ = new Handler(Looper.getMainLooper());
        ᲁᛱᲇᛳ = new ᛷᲀᛲᛶ(new ᛸᛴᛴᲁ((byte) 25));
        ᛲᛴᲁᛷ = new ᛷᲀᛲᛶ(new ᛸᛴᛴᲁ((byte) 26));
    }

    public static native void ᛵᛸᛵᛴ(List list, ᛴᲈᛵᛷ r1, ᛵᛴᛶᛲ r2, ClassLoader classLoader, String str);

    public static native void ᛶᲈᛸ(ClassLoader classLoader, String str);

    public static native void ᛷᲀᛴᛱ(ᛷᛲᲁᛶ r0);

    public static native View ᲀᲈᛳᲁ(Object obj);

    @Override // yyds.ᛳᛲᛴᲀ
    public final native void ᛴᛱᛲᛵ();

    public final native void ᲁᛱᲀᲈ();
}
