package yyds;

import android.os.Looper;
import java.util.Arrays;
import java.util.Iterator;
import java.util.ServiceConfigurationError;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛲᲀᛷᛲ {
    public static final ᛶᛴᛴᲇ ᛶᛴᛵᲁ;

    static {
        Object obj;
        int i = ᛵᲀᛷᲀ.ᛶᛴᛵᲁ;
        try {
            System.getProperty("kotlinx.coroutines.fast.service.loader");
        } catch (SecurityException unused) {
        }
        try {
            Iterator it = ᲇᛸᛴᲇ.ᛷᲇᛲᛷ(new ᛲᛵᛳᲇ(new ᛵᛴᛲᛷ(Arrays.asList(new ᛷᛸᛶᲇ()).iterator(), (byte) 4))).iterator();
            if (it.hasNext()) {
                Object next = it.next();
                if (it.hasNext()) {
                    ((ᛷᛸᛶᲇ) next).getClass();
                    do {
                        ((ᛷᛸᛶᲇ) it.next()).getClass();
                    } while (it.hasNext());
                }
                obj = next;
            } else {
                obj = null;
            }
            if (((ᛷᛸᛶᲇ) obj) == null) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
                return;
            }
            Looper mainLooper = Looper.getMainLooper();
            if (mainLooper != null) {
                ᛶᛴᛵᲁ = new ᛶᛴᛴᲇ(ᲈᛵᛲᛷ.ᛶᛴᛵᲁ(mainLooper));
            } else {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("The main looper is not available");
            }
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }
}
