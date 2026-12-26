package yyds;

import android.util.Log;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᲀᲈᛵ {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final LinkedHashMap ᲈᛵᲇᛶ;

    public ᛳᲀᲈᛵ(byte b) {
        this.ᛶᛴᛵᲁ = b;
        switch (b) {
            case 1:
                this.ᲈᛵᲇᛶ = new LinkedHashMap(0, 0.75f, true);
                break;
            case 2:
                this.ᲈᛵᲇᛶ = new LinkedHashMap();
                break;
            default:
                this.ᲈᛵᲇᛶ = new LinkedHashMap();
                break;
        }
    }

    public final String toString() {
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                String str = ᲁᲇᛸᲁ.ᛶᛴᛵᲁ(ᛳᲀᲈᛵ.class).ᲇᛲᛲᛳ();
                if (str == null) {
                    str = "ViewModelStore";
                }
                int iHashCode = hashCode();
                ᛶᛸᛵᛶ.ᲀᛵᛵᲁ(16);
                return str + "@" + Integer.toString(iHashCode, 16) + "(keys=" + ᲈᛴᛱᛵ.ᛳᛷᲀᛵ(this.ᲈᛵᲇᛶ.keySet()) + ")";
            default:
                return super.toString();
        }
    }

    public final void ᛶᛴᛵᲁ(ᲈᲁᛲᛱ r4) {
        byte b = r4.ᛶᛴᛵᲁ;
        byte b2 = r4.ᲈᛵᲇᛶ;
        Integer numValueOf = Integer.valueOf(b);
        LinkedHashMap linkedHashMap = this.ᲈᛵᲇᛶ;
        Object treeMap = linkedHashMap.get(numValueOf);
        if (treeMap == null) {
            treeMap = new TreeMap();
            linkedHashMap.put(numValueOf, treeMap);
        }
        TreeMap treeMap2 = (TreeMap) treeMap;
        if (treeMap2.containsKey(Integer.valueOf(b2))) {
            Log.w("ROOM", "Overriding migration " + treeMap2.get(Integer.valueOf(b2)) + " with " + r4);
        }
        treeMap2.put(Integer.valueOf(b2), r4);
    }

    public final void ᲈᛵᲇᛶ() {
        LinkedHashMap linkedHashMap = this.ᲈᛵᲇᛶ;
        Map map = ᛲᲈᛴᛵ.ᛶᛱᛳᛸ(linkedHashMap);
        linkedHashMap.clear();
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((ᛱᲁᛴᲁ) it.next()).ᛶᛴᛵᲁ();
        }
    }
}
