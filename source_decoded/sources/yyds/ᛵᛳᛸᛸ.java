package yyds;

import android.app.Activity;
import com.android.NativeUtil;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛵᛳᛸᛸ implements Runnable {
    public final /* synthetic */ Activity ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ Boolean ᛸᛳᛱᛷ;
    public final /* synthetic */ int ᲁᲈᲁᛶ;

    static {
        NativeUtil.classesInit0(189);
    }

    public /* synthetic */ ᛵᛳᛸᛸ(Activity activity, int i, Boolean bool, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = activity;
        this.ᲁᲈᲁᛶ = i;
        this.ᛸᛳᛱᛷ = bool;
    }

    @Override // java.lang.Runnable
    public final native void run();
}
