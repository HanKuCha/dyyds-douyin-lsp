package yyds;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛵᛷᛳ extends ᛲᛴᛵᲀ {
    public final ᛴᲀᛶᛷ ᛲᛲᛸᲈ;
    public final ᛵᛱᛵ ᛷᲈᛸᲀ;
    public final ᛷᛲᛱᲇ ᛸᛳᛱᛷ;
    public final ᛴᲀᛶᛷ ᲀᛵᛵᲁ;
    public final ArrayList ᲁᲈᲁᛶ;

    public ᛴᛵᛷᛳ() {
        super((byte) 3);
        this.ᛲᛲᛸᲈ = ᛱᛵᲀᛸ.ᛶᛲᲁᲀ();
        this.ᲁᲈᲁᛶ = new ArrayList();
        int i = ᛲᛲᲈᛸ.ᛶᛴᛵᲁ;
        this.ᛸᛳᛱᛷ = new ᛷᛲᛱᲇ();
        this.ᲀᛵᛵᲁ = new ᛴᲀᛶᛷ();
        ᲁᲈᛳᛸ r0 = new ᲁᲈᛳᛸ(this, (byte) 6);
        ᛲᲁᲈᲇ.ᲈᛵᲇᛶ(ᛲᲁᲈᲇ.ᛶᛴᛵᲁ);
        synchronized (ᛲᲁᲈᲇ.ᲇᛲᛲᛳ) {
            ᛲᲁᲈᲇ.ᲁᲈᲁᛶ = ᲈᛴᛱᛵ.ᛶᛱᲇᛶ(ᛲᲁᲈᲇ.ᲁᲈᲁᛶ, r0);
        }
        this.ᛷᲈᛸᲀ = new ᛵᛱᛵ(r0, (byte) 7);
    }

    @Override // yyds.ᛲᛴᛵᲀ
    public final void ᛸᛲᛵᲁ() {
        synchronized (this.ᛴᛱᛲᛵ) {
            ArrayList arrayList = this.ᲁᲈᲁᛶ;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ᛳᛳᛲᛱ r4 = (ᛳᛳᛲᛱ) arrayList.get(i);
                if (r4 instanceof ᲈᛳᲀᛱ) {
                    ᛱᛵᲀᛸ.ᛲᛲᛸᲈ(this.ᛲᛲᛸᲈ, ((ᲈᛳᲀᛱ) r4).ᛶᛴᛵᲁ, ((ᲈᛳᲀᛱ) r4).ᲈᛵᲇᛶ);
                } else {
                    if (!(r4 instanceof ᲇᲀᲁᛲ)) {
                        throw new ᲀᛸᛳᲀ();
                    }
                    ᛱᛵᲀᛸ.ᛲᲀᛳᛶ(this.ᛲᛲᛸᲈ, ((ᲇᲀᲁᛲ) r4).ᛶᛴᛵᲁ);
                }
            }
        }
        this.ᲁᲈᲁᛶ.clear();
    }

    @Override // yyds.ᛲᛴᛵᲀ
    public final void ᛸᛳᛱᛷ(ᛴᛱᛳᛱ r2) {
        this.ᲀᛵᛵᲁ.ᲀᛵᛵᲁ(r2);
        ᲇᛲᛲᛳ(r2);
        ᛸᛲᛵᲁ();
    }

    @Override // yyds.ᛲᛴᛵᲀ
    public final ᲀᛸᲁᛱ ᲁᲈᲁᛶ(ᛴᛱᛳᛱ r5) {
        ᛴᲀᛶᛷ r0 = this.ᲀᛵᛵᲁ;
        ᲀᛸᲁᛱ r1 = (ᲀᛸᲁᛱ) r0.ᛲᛲᛸᲈ(r5);
        if (r1 == null) {
            r1 = new ᲁᛱᲀᲈ((Object) this, (Object) r5, (byte) 27);
            int i = r0.ᛴᛱᛲᛵ(r5);
            if (i < 0) {
                i = ~i;
            }
            Object[] objArr = r0.ᲇᛲᛲᛳ;
            Object obj = objArr[i];
            r0.ᲈᛵᲇᛶ[i] = r5;
            objArr[i] = r1;
        }
        return r1;
    }

    @Override // yyds.ᛲᛴᛵᲀ
    public final void ᲇᛲᛲᛳ(ᛴᛱᛳᛱ r2) {
        this.ᲁᲈᲁᛶ.add(new ᲇᲀᲁᛲ(r2));
    }

    @Override // yyds.ᛲᛴᛵᲀ
    public final void ᲇᛸᛵᛶ() {
        this.ᛷᲈᛸᲀ.ᲇᛲᛲᛳ();
        this.ᲁᲈᲁᛶ.clear();
        this.ᲀᛵᛵᲁ.ᛶᛴᛵᲁ();
        synchronized (this.ᛴᛱᛲᛵ) {
            this.ᛲᛲᛸᲈ.ᛶᛴᛵᲁ();
        }
    }
}
