package yyds;

import android.view.ViewGroup;
import com.android.NativeUtil;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛲᛸᛵᛷ implements Runnable {
    public final /* synthetic */ ᛷᲈᛳᛸ ᛲᛲᛸᲈ;
    public final /* synthetic */ ViewGroup ᛴᛱᛲᛵ;
    public final /* synthetic */ long ᛸᛳᛱᛷ;
    public final /* synthetic */ int ᲀᛵᛵᲁ;
    public final /* synthetic */ ᛴᲇᲁᛳ ᲁᲈᲁᛶ;

    static {
        NativeUtil.classesInit0(87);
    }

    public /* synthetic */ ᛲᛸᛵᛷ(ViewGroup viewGroup, ᛷᲈᛳᛸ r2, ᛴᲇᲁᛳ r3, long j, int i) {
        this.ᛴᛱᛲᛵ = viewGroup;
        this.ᛲᛲᛸᲈ = r2;
        this.ᲁᲈᲁᛶ = r3;
        this.ᛸᛳᛱᛷ = j;
        this.ᲀᛵᛵᲁ = i;
    }

    @Override // java.lang.Runnable
    public final native void run();
}
