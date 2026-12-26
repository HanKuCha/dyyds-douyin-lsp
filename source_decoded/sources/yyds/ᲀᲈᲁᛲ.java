package yyds;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᲈᲁᛲ extends ᛳᛵᲀᛶ {
    public final ᲇᲁᛲᛳ ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᲀᲈᲁᛲ(ᲇᲁᛲᛳ r1, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = r1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                this.ᛲᛲᛸᲈ.clear();
                break;
            default:
                this.ᛲᛲᛸᲈ.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                ᲇᲁᛲᛳ r2 = this.ᛲᛲᛸᲈ;
                Object obj2 = r2.get(key);
                if (obj2 != null) {
                    return obj2.equals(entry.getValue());
                }
                return entry.getValue() == null && r2.containsKey(entry.getKey());
            default:
                return this.ᛲᛲᛸᲈ.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.ᛴᛱᛲᛵ;
        ᲇᲁᛲᛳ r6 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return new ᛱᛸᛳᛷ(r6);
            default:
                ᛲᲈᛵ[] r2 = new ᛲᲈᛵ[8];
                for (int i = 0; i < 8; i++) {
                    r2[i] = new ᲇᲈᛳᛴ((byte) 1);
                }
                return new ᛴᲀᲀ(r6, r2);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return this.ᛲᛲᛸᲈ.remove(entry.getKey(), entry.getValue());
            default:
                ᲇᲁᛲᛳ r2 = this.ᛲᛲᛸᲈ;
                if (!r2.containsKey(obj)) {
                    return false;
                }
                r2.remove(obj);
                return true;
        }
    }

    @Override // yyds.ᛳᛵᲀᛶ
    public final int ᛶᛴᛵᲁ() {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                break;
        }
        return this.ᛲᛲᛸᲈ.ᲀᛵᛵᲁ;
    }
}
