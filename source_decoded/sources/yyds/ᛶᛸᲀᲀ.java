package yyds;

import android.util.Log;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛸᲀᲀ {
    public int ᛴᛱᛲᛵ;
    public final int ᲇᛸᛵᛶ;
    public final ᛸᛴᲇ ᛶᛴᛵᲁ = new ᛸᛴᲇ((byte) 28);
    public final ᲇᛴᛲᲇ ᲈᛵᲇᛶ = new ᲇᛴᛲᲇ(0);
    public final HashMap ᲇᛲᛲᛳ = new HashMap();
    public final HashMap ᛸᛲᛵᲁ = new HashMap();

    public ᛶᛸᲀᲀ(int i) {
        this.ᲇᛸᛵᛶ = i;
    }

    public final synchronized void ᛲᛲᛸᲈ(Object obj) {
        Class<?> cls = obj.getClass();
        ᛴᛲᛴ r1 = ᛸᛲᛵᲁ(cls);
        int i = r1.ᛶᛴᛵᲁ(obj);
        int i2 = r1.ᲈᛵᲇᛶ() * i;
        if (i2 <= this.ᲇᛸᛵᛶ / 2) {
            ᲇᛴᛲᲇ r3 = this.ᲈᛵᲇᛶ;
            ᛸᛱᲀᲇ r4 = (ᛸᛱᲀᲇ) ((ArrayDeque) r3.ᛴᛱᛲᛵ).poll();
            if (r4 == null) {
                r4 = r3.ᲀᛵᛵᲁ();
            }
            ᛲᲁᲁᛸ r5 = (ᛲᲁᲁᛸ) r4;
            r5.ᲈᛵᲇᛶ = i;
            r5.ᲇᛲᛲᛳ = cls;
            this.ᛶᛴᛵᲁ.ᛷᲀᛴᛱ(r5, obj);
            NavigableMap navigableMap = ᛴᛱᛲᛵ(cls);
            Integer num = (Integer) navigableMap.get(Integer.valueOf(r5.ᲈᛵᲇᛶ));
            navigableMap.put(Integer.valueOf(r5.ᲈᛵᲇᛶ), Integer.valueOf(num != null ? 1 + num.intValue() : 1));
            this.ᛴᛱᛲᛵ += i2;
            ᲈᛵᲇᛶ(this.ᲇᛸᛵᛶ);
        }
    }

    public final NavigableMap ᛴᛱᛲᛵ(Class cls) {
        HashMap map = this.ᲇᛲᛲᛳ;
        NavigableMap navigableMap = (NavigableMap) map.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        map.put(cls, treeMap);
        return treeMap;
    }

    public final void ᛶᛴᛵᲁ(Class cls, int i) {
        NavigableMap navigableMap = ᛴᛱᛲᛵ(cls);
        Integer num = (Integer) navigableMap.get(Integer.valueOf(i));
        if (num != null) {
            if (num.intValue() == 1) {
                navigableMap.remove(Integer.valueOf(i));
                return;
            } else {
                navigableMap.put(Integer.valueOf(i), Integer.valueOf(num.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + i + ", this: " + this);
    }

    public final ᛴᛲᛴ ᛸᛲᛵᲁ(Class cls) {
        ᛴᛲᛴ r0;
        HashMap map = this.ᛸᛲᛵᲁ;
        ᛴᛲᛴ r1 = (ᛴᛲᛴ) map.get(cls);
        if (r1 != null) {
            return r1;
        }
        if (cls.equals(int[].class)) {
            r0 = new ᛴᛲᛴ((byte) 1);
        } else {
            if (!cls.equals(byte[].class)) {
                ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("No array pool found for: ".concat(cls.getSimpleName()));
                return null;
            }
            r0 = new ᛴᛲᛴ((byte) 0);
        }
        map.put(cls, r0);
        return r0;
    }

    public final synchronized Object ᲇᛲᛲᛳ(Class cls, int i) {
        ᛲᲁᲁᛸ r0;
        int i2;
        Integer num = (Integer) ᛴᛱᛲᛵ(cls).ceilingKey(Integer.valueOf(i));
        boolean z = num != null && ((i2 = this.ᛴᛱᛲᛵ) == 0 || this.ᲇᛸᛵᛶ / i2 >= 2 || num.intValue() <= (i << 3));
        ᲇᛴᛲᲇ r2 = this.ᲈᛵᲇᛶ;
        if (z) {
            int iIntValue = num.intValue();
            ᛸᛱᲀᲇ r1 = (ᛸᛱᲀᲇ) ((ArrayDeque) r2.ᛴᛱᛲᛵ).poll();
            if (r1 == null) {
                r1 = r2.ᲀᛵᛵᲁ();
            }
            r0 = (ᛲᲁᲁᛸ) r1;
            r0.ᲈᛵᲇᛶ = iIntValue;
            r0.ᲇᛲᛲᛳ = cls;
        } else {
            ᛸᛱᲀᲇ r3 = (ᛸᛱᲀᲇ) ((ArrayDeque) r2.ᛴᛱᛲᛵ).poll();
            if (r3 == null) {
                r3 = r2.ᲀᛵᛵᲁ();
            }
            r0 = (ᛲᲁᲁᛸ) r3;
            r0.ᲈᛵᲇᛶ = i;
            r0.ᲇᛲᛲᛳ = cls;
        }
        return ᲇᛸᛵᛶ(r0, cls);
    }

    public final Object ᲇᛸᛵᛶ(ᛲᲁᲁᛸ r5, Class cls) {
        ᛴᛲᛴ r0 = ᛸᛲᛵᲁ(cls);
        Object obj = this.ᛶᛴᛵᲁ.ᲈᛶᛱᛳ(r5);
        if (obj != null) {
            this.ᛴᛱᛲᛵ -= r0.ᲈᛵᲇᛶ() * r0.ᛶᛴᛵᲁ(obj);
            ᛶᛴᛵᲁ(cls, r0.ᛶᛴᛵᲁ(obj));
            return obj;
        }
        if (Log.isLoggable(r0.ᲇᛲᛲᛳ(), 2)) {
            Log.v(r0.ᲇᛲᛲᛳ(), "Allocated " + r5.ᲈᛵᲇᛶ + " bytes");
        }
        int i = r5.ᲈᛵᲇᛶ;
        switch (r0.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return new byte[i];
            default:
                return new int[i];
        }
    }

    public final void ᲈᛵᲇᛶ(int i) {
        while (this.ᛴᛱᛲᛵ > i) {
            Object obj = this.ᛶᛴᛵᲁ.ᲁᛳᛵᲀ();
            ᲀᛵᛴᛶ.ᛸᛳᛱᛷ(obj);
            ᛴᛲᛴ r1 = ᛸᛲᛵᲁ(obj.getClass());
            this.ᛴᛱᛲᛵ -= r1.ᲈᛵᲇᛶ() * r1.ᛶᛴᛵᲁ(obj);
            ᛶᛴᛵᲁ(obj.getClass(), r1.ᛶᛴᛵᲁ(obj));
            if (Log.isLoggable(r1.ᲇᛲᛲᛳ(), 2)) {
                Log.v(r1.ᲇᛲᛲᛳ(), "evicted: " + r1.ᛶᛴᛵᲁ(obj));
            }
        }
    }
}
