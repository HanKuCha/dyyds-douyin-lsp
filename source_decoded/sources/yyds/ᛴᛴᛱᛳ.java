package yyds;

import android.view.View;
import com.android.NativeUtil;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛴᛴᛱᛳ implements Runnable {
    public final /* synthetic */ View ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    static {
        NativeUtil.classesInit0(51);
    }

    public /* synthetic */ ᛴᛴᛱᛳ(View view, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = view;
    }

    @Override // java.lang.Runnable
    public final native void run();
}
