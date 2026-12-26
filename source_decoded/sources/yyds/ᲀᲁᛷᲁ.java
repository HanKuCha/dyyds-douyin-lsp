package yyds;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᲁᛷᲁ {
    public ᲀᲁᛷᲁ ᛴᛱᛲᛵ;
    public final ᛷᛶᲈᛲ ᛸᛲᛵᲁ;
    public ᛸᲈᛴᲁ ᛸᛳᛱᛷ;
    public boolean ᲇᛲᛲᛳ;
    public final int ᲇᛸᛵᛶ;
    public int ᲈᛵᲇᛶ;
    public HashSet ᛶᛴᛵᲁ = null;
    public int ᛲᛲᛸᲈ = 0;
    public int ᲁᲈᲁᛶ = Integer.MIN_VALUE;

    public ᲀᲁᛷᲁ(ᛷᛶᲈᛲ r2, int i) {
        this.ᛸᛲᛵᲁ = r2;
        this.ᲇᛸᛵᛶ = i;
    }

    public final String toString() {
        return this.ᛸᛲᛵᲁ.ᛲᛲᛱᲀ + ":" + ᲁᛸᛵᛴ.ᛵᲇᛴᲇ(this.ᲇᛸᛵᛶ);
    }

    public final void ᛲᛲᛸᲈ() {
        HashSet hashSet;
        ᲀᲁᛷᲁ r0 = this.ᛴᛱᛲᛵ;
        if (r0 != null && (hashSet = r0.ᛶᛴᛵᲁ) != null) {
            hashSet.remove(this);
            if (this.ᛴᛱᛲᛵ.ᛶᛴᛵᲁ.size() == 0) {
                this.ᛴᛱᛲᛵ.ᛶᛴᛵᲁ = null;
            }
        }
        this.ᛶᛴᛵᲁ = null;
        this.ᛴᛱᛲᛵ = null;
        this.ᛲᛲᛸᲈ = 0;
        this.ᲁᲈᲁᛶ = Integer.MIN_VALUE;
        this.ᲇᛲᛲᛳ = false;
        this.ᲈᛵᲇᛶ = 0;
    }

    public final boolean ᛴᛱᛲᛵ() {
        return this.ᛴᛱᛲᛵ != null;
    }

    public final void ᛶᛴᛵᲁ(ᲀᲁᛷᲁ r2, int i, int i2) {
        if (r2 == null) {
            ᛲᛲᛸᲈ();
            return;
        }
        this.ᛴᛱᛲᛵ = r2;
        if (r2.ᛶᛴᛵᲁ == null) {
            r2.ᛶᛴᛵᲁ = new HashSet();
        }
        HashSet hashSet = this.ᛴᛱᛲᛵ.ᛶᛴᛵᲁ;
        if (hashSet != null) {
            hashSet.add(this);
        }
        this.ᛲᛲᛸᲈ = i;
        this.ᲁᲈᲁᛶ = i2;
    }

    public final int ᛸᛲᛵᲁ() {
        ᲀᲁᛷᲁ r2;
        if (this.ᛸᛲᛵᲁ.ᲇᛴᲈᲈ == 8) {
            return 0;
        }
        int i = this.ᲁᲈᲁᛶ;
        return (i == Integer.MIN_VALUE || (r2 = this.ᛴᛱᛲᛵ) == null || r2.ᛸᛲᛵᲁ.ᲇᛴᲈᲈ != 8) ? this.ᛲᛲᛸᲈ : i;
    }

    public final void ᛸᛳᛱᛷ(int i) {
        this.ᲈᛵᲇᛶ = i;
        this.ᲇᛲᛲᛳ = true;
    }

    public final void ᲁᲈᲁᛶ() {
        ᛸᲈᛴᲁ r0 = this.ᛸᛳᛱᛷ;
        if (r0 == null) {
            this.ᛸᛳᛱᛷ = new ᛸᲈᛴᲁ(1);
        } else {
            r0.ᲇᛲᛲᛳ();
        }
    }

    public final int ᲇᛲᛲᛳ() {
        if (this.ᲇᛲᛲᛳ) {
            return this.ᲈᛵᲇᛶ;
        }
        return 0;
    }

    public final boolean ᲇᛸᛵᛶ() {
        ᲀᲁᛷᲁ r0;
        HashSet<ᲀᲁᛷᲁ> hashSet = this.ᛶᛴᛵᲁ;
        if (hashSet == null) {
            return false;
        }
        for (ᲀᲁᛷᲁ r1 : hashSet) {
            ᛷᛶᲈᛲ r2 = r1.ᛸᛲᛵᲁ;
            int i = r1.ᲇᛸᛵᛶ;
            switch (ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(i)) {
                case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                case 5:
                case 6:
                case 7:
                case 8:
                    r0 = null;
                    break;
                case 1:
                    r0 = r2.ᛷᲀᛴᛱ;
                    break;
                case 2:
                    r0 = r2.ᛵᛱᛲᛴ;
                    break;
                case 3:
                    r0 = r2.ᛵᛸᛵᛴ;
                    break;
                case 4:
                    r0 = r2.ᲁᛱᲀᲈ;
                    break;
                default:
                    throw new AssertionError(ᲁᛸᛵᛴ.ᛵᲇᛴᲇ(i));
            }
            if (r0.ᛴᛱᛲᛵ()) {
                return true;
            }
        }
        return false;
    }

    public final void ᲈᛵᲇᛶ(int i, ArrayList arrayList, ᛶᛵᛵᛱ r4) {
        HashSet hashSet = this.ᛶᛴᛵᲁ;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                ᛱᲈᛳᛲ.ᲁᲈᛳᛸ(((ᲀᲁᛷᲁ) it.next()).ᛸᛲᛵᲁ, i, arrayList, r4);
            }
        }
    }
}
