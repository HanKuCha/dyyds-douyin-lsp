package yyds;

import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲀᛸᛵ {
    public final Object ᛶᛴᛵᲁ;
    public final Collection ᲇᛲᛲᛳ;
    public final Object ᲈᛵᲇᛶ;

    public ᲀᛸᛵ(Object obj, Object obj2, Collection collection) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-905620168904704L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-905654528643072L);
        this.ᛶᛴᛵᲁ = obj;
        this.ᲈᛵᲇᛶ = obj2;
        this.ᲇᛲᛲᛳ = collection;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᲀᛸᛵ)) {
            return false;
        }
        ᲀᛸᛵ r3 = (ᲀᛸᛵ) obj;
        return this.ᛶᛴᛵᲁ.equals(r3.ᛶᛴᛵᲁ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ, r3.ᲈᛵᲇᛶ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲇᛲᛲᛳ, r3.ᲇᛲᛲᛳ);
    }

    public final int hashCode() {
        int iHashCode = (this.ᲈᛵᲇᛶ.hashCode() + (this.ᛶᛴᛵᲁ.hashCode() * 31)) * 31;
        Collection collection = this.ᲇᛲᛲᛳ;
        return iHashCode + (collection == null ? 0 : collection.hashCode());
    }

    public final String toString() {
        return ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-905766197792768L) + this.ᛶᛴᛵᲁ + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-905907931713536L) + this.ᲈᛵᲇᛶ + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-905959471321088L) + this.ᲇᛲᛲᛳ + ')';
    }
}
