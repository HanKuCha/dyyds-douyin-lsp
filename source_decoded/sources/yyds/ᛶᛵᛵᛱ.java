package yyds;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛵᛵᛱ {
    public static int ᛴᛱᛲᛵ;
    public ArrayList ᛶᛴᛵᲁ;
    public ArrayList ᛸᛲᛵᲁ;
    public byte ᲇᛲᛲᛳ;
    public int ᲇᛸᛵᛶ;
    public int ᲈᛵᲇᛶ;

    public final String toString() {
        String str;
        byte b = this.ᲇᛲᛲᛳ;
        if (b == 0) {
            str = "Horizontal";
        } else if (b == 1) {
            str = "Vertical";
        } else {
            str = b == 2 ? "Both" : "Unknown";
        }
        String str2 = str + " [" + this.ᲈᛵᲇᛶ + "] <";
        Iterator it = this.ᛶᛴᛵᲁ.iterator();
        while (it.hasNext()) {
            str2 = str2 + " " + ((ᛷᛶᲈᛲ) it.next()).ᛲᛲᛱᲀ;
        }
        return str2.concat(" >");
    }

    public final void ᛶᛴᛵᲁ(ArrayList arrayList) {
        int size = this.ᛶᛴᛵᲁ.size();
        if (this.ᲇᛸᛵᛶ != -1 && size > 0) {
            for (int i = 0; i < arrayList.size(); i++) {
                ᛶᛵᛵᛱ r2 = (ᛶᛵᛵᛱ) arrayList.get(i);
                if (this.ᲇᛸᛵᛶ == r2.ᲈᛵᲇᛶ) {
                    ᲇᛲᛲᛳ(this.ᲇᛲᛲᛳ, r2);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    public final void ᲇᛲᛲᛳ(int i, ᛶᛵᛵᛱ r7) {
        int i2 = r7.ᲈᛵᲇᛶ;
        for (ᛷᛶᲈᛲ r2 : this.ᛶᛴᛵᲁ) {
            ArrayList arrayList = r7.ᛶᛴᛵᲁ;
            if (!arrayList.contains(r2)) {
                arrayList.add(r2);
            }
            if (i == 0) {
                r2.ᛶᛱᲇᛶ = i2;
            } else {
                r2.ᛸᛷᛶᛳ = i2;
            }
        }
        this.ᲇᛸᛵᛶ = i2;
    }

    public final int ᲈᛵᲇᛶ(ᛷᛱᛸᲁ r9, int i) {
        int i2;
        int i3;
        ArrayList arrayList = this.ᛶᛴᛵᲁ;
        if (arrayList.size() == 0) {
            return 0;
        }
        ᛱᛳᲁᲇ r1 = ((ᛷᛶᲈᛲ) arrayList.get(0)).ᛸᛲᲁᲀ;
        r9.ᲈᛶᛱᛳ();
        r1.ᲈᛵᲇᛶ(r9, false);
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            ((ᛷᛶᲈᛲ) arrayList.get(i4)).ᲈᛵᲇᛶ(r9, false);
        }
        if (i == 0 && r1.ᛲᛵᛱᛲ > 0) {
            ᲁᛲᲇᛳ.ᛶᛴᛵᲁ(r1, r9, arrayList, 0);
        }
        if (i == 1 && r1.ᛳᛷᲀᛵ > 0) {
            ᲁᛲᲇᛳ.ᛶᛴᛵᲁ(r1, r9, arrayList, 1);
        }
        try {
            r9.ᲇᲈᛱᛵ();
        } catch (Exception e) {
            System.err.println(e.toString() + "\n" + Arrays.toString(e.getStackTrace()).replace("[", "   at ").replace(",", "\n   at").replace("]", ""));
        }
        this.ᛸᛲᛵᲁ = new ArrayList();
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            ᛷᛶᲈᛲ r3 = (ᛷᛶᲈᛲ) arrayList.get(i5);
            ᲀᛷᲇᛵ r4 = new ᲀᛷᲇᛵ((byte) 21);
            new WeakReference(r3);
            ᛷᛱᛸᲁ.ᲁᛱᲇᛳ(r3.ᛵᛸᛵᛴ);
            ᛷᛱᛸᲁ.ᲁᛱᲇᛳ(r3.ᲁᛱᲀᲈ);
            ᛷᛱᛸᲁ.ᲁᛱᲇᛳ(r3.ᛷᲀᛴᛱ);
            ᛷᛱᛸᲁ.ᲁᛱᲇᛳ(r3.ᛵᛱᛲᛴ);
            ᛷᛱᛸᲁ.ᲁᛱᲇᛳ(r3.ᛶᛲᲈᲈ);
            this.ᛸᛲᛵᲁ.add(r4);
        }
        if (i == 0) {
            i2 = ᛷᛱᛸᲁ.ᲁᛱᲇᛳ(r1.ᛵᛸᛵᛴ);
            i3 = ᛷᛱᛸᲁ.ᲁᛱᲇᛳ(r1.ᛷᲀᛴᛱ);
            r9.ᲈᛶᛱᛳ();
        } else {
            i2 = ᛷᛱᛸᲁ.ᲁᛱᲇᛳ(r1.ᲁᛱᲀᲈ);
            i3 = ᛷᛱᛸᲁ.ᲁᛱᲇᛳ(r1.ᛵᛱᛲᛴ);
            r9.ᲈᛶᛱᛳ();
        }
        return i3 - i2;
    }
}
