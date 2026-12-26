package yyds;

import android.graphics.Bitmap;
import com.android.NativeUtil;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᲇᲁᛳ {
    public final String ᛶᛴᛵᲁ;
    public final Bitmap ᲈᛵᲇᛶ;

    static {
        NativeUtil.classesInit0(183);
    }

    public final native boolean equals(Object obj);

    public final native int hashCode();

    public final native String toString();

    public ᛴᲇᲁᛳ(Bitmap bitmap, String str) {
        this.ᛶᛴᛵᲁ = str;
        this.ᲈᛵᲇᛶ = bitmap;
    }
}
