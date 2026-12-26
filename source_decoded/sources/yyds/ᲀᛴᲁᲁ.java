package yyds;

import android.view.ViewGroup;
import com.android.NativeUtil;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᲀᛴᲁᲁ implements Runnable {
    public final /* synthetic */ ViewGroup ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    static {
        NativeUtil.classesInit0(24);
    }

    public /* synthetic */ ᲀᛴᲁᲁ(ViewGroup viewGroup, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = viewGroup;
    }

    @Override // java.lang.Runnable
    public final native void run();
}
