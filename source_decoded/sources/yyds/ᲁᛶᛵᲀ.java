package yyds;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᲁᛶᛵᲀ extends ᛶᛷᛶᲁ implements ᛲᲈᲀᲇ {
    public LinkedHashMap ᛵᲇᛴᲇ;
    public final ᲇᛷᛵᛴ ᛶᛱᛳᛸ;
    public final ᛴᛶᛴᲀ ᲁᛵᲀᛵ;
    public ᛸᛳᛸᛷ ᲈᛴᛱᲇ;
    public long ᲈᛶᛱᛳ = 0;
    public final ᛲᲁᛱᛳ ᛸᛴᲈᛳ = new ᛲᲁᛱᛳ(this);

    public ᲁᛶᛵᲀ(ᛴᛶᛴᲀ r3) {
        this.ᲁᛵᲀᛵ = r3;
        ᲇᛷᛵᛴ r4 = ᲁᲀᲇᲀ.ᛶᛴᛵᲁ;
        this.ᛶᛱᛳᛸ = new ᲇᛷᛵᛴ();
    }

    @Override // yyds.ᛱ
    public final ᲀᲈᲈᲁ getLayoutDirection() {
        return this.ᲁᛵᲀᛵ.ᲁᛵᲀᛵ.ᲇᲀᛴᛸ;
    }

    @Override // yyds.ᛶᛷᛶᲁ
    public final ᲀᛷᲈᲁ ᛱᲀᛲᲀ() {
        return this.ᲁᛵᲀᛵ.ᲁᛵᲀᛵ;
    }

    @Override // yyds.ᛶᛷᛶᲁ
    public final ᛶᛷᛶᲁ ᛲᛲᛱᲀ() {
        ᛴᛶᛴᲀ r0 = this.ᲁᛵᲀᛵ.ᲈᛶᛱᛳ;
        if (r0 != null) {
            return r0.ᲈᛷᛵᛱ();
        }
        return null;
    }

    @Override // yyds.ᛳᛱ, yyds.ᛲᲈᲀᲇ
    public final Object ᛲᛲᛸᲈ() {
        return this.ᲁᛵᲀᛵ.ᛲᛲᛸᲈ();
    }

    public void ᛲᛶᲀᲀ() {
        ᛵᛵᛴ().ᲈᛵᲇᛶ();
    }

    @Override // yyds.ᛶᛷᛶᲁ
    public final void ᛲᛸᛱᛷ() {
        ᛶᛱᛸᛲ(this.ᲈᛶᛱᛳ, 0.0f, null);
    }

    @Override // yyds.ᛶᛷᛶᲁ
    public final boolean ᛳᛵᲀᛶ() {
        return this.ᲈᛴᛱᲇ != null;
    }

    @Override // yyds.ᛶᛷᛶᲁ
    public final ᛸᛳᛸᛷ ᛵᛵᛴ() {
        ᛸᛳᛸᛷ r0 = this.ᲈᛴᛱᲇ;
        if (r0 != null) {
            return r0;
        }
        throw ᲁᛸᛵᛴ.ᲁᛱᲇᛳ("LookaheadDelegate has not been measured yet when measureResult is requested.");
    }

    @Override // yyds.ᛳᛱ
    public final void ᛶᛱᛸᛲ(long j, float f, ᲀᛸᲁᛱ r4) {
        ᲇᲀᛵᛴ(j);
        if (this.ᲁᛱᲇᛳ) {
            return;
        }
        ᛲᛶᲀᲀ();
    }

    @Override // yyds.ᛶᛷᛶᲁ
    public final long ᛶᛱᲇᛶ() {
        return this.ᲈᛶᛱᛳ;
    }

    @Override // yyds.ᛶᛷᛶᲁ
    public final ᲇᲁᛴᛷ ᛶᛵᛵᛷ() {
        return this.ᛸᛴᲈᛳ;
    }

    public final long ᛷᛵᲈᛱ(ᲁᛶᛵᲀ r5, boolean z) {
        long j = 0;
        while (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this, r5)) {
            this.getClass();
            j = ᛷᲀᲈᛶ.ᲇᛲᛲᛳ(j, this.ᲈᛶᛱᛳ);
            this = this.ᲁᛵᲀᛵ.ᛵᲇᛴᲇ.ᲈᛷᛵᛱ();
        }
        return j;
    }

    @Override // yyds.ᛵᲇᛳᲀ
    public final float ᲀᛵᛵᲁ() {
        return this.ᲁᛵᲀᛵ.ᲀᛵᛵᲁ();
    }

    @Override // yyds.ᛶᛷᛶᲁ, yyds.ᛱ
    public final boolean ᲁᛱᲇᛳ() {
        return true;
    }

    public final void ᲇᲀᛵᛴ(long j) {
        if (!ᛷᲀᲈᛶ.ᛶᛴᛵᲁ(this.ᲈᛶᛱᛳ, j)) {
            this.ᲈᛶᛱᛳ = j;
            ᛴᛶᛴᲀ r3 = this.ᲁᛵᲀᛵ;
            ᲀᛴᲈᛴ r4 = r3.ᲁᛵᲀᛵ.ᛵᛸᛵᛴ.ᛵᛷᛶ;
            if (r4 != null) {
                r4.ᛸᲀᲇᛲ();
            }
            ᛶᛷᛶᲁ.ᛳᛶᲇᛵ(r3);
        }
        if (this.ᛲᛴᲁᛷ) {
            return;
        }
        ᛸᲀᲇᛲ(ᛵᛵᛴ());
    }

    @Override // yyds.ᛶᛷᛶᲁ
    public final ᛶᛷᛶᲁ ᲈᛵᛷᛶ() {
        ᛴᛶᛴᲀ r0 = this.ᲁᛵᲀᛵ.ᛵᲇᛴᲇ;
        if (r0 != null) {
            return r0.ᲈᛷᛵᛱ();
        }
        return null;
    }

    @Override // yyds.ᛵᲇᛳᲀ
    public final float ᲈᛵᲇᛶ() {
        return this.ᲁᛵᲀᛵ.ᲈᛵᲇᛶ();
    }

    public final void ᲈᲇᛱᲀ(ᛸᛳᛸᛷ r7) {
        LinkedHashMap linkedHashMap;
        if (r7 != null) {
            ᛸᛲᲁᲀ((((long) r7.ᲇᛸᛵᛶ()) << 32) | (((long) r7.ᲇᛲᛲᛳ()) & 4294967295L));
        } else {
            ᛸᛲᲁᲀ(0L);
        }
        if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛴᛱᲇ, r7) && r7 != null && ((((linkedHashMap = this.ᛵᲇᛴᲇ) != null && !linkedHashMap.isEmpty()) || !r7.ᛶᛴᛵᲁ().isEmpty()) && !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r7.ᛶᛴᛵᲁ(), this.ᛵᲇᛴᲇ))) {
            this.ᲁᛵᲀᛵ.ᲁᛵᲀᛵ.ᛵᛸᛵᛴ.ᛵᛷᛶ.ᛸᛴᲈᛳ.ᲁᲈᲁᛶ();
            LinkedHashMap linkedHashMap2 = this.ᛵᲇᛴᲇ;
            if (linkedHashMap2 == null) {
                linkedHashMap2 = new LinkedHashMap();
                this.ᛵᲇᛴᲇ = linkedHashMap2;
            }
            linkedHashMap2.clear();
            linkedHashMap2.putAll(r7.ᛶᛴᛵᲁ());
        }
        this.ᲈᛴᛱᲇ = r7;
    }
}
