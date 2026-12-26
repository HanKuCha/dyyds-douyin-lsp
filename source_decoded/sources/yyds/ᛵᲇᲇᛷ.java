package yyds;

import com.android.NativeUtil;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᲇᲇᛷ extends ᛷᛵᲈᛱ {
    public final ᛷᛲᲁᛶ ᛲᛲᛸᲈ;
    public final LinkedHashSet ᛴᛱᛲᛵ;

    static {
        NativeUtil.classesInit0(5);
    }

    @Override // yyds.ᛶᛷᛷᛶ, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof String) {
            return super.contains((String) obj);
        }
        return false;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final native Iterator iterator();

    @Override // yyds.ᛶᛷᛷᛶ
    public final native int ᛶᛴᛵᲁ();

    public ᛵᲇᲇᛷ(LinkedHashSet linkedHashSet, ᛷᛲᲁᛶ r4) {
        this.ᛴᛱᛲᛵ = linkedHashSet;
        this.ᛲᛲᛸᲈ = r4;
    }
}
