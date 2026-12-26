package yyds;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import com.android.NativeUtil;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛱᲁᛴ extends ᛳᛲᛴᲀ {
    public static final ᛵᛱᲁᛴ ᛲᛲᛸᲈ;
    public static volatile boolean ᛷᲈᛸᲀ;
    public static final Handler ᛸᛳᛱᛷ;
    public static volatile boolean ᲀᛵᛵᲁ;
    public static final Map ᲁᲈᲁᛶ;

    static {
        NativeUtil.classesInit0(280);
        ᛲᛲᛸᲈ = new ᛵᛱᲁᛴ();
        ᲁᲈᲁᛶ = ᲁᛲᲀᛸ.ᛴᛱᛲᛵ();
        ᛸᛳᛱᛷ = new Handler(Looper.getMainLooper());
    }

    public static native void ᛳᲁᲇ(ViewGroup viewGroup, ᲈᛷᛵᲁ r1);

    public static native String ᛴᛸᲁᛷ(ViewGroup viewGroup, ᲈᛷᛵᲁ r1);

    public static native View ᛵᛱᛲᛴ(ViewGroup viewGroup, String str);

    public static final native void ᛵᛸᛵᛴ(ViewGroup viewGroup, ArrayList arrayList);

    public static native void ᛶᛱᛸᛲ(ViewGroup viewGroup, Drawable drawable);

    public static native void ᛶᛵ(ViewGroup viewGroup);

    public static native void ᛶᲈᛸ(ViewGroup viewGroup, ᲈᛷᛵᲁ r1);

    public static native void ᛷᲀᛴᛱ(ᲈᛷᛵᲁ r0);

    public static native void ᲀᲈᛳᲁ(ᲈᛷᛵᲁ r0, View view);

    public static native void ᲁᛱᲀᲈ(ViewGroup viewGroup, ᲈᛷᛵᲁ r1);

    public static native void ᲁᛳᛵᲀ(ViewGroup viewGroup);

    public static native void ᲇᛱᲈᛵ(ViewGroup viewGroup);

    @Override // yyds.ᛳᛲᛴᲀ
    public final native void ᛴᛱᛲᛵ();

    public final native void ᛶᛲᲈᲈ();
}
