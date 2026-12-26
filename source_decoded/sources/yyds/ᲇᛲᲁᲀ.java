package yyds;

import android.content.res.ColorStateList;
import com.android.NativeUtil;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛲᲁᲀ {
    public final ᛷᛲᲁᛶ ᛴᛱᛲᛵ;
    public final int ᛶᛴᛵᲁ;
    public final WeakReference ᛸᛲᛵᲁ;
    public final WeakReference ᲇᛲᛲᛳ;
    public final ColorStateList ᲇᛸᛵᛶ;
    public final WeakReference ᲈᛵᲇᛶ;

    static {
        NativeUtil.classesInit0(126);
    }

    public final native boolean equals(Object obj);

    public final native int hashCode();

    public final native String toString();

    public ᲇᛲᲁᲀ(int i, WeakReference weakReference, WeakReference weakReference2, WeakReference weakReference3, ColorStateList colorStateList, ᛷᛲᲁᛶ r8) {
        this.ᛶᛴᛵᲁ = i;
        this.ᲈᛵᲇᛶ = weakReference;
        this.ᲇᛲᛲᛳ = weakReference2;
        this.ᛸᛲᛵᲁ = weakReference3;
        this.ᲇᛸᛵᛶ = colorStateList;
        this.ᛴᛱᛲᛵ = r8;
    }
}
