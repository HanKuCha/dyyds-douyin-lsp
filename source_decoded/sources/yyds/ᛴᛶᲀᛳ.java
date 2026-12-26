package yyds;

import android.app.Activity;
import com.android.NativeUtil;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛴᛶᲀᛳ implements Runnable {
    public final /* synthetic */ Activity ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ ᲇᛶᛱ ᲁᲈᲁᛶ;

    static {
        NativeUtil.classesInit0(237);
    }

    public /* synthetic */ ᛴᛶᲀᛳ(Activity activity, ᲇᛶᛱ r2, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = activity;
        this.ᲁᲈᲁᛶ = r2;
    }

    @Override // java.lang.Runnable
    public final native void run();
}
