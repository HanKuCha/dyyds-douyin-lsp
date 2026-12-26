package yyds;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛷᛷᛴ implements ᛶᲀᲇᲁ, ᛱᲀᛶᲁ, ᛴᲇᛷᲁ, ᲈᛴᛱᛷ, ᲀᛵᛴᛴ, ᛳᛲᲇᛲ, ᛴᛳᲈᛵ, ᲀᛱᛷᛱ, ᛸᛳᛷᲀ, ᲀᛴᛱᛲ, ᛱᲈᲈᲇ, ᛶᛱᛲᛸ, ᛷᛱᲇᛳ, ᛵᛱᛴᲁ, ᲈᛲᛲᲀ, ᛵᛱᛴᲈ, ᛸᛴᛳ, ᛷᲁᛷ, ᛱᛱᛸᛷ {
    public final boolean ᛲᛲᛸᲈ;
    public final int ᛴᛱᛲᛵ;
    public ᛸᛳᲇᲇ ᛸᛳᛱᛷ;
    public ArrayList ᲀᛵᛵᲁ;
    public Object ᲁᲈᲁᛶ;

    public ᲁᛷᛷᛴ(int i, boolean z, Object obj) {
        this.ᛴᛱᛲᛵ = i;
        this.ᛲᛲᛸᲈ = z;
        this.ᲁᲈᲁᛶ = obj;
    }

    public final Object ᛲᛲᛸᲈ(ᛶᲁᲀᲁ r7, int i) {
        r7.ᲇᛳᛸᛱ(this.ᛴᛱᛲᛵ);
        ᛷᲈᛸᲀ(r7);
        int i2 = i | (r7.ᛴᛱᛲᛵ(this) ? ᛱᲈᛳᛲ.ᲇᛸᛵᛶ(2, 0) : ᛱᲈᛳᛲ.ᲇᛸᛵᛶ(1, 0));
        Object obj = this.ᲁᲈᲁᛶ;
        ᛶᛸᛵᛶ.ᛴᛱᛲᛵ(2, obj);
        Object obj2 = ((ᛶᲀᲇᲁ) obj).ᛴᛱᛲᛵ(r7, Integer.valueOf(i2));
        ᛸᛳᲇᲇ r8 = r7.ᛸᛳᛶᲁ();
        if (r8 != null) {
            r8.ᛸᛲᛵᲁ = new ᛱᛵᛳᛵ(2, ᲁᛷᛷᛴ.class, this, "invoke", "invoke(Landroidx/compose/runtime/Composer;I)Ljava/lang/Object;");
        }
        return obj2;
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final /* bridge */ /* synthetic */ Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        return ᛲᛲᛸᲈ((ᛶᲁᲀᲁ) obj, ((Number) obj2).intValue());
    }

    public final Object ᛶᛴᛵᲁ(final Object obj, final Object obj2, ᛶᲁᲀᲁ r6, final int i) {
        r6.ᲇᛳᛸᛱ(this.ᛴᛱᛲᛵ);
        ᛷᲈᛸᲀ(r6);
        int i2 = r6.ᛴᛱᛲᛵ(this) ? ᛱᲈᛳᛲ.ᲇᛸᛵᛶ(2, 2) : ᛱᲈᛳᛲ.ᲇᛸᛵᛶ(1, 2);
        Object obj3 = this.ᲁᲈᲁᛶ;
        ᛶᛸᛵᛶ.ᛴᛱᛲᛵ(4, obj3);
        Object obj4 = ((ᛴᲇᛷᲁ) obj3).ᲀᛵᛵᲁ(obj, obj2, r6, Integer.valueOf(i2 | i));
        ᛸᛳᲇᲇ r7 = r6.ᛸᛳᛶᲁ();
        if (r7 != null) {
            r7.ᛸᛲᛵᲁ = new ᛶᲀᲇᲁ() { // from class: yyds.ᛷᛶᛳᛵ
                @Override // yyds.ᛶᲀᲇᲁ
                public final Object ᛴᛱᛲᛵ(Object obj5, Object obj6) {
                    ((Integer) obj6).getClass();
                    int i3 = ᛴᛵᲈᛷ.ᛳᲈᲁᛲ(i) | 1;
                    this.ᛴᛱᛲᛵ.ᛶᛴᛵᲁ(obj, obj2, (ᛶᲁᲀᲁ) obj5, i3);
                    return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                }
            };
        }
        return obj4;
    }

    public final void ᛷᲈᛸᲀ(ᛶᲁᲀᲁ r5) {
        ᛸᛳᲇᲇ r6;
        if (!this.ᛲᛲᛸᲈ || (r6 = r5.ᛶᛱᛳᛸ()) == null) {
            return;
        }
        r6.ᲈᛵᲇᛶ |= 1;
        ᛸᛳᲇᲇ r0 = this.ᛸᛳᛱᛷ;
        if (r0 == null || !r0.ᛶᛴᛵᲁ() || r0 == r6 || ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r0.ᲇᛲᛲᛳ, r6.ᲇᛲᛲᛳ)) {
            this.ᛸᛳᛱᛷ = r6;
            return;
        }
        ArrayList arrayList = this.ᲀᛵᛵᲁ;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList();
            this.ᲀᛵᛵᲁ = arrayList2;
            arrayList2.add(r6);
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ᛸᛳᲇᲇ r2 = (ᛸᛳᲇᲇ) arrayList.get(i);
            if (r2 == null || !r2.ᛶᛴᛵᲁ() || r2 == r6 || ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r2.ᲇᛲᛲᛳ, r6.ᲇᛲᛲᛳ)) {
                arrayList.set(i, r6);
                return;
            }
        }
        arrayList.add(r6);
    }

    public final Object ᛸᛲᛵᲁ(Object obj, ᛶᲁᲀᲁ r5, int i) {
        r5.ᲇᛳᛸᛱ(this.ᛴᛱᛲᛵ);
        ᛷᲈᛸᲀ(r5);
        int i2 = r5.ᛴᛱᛲᛵ(this) ? ᛱᲈᛳᛲ.ᲇᛸᛵᛶ(2, 1) : ᛱᲈᛳᛲ.ᲇᛸᛵᛶ(1, 1);
        Object obj2 = this.ᲁᲈᲁᛶ;
        ᛶᛸᛵᛶ.ᛴᛱᛲᛵ(3, obj2);
        Object obj3 = ((ᛱᲀᛶᲁ) obj2).ᲇᛸᛵᛶ(obj, r5, Integer.valueOf(i2 | i));
        ᛸᛳᲇᲇ r6 = r5.ᛸᛳᛶᲁ();
        if (r6 != null) {
            r6.ᛸᛲᛵᲁ = new ᲁᲀᲁᛶ(this, obj, i);
        }
        return obj3;
    }

    @Override // yyds.ᛴᲇᛷᲁ
    public final /* bridge */ /* synthetic */ Object ᲀᛵᛵᲁ(Object obj, Object obj2, Object obj3, Object obj4) {
        return ᛶᛴᛵᲁ(obj, obj2, (ᛶᲁᲀᲁ) obj3, ((Number) obj4).intValue());
    }

    @Override // yyds.ᛱᲀᛶᲁ
    public final /* bridge */ /* synthetic */ Object ᲇᛸᛵᛶ(Object obj, Object obj2, Object obj3) {
        return ᛸᛲᛵᲁ(obj, (ᛶᲁᲀᲁ) obj2, ((Number) obj3).intValue());
    }
}
