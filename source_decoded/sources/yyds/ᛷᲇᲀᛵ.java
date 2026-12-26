package yyds;

import com.android.NativeUtil;
import java.util.List;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᲇᲀᛵ {
    public final List ᛶᛴᛵᲁ;
    public final boolean ᲇᛲᛲᛳ;
    public final boolean ᲈᛵᲇᛶ;

    static {
        NativeUtil.classesInit0(32);
    }

    public final native boolean equals(Object obj);

    public final native int hashCode();

    public final native String toString();

    public ᛷᲇᲀᛵ(List list, boolean z, boolean z2) {
        this.ᛶᛴᛵᲁ = list;
        this.ᲈᛵᲇᛶ = z;
        this.ᲇᛲᛲᛳ = z2;
    }
}
