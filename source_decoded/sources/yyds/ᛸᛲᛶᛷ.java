package yyds;

import android.view.View;
import com.android.NativeUtil;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛸᛲᛶᛷ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ Object ᛸᛳᛱᛷ;
    public final /* synthetic */ Object ᲀᛵᛵᲁ;
    public final /* synthetic */ Object ᲁᲈᲁᛶ;

    static {
        NativeUtil.classesInit0(121);
    }

    public /* synthetic */ ᛸᛲᛶᛷ(WeakReference weakReference, View view, WeakReference weakReference2, WeakReference weakReference3) {
        this.ᛴᛱᛲᛵ = (byte) 1;
        this.ᛲᛲᛸᲈ = weakReference;
        this.ᲁᲈᲁᛶ = view;
        this.ᛸᛳᛱᛷ = weakReference2;
        this.ᲀᛵᛵᲁ = weakReference3;
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final native Object ᛴᛱᛲᛵ(Object obj, Object obj2);

    public /* synthetic */ ᛸᛲᛶᛷ(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛸᛳᛱᛷ = obj;
        this.ᲁᲈᲁᛶ = obj2;
        this.ᛲᛲᛸᲈ = obj3;
        this.ᲀᛵᛵᲁ = obj4;
    }
}
