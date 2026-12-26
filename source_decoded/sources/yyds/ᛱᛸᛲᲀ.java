package yyds;

import android.content.ClipboardManager;
import android.content.Context;
import com.android.NativeUtil;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛸᛲᲀ extends ᛳᛲᛴᲀ {
    public static final ᛱᛸᛲᲀ ᛲᛲᛸᲈ;

    public static native ᲇᲀᛶᛲ ᛶᲈᛸ(Context context, ClipboardManager clipboardManager);

    public static native void ᲀᲈᛳᲁ(Context context);

    @Override // yyds.ᛳᛲᛴᲀ
    public final native void ᛴᛱᛲᛵ();

    static {
        NativeUtil.classesInit0(265);
        ᛲᛲᛸᲈ = new ᛱᛸᛲᲀ();
    }
}
