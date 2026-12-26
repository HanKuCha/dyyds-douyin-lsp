package yyds;

import java.io.EOFException;
import java.io.IOException;
import java.io.StringReader;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛷᛶᛶ {
    public final ᲈᛵᛷᛳ ᛲᛲᛸᲈ;
    public final boolean ᛴᛱᛲᛵ;
    public final ThreadLocal ᛶᛴᛵᲁ;
    public final ᲇᛲᛲᲇ ᛸᛲᛵᲁ;
    public final ᛸᛴᲇ ᲇᛲᛲᛳ;
    public final List ᲇᛸᛵᛶ;
    public final ConcurrentHashMap ᲈᛵᲇᛶ;

    public ᛷᛷᛶᛶ(ᲇᛱᛲᛵ r5) {
        this.ᛶᛴᛵᲁ = new ThreadLocal();
        this.ᲈᛵᲇᛶ = new ConcurrentHashMap();
        ᛱᲁᛳᲇ r0 = r5.ᛶᛴᛵᲁ;
        HashMap map = new HashMap(r5.ᲈᛵᲇᛶ);
        this.ᛴᛱᛲᛵ = true;
        this.ᛲᛲᛸᲈ = r5.ᲇᛸᛵᛶ;
        ᲇᛱᛲᛵ.ᲈᛵᲇᛶ(r5.ᲇᛲᛲᛳ);
        ᲇᛱᛲᛵ.ᲈᛵᲇᛶ(r5.ᛸᛲᛵᲁ);
        List list = ᲇᛱᛲᛵ.ᲈᛵᲇᛶ(r5.ᛴᛱᛲᛵ);
        if (r5 == ᲇᛱᛲᛵ.ᛶᛲᲁᲀ) {
            this.ᲇᛲᛲᛳ = ᲇᛱᛲᛵ.ᛷᲈᛸᲀ;
            this.ᛸᛲᛵᲁ = ᲇᛱᛲᛵ.ᲁᲈᛳᛸ;
            this.ᲇᛸᛵᛶ = ᲇᛱᛲᛵ.ᲁᛱᲇᛳ;
        } else {
            ᛸᛴᲇ r2 = new ᛸᛴᲇ(map, list, (byte) 16);
            this.ᲇᛲᛲᛳ = r2;
            ᲇᛲᛲᲇ r1 = new ᲇᛲᛲᲇ(r2);
            this.ᛸᛲᛵᲁ = r1;
            this.ᲇᛸᛵᛶ = r5.ᛶᛴᛵᲁ(r2, r1);
        }
    }

    public final String toString() {
        return "{serializeNulls:false,factories:" + this.ᲇᛸᛵᛶ + ",instanceCreators:" + this.ᲇᛲᛲᛳ + "}";
    }

    public final void ᛲᛲᛸᲈ(Object obj, Class cls, ᛴᛴᛶᛲ r7) {
        ᛲᲁᛵᲈ r6 = ᲇᛸᛵᛶ(new ᛳᛶᲀᛲ(cls));
        int i = r7.ᛶᛲᲁᲀ;
        if (i == 2) {
            r7.ᛶᛲᲁᲀ = 1;
        }
        boolean z = r7.ᲁᛱᲇᛳ;
        boolean z2 = r7.ᲇᲈᛱᛵ;
        r7.ᲁᛱᲇᛳ = this.ᛴᛱᛲᛵ;
        r7.ᲇᲈᛱᛵ = false;
        try {
            try {
                r6.ᲇᛲᛲᛳ(r7, obj);
                r7.ᛶᛲᲁᲀ = i;
                r7.ᲁᛱᲇᛳ = z;
                r7.ᲇᲈᛱᛵ = z2;
            } catch (IOException e) {
                throw new ᲁᛶᲇᛲ(e);
            } catch (AssertionError e2) {
                throw new AssertionError("AssertionError (GSON 2.14.0): " + e2.getMessage(), e2);
            }
        } catch (Throwable th) {
            r7.ᛶᛲᲁᲀ = i;
            r7.ᲁᛱᲇᛳ = z;
            r7.ᲇᲈᛱᛵ = z2;
            throw th;
        }
    }

    public final String ᛴᛱᛲᛵ(Object obj) {
        boolean z = this.ᛴᛱᛲᛵ;
        ᲈᛵᛷᛳ r3 = this.ᛲᛲᛸᲈ;
        if (obj == null) {
            StringBuilder sb = new StringBuilder();
            try {
                ᛴᛴᛶᛲ r5 = new ᛴᛴᛶᛲ(new ᛲᲁᛶᲈ(sb));
                r5.ᛸᛳᛶᲁ(r3);
                r5.ᲁᛱᲇᛳ = z;
                r5.ᛶᛲᲁᲀ = 2;
                r5.ᲇᲈᛱᛵ = false;
                ᲁᲈᲁᛶ(r5);
                return sb.toString();
            } catch (IOException e) {
                throw new ᲁᛶᲇᛲ(e);
            }
        }
        Class<?> cls = obj.getClass();
        StringBuilder sb2 = new StringBuilder();
        try {
            ᛴᛴᛶᛲ r7 = new ᛴᛴᛶᛲ(new ᛲᲁᛶᲈ(sb2));
            r7.ᛸᛳᛶᲁ(r3);
            r7.ᲁᛱᲇᛳ = z;
            r7.ᛶᛲᲁᲀ = 2;
            r7.ᲇᲈᛱᛵ = false;
            ᛲᛲᛸᲈ(obj, cls, r7);
            return sb2.toString();
        } catch (IOException e2) {
            throw new ᲁᛶᲇᛲ(e2);
        }
    }

    public final Object ᛶᛴᛵᲁ(Class cls, String str) {
        return ᲇᛲᛲᛳ(str, new ᛳᛶᲀᛲ(cls));
    }

    public final ᛲᲁᛵᲈ ᛸᛲᛵᲁ(Class cls) {
        return ᲇᛸᛵᛶ(new ᛳᛶᲀᛲ(cls));
    }

    public final void ᲁᲈᲁᛶ(ᛴᛴᛶᛲ r7) {
        ᛴᲈᛳᛶ r0 = ᛴᲈᛳᛶ.ᛴᛱᛲᛵ;
        int i = r7.ᛶᛲᲁᲀ;
        boolean z = r7.ᲁᛱᲇᛳ;
        boolean z2 = r7.ᲇᲈᛱᛵ;
        r7.ᲁᛱᲇᛳ = this.ᛴᛱᛲᛵ;
        r7.ᲇᲈᛱᛵ = false;
        if (i == 2) {
            r7.ᛶᛲᲁᲀ = 1;
        }
        try {
            try {
                try {
                    ᲁᛵᛴᲇ.ᛶᛴᛵᲁ.getClass();
                    ᲁᛵᛴᲇ.ᛴᛱᛲᛵ(r7, r0);
                    r7.ᛶᛲᲁᲀ = i;
                    r7.ᲁᛱᲇᛳ = z;
                    r7.ᲇᲈᛱᛵ = z2;
                } catch (IOException e) {
                    throw new ᲁᛶᲇᛲ(e);
                }
            } catch (AssertionError e2) {
                throw new AssertionError("AssertionError (GSON 2.14.0): " + e2.getMessage(), e2);
            }
        } catch (Throwable th) {
            r7.ᛶᛲᲁᲀ = i;
            r7.ᲁᛱᲇᛳ = z;
            r7.ᲇᲈᛱᛵ = z2;
            throw th;
        }
    }

    public final Object ᲇᛲᛲᛳ(String str, ᛳᛶᲀᛲ r10) {
        Object obj = null;
        if (str == null) {
            return null;
        }
        ᛳᛷᛳᛱ r9 = new ᛳᛷᛳᛱ(new StringReader(str));
        boolean z = true;
        r9.ᲈᛶᛱᛳ = 1;
        try {
            try {
                try {
                    try {
                        try {
                            r9.ᛷᲀᛴᛱ();
                            z = false;
                            ᛲᲁᛵᲈ r8 = ᲇᛸᛵᛶ(r10);
                            Class cls = r10.ᛶᛴᛵᲁ;
                            Object obj2 = r8.ᲈᛵᲇᛶ(r9);
                            Class cls2 = ᛸᲁᛴᛵ.ᲁᛳᛵᲀ(cls);
                            if (obj2 != null && !cls2.isInstance(obj2)) {
                                throw new ClassCastException("Type adapter '" + r8 + "' returned wrong type; requested " + cls + " but got instance of " + obj2.getClass() + "\nVerify that the adapter was registered for the correct type.");
                            }
                            r9.ᲈᛶᛱᛳ = 2;
                            obj = obj2;
                            if (obj != null) {
                                try {
                                    if (r9.ᛷᲀᛴᛱ() != 10) {
                                        throw new ᲁᛶᲇᛲ("JSON document was not fully consumed.");
                                    }
                                } catch (ᲇᲇᲁᲀ e) {
                                    throw new ᲁᛶᲇᛲ(e);
                                } catch (IOException e2) {
                                    throw new ᲁᛶᲇᛲ(e2);
                                }
                            }
                            return obj;
                        } catch (EOFException e3) {
                            if (!z) {
                                throw new ᲁᛶᲇᛲ(e3);
                            }
                            r9.ᲈᛶᛱᛳ = 2;
                        }
                    } catch (IOException e4) {
                        throw new ᲁᛶᲇᛲ(e4);
                    }
                } catch (AssertionError e5) {
                    throw new AssertionError("AssertionError (GSON 2.14.0): " + e5.getMessage(), e5);
                }
            } catch (IllegalStateException e6) {
                throw new ᲁᛶᲇᛲ(e6);
            }
        } catch (Throwable th) {
            r9.ᲈᛶᛱᛳ = 2;
            throw th;
        }
    }

    public final ᛲᲁᛵᲈ ᲇᛸᛵᛶ(ᛳᛶᲀᛲ r10) {
        boolean z;
        ConcurrentHashMap concurrentHashMap = this.ᲈᛵᲇᛶ;
        ᛲᲁᛵᲈ r1 = (ᛲᲁᛵᲈ) concurrentHashMap.get(r10);
        if (r1 != null) {
            return r1;
        }
        ThreadLocal threadLocal = this.ᛶᛴᛵᲁ;
        Map map = (Map) threadLocal.get();
        if (map == null) {
            map = new HashMap();
            threadLocal.set(map);
            z = true;
        } else {
            ᛲᲁᛵᲈ r3 = (ᛲᲁᛵᲈ) map.get(r10);
            if (r3 != null) {
                return r3;
            }
            z = false;
        }
        try {
            ᛳᲈᛳ r4 = new ᛳᲈᛳ();
            map.put(r10, r4);
            Iterator it = this.ᲇᛸᛵᛶ.iterator();
            ᛲᲁᛵᲈ r7 = null;
            while (it.hasNext()) {
                r7 = ((ᛴᛴᲇᲈ) it.next()).ᛶᛴᛵᲁ(this, r10);
                if (r7 != null) {
                    if (r4.ᛶᛴᛵᲁ != null) {
                        throw new AssertionError("Delegate is already set");
                    }
                    r4.ᛶᛴᛵᲁ = r7;
                    map.put(r10, r7);
                    break;
                }
            }
            if (z) {
                threadLocal.remove();
            }
            if (r7 == null) {
                ᛶᲀᲁᛲ.ᲁᲈᲁᛶ(r10, "GSON (2.14.0) cannot handle ");
                return null;
            }
            if (z) {
                concurrentHashMap.putAll(map);
            }
            return r7;
        } catch (Throwable th) {
            if (z) {
                threadLocal.remove();
            }
            throw th;
        }
    }

    public final Object ᲈᛵᲇᛶ(String str, Type type) {
        return ᲇᛲᛲᛳ(str, new ᛳᛶᲀᛲ(type));
    }

    public ᛷᛷᛶᛶ() {
        this(ᲇᛱᛲᛵ.ᛶᛲᲁᲀ);
    }
}
