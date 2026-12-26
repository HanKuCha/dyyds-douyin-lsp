package yyds;

import android.widget.FrameLayout;
import android.widget.TextView;
import com.android.NativeUtil;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛴᲁᲁ {
    public final FrameLayout ᛶᛴᛵᲁ;
    public final TextView ᲈᛵᲇᛶ;
    public String ᲇᛲᛲᛳ = "";
    public Object ᛸᛲᛵᲁ = null;

    static {
        NativeUtil.classesInit0(171);
    }

    public final native boolean equals(Object obj);

    public final native int hashCode();

    public final native String toString();

    public ᛲᛴᲁᲁ(FrameLayout frameLayout, TextView textView) {
        this.ᛶᛴᛵᲁ = frameLayout;
        this.ᲈᛵᲇᛶ = textView;
    }
}
