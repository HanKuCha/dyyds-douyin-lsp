package yyds;

import com.android.NativeUtil;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes.dex */
public final class ᛵᲇᲇᛷ extends ᛷᛵᲈᛱ {
    public final ᛷᛲᲁᛶ ᛲᛲᛸᲈ;
    public final LinkedHashSet ᛴᛱᛲᛵ;

    static {
        NativeUtil.classesInit0(5);
    }

    public ᛵᲇᲇᛷ(LinkedHashSet linkedHashSet, ᛷᛲᲁᛶ r4) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1255969241174016L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1256012190846976L);
        this.ᛴᛱᛲᛵ = linkedHashSet;
        this.ᛲᛲᛸᲈ = r4;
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
}
