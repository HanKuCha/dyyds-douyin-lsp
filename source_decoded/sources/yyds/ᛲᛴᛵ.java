package yyds;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛴᛵ implements Iterator, Map.Entry {
    public int ᛲᛲᛸᲈ = -1;
    public int ᛴᛱᛲᛵ;
    public final /* synthetic */ ᛷᛲᛴᛲ ᛸᛳᛱᛷ;
    public boolean ᲁᲈᲁᛶ;

    public ᛲᛴᛵ(ᛷᛲᛴᛲ r1) {
        this.ᛸᛳᛱᛷ = r1;
        this.ᛴᛱᛲᛵ = r1.ᲁᲈᲁᛶ - 1;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!this.ᲁᲈᲁᛶ) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("This container does not support retaining Map.Entry objects");
            return false;
        }
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            int i = this.ᛲᛲᛸᲈ;
            ᛷᛲᛴᛲ r3 = this.ᛸᛳᛱᛷ;
            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(key, r3.ᛴᛱᛲᛵ(i)) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(entry.getValue(), r3.ᲀᛵᛵᲁ(this.ᛲᛲᛸᲈ))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        if (this.ᲁᲈᲁᛶ) {
            return this.ᛸᛳᛱᛷ.ᛴᛱᛲᛵ(this.ᛲᛲᛸᲈ);
        }
        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("This container does not support retaining Map.Entry objects");
        return null;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (this.ᲁᲈᲁᛶ) {
            return this.ᛸᛳᛱᛷ.ᲀᛵᛵᲁ(this.ᛲᛲᛸᲈ);
        }
        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("This container does not support retaining Map.Entry objects");
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.ᛲᛲᛸᲈ < this.ᛴᛱᛲᛵ;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        if (!this.ᲁᲈᲁᛶ) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("This container does not support retaining Map.Entry objects");
            return 0;
        }
        int i = this.ᛲᛲᛸᲈ;
        ᛷᛲᛴᛲ r2 = this.ᛸᛳᛱᛷ;
        Object obj = r2.ᛴᛱᛲᛵ(i);
        Object obj2 = r2.ᲀᛵᛵᲁ(this.ᛲᛲᛸᲈ);
        return (obj == null ? 0 : obj.hashCode()) ^ (obj2 != null ? obj2.hashCode() : 0);
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            ᛶᲀᲁᛲ.ᲁᛱᲇᛳ();
            return null;
        }
        this.ᛲᛲᛸᲈ++;
        this.ᲁᲈᲁᛶ = true;
        return this;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.ᲁᲈᲁᛶ) {
            throw new IllegalStateException();
        }
        this.ᛸᛳᛱᛷ.ᲁᲈᲁᛶ(this.ᛲᛲᛸᲈ);
        this.ᛲᛲᛸᲈ--;
        this.ᛴᛱᛲᛵ--;
        this.ᲁᲈᲁᛶ = false;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (this.ᲁᲈᲁᛶ) {
            return this.ᛸᛳᛱᛷ.ᛸᛳᛱᛷ(this.ᛲᛲᛸᲈ, obj);
        }
        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("This container does not support retaining Map.Entry objects");
        return null;
    }

    public final String toString() {
        return getKey() + "=" + getValue();
    }
}
