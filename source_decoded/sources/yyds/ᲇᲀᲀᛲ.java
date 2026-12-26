package yyds;

import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᲇᲀᲀᛲ {
    public static final ᛶᛴᛲᲀ ᛶᛴᛵᲁ = new ᛶᛴᛲᲀ((byte) 1);
    public static final Map ᲈᛵᲇᛶ = ᛲᲈᛴᛵ.ᲁᲈᛳᛸ(new ᲇᲀᛶᛲ("boolean", Boolean.TYPE), new ᲇᲀᛶᛲ("byte", Byte.TYPE), new ᲇᲀᛶᛲ("char", Character.TYPE), new ᲇᲀᛶᛲ("short", Short.TYPE), new ᲇᲀᛶᛲ("int", Integer.TYPE), new ᲇᲀᛶᛲ("long", Long.TYPE), new ᲇᲀᛶᛲ("float", Float.TYPE), new ᲇᲀᛶᛲ("double", Double.TYPE), new ᲇᲀᛶᛲ("void", Void.TYPE));

    /* JADX WARN: Code duplicated, block: B:22:0x005c  */
    /* JADX WARN: Code duplicated, block: B:25:0x006c A[Catch: all -> 0x00e8, TryCatch #0 {all -> 0x00e8, blocks: (B:23:0x0066, B:25:0x006c, B:27:0x0072, B:30:0x007c, B:32:0x008d, B:34:0x00ae, B:36:0x00b4, B:37:0x00bc, B:39:0x00c4, B:41:0x00cc, B:44:0x00d6, B:38:0x00bf), top: B:54:0x0066 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0072 A[Catch: all -> 0x00e8, TryCatch #0 {all -> 0x00e8, blocks: (B:23:0x0066, B:25:0x006c, B:27:0x0072, B:30:0x007c, B:32:0x008d, B:34:0x00ae, B:36:0x00b4, B:37:0x00bc, B:39:0x00c4, B:41:0x00cc, B:44:0x00d6, B:38:0x00bf), top: B:54:0x0066 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0079  */
    /* JADX WARN: Code duplicated, block: B:30:0x007c A[Catch: all -> 0x00e8, TryCatch #0 {all -> 0x00e8, blocks: (B:23:0x0066, B:25:0x006c, B:27:0x0072, B:30:0x007c, B:32:0x008d, B:34:0x00ae, B:36:0x00b4, B:37:0x00bc, B:39:0x00c4, B:41:0x00cc, B:44:0x00d6, B:38:0x00bf), top: B:54:0x0066 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x008b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x008d A[Catch: all -> 0x00e8, TryCatch #0 {all -> 0x00e8, blocks: (B:23:0x0066, B:25:0x006c, B:27:0x0072, B:30:0x007c, B:32:0x008d, B:34:0x00ae, B:36:0x00b4, B:37:0x00bc, B:39:0x00c4, B:41:0x00cc, B:44:0x00d6, B:38:0x00bf), top: B:54:0x0066 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00ae A[Catch: all -> 0x00e8, TryCatch #0 {all -> 0x00e8, blocks: (B:23:0x0066, B:25:0x006c, B:27:0x0072, B:30:0x007c, B:32:0x008d, B:34:0x00ae, B:36:0x00b4, B:37:0x00bc, B:39:0x00c4, B:41:0x00cc, B:44:0x00d6, B:38:0x00bf), top: B:54:0x0066 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00b4 A[Catch: all -> 0x00e8, TryCatch #0 {all -> 0x00e8, blocks: (B:23:0x0066, B:25:0x006c, B:27:0x0072, B:30:0x007c, B:32:0x008d, B:34:0x00ae, B:36:0x00b4, B:37:0x00bc, B:39:0x00c4, B:41:0x00cc, B:44:0x00d6, B:38:0x00bf), top: B:54:0x0066 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00bf A[Catch: all -> 0x00e8, TryCatch #0 {all -> 0x00e8, blocks: (B:23:0x0066, B:25:0x006c, B:27:0x0072, B:30:0x007c, B:32:0x008d, B:34:0x00ae, B:36:0x00b4, B:37:0x00bc, B:39:0x00c4, B:41:0x00cc, B:44:0x00d6, B:38:0x00bf), top: B:54:0x0066 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00d6 A[Catch: all -> 0x00e8, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x00e8, blocks: (B:23:0x0066, B:25:0x006c, B:27:0x0072, B:30:0x007c, B:32:0x008d, B:34:0x00ae, B:36:0x00b4, B:37:0x00bc, B:39:0x00c4, B:41:0x00cc, B:44:0x00d6, B:38:0x00bf), top: B:54:0x0066 }] */
    public static Class ᛶᛴᛵᲁ(ClassLoader classLoader, String str) {
        ᛵᛵᛵᛲ r4;
        Object obj;
        WeakHashMap weakHashMap;
        Map map;
        ᛵᛵᛵᛲ r7;
        Object map2;
        WeakReference weakReference;
        ClassLoader classLoader2;
        ᛵᛵᛵᛲ r5;
        ᲁᲁᛷᛶ r0 = new ᲁᲁᛷᛶ(str, classLoader, (byte) 4);
        ᛶᛴᛲᲀ r1 = ᛶᛴᛵᲁ;
        ReentrantReadWriteLock reentrantReadWriteLock = (ReentrantReadWriteLock) r1.ᛲᛲᛸᲈ;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        lock.lock();
        try {
            WeakHashMap weakHashMap2 = (WeakHashMap) r1.ᲀᛵᛵᲁ;
            if (weakHashMap2 == null) {
                WeakReference weakReference2 = (WeakReference) r1.ᲁᲈᲁᛶ;
                if ((weakReference2 != null ? (ClassLoader) weakReference2.get() : null) != classLoader || (r5 = (ᛵᛵᛵᛲ) ((HashMap) r1.ᛸᛳᛱᛷ).get(str)) == null || (obj = r5.ᛶᛴᛵᲁ()) == null) {
                    lock.unlock();
                    ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
                    writeLock.lock();
                    try {
                        weakHashMap = (WeakHashMap) r1.ᲀᛵᛵᲁ;
                        if (weakHashMap == null) {
                            weakReference = (WeakReference) r1.ᲁᲈᲁᛶ;
                            if (weakReference != null) {
                                classLoader2 = (ClassLoader) weakReference.get();
                            } else {
                                classLoader2 = null;
                            }
                            if (classLoader2 == null) {
                                r1.ᲁᲈᲁᛶ = new WeakReference(classLoader);
                                ((HashMap) r1.ᛸᛳᛱᛷ).clear();
                            } else if (classLoader2 != classLoader) {
                                weakHashMap = new WeakHashMap();
                                weakHashMap.put(classLoader2, (HashMap) r1.ᛸᛳᛱᛷ);
                                weakHashMap.put(classLoader, new HashMap());
                                r1.ᲀᛵᛵᲁ = weakHashMap;
                                r1.ᲁᲈᲁᛶ = null;
                                r1.ᛸᛳᛱᛷ = new HashMap();
                            }
                        }
                        if (weakHashMap != null) {
                            map2 = weakHashMap.get(classLoader);
                            if (map2 == null) {
                                map2 = new HashMap();
                                weakHashMap.put(classLoader, map2);
                            }
                            map = (Map) map2;
                        } else {
                            map = (HashMap) r1.ᛸᛳᛱᛷ;
                        }
                        r7 = (ᛵᛵᛵᛲ) map.get(str);
                        if (r7 != null || (obj = r7.ᛶᛴᛵᲁ()) == null) {
                            obj = r0.ᲈᛵᲇᛶ();
                            map.put(str, new ᛵᛵᛵᛲ(obj));
                        }
                    } finally {
                        writeLock.unlock();
                    }
                } else {
                    lock.unlock();
                }
            } else {
                Map map3 = (Map) weakHashMap2.get(classLoader);
                if (map3 == null || (r4 = (ᛵᛵᛵᛲ) map3.get(str)) == null || (obj = r4.ᛶᛴᛵᲁ()) == null) {
                    lock.unlock();
                    ReentrantReadWriteLock.WriteLock writeLock2 = reentrantReadWriteLock.writeLock();
                    writeLock2.lock();
                    weakHashMap = (WeakHashMap) r1.ᲀᛵᛵᲁ;
                    if (weakHashMap == null) {
                        weakReference = (WeakReference) r1.ᲁᲈᲁᛶ;
                        if (weakReference != null) {
                            classLoader2 = (ClassLoader) weakReference.get();
                        } else {
                            classLoader2 = null;
                        }
                        if (classLoader2 == null) {
                            r1.ᲁᲈᲁᛶ = new WeakReference(classLoader);
                            ((HashMap) r1.ᛸᛳᛱᛷ).clear();
                        } else if (classLoader2 != classLoader) {
                            weakHashMap = new WeakHashMap();
                            weakHashMap.put(classLoader2, (HashMap) r1.ᛸᛳᛱᛷ);
                            weakHashMap.put(classLoader, new HashMap());
                            r1.ᲀᛵᛵᲁ = weakHashMap;
                            r1.ᲁᲈᲁᛶ = null;
                            r1.ᛸᛳᛱᛷ = new HashMap();
                        }
                    }
                    if (weakHashMap != null) {
                        map2 = weakHashMap.get(classLoader);
                        if (map2 == null) {
                            map2 = new HashMap();
                            weakHashMap.put(classLoader, map2);
                        }
                        map = (Map) map2;
                    } else {
                        map = (HashMap) r1.ᛸᛳᛱᛷ;
                    }
                    r7 = (ᛵᛵᛵᛲ) map.get(str);
                    if (r7 != null) {
                        obj = r0.ᲈᛵᲇᛶ();
                        map.put(str, new ᛵᛵᛵᛲ(obj));
                    } else {
                        obj = r0.ᲈᛵᲇᛶ();
                        map.put(str, new ᛵᛵᛵᛲ(obj));
                    }
                } else {
                    lock.unlock();
                }
            }
            return (Class) obj;
        } catch (Throwable th) {
            lock.unlock();
            throw th;
        }
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [java.io.Serializable, java.lang.Object[]] */
    public static Serializable ᲈᛵᲇᛶ(ClassLoader classLoader, ArrayList arrayList) {
        Object obj;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            try {
                obj = ᛶᛴᛵᲁ(classLoader, (String) it.next());
            } catch (Throwable th) {
                obj = new ᛴᲇᛴᛶ(th);
            }
            Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj);
            if (th2 != null) {
                return new ᛴᲇᛴᛶ(th2);
            }
            arrayList2.add((Class) obj);
        }
        ?? array = arrayList2.toArray(new Class[0]);
        if (array != 0) {
            return array;
        }
        ᛱᛶᲁᛸ.ᛶᛲᲁᲀ("null cannot be cast to non-null type kotlin.Array<T>");
        return null;
    }
}
