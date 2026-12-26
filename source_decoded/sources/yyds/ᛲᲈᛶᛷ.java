package yyds;

import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import com.android.NativeUtil;
import java.util.Map;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᲈᛶᛷ extends ᛳᛲᛴᲀ {
    public static final ᛲᲈᛶᛷ ᛲᛲᛸᲈ;
    public static volatile boolean ᛸᛳᛱᛷ;
    public static final Map ᲁᲈᲁᛶ;

    static {
        NativeUtil.classesInit0(12);
        ᛲᛲᛸᲈ = new ᛲᲈᛶᛷ();
        ᲁᲈᲁᛶ = ᲁᛲᲀᛸ.ᛴᛱᛲᛵ();
    }

    public static native void ᛶᲈᛸ(ViewGroup viewGroup, Drawable drawable);

    public static native void ᲀᲈᛳᲁ(ViewGroup viewGroup);

    @Override // yyds.ᛳᛲᛴᲀ
    public final native void ᛴᛱᛲᛵ();
}
