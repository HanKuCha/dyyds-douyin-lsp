package yyds;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛳᲀᲈᲀ {
    public final Set ᛶᛴᛵᲁ;
    public final boolean ᲈᛵᲇᛶ;

    public ᛳᲀᲈᲀ(Set set, boolean z) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-733671153209344L);
        this.ᛶᛴᛵᲁ = set;
        this.ᲈᛵᲇᛶ = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛳᲀᲈᲀ)) {
            return false;
        }
        ᛳᲀᲈᲀ r3 = (ᛳᲀᲈᲀ) obj;
        return this.ᛶᛴᛵᲁ.equals(r3.ᛶᛴᛵᲁ) && this.ᲈᛵᲇᛶ == r3.ᲈᛵᲇᛶ;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.ᲈᛵᲇᛶ) + (this.ᛶᛴᛵᲁ.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-733714102882304L));
        sb.append(this.ᛶᛴᛵᲁ);
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-733804297195520L));
        return ᲁᛸᛵᛴ.ᛷᲈᛸᲀ(sb, this.ᲈᛵᲇᛶ, ')');
    }

    public final boolean ᛶᛴᛵᲁ() {
        return !this.ᛶᛴᛵᲁ.isEmpty() || this.ᲈᛵᲇᛶ;
    }
}
