package yyds;

import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᲁᲁᛸᛳ implements Runnable {
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᲁᲁᛸᛳ(byte b) {
        this.ᛴᛱᛲᛵ = b;
    }

    private final void ᛶᛴᛵᲁ() {
    }

    private final void ᲈᛵᲇᛶ() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛸᛱᛴᛸ r6 = ᲈᛲᛵᛷ.ᲇᲇᛸᲁ;
                synchronized (r6) {
                    Object[] objArr = r6.ᛶᛴᛵᲁ;
                    int i = r6.ᲈᛵᲇᛶ;
                    for (int i2 = 0; i2 < i; i2++) {
                        ᲈᛲᛵᛷ r3 = (ᲈᛲᛵᛷ) objArr[i2];
                        r3.post(new ᛸᛸᛷᛱ(r3, (byte) 2));
                    }
                }
                return;
            case 1:
                ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-353162820587520L));
                return;
            case 2:
                Iterator it = ᛵᛷᛲᛵ.ᲇᛲᛲᛳ.iterator();
                while (it.hasNext()) {
                    ᛶᲇᛴᛸ r0 = ((ᛵᲁᲈᛶ) it.next()).ᛶᛴᛵᲁ;
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-901389626118144L);
                    if (r0.ᛸᛳᛶᲁ) {
                        r0.ᛳᲈᲁᛲ = 24;
                    }
                    r0.ᲀᛵᛵᲁ();
                }
                return;
            case 3:
                return;
            case 4:
                Iterator it2 = ᛲᛱᲈᲁ.ᛴᛱᛲᛵ.iterator();
                while (it2.hasNext()) {
                    ((ᛷᛲᲁᛶ) it2.next()).ᲈᛵᲇᛶ();
                }
                return;
            case 5:
                synchronized (ᛵᛱᲁᛴ.ᛲᛲᛸᲈ) {
                    ᛵᛱᲁᛴ.ᲀᛵᛵᲁ = false;
                }
                ArrayList<ViewGroup> arrayList = new ArrayList();
                Map map = ᛵᛱᲁᛴ.ᲁᲈᲁᛶ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1234902426587136L);
                synchronized (map) {
                    arrayList.addAll(map.keySet());
                }
                for (ViewGroup viewGroup : arrayList) {
                    ᛵᛱᲁᛴ.ᛲᛲᛸᲈ.getClass();
                    ᛵᛱᲁᛴ.ᲇᛱᲈᛵ(viewGroup);
                }
                return;
            case 6:
                ArrayList<Map.Entry> arrayList2 = new ArrayList();
                arrayList2.addAll(ᛶᲀᛸᲁ.ᛶᛲᲁᲀ.entrySet());
                for (Map.Entry entry : arrayList2) {
                    WeakReference weakReference = (WeakReference) ᛶᲀᛸᲁ.ᲁᲈᛳᛸ.get(entry.getKey());
                    if (weakReference != null && (obj = weakReference.get()) != null) {
                        ᛶᲀᛸᲁ.ᛲᛲᛸᲈ.ᲇᛴᲈᲈ(obj, ((WeakReference) entry.getValue()).get());
                    }
                }
                return;
            default:
                return;
        }
    }

    public /* synthetic */ ᲁᲁᛸᛳ(Object obj, int i, byte b) {
        this.ᛴᛱᛲᛵ = b;
    }
}
