package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛲᲀᛸ implements Comparable {
    public static final ᛷᛲᲀᛸ ᛲᛲᛸᲈ;
    public static final ᛷᛲᲀᛸ ᛸᛳᛱᛷ;
    public static final ᛷᛲᲀᛸ ᲀᛵᛵᲁ;
    public static final ᛷᛲᲀᛸ ᲁᲈᲁᛶ;
    public final int ᛴᛱᛲᛵ;

    static {
        ᛷᛲᲀᛸ r0 = new ᛷᛲᲀᛸ(100);
        ᛷᛲᲀᛸ r1 = new ᛷᛲᲀᛸ(200);
        ᛷᛲᲀᛸ r2 = new ᛷᛲᲀᛸ(300);
        ᛷᛲᲀᛸ r3 = new ᛷᛲᲀᛸ(400);
        ᛷᛲᲀᛸ r4 = new ᛷᛲᲀᛸ(500);
        ᛷᛲᲀᛸ r5 = new ᛷᛲᲀᛸ(600);
        ᛲᛲᛸᲈ = r5;
        ᛷᛲᲀᛸ r6 = new ᛷᛲᲀᛸ(700);
        ᛷᛲᲀᛸ r7 = new ᛷᛲᲀᛸ(800);
        ᛷᛲᲀᛸ r8 = new ᛷᛲᲀᛸ(900);
        ᲁᲈᲁᛶ = r3;
        ᛸᛳᛱᛷ = r4;
        ᲀᛵᛵᲁ = r6;
        ᛸᲁᛴᛵ.ᲈᛴᛱᲇ(r0, r1, r2, r3, r4, r5, r6, r7, r8);
    }

    public ᛷᛲᲀᛸ(int i) {
        this.ᛴᛱᛲᛵ = i;
        boolean z = false;
        if (1 <= i && i < 1001) {
            z = true;
        }
        if (z) {
            return;
        }
        ᛲᛶᲈᛳ.ᛶᛴᛵᲁ("Font weight can be in range [1, 1000]. Current value: " + i);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return ᛸᲁᛴᛵ.ᲀᛵᛵᲁ(this.ᛴᛱᛲᛵ, ((ᛷᛲᲀᛸ) obj).ᛴᛱᛲᛵ);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ᛷᛲᲀᛸ) {
            return this.ᛴᛱᛲᛵ == ((ᛷᛲᲀᛸ) obj).ᛴᛱᛲᛵ;
        }
        return false;
    }

    public final int hashCode() {
        return this.ᛴᛱᛲᛵ;
    }

    public final String toString() {
        return ᲁᛸᛵᛴ.ᲁᲈᲁᛶ(new StringBuilder("FontWeight(weight="), this.ᛴᛱᛲᛵ, ')');
    }
}
