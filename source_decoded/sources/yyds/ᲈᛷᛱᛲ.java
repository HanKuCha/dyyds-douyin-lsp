package yyds;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛷᛱᛲ extends AbstractSet {
    public final /* synthetic */ Map ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᲈᛷᛱᛲ(Map map, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = map;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        byte b = this.ᛴᛱᛲᛵ;
        Map map = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ((ᛱᛳᛱᛶ) map).clear();
                break;
            case 1:
                ((ᛱᛳᛱᛶ) map).clear();
                break;
            default:
                super.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        ᲀᛲᛲᛷ r3;
        byte b = this.ᛴᛱᛲᛵ;
        Map map = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                ᛱᛳᛱᛶ r1 = (ᛱᛳᛱᛶ) map;
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                ᲀᛲᛲᛷ r2 = null;
                if (key != null) {
                    try {
                        r3 = r1.ᛶᛴᛵᲁ(key, false);
                    } catch (ClassCastException unused) {
                        r3 = null;
                    }
                    break;
                } else {
                    r3 = null;
                }
                if (r3 != null && Objects.equals(r3.ᛶᛲᲁᲀ, entry.getValue())) {
                    r2 = r3;
                }
                return r2 != null;
            case 1:
                return ((ᛱᛳᛱᛶ) map).containsKey(obj);
            default:
                return super.contains(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.ᛴᛱᛲᛵ;
        Map map = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return new ᛱᛸᛴᛶ((ᛱᛳᛱᛶ) map, (byte) 0);
            case 1:
                return new ᛱᛸᛴᛶ((ᛱᛳᛱᛶ) map, (byte) 1);
            default:
                return new ᛲᛴᛵ((ᛷᛲᛴᛲ) map);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        ᲀᛲᛲᛷ r5;
        byte b = this.ᛴᛱᛲᛵ;
        ᲀᛲᛲᛷ r1 = null;
        Map map = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛱᛳᛱᛶ r2 = (ᛱᛳᛱᛶ) map;
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                if (key != null) {
                    try {
                        r5 = r2.ᛶᛴᛵᲁ(key, false);
                    } catch (ClassCastException unused) {
                        r5 = null;
                    }
                    break;
                } else {
                    r5 = null;
                }
                if (r5 != null && Objects.equals(r5.ᛶᛲᲁᲀ, entry.getValue())) {
                    r1 = r5;
                }
                if (r1 == null) {
                    return false;
                }
                r2.ᲇᛲᛲᛳ(r1, true);
                return true;
            case 1:
                ᛱᛳᛱᛶ r3 = (ᛱᛳᛱᛶ) map;
                if (obj != null) {
                    try {
                        r1 = r3.ᛶᛴᛵᲁ(obj, false);
                        break;
                    } catch (ClassCastException unused2) {
                    }
                }
                if (r1 != null) {
                    r3.ᲇᛲᛲᛳ(r1, true);
                }
                return r1 != null;
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        byte b = this.ᛴᛱᛲᛵ;
        Map map = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ((ᛱᛳᛱᛶ) map).ᛸᛳᛱᛷ;
            case 1:
                return ((ᛱᛳᛱᛶ) map).ᛸᛳᛱᛷ;
            default:
                return ((ᛷᛲᛴᛲ) map).ᲁᲈᲁᛶ;
        }
    }
}
