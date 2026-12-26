package yyds;

import android.app.Activity;
import com.android.NativeUtil;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛷᛲᛴ implements Runnable {
    public final /* synthetic */ Activity ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    static {
        NativeUtil.classesInit0(114);
    }

    public /* synthetic */ ᛷᛲᛴ(Activity activity, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = activity;
    }

    @Override // java.lang.Runnable
    public final native void run();
}
