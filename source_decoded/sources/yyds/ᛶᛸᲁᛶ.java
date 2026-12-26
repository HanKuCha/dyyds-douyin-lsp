package yyds;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛸᲁᛶ implements ᲁᲇᲀᲀ {
    public float ᛲᛲᛸᲈ;
    public ᲀᲈᲈᲁ ᛴᛱᛲᛵ = ᲀᲈᲈᲁ.ᛲᛲᛸᲈ;
    public final /* synthetic */ ᛷᲈᲁᛱ ᛸᛳᛱᛷ;
    public float ᲁᲈᲁᛶ;

    public ᛶᛸᲁᛶ(ᛷᲈᲁᛱ r1) {
        this.ᛸᛳᛱᛷ = r1;
    }

    @Override // yyds.ᛱ
    public final ᲀᲈᲈᲁ getLayoutDirection() {
        return this.ᛴᛱᛲᛵ;
    }

    @Override // yyds.ᛵᲇᛳᲀ
    public final float ᲀᛵᛵᲁ() {
        return this.ᲁᲈᲁᛶ;
    }

    @Override // yyds.ᛱ
    public final ᛸᛳᛸᛷ ᲀᛷᛲᲈ(int i, int i2, Map map, ᲁᛷᛸᲇ r13, ᲀᛸᲁᛱ r14) {
        if ((i & (-16777216)) != 0 || ((-16777216) & i2) != 0) {
            ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("Size(" + i + " x " + i2 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new ᛸᛳᲈᛴ(i, i2, map, r13, this, this.ᛸᛳᛱᛷ, r14);
    }

    @Override // yyds.ᛱ
    public final boolean ᲁᛱᲇᛳ() {
        int i = this.ᛸᛳᛱᛷ.ᛴᛱᛲᛵ.ᛵᛸᛵᛴ.ᛸᛲᛵᲁ;
        return i == 4 || i == 2;
    }

    @Override // yyds.ᲁᲇᲀᲀ
    public final List ᲇᲀᛴᛸ(Object obj, ᛶᲀᲇᲁ r10) {
        ᛷᲈᲁᛱ r8 = this.ᛸᛳᛱᛷ;
        r8.ᲇᛸᛵᛶ();
        ᲀᛷᲈᲁ r0 = r8.ᛴᛱᛲᛵ;
        int i = r0.ᛵᛸᛵᛴ.ᛸᛲᛵᲁ;
        if (i != 1 && i != 3 && i != 2 && i != 4) {
            ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("subcompose can only be used inside the measure or layout blocks");
        }
        ᛴᲀᛶᛷ r5 = r8.ᛷᲈᛸᲀ;
        Object obj2 = r5.ᛲᛲᛸᲈ(obj);
        if (obj2 == null) {
            obj2 = (ᲀᛷᲈᲁ) r8.ᲁᛱᲇᛳ.ᲀᛵᛵᲁ(obj);
            if (obj2 != null) {
                if (r8.ᲁᛵᲀᛵ <= 0) {
                    ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("Check failed.");
                }
                r8.ᲁᛵᲀᛵ--;
            } else {
                obj2 = r8.ᲀᛵᛵᲁ(obj);
                if (obj2 == null) {
                    int i2 = r8.ᲁᲈᲁᛶ;
                    ᲀᛷᲈᲁ r7 = new ᲀᛷᲈᲁ(2);
                    r0.ᛵᲇᛴᲇ = true;
                    r0.ᲇᲈᛷᲈ(i2, r7);
                    r0.ᛵᲇᛴᲇ = false;
                    obj2 = r7;
                }
            }
            r5.ᲁᲈᛳᛸ(obj, obj2);
        }
        ᲀᛷᲈᲁ r6 = (ᲀᛷᲈᲁ) obj2;
        if (ᲈᛴᛱᛵ.ᛸᛲᛱᲀ(r8.ᲁᲈᲁᛶ, r0.ᛶᛲᲁᲀ()) != r6) {
            int i3 = ((ᛳᛶᛸᲀ) r0.ᛶᛲᲁᲀ()).ᛴᛱᛲᛵ.ᛸᛳᛱᛷ(r6);
            if (i3 < r8.ᲁᲈᲁᛶ) {
                ᛶᛵᲈᛵ.ᛶᛴᛵᲁ("Key \"" + obj + "\" was already used. If you are using LazyColumn/Row please make sure you provide a unique key for each item.");
            }
            int i4 = r8.ᲁᲈᲁᛶ;
            if (i4 != i3) {
                r8.ᛲᛲᛸᲈ(i3, i4);
            }
        }
        r8.ᲁᲈᲁᛶ++;
        r8.ᛸᛳᛱᛷ(r6, obj, r10);
        return (i == 1 || i == 3) ? r6.ᛵᛸᛵᛴ.ᲇᲈᛱᛵ.ᲇᛳᛸᛱ() : r6.ᛷᲈᛸᲀ();
    }

    @Override // yyds.ᛵᲇᛳᲀ
    public final float ᲈᛵᲇᛶ() {
        return this.ᛲᛲᛸᲈ;
    }
}
