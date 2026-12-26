package yyds;

import java.lang.ref.WeakReference;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛲᛸᛶ {
    public final ᛳᲀᲈᲀ ᛶᛴᛵᲁ;
    public final WeakReference ᲇᛲᛲᛳ;
    public final String ᲈᛵᲇᛶ;
    public Set ᛸᛲᛵᲁ = ᛳᛳᛸᛴ.ᛴᛱᛲᛵ;
    public boolean ᲇᛸᛵᛶ = false;
    public int ᛴᛱᛲᛵ = 3;
    public boolean ᛲᛲᛸᲈ = false;
    public boolean ᲁᲈᲁᛶ = false;
    public boolean ᛸᛳᛱᛷ = false;
    public long ᲀᛵᛵᲁ = 0;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛴᛲᛸᛶ)) {
            return false;
        }
        ᛴᛲᛸᛶ r3 = (ᛴᛲᛸᛶ) obj;
        return this.ᛶᛴᛵᲁ.equals(r3.ᛶᛴᛵᲁ) && this.ᲈᛵᲇᛶ.equals(r3.ᲈᛵᲇᛶ) && this.ᲇᛲᛲᛳ.equals(r3.ᲇᛲᛲᛳ) && this.ᛸᛲᛵᲁ.equals(r3.ᛸᛲᛵᲁ) && this.ᲇᛸᛵᛶ == r3.ᲇᛸᛵᛶ && this.ᛴᛱᛲᛵ == r3.ᛴᛱᛲᛵ && this.ᛲᛲᛸᲈ == r3.ᛲᛲᛸᲈ && this.ᲁᲈᲁᛶ == r3.ᲁᲈᲁᛶ && this.ᛸᛳᛱᛷ == r3.ᛸᛳᛱᛷ && this.ᲀᛵᛵᲁ == r3.ᲀᛵᛵᲁ;
    }

    public final int hashCode() {
        return Long.hashCode(this.ᲀᛵᛵᲁ) + ᲁᛲᲀᛸ.ᲇᛲᛲᛳ(ᲁᛲᲀᛸ.ᲇᛲᛲᛳ(ᲁᛲᲀᛸ.ᲇᛲᛲᛳ(ᲁᛴᛸᛱ.ᲁᲈᲁᛶ(this.ᛴᛱᛲᛵ, ᲁᛲᲀᛸ.ᲇᛲᛲᛳ((this.ᛸᛲᛵᲁ.hashCode() + ((this.ᲇᛲᛲᛳ.hashCode() + ᲁᛴᛸᛱ.ᲀᛵᛵᲁ(this.ᲈᛵᲇᛶ, this.ᛶᛴᛵᲁ.hashCode() * 31, 31)) * 31)) * 31, 31, this.ᲇᛸᛵᛶ), 31), 31, this.ᛲᛲᛸᲈ), 31, this.ᲁᲈᲁᛶ), 31, this.ᛸᛳᛱᛷ);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReplyLoadState(filterSnapshot=");
        sb.append(this.ᛶᛴᛵᲁ);
        sb.append(", rootId=");
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᲈᛵᲇᛶ, -670187241607168L);
        ᲁᛸᛵᛴ.ᛸᛳᛶᲁ(sb, this.ᲇᛲᛲᛳ, -670243076182016L);
        sb.append(this.ᛸᛲᛵᲁ);
        sb.append(", autoChain=");
        ᲁᛴᛸᛱ.ᛶᛱᛳᛸ(sb, this.ᲇᛸᛵᛶ, -670359040299008L);
        ᲁᛴᛸᛱ.ᛵᲇᛴᲇ(sb, this.ᛴᛱᛲᛵ, -670414874873856L);
        ᲁᛴᛸᛱ.ᛶᛱᛳᛸ(sb, this.ᛲᛲᛸᲈ, -670457824546816L);
        ᲁᛴᛸᛱ.ᛶᛱᛳᛸ(sb, this.ᲁᲈᲁᛶ, -670509364154368L);
        ᲁᛴᛸᛱ.ᛶᛱᛳᛸ(sb, this.ᛸᛳᛱᛷ, -670565198729216L);
        return ᲁᛸᛵᛴ.ᛸᛳᛱᛷ(sb, this.ᲀᛵᛵᲁ, ')');
    }

    public ᛴᛲᛸᛶ(ᛳᲀᲈᲀ r3, String str, WeakReference weakReference) {
        this.ᛶᛴᛵᲁ = r3;
        this.ᲈᛵᲇᛶ = str;
        this.ᲇᛲᛲᛳ = weakReference;
    }
}
