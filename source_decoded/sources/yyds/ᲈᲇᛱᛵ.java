package yyds;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ᲈᲇᛱᛵ implements ᛸᲈᛵᛷ {
    public int ᛲᛲᛸᲈ;
    public int ᛴᛱᛲᛵ;
    public final ᛵᲇᛷᲀ ᛸᛲᛵᲁ;
    public ᛵᲇᛷᲀ ᛶᛴᛵᲁ = null;
    public boolean ᲈᛵᲇᛶ = false;
    public boolean ᲇᛲᛲᛳ = false;
    public int ᲇᛸᛵᛶ = 1;
    public int ᲁᲈᲁᛶ = 1;
    public ᛵᛶᛱᛵ ᛸᛳᛱᛷ = null;
    public boolean ᲀᛵᛵᲁ = false;
    public final ArrayList ᛷᲈᛸᲀ = new ArrayList();
    public final ArrayList ᲁᲈᛳᛸ = new ArrayList();

    public ᲈᲇᛱᛵ(ᛵᲇᛷᲀ r4) {
        this.ᛸᛲᛵᲁ = r4;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(this.ᛸᛲᛵᲁ.ᲈᛵᲇᛶ.ᛲᛲᛱᲀ);
        sb.append(":");
        switch (this.ᲇᛸᛵᛶ) {
            case 1:
                str = "UNKNOWN";
                break;
            case 2:
                str = "HORIZONTAL_DIMENSION";
                break;
            case 3:
                str = "VERTICAL_DIMENSION";
                break;
            case 4:
                str = "LEFT";
                break;
            case 5:
                str = "RIGHT";
                break;
            case 6:
                str = "TOP";
                break;
            case 7:
                str = "BOTTOM";
                break;
            case 8:
                str = "BASELINE";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        sb.append("(");
        sb.append(this.ᲀᛵᛵᲁ ? Integer.valueOf(this.ᛲᛲᛸᲈ) : "unresolved");
        sb.append(") <t=");
        sb.append(this.ᲁᲈᛳᛸ.size());
        sb.append(":d=");
        sb.append(this.ᛷᲈᛸᲀ.size());
        sb.append(">");
        return sb.toString();
    }

    @Override // yyds.ᛸᲈᛵᛷ
    public final void ᛶᛴᛵᲁ(ᛸᲈᛵᛷ r6) {
        ArrayList<ᲈᲇᛱᛵ> arrayList = this.ᲁᲈᛳᛸ;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (!((ᲈᲇᛱᛵ) it.next()).ᲀᛵᛵᲁ) {
                return;
            }
        }
        this.ᲇᛲᛲᛳ = true;
        ᛵᲇᛷᲀ r1 = this.ᛶᛴᛵᲁ;
        if (r1 != null) {
            r1.ᛶᛴᛵᲁ(this);
        }
        if (this.ᲈᛵᲇᛶ) {
            this.ᛸᛲᛵᲁ.ᛶᛴᛵᲁ(this);
            return;
        }
        ᲈᲇᛱᛵ r2 = null;
        int i = 0;
        for (ᲈᲇᛱᛵ r3 : arrayList) {
            if (!(r3 instanceof ᛵᛶᛱᛵ)) {
                i++;
                r2 = r3;
            }
        }
        if (r2 != null && i == 1 && r2.ᲀᛵᛵᲁ) {
            ᛵᛶᛱᛵ r7 = this.ᛸᛳᛱᛷ;
            if (r7 != null) {
                if (!r7.ᲀᛵᛵᲁ) {
                    return;
                } else {
                    this.ᛴᛱᛲᛵ = this.ᲁᲈᲁᛶ * r7.ᛲᛲᛸᲈ;
                }
            }
            ᛸᛲᛵᲁ(r2.ᛲᛲᛸᲈ + this.ᛴᛱᛲᛵ);
        }
        ᛵᲇᛷᲀ r8 = this.ᛶᛴᛵᲁ;
        if (r8 != null) {
            r8.ᛶᛴᛵᲁ(this);
        }
    }

    public void ᛸᛲᛵᲁ(int i) {
        if (this.ᲀᛵᛵᲁ) {
            return;
        }
        this.ᲀᛵᛵᲁ = true;
        this.ᛲᛲᛸᲈ = i;
        for (ᛸᲈᛵᛷ r2 : this.ᛷᲈᛸᲀ) {
            r2.ᛶᛴᛵᲁ(r2);
        }
    }

    public final void ᲇᛲᛲᛳ() {
        this.ᲁᲈᛳᛸ.clear();
        this.ᛷᲈᛸᲀ.clear();
        this.ᲀᛵᛵᲁ = false;
        this.ᛲᛲᛸᲈ = 0;
        this.ᲇᛲᛲᛳ = false;
        this.ᲈᛵᲇᛶ = false;
    }

    public final void ᲈᛵᲇᛶ(ᛵᲇᛷᲀ r2) {
        this.ᛷᲈᛸᲀ.add(r2);
        if (this.ᲀᛵᛵᲁ) {
            r2.ᛶᛴᛵᲁ(r2);
        }
    }
}
