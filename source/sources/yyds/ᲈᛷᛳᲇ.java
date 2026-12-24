package yyds;

import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲈᛷᛳᲇ {
    public boolean ᛲᛲᛸᲈ;
    public boolean ᛴᛱᛲᛵ;
    public final long ᛶᛴᛵᲁ;
    public final ᛸᛸᛲᲀ ᛸᛲᛵᲁ;
    public final float ᲇᛲᛲᛳ;
    public final WeakReference ᲇᛸᛵᛶ;
    public final float ᲈᛵᲇᛶ;

    public ᲈᛷᛳᲇ(long j, float f, float f2, ᛸᛸᛲᲀ r7, WeakReference weakReference) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-931729275097088L);
        this.ᛶᛴᛵᲁ = j;
        this.ᲈᛵᲇᛶ = f;
        this.ᲇᛲᛲᛳ = f2;
        this.ᛸᛲᛵᲁ = r7;
        this.ᲇᛸᛵᛶ = weakReference;
        this.ᛴᛱᛲᛵ = true;
        this.ᛲᛲᛸᲈ = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᲈᛷᛳᲇ)) {
            return false;
        }
        ᲈᛷᛳᲇ r5 = (ᲈᛷᛳᲇ) obj;
        return this.ᛶᛴᛵᲁ == r5.ᛶᛴᛵᲁ && Float.compare(this.ᲈᛵᲇᛶ, r5.ᲈᛵᲇᛶ) == 0 && Float.compare(this.ᲇᛲᛲᛳ, r5.ᲇᛲᛲᛳ) == 0 && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛸᛲᛵᲁ, r5.ᛸᛲᛵᲁ) && this.ᲇᛸᛵᛶ.equals(r5.ᲇᛸᛵᛶ) && this.ᛴᛱᛲᛵ == r5.ᛴᛱᛲᛵ && this.ᛲᛲᛸᲈ == r5.ᛲᛲᛸᲈ;
    }

    public final int hashCode() {
        int i = ᲁᛸᛵᛴ.ᲈᛵᲇᛶ(this.ᲇᛲᛲᛳ, ᲁᛸᛵᛴ.ᲈᛵᲇᛶ(this.ᲈᛵᲇᛶ, Long.hashCode(this.ᛶᛴᛵᲁ) * 31, 31), 31);
        ᛸᛸᛲᲀ r2 = this.ᛸᛲᛵᲁ;
        return Boolean.hashCode(this.ᛲᛲᛸᲈ) + ᲁᛲᲀᛸ.ᲇᛲᛲᛳ((this.ᲇᛸᛵᛶ.hashCode() + ((i + (r2 == null ? 0 : r2.hashCode())) * 31)) * 31, 31, this.ᛴᛱᛲᛵ);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-931797994573824L));
        ᲁᛴᛸᛱ.ᛸᛴᲈᛳ(sb, this.ᛶᛴᛵᲁ, -931875303985152L);
        ᲁᛴᛸᛱ.ᲈᛶᛱᛳ(sb, this.ᲈᛵᲇᛶ, -931896778821632L);
        ᲁᛴᛸᛱ.ᲈᛶᛱᛳ(sb, this.ᲇᛲᛲᛳ, -931918253658112L);
        sb.append(this.ᛸᛲᛵᲁ);
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-931974088232960L));
        ᲁᛸᛵᛴ.ᛸᛳᛶᲁ(sb, this.ᲇᛸᛵᛶ, -932021332873216L);
        ᲁᛴᛸᛱ.ᛶᛱᛳᛸ(sb, this.ᛴᛱᛲᛵ, -932064282546176L);
        return ᲁᛸᛵᛴ.ᛷᲈᛸᲀ(sb, this.ᛲᛲᛸᲈ, ')');
    }
}
