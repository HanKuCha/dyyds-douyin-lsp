package yyds;

import com.android.NativeUtil;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛷᛳᲀ {
    public final ArrayList ᛶᛴᛵᲁ;
    public final ArrayList ᛸᛲᛵᲁ;
    public final ArrayList ᲇᛲᛲᛳ;
    public final ArrayList ᲈᛵᲇᛶ;

    static {
        NativeUtil.classesInit0(0);
    }

    public final native boolean equals(Object obj);

    public final native int hashCode();

    public final native String toString();

    public ᛲᛷᛳᲀ(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4) {
        this.ᛶᛴᛵᲁ = arrayList;
        this.ᲈᛵᲇᛶ = arrayList2;
        this.ᲇᛲᛲᛳ = arrayList3;
        this.ᛸᛲᛵᲁ = arrayList4;
    }
}
