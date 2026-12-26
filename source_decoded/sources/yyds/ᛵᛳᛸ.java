package yyds;

import android.widget.ImageView;
import com.android.NativeUtil;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛳᛸ {
    public final Object ᛶᛴᛵᲁ;
    public final ImageView ᲇᛲᛲᛳ;
    public final Object ᲈᛵᲇᛶ;

    static {
        NativeUtil.classesInit0(20);
    }

    public final native boolean equals(Object obj);

    public final native int hashCode();

    public final native String toString();

    public ᛵᛳᛸ(Object obj, Object obj2, ImageView imageView) {
        this.ᛶᛴᛵᲁ = obj;
        this.ᲈᛵᲇᛶ = obj2;
        this.ᲇᛲᛲᛳ = imageView;
    }
}
