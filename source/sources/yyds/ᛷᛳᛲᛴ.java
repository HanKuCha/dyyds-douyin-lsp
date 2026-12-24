package yyds;

import android.util.Log;
import com.ss.android.ugc.awemes.MainActivity;
import com.ss.android.ugc.awemes.MainApp;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public abstract class ᛷᛳᛲᛴ {
    public static final HashSet ᛶᛴᛵᲁ = new HashSet();
    public static MainApp ᲈᛵᲇᛶ = null;

    public static void ᛶᛴᛵᲁ(MainApp mainApp) {
        HashSet hashSet = ᛶᛴᛵᲁ;
        synchronized (hashSet) {
            ᲈᛵᲇᛶ = mainApp;
            if (!hashSet.isEmpty()) {
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    try {
                        ᛶᛵᲀᛱ r1 = (ᛶᛵᲀᛱ) it.next();
                        ((ᛵᛶᛴᲁ) r1.ᛶᛴᛵᲁ).ᲇᛲᛲᛳ.linkToDeath(new ᛲᲇᛶᛱ(r1, (byte) 0), 0);
                        ᲈᛵᲇᛶ.getClass();
                        ᛶᛵᲀᛱ r2 = MainApp.ᛴᛱᛲᛵ;
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1342809184931840L);
                        MainApp.ᛴᛱᛲᛵ = r1;
                        CopyOnWriteArraySet<ᛵᲈᲀᛷ> copyOnWriteArraySet = MainApp.ᛲᛲᛸᲈ;
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1342727580553216L);
                        for (ᛵᲈᲀᛷ r4 : copyOnWriteArraySet) {
                            if (copyOnWriteArraySet.contains(r4)) {
                                MainActivity mainActivity = (MainActivity) r4;
                                mainActivity.getClass();
                                mainActivity.runOnUiThread(new ᲈᲈᲁᲀ(mainActivity, r1, (byte) 13));
                            }
                        }
                    } catch (Throwable th) {
                        Log.e("XposedServiceHelper", "registerListener", th);
                        it.remove();
                    }
                }
                ᛶᛴᛵᲁ.clear();
            }
        }
    }
}
