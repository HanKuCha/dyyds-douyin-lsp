package yyds;

import android.view.ViewGroup;
import com.android.NativeUtil;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛱᛲᲀᛷ implements Runnable {
    public final /* synthetic */ ViewGroup ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ ᛵᛳᛸᲇ ᛸᛳᛱᛷ;
    public final /* synthetic */ ᲀᛱᛷᛸ ᲁᲈᲁᛶ;

    static {
        NativeUtil.classesInit0(290);
    }

    public /* synthetic */ ᛱᛲᲀᛷ(ViewGroup viewGroup, ᲀᛱᛷᛸ r2, ᛵᛳᛸᲇ r3, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = viewGroup;
        this.ᲁᲈᲁᛶ = r2;
        this.ᛸᛳᛱᛷ = r3;
    }

    @Override // java.lang.Runnable
    public final native void run();
}
