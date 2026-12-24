package yyds;

import com.android.NativeUtil;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ᲈᛷᛵᲁ {
    public boolean ᛲᛲᛸᲈ;
    public String ᛴᛱᛲᛵ;
    public final String ᛶᛴᛵᲁ;
    public WeakReference ᛸᛲᛵᲁ;
    public boolean ᛸᛳᛱᛷ;
    public ᲁᲇᛵᛳ ᲁᲈᲁᛶ;
    public boolean ᲇᛲᛲᛳ;
    public Boolean ᲇᛸᛵᛶ;
    public final List ᲈᛵᲇᛶ;

    static {
        NativeUtil.classesInit0(285);
    }

    public ᲈᛷᛵᲁ(String str) {
        List listSynchronizedList = Collections.synchronizedList(new ArrayList());
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1097557962395648L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1097454883180544L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1097519307689984L);
        this.ᛶᛴᛵᲁ = str;
        this.ᲈᛵᲇᛶ = listSynchronizedList;
        this.ᲇᛲᛲᛳ = false;
        this.ᛸᛲᛵᲁ = null;
        this.ᲇᛸᛵᛶ = null;
        this.ᛴᛱᛲᛵ = null;
        this.ᛲᛲᛸᲈ = false;
        this.ᲁᲈᲁᛶ = null;
        this.ᛸᛳᛱᛷ = false;
    }

    public final native boolean equals(Object obj);

    public final native int hashCode();

    public final native String toString();
}
