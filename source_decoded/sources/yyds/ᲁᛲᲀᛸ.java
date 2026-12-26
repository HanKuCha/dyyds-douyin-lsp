package yyds;

import android.content.res.TypedArray;
import android.widget.EditText;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract /* synthetic */ class ᲁᛲᲀᛸ {
    public static /* synthetic */ void ᛲᛲᛸᲈ(AutoCloseable autoCloseable) throws Exception {
        boolean zIsTerminated;
        if (autoCloseable instanceof AutoCloseable) {
            autoCloseable.close();
            return;
        }
        if (!(autoCloseable instanceof ExecutorService)) {
            if (autoCloseable instanceof TypedArray) {
                ((TypedArray) autoCloseable).recycle();
                return;
            } else {
                ᛶᲀᲁᛲ.ᲈᛶᛱᛳ();
                return;
            }
        }
        ExecutorService executorService = (ExecutorService) autoCloseable;
        if (executorService == ForkJoinPool.commonPool() || (zIsTerminated = executorService.isTerminated())) {
            return;
        }
        executorService.shutdown();
        boolean z = false;
        while (!zIsTerminated) {
            try {
                zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
            } catch (InterruptedException unused) {
                if (!z) {
                    executorService.shutdownNow();
                    z = true;
                }
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    public static Map ᛴᛱᛲᛵ() {
        return Collections.synchronizedMap(new WeakHashMap());
    }

    public static Number ᛶᛴᛵᲁ(int i, ᛳᛷᛳᛱ r6) {
        if (i == 1) {
            return Double.valueOf(r6.ᛶᛱᛳᛸ());
        }
        if (i == 2) {
            return new ᛸᛲᲇᲈ(r6.ᛵᛸᛵᛴ());
        }
        if (i == 3) {
            String str = r6.ᛵᛸᛵᛴ();
            if (str.indexOf(46) >= 0) {
                return ᲈᛵᲇᛶ(str, r6);
            }
            try {
                return Long.valueOf(Long.parseLong(str));
            } catch (NumberFormatException unused) {
                return ᲈᛵᲇᛶ(str, r6);
            }
        }
        String str2 = r6.ᛵᛸᛵᛴ();
        try {
            return ᛳᛲᛵᲁ.ᛸᛴᲈᛳ(str2);
        } catch (NumberFormatException e) {
            StringBuilder sb = ᲁᛸᛵᛴ.ᛶᛲᲁᲀ("Cannot parse ", str2, "; at path ");
            sb.append(r6.ᛲᛴᲁᛷ(true));
            throw new ᲀᛸᛳᲀ(sb.toString(), e);
        }
    }

    public static ClassCastException ᛸᛲᛵᲁ(Object obj) {
        obj.getClass();
        return new ClassCastException();
    }

    public static int ᲇᛲᛲᛳ(int i, int i2, boolean z) {
        return (Boolean.hashCode(z) + i) * i2;
    }

    public static String ᲇᛸᛵᛶ(EditText editText) {
        return ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(editText.getText().toString()).toString();
    }

    public static Double ᲈᛵᲇᛶ(String str, ᛳᛷᛳᛱ r7) throws ᲇᲇᲁᲀ {
        try {
            Double dValueOf = Double.valueOf(str);
            if ((!dValueOf.isInfinite() && !dValueOf.isNaN()) || r7.ᲈᛶᛱᛳ == 1) {
                return dValueOf;
            }
            throw new ᲇᲇᲁᲀ("JSON forbids NaN and infinities: " + dValueOf + "; at path " + r7.ᛲᛴᲁᛷ(true));
        } catch (NumberFormatException e) {
            StringBuilder sb = ᲁᛸᛵᛴ.ᛶᛲᲁᲀ("Cannot parse ", str, "; at path ");
            sb.append(r7.ᛲᛴᲁᛷ(true));
            throw new ᲀᛸᛳᲀ(sb.toString(), e);
        }
    }
}
