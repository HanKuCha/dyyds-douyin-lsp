package yyds;

import android.app.Activity;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᲈᛴᛳ implements Runnable {
    public final /* synthetic */ Activity ᛲᛲᛸᲈ;
    public final /* synthetic */ Iterator ᛴᛱᛲᛵ;
    public final /* synthetic */ ᛴᛳᛳᛵ ᛸᛳᛱᛷ;
    public final /* synthetic */ ᛲᛷᛷᲈ ᲀᛵᛵᲁ;
    public final /* synthetic */ ᛸᛴᲀᲈ ᲁᲈᲁᛶ;

    public ᛶᲈᛴᛳ(ᛲᛷᛷᲈ r1, Iterator it, Activity activity, ᛸᛴᲀᲈ r4, ᛴᛳᛳᛵ r5) {
        this.ᲀᛵᛵᲁ = r1;
        this.ᛴᛱᛲᛵ = it;
        this.ᛲᛲᛸᲈ = activity;
        this.ᲁᲈᲁᛶ = r4;
        this.ᛸᛳᛱᛷ = r5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List list;
        Activity activity;
        loop0: do {
            list = null;
            while (true) {
                Iterator it = this.ᛴᛱᛲᛵ;
                boolean zHasNext = it.hasNext();
                activity = this.ᛲᛲᛸᲈ;
                if (!zHasNext) {
                    break loop0;
                }
                list = (List) it.next();
                if (list == null || list.isEmpty()) {
                }
            }
        } while (ᲁᛲᲇᛳ.ᲈᛶᛱᛳ(activity, list));
        if (list == null || list.isEmpty()) {
            ᛸᛳᛸᛴ.ᛶᛴᛵᲁ.postDelayed(new ᲀᛱᛶ(this.ᲀᛵᛵᲁ, (byte) 17), 100L);
        } else {
            ((ᲁᛱᛴᛵ) list.get(0)).getClass();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                ((ᲁᛱᛴᛵ) it2.next()).getClass();
            }
            ᛲᛷᛷᲈ.ᛶᛲᲁᲀ(activity, list, this.ᲁᲈᲁᛶ, this.ᛸᛳᛱᛷ, this);
        }
    }
}
