package yyds;

import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᲈᛵᛲᛷ {
    private static volatile Choreographer choreographer;
    public static final /* synthetic */ int ᛶᛴᛵᲁ = 0;

    static {
        Object obj;
        try {
            obj = new ᛶᛴᛴᲇ(ᛶᛴᛵᲁ(Looper.getMainLooper()));
        } catch (Throwable th) {
            obj = new ᛴᲇᛴᛶ(th);
        }
        if (obj instanceof ᛴᲇᛴᛶ) {
            obj = null;
        }
    }

    public static final Handler ᛶᛴᛵᲁ(Looper looper) {
        return (Handler) Handler.class.getDeclaredMethod("createAsync", Looper.class).invoke(null, looper);
    }
}
