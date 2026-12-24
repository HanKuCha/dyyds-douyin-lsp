package yyds;

import android.view.ViewGroup;
import android.widget.ImageView;
import com.android.NativeUtil;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class ᛸᲀᲇᲁ extends ᛳᛲᛴᲀ {
    public static final ᛸᲀᲇᲁ ᛲᛲᛸᲈ;
    public static final Map ᛷᲈᛸᲀ;
    public static final ConcurrentHashMap.KeySetView ᛸᛳᛱᛷ;
    public static final ConcurrentHashMap.KeySetView ᲀᛵᛵᲁ;
    public static volatile boolean ᲁᲈᛳᛸ;
    public static final ConcurrentHashMap.KeySetView ᲁᲈᲁᛶ;

    static {
        NativeUtil.classesInit0(102);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-962970867208192L);
        ᛲᛲᛸᲈ = new ᛸᲀᲇᲁ();
        ᲁᲈᲁᛶ = ConcurrentHashMap.newKeySet();
        ᛸᛳᛱᛷ = ConcurrentHashMap.newKeySet();
        ᲀᛵᛵᲁ = ConcurrentHashMap.newKeySet();
        ᛷᲈᛸᲀ = ᲁᛲᲀᛸ.ᛴᛱᛲᛵ();
    }

    public static native ᲈᛸᛷᛲ ᛳᛱᲈᛳ(ViewGroup viewGroup, ᛶᛲᛷ r1, boolean z);

    public static native void ᛳᲁᲇ(ᲇᲈᲁᲈ r0);

    public static native boolean ᛴᛸᲁᛷ(ᲇᲈᲁᲈ r0);

    public static native ᛷᛱᛱᛵ ᛵᛱᛲᛴ(ViewGroup viewGroup);

    public static native void ᛵᛸᛵᛴ(ViewGroup viewGroup, ArrayList arrayList);

    public static native void ᛶᛱᛸᛲ(ᛷᛱᛱᛵ r0);

    public static native boolean ᛶᛲᲈᲈ(ImageView imageView);

    public static native boolean ᛶᛵ(ImageView imageView);

    public static native int ᛶᛷᛷᛶ(ImageView imageView);

    public static native void ᛶᲈᛸ(ViewGroup viewGroup, ᲇᲈᲁᲈ r1);

    public static native void ᛷᲀᛴᛱ(ViewGroup viewGroup, ᛶᛲᛷ r1);

    public static native ᲇᲈᲁᲈ ᛸᛲᲁᲀ(Object obj);

    public static native void ᲀᛱᛶ(ImageView imageView, ᛷᛱᛱᛵ r1, ᛱᛱᲀᲁ r2);

    public static native void ᲀᲈᛳᲁ(ViewGroup viewGroup, ᛶᛲᛷ r1, boolean z);

    public static native void ᲁᛱᲀᲈ(ViewGroup viewGroup, ArrayList arrayList);

    public static native void ᲁᛳᛵᲀ(Class cls, ᲇᲈᲁᲈ r1, String str, String str2);

    public static native void ᲇᛱᲈᛵ(Iterable iterable, String str, String str2, boolean z);

    @Override // yyds.ᛳᛲᛴᲀ
    public final native void ᛴᛱᛲᛵ();
}
