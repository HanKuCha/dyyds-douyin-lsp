package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛸᛵᲈ {
    public final ᛴᛸᲁᛴ ᛲᛲᛸᲈ;
    public final ᛴᛸᲁᛴ ᛴᛱᛲᛵ;
    public final ᲁᲈᛱ ᛶᛴᛵᲁ;
    public final Object ᛸᛲᛵᲁ;
    public ᛴᛸᲁᛴ ᛸᛳᛱᛷ;
    public long ᲁᲈᲁᛶ;
    public final Object ᲇᛲᛲᛳ;
    public final ᛴᛸᲁᛴ ᲇᛸᛵᛶ;
    public final ᲀᛶᛵᲈ ᲈᛵᲇᛶ;

    public ᲈᛸᛵᲈ(ᛸᲈᛳᛴ r1, ᲀᛶᛵᲈ r2, Object obj, Object obj2, ᛴᛸᲁᛴ r5) {
        this.ᛶᛴᛵᲁ = r1.ᛶᛴᛵᲁ(r2);
        this.ᲈᛵᲇᛶ = r2;
        this.ᲇᛲᛲᛳ = obj2;
        this.ᛸᛲᛵᲁ = obj;
        ᲀᛸᲁᛱ r3 = r2.ᛴᛱᛲᛵ;
        this.ᲇᛸᛵᛶ = (ᛴᛸᲁᛴ) r3.ᲁᲈᲁᛶ(obj);
        this.ᛴᛱᛲᛵ = (ᛴᛸᲁᛴ) r3.ᲁᲈᲁᛶ(obj2);
        this.ᛲᛲᛸᲈ = r5 != null ? ᛳᛱᛶᛸ.ᲁᲈᲁᛶ(r5) : ((ᛴᛸᲁᛴ) r3.ᲁᲈᲁᛶ(obj)).ᲇᛲᛲᛳ();
        this.ᲁᲈᲁᛶ = -1L;
    }

    public final String toString() {
        return "TargetBasedAnimation: " + this.ᛸᛲᛵᲁ + " -> " + this.ᲇᛲᛲᛳ + ",initial velocity: " + this.ᛲᛲᛸᲈ + ", duration: " + (ᛶᛴᛵᲁ() / 1000000) + " ms,animationSpec: " + this.ᛶᛴᛵᲁ;
    }

    public final long ᛶᛴᛵᲁ() {
        long j = this.ᲁᲈᲁᛶ;
        if (j >= 0) {
            return j;
        }
        long j2 = this.ᛶᛴᛵᲁ.ᲁᲈᲁᛶ(this.ᲇᛸᛵᛶ, this.ᛴᛱᛲᛵ, this.ᛲᛲᛸᲈ);
        this.ᲁᲈᲁᛶ = j2;
        return j2;
    }

    public final ᛴᛸᲁᛴ ᲇᛲᛲᛳ(long j) {
        if (j < ᛶᛴᛵᲁ()) {
            return this.ᛶᛴᛵᲁ.ᲇᲈᛷᲈ(j, this.ᲇᛸᛵᛶ, this.ᛴᛱᛲᛵ, this.ᛲᛲᛸᲈ);
        }
        ᛴᛸᲁᛴ r7 = this.ᛸᛳᛱᛷ;
        if (r7 != null) {
            return r7;
        }
        ᛴᛸᲁᛴ r8 = this.ᛶᛴᛵᲁ.ᛵᲇᛴᲇ(this.ᲇᛸᛵᛶ, this.ᛴᛱᛲᛵ, this.ᛲᛲᛸᲈ);
        this.ᛸᛳᛱᛷ = r8;
        return r8;
    }

    public final Object ᲈᛵᲇᛶ(long j) {
        if (j >= ᛶᛴᛵᲁ()) {
            return this.ᲇᛲᛲᛳ;
        }
        ᛴᛸᲁᛴ r7 = this.ᛶᛴᛵᲁ.ᲀᛵᛵᲁ(j, this.ᲇᛸᛵᛶ, this.ᛴᛱᛲᛵ, this.ᛲᛲᛸᲈ);
        int i = r7.ᲈᛵᲇᛶ();
        for (int i2 = 0; i2 < i; i2++) {
            if (Float.isNaN(r7.ᛶᛴᛵᲁ(i2))) {
                ᛴᲀᛵᛶ.ᲈᛵᲇᛶ("AnimationVector cannot contain a NaN. " + r7 + ". Animation: " + this + ", playTimeNanos: " + j);
            }
        }
        return this.ᲈᛵᲇᛶ.ᛲᛲᛸᲈ.ᲁᲈᲁᛶ(r7);
    }
}
