package yyds;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛲᛲᛷ implements Map.Entry {
    public ᲀᛲᛲᛷ ᛲᛲᛸᲈ;
    public ᲀᛲᛲᛷ ᛴᛱᛲᛵ;
    public Object ᛶᛲᲁᲀ;
    public final Object ᛷᲈᛸᲀ;
    public ᲀᛲᛲᛷ ᛸᛳᛱᛷ;
    public ᲀᛲᛲᛷ ᲀᛵᛵᲁ;
    public int ᲁᛱᲇᛳ;
    public final boolean ᲁᲈᛳᛸ;
    public ᲀᛲᛲᛷ ᲁᲈᲁᛶ;

    public ᲀᛲᛲᛷ(boolean z, ᲀᛲᛲᛷ r2, Object obj, ᲀᛲᛲᛷ r4, ᲀᛲᛲᛷ r5) {
        this.ᛴᛱᛲᛵ = r2;
        this.ᛷᲈᛸᲀ = obj;
        this.ᲁᲈᛳᛸ = z;
        this.ᲁᛱᲇᛳ = 1;
        this.ᛸᛳᛱᛷ = r4;
        this.ᲀᛵᛵᲁ = r5;
        r5.ᛸᛳᛱᛷ = this;
        r4.ᲀᛵᛵᲁ = this;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = this.ᛷᲈᛸᲀ;
            if (obj2 != null ? obj2.equals(entry.getKey()) : entry.getKey() == null) {
                Object obj3 = this.ᛶᛲᲁᲀ;
                if (obj3 == null) {
                    if (entry.getValue() == null) {
                        return true;
                    }
                } else if (obj3.equals(entry.getValue())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.ᛷᲈᛸᲀ;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.ᛶᛲᲁᲀ;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object obj = this.ᛷᲈᛸᲀ;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.ᛶᛲᲁᲀ;
        return iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (obj == null && !this.ᲁᲈᛳᛸ) {
            ᛱᛶᲁᛸ.ᛶᛲᲁᲀ("value == null");
            return null;
        }
        Object obj2 = this.ᛶᛲᲁᲀ;
        this.ᛶᛲᲁᲀ = obj;
        return obj2;
    }

    public final String toString() {
        return this.ᛷᲈᛸᲀ + "=" + this.ᛶᛲᲁᲀ;
    }

    public ᲀᛲᛲᛷ(boolean z) {
        this.ᛷᲈᛸᲀ = null;
        this.ᲁᲈᛳᛸ = z;
        this.ᲀᛵᛵᲁ = this;
        this.ᛸᛳᛱᛷ = this;
    }
}
