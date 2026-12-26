package yyds;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ᛵᛳᛲᛵ {
    public int ᛴᛱᛲᛵ;
    public final short ᛶᛴᛵᲁ;
    public int ᛸᛲᛵᲁ;
    public final ᲀᛷᲇᛵ ᲇᛲᛲᛳ;
    public int ᲇᛸᛵᛶ;
    public final ᛳᲀᲈᛵ ᲈᛵᲇᛶ;

    /* JADX WARN: Multi-variable type inference failed */
    public ᛵᛳᛲᛵ(int i) {
        this.ᛶᛴᛵᲁ = i;
        if (i <= 0) {
            ᲀᛵᛴᛶ.ᲀᲈᛳᲁ("maxSize <= 0");
            throw null;
        }
        this.ᲈᛵᲇᛶ = new ᛳᲀᲈᛵ((byte) 1);
        this.ᲇᛲᛲᛳ = new ᲀᛷᲇᛵ((byte) 6);
    }

    public final String toString() {
        String str;
        synchronized (this.ᲇᛲᛲᛳ) {
            int i = this.ᲇᛸᛵᛶ;
            int i2 = this.ᛴᛱᛲᛵ + i;
            str = "LruCache[maxSize=" + ((int) this.ᛶᛴᛵᲁ) + ",hits=" + this.ᲇᛸᛵᛶ + ",misses=" + this.ᛴᛱᛲᛵ + ",hitRate=" + (i2 != 0 ? (i * 100) / i2 : 0) + "%]";
        }
        return str;
    }

    public final void ᛶᛴᛵᲁ(Object obj, Object obj2, Object obj3) {
    }

    public final void ᛸᛲᛵᲁ(int i) {
        while (true) {
            synchronized (this.ᲇᛲᛲᛳ) {
                if (this.ᛸᛲᛵᲁ < 0 || (this.ᲈᛵᲇᛶ.ᲈᛵᲇᛶ.isEmpty() && this.ᛸᛲᛵᲁ != 0)) {
                    break;
                }
                if (this.ᛸᛲᛵᲁ <= i || this.ᲈᛵᲇᛶ.ᲈᛵᲇᛶ.isEmpty()) {
                    return;
                }
                Map.Entry entry = (Map.Entry) ᲈᛴᛱᛵ.ᛸᲁᲈᲀ(this.ᲈᛵᲇᛶ.ᲈᛵᲇᛶ.entrySet());
                if (entry == null) {
                    return;
                }
                Object key = entry.getKey();
                entry.getValue();
                this.ᲈᛵᲇᛶ.ᲈᛵᲇᛶ.remove(key);
                this.ᛸᛲᛵᲁ--;
            }
        }
        throw new IllegalStateException("LruCache.sizeOf() is reporting inconsistent results!");
    }

    public final Object ᲇᛲᛲᛳ(Object obj, Object obj2) {
        Object objPut;
        synchronized (this.ᲇᛲᛲᛳ) {
            this.ᛸᛲᛵᲁ++;
            objPut = this.ᲈᛵᲇᛶ.ᲈᛵᲇᛶ.put(obj, obj2);
            if (objPut != null) {
                this.ᛸᛲᛵᲁ--;
            }
        }
        ᛸᛲᛵᲁ(this.ᛶᛴᛵᲁ);
        return objPut;
    }

    public final Object ᲈᛵᲇᛶ(Object obj) {
        synchronized (this.ᲇᛲᛲᛳ) {
            Object obj2 = this.ᲈᛵᲇᛶ.ᲈᛵᲇᛶ.get(obj);
            if (obj2 != null) {
                this.ᲇᛸᛵᛶ++;
                return obj2;
            }
            this.ᛴᛱᛲᛵ++;
            return null;
        }
    }
}
