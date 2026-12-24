package yyds;

import android.os.Looper;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᲇᛲᲇᲀ implements View.OnClickListener {
    public final /* synthetic */ String ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ boolean ᲁᲈᲁᛶ;

    public /* synthetic */ ᲇᛲᲇᲀ(String str, boolean z, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = str;
        this.ᲁᲈᲁᛶ = z;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        ᛸᛱᛳᛱ r1;
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲇᲇᛶ.ᛸᛲᛵᲁ(this.ᛲᛲᛸᲈ, this.ᲁᲈᲁᛶ);
                return;
            case 1:
                ᲇᲇᛶ.ᛸᛲᛵᲁ(this.ᛲᛲᛸᲈ, this.ᲁᲈᲁᛶ);
                return;
            default:
                String str = this.ᛲᛲᛸᲈ;
                boolean z = this.ᲁᲈᲁᛶ;
                ᲈᛱᛱᛱ r0 = ᲈᛱᛱᛱ.ᛶᛴᛵᲁ;
                Boolean boolValueOf = Boolean.valueOf(z);
                String str2 = ᲈᛱᛱᛱ.ᲀᛵᛵᲁ(str);
                boolean z2 = false;
                if (str2.length() != 0) {
                    synchronized (r0) {
                        LinkedHashMap linkedHashMap = r0.ᲈᛵᲇᛶ();
                        ᛸᛱᛳᛱ r4 = (ᛸᛱᛳᛱ) linkedHashMap.get(str2);
                        if (r4 != null) {
                            if (boolValueOf.equals(Boolean.TRUE)) {
                                r1 = ᛸᛱᛳᛱ.ᛶᛴᛵᲁ(r4, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-433860961112064L), null, 2);
                            } else {
                                if (!boolValueOf.equals(Boolean.FALSE)) {
                                    throw new ᲀᛸᛳᲀ();
                                }
                                r1 = ᛸᛱᛳᛱ.ᛶᛴᛵᲁ(r4, null, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-433865256079360L), 1);
                            }
                            if (!r1.equals(r4)) {
                                Set setKeySet = ᲈᛱᛱᛱ.ᛸᛲᛵᲁ.keySet();
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-433869551046656L);
                                ArrayList<ᛶᛲᛸᲀ> arrayList = new ArrayList();
                                for (Object obj : setKeySet) {
                                    if (((ᛶᛲᛸᲀ) obj).ᛶᛴᛵᲁ.equals(str2)) {
                                        arrayList.add(obj);
                                    }
                                }
                                for (ᛶᛲᛸᲀ r5 : arrayList) {
                                    HashMap map = ᲈᛱᛱᛱ.ᛸᛲᛵᲁ;
                                    Long l = (Long) map.get(r5);
                                    map.put(r5, Long.valueOf((l != null ? l.longValue() : 0L) + 1));
                                    ᲈᛱᛱᛱ.ᲈᛵᲇᛶ.remove(r5);
                                    ᲈᛱᛱᛱ.ᲇᛲᛲᛳ.remove(r5);
                                }
                                if (r1.ᲈᛵᲇᛶ()) {
                                    linkedHashMap.remove(str2);
                                } else {
                                    linkedHashMap.put(str2, r1);
                                }
                                ᛷᛸᛵᛴ r2 = ᛷᛸᛵᛴ.ᛶᛴᛵᲁ;
                                ᲈᛱᛱᛱ r3 = ᲈᛱᛱᛱ.ᛶᛴᛵᲁ;
                                String str3 = ᲈᛱᛱᛱ.ᛸᛲᛵᲁ(linkedHashMap);
                                r2.getClass();
                                ᛷᛸᛵᛴ.ᲈᲇᛳᛴ(str3);
                                ᲈᛱᛱᛱ.ᲁᲈᲁᛶ = linkedHashMap;
                                ᲈᛱᛱᛱ.ᛲᛲᛸᲈ = ᛷᛸᛵᛴ.ᲇᛳᛸᛱ();
                                z2 = true;
                            }
                        }
                    }
                    if (z2) {
                        ᛷᲀᛴᛱ r6 = new ᛷᲀᛴᛱ(str2, (byte) 11);
                        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(Looper.myLooper(), Looper.getMainLooper())) {
                            r6.ᲈᛵᲇᛶ();
                        } else {
                            ᲈᛱᛱᛱ.ᛴᛱᛲᛵ.post(new ᛵᲈᛸᛱ(r6, (byte) 2));
                        }
                    }
                }
                if (z2) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(z ? -300403442323456L : -300437802061824L));
                    return;
                } else {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-300476456767488L));
                    return;
                }
        }
    }
}
