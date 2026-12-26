package yyds;

import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᲇᛱ extends ThreadLocal {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                Choreographer choreographer = Choreographer.getInstance();
                Looper looperMyLooper = Looper.myLooper();
                if (looperMyLooper != null) {
                    ᲁᛶᛸ r2 = new ᲁᛶᛸ(choreographer, Handler.createAsync(looperMyLooper));
                    return ᛸᲁᛴᛵ.ᲇᛵᲀᛷ(r2, r2.ᲇᲈᛱᛵ);
                }
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("no Looper on this thread");
                return null;
            case 1:
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
                simpleDateFormat.setLenient(false);
                simpleDateFormat.setTimeZone(ᲀᛶᛱᛵ.ᛶᛴᛵᲁ);
                return simpleDateFormat;
            default:
                return new Random();
        }
    }
}
