package yyds;

import com.android.NativeUtil;
import com.ss.android.ugc.awemes.MainActivity;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᲁᲁᛲᛵ implements Runnable {
    public final /* synthetic */ int ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ Object ᲁᲈᲁᛶ;

    static {
        NativeUtil.classesInit0(192);
    }

    public /* synthetic */ ᲁᲁᛲᛵ(int i, MainActivity mainActivity) {
        this.ᛴᛱᛲᛵ = (byte) 1;
        this.ᛲᛲᛸᲈ = i;
        this.ᲁᲈᲁᛶ = mainActivity;
    }

    @Override // java.lang.Runnable
    public final native void run();

    public /* synthetic */ ᲁᲁᛲᛵ(Object obj, int i, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᲁᲈᲁᛶ = obj;
        this.ᛲᛲᛸᲈ = i;
    }
}
