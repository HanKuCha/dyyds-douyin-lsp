package yyds;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᲁᛲᛳ extends AbstractMap implements Map, ᲇᛵᛲᛵ {
    public ᛳᲀᛳᲀ ᛲᛲᛸᲈ;
    public ᲀᛷᲇᛵ ᛴᛱᛲᛵ = new ᲀᛷᲇᛵ(8);
    public ᲁᲁᛶ ᛷᲈᛸᲀ;
    public int ᛸᛳᛱᛷ;
    public int ᲀᛵᛵᲁ;
    public Object ᲁᲈᲁᛶ;

    public ᲇᲁᛲᛳ(ᲁᲁᛶ r3) {
        this.ᛲᛲᛸᲈ = r3.ᛴᛱᛲᛵ;
        this.ᲀᛵᛵᲁ = r3.ᛲᛲᛸᲈ;
        this.ᛷᲈᛸᲀ = r3;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.ᛲᛲᛸᲈ = ᛳᲀᛳᲀ.ᲇᛸᛵᛶ;
        ᲇᛸᛵᛶ(0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof ᛵᛵᛶᲀ) {
            return ᲈᛵᲇᛶ((ᛵᛵᛶᲀ) obj);
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof ᲁᛳᲇᛶ) {
            return super.containsValue((ᲁᛳᲇᛶ) obj);
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return new ᲀᲈᲁᛲ(this, (byte) 0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj instanceof ᛵᛵᛶᲀ) {
            return (ᲁᛳᲇᛶ) ᲇᛲᛲᛳ((ᛵᛵᛶᲀ) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof ᛵᛵᛶᲀ) ? obj2 : (ᲁᛳᲇᛶ) super.getOrDefault((ᛵᛵᛶᲀ) obj, (ᲁᛳᲇᛶ) obj2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        return new ᲀᲈᲁᛲ(this, (byte) 1);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        this.ᲁᲈᲁᛶ = null;
        this.ᛲᛲᛸᲈ = this.ᛲᛲᛸᲈ.ᲁᲈᛳᛸ(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        return this.ᲁᲈᲁᛶ;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        ᲇᲀᲀᲇ r1 = null;
        ᲇᲀᲀᲇ r0 = map instanceof ᲇᲀᲀᲇ ? (ᲇᲀᲀᲇ) map : null;
        if (r0 == null) {
            ᲇᲁᛲᛳ r2 = map instanceof ᲇᲁᛲᛳ ? (ᲇᲁᛲᛳ) map : null;
            if (r2 != null) {
                r1 = r2.ᛶᛴᛵᲁ();
            }
        } else {
            r1 = r0;
        }
        if (r1 == null) {
            super.putAll(map);
            return;
        }
        ᛲᛱᛷᲈ r6 = new ᛲᛱᛷᲈ();
        r6.ᛶᛴᛵᲁ = 0;
        int i = this.ᲀᛵᛵᲁ;
        this.ᛲᛲᛸᲈ = this.ᛲᛲᛸᲈ.ᛶᛲᲁᲀ(r1.ᛴᛱᛲᛵ, 0, r6, this);
        int i2 = (r1.ᛲᛲᛸᲈ + i) - r6.ᛶᛴᛵᲁ;
        if (i != i2) {
            ᲇᛸᛵᛶ(i2);
        }
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        int i = this.ᲀᛵᛵᲁ;
        ᛳᲀᛳᲀ r8 = this.ᛲᛲᛸᲈ.ᛲᛴᲁᛷ(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        if (r8 == null) {
            r8 = ᛳᲀᛳᲀ.ᲇᛸᛵᛶ;
        }
        this.ᛲᛲᛸᲈ = r8;
        return i != this.ᲀᛵᛵᲁ;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.ᲀᛵᛵᲁ;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        return new ᲁᛵᛷᲀ(this, (byte) 1);
    }

    public final ᲁᲁᛶ ᛶᛴᛵᲁ() {
        ᛳᲀᛳᲀ r0 = this.ᛲᛲᛸᲈ;
        ᲁᲁᛶ r1 = this.ᛷᲈᛸᲀ;
        if (r0 != r1.ᛴᛱᛲᛵ) {
            this.ᛴᛱᛲᛵ = new ᲀᛷᲇᛵ((byte) 8);
            r1 = new ᲁᲁᛶ(this.ᛲᛲᛸᲈ, this.ᲀᛵᛵᲁ);
        }
        this.ᛷᲈᛸᲀ = r1;
        return r1;
    }

    public final Object ᛸᛲᛵᲁ(Object obj) {
        this.ᲁᲈᲁᛶ = null;
        ᛳᲀᛳᲀ r4 = this.ᛲᛲᛸᲈ.ᲁᛱᲇᛳ(obj != null ? obj.hashCode() : 0, obj, 0, this);
        if (r4 == null) {
            r4 = ᛳᲀᛳᲀ.ᲇᛸᛵᛶ;
        }
        this.ᛲᛲᛸᲈ = r4;
        return this.ᲁᲈᲁᛶ;
    }

    public final Object ᲇᛲᛲᛳ(Object obj) {
        return this.ᛲᛲᛸᲈ.ᛲᛲᛸᲈ(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    public final void ᲇᛸᛵᛶ(int i) {
        this.ᲀᛵᛵᲁ = i;
        this.ᛸᛳᛱᛷ++;
    }

    public final boolean ᲈᛵᲇᛶ(Object obj) {
        return this.ᛲᛲᛸᲈ.ᛸᛲᛵᲁ(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object remove(Object obj) {
        if (obj instanceof ᛵᛵᛶᲀ) {
            return (ᲁᛳᲇᛶ) ᛸᛲᛵᲁ((ᛵᛵᛶᲀ) obj);
        }
        return null;
    }
}
