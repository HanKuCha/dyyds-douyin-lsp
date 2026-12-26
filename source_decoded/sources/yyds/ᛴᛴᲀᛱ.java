package yyds;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.ViewGroup;
import android.widget.TextView;
import com.android.NativeUtil;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛴᲀᛱ extends ᛳᛲᛴᲀ {
    public static final ᛴᛴᲀᛱ ᛲᛲᛸᲈ;
    public static final ᲀᛳᲈᲈ ᲁᲈᲁᛶ;

    public static native ColorStateList ᛶᲈᛸ(Context context);

    public static native TextView ᲀᲈᛳᲁ(ViewGroup viewGroup);

    @Override // yyds.ᛳᛲᛴᲀ
    public final native void ᛴᛱᛲᛵ();

    static {
        NativeUtil.classesInit0(1);
        ᛲᛲᛸᲈ = new ᛴᛴᲀᛱ();
        ᲁᲈᲁᛶ = ᲈᲀᛳᛷ.ᲈᛶᛱᛳ(3, new ᛶᲇᲁᲇ((byte) 8));
    }
}
