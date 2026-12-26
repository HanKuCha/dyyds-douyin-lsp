package yyds;

import java.util.ArrayDeque;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛲᛴᛵᲀ implements ᛱᲇᛷᛷ {
    public final Object ᛴᛱᛲᛵ;

    public ᛲᛴᛵᲀ(byte b) {
        switch (b) {
            case 1:
                this.ᛴᛱᛲᛵ = new ArrayList();
                break;
            case 2:
            default:
                this.ᛴᛱᛲᛵ = new ArrayDeque(20);
                break;
            case 3:
                this.ᛴᛱᛲᛵ = new Object();
                break;
        }
    }

    public final void ᛲᛲᛸᲈ(int i, Object obj, ᛶᛸᲁᲀ r3, Object obj2) {
        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj, ᛷᲈᲀᛵ.ᛶᛴᛵᲁ)) {
            ᲈᛵᲇᛶ(i, r3, null);
        }
    }

    public final void ᛴᛱᛲᛵ(ᛸᛱᲀᲇ r3) {
        ArrayDeque arrayDeque = (ArrayDeque) this.ᛴᛱᛲᛵ;
        if (arrayDeque.size() < 20) {
            arrayDeque.offer(r3);
        }
    }

    public final boolean ᛶᛴᛵᲁ(int i, ᛶᛸᲁᲀ r9, Object obj) {
        ArrayList arrayList = r9.ᛶᛴᛵᲁ;
        if (arrayList == null) {
            ᲈᛵᲇᛶ(i, r9, null);
            return true;
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj2 = arrayList.get(i2);
            if (!(obj2 instanceof ᛷᛳᲁᛵ)) {
                if (!(obj2 instanceof ᛶᛸᲁᲀ)) {
                    ᛱᛶᲁᛸ.ᛷᲈᛸᲀ(obj2, "Unexpected child source info ");
                    break;
                }
                if (ᛶᛴᛵᲁ(i, (ᛶᛸᲁᲀ) obj2, obj)) {
                    ᲈᛵᲇᛶ(0, r9, obj2);
                    return true;
                }
            } else if (obj2 == obj) {
                ᲈᛵᲇᛶ(0, r9, obj2);
                return true;
            }
        }
        return false;
    }

    public abstract void ᛸᛲᛵᲁ();

    public abstract void ᛸᛳᛱᛷ(ᛴᛱᛳᛱ r1);

    @Override // yyds.ᛱᲇᛷᛷ
    public final ᛲᲇᛶᛲ ᲁᛱᲇᛳ(ᛸᲀᲈᛷ r2) {
        return new ᲀᛵᛷᛴ((ᛵᛳᛷᛷ) this.ᛴᛱᛲᛵ, (byte) 2);
    }

    public abstract ᲀᛸᲁᛱ ᲁᲈᲁᛶ(ᛴᛱᛳᛱ r1);

    public abstract void ᲇᛲᛲᛳ(ᛴᛱᛳᛱ r1);

    public abstract void ᲇᛸᛵᛶ();

    public final void ᲈᛵᲇᛶ(int i, ᛶᛸᲁᲀ r2, Object obj) {
        ((ArrayList) this.ᛴᛱᛲᛵ).add(new ᛳᛶᛳᛳ(i, null, null));
    }

    public ᛲᛴᛵᲀ(ᛵᛳᛷᛷ r1) {
        this.ᛴᛱᛲᛵ = r1;
    }
}
