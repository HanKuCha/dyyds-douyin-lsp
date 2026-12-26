package yyds;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᲀᛲ {
    public final ᛷᛷᛴᲈ ᛶᛴᛵᲁ;
    public final Object ᲈᛵᲇᛶ;

    static {
        ᛸᛵᛱᛶ.ᲈᛵᲇᛶ(ᲇᲀᛲ.class);
    }

    public ᲇᲀᛲ(Object obj, ᛷᛷᛴᲈ r3) {
        ᛵᛳᲁᲈ.ᛵᲇᛴᲇ(obj, "json can not be null");
        this.ᛶᛴᛵᲁ = r3;
        this.ᲈᛵᲇᛶ = obj;
    }

    public final Object ᛶᛴᛵᲁ(String str, ᛶᲈᛷᛴ... r13) {
        ᛵᛳᲁᲈ.ᲈᛶᛱᛳ(str, "path can not be null or empty");
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = ᛶᛲᲇᛷ.ᲈᛵᲇᛶ;
        ᛲᛱᛴ r0 = ᛵᛲᛷᛲ.ᛶᛴᛵᲁ;
        String str2 = r13.length == 0 ? str : ᛵᛳᲁᲈ.ᛲᛲᛸᲈ(str, Arrays.toString(r13));
        ᛸᲀᲈᛷ r4 = (ᛸᲀᲈᛷ) r0;
        ᲁᛱᛳᛱ r5 = (ᲁᛱᛳᛱ) ((ConcurrentHashMap) r4.ᛲᛲᛸᲈ).get(str2);
        if (r5 != null) {
            r4.ᲀᲈᛳᲁ(str2);
        }
        if (r5 == null) {
            ᛵᛳᲁᲈ.ᲈᛶᛱᛳ(str, "json can not be null or empty");
            r5 = new ᲁᛱᛳᛱ(str, r13);
            ᛸᲀᲈᛷ r1 = (ᛸᲀᲈᛷ) r0;
            LinkedList linkedList = (LinkedList) r1.ᛸᛳᛱᛷ;
            ReentrantLock reentrantLock = (ReentrantLock) r1.ᲁᲈᲁᛶ;
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) r1.ᛲᛲᛸᲈ;
            if (((ᲁᛱᛳᛱ) concurrentHashMap.put(str2, r5)) != null) {
                r1.ᲀᲈᛳᲁ(str2);
            } else {
                reentrantLock.lock();
                try {
                    linkedList.addFirst(str2);
                    reentrantLock.unlock();
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            }
            if (concurrentHashMap.size() > 400) {
                reentrantLock.lock();
                try {
                    String str3 = (String) linkedList.removeLast();
                    reentrantLock.unlock();
                    concurrentHashMap.remove(str3);
                } catch (Throwable th2) {
                    reentrantLock.unlock();
                    throw th2;
                }
            }
        }
        ᛷᛷᛴᲈ r12 = this.ᛶᛴᛵᲁ;
        Set set = r12.ᲇᛲᛲᛳ;
        ᛶᲀᛸᛱ r2 = r12.ᛶᛴᛵᲁ;
        ᛸᲈᲈᲀ r3 = (ᛸᲈᲈᲀ) r2.ᛲᛲᛸᲈ;
        ᲀᲇᛷᛷ r6 = ᲀᲇᛷᛷ.ᲁᲈᲁᛶ;
        boolean zContains = set.contains(r6);
        ᲀᲇᛷᛷ r7 = ᲀᲇᛷᛷ.ᛲᛲᛸᲈ;
        boolean zContains2 = set.contains(r7);
        boolean zContains3 = set.contains(ᲀᲇᛷᛷ.ᛸᛳᛱᛷ);
        ᛳᛷᲈᛵ r8 = r5.ᛶᛴᛵᲁ;
        ᛴᲇᛸᲁ r9 = r8.ᛶᛴᛵᲁ;
        boolean z = r9.ᛴᛱᛲᛵ instanceof ᛳᲀᛳᲈ;
        Object obj = this.ᲈᛵᲇᛶ;
        if (z) {
            if (!zContains && !zContains2) {
                ᛱᛵᛵᛵ r11 = r8.ᛶᛴᛵᲁ(obj, obj, r12);
                if (!zContains3 || !r11.ᲈᛵᲇᛶ().isEmpty()) {
                    return r11.ᲇᛲᛲᛳ(true);
                }
                if (r9.ᛴᛱᛲᛵ()) {
                    return null;
                }
                r3.getClass();
                return new ᛲᲈᲇᛲ();
            }
            if (zContains3) {
                if (r9.ᛴᛱᛲᛵ()) {
                    return null;
                }
                r3.getClass();
                return new ᛲᲈᲇᛲ();
            }
            throw new ᲀᛸᛳᲀ("Options " + r6 + " and " + r7 + " are not allowed when using path functions!");
        }
        if (zContains) {
            ᛱᛵᛵᛵ r14 = r8.ᛶᛴᛵᲁ(obj, obj, r12);
            if (zContains3 && r14.ᲈᛵᲇᛶ().isEmpty()) {
                r3.getClass();
                return new ᛲᲈᲇᛲ();
            }
            if (r14.ᲁᲈᲁᛶ != 0) {
                return r14.ᲇᛲᛲᛳ;
            }
            if (r14.ᛲᛲᛸᲈ) {
                return null;
            }
            throw new ᛶᲈᛲᲁ("No results for path: " + r14.ᛸᛲᛵᲁ.ᛶᛴᛵᲁ.toString());
        }
        ᛱᛵᛵᛵ r15 = r8.ᛶᛴᛵᲁ(obj, obj, r12);
        if (zContains3 && r15.ᲈᛵᲇᛶ().isEmpty()) {
            if (zContains2) {
                r3.getClass();
                return new ᛲᲈᲇᛲ();
            }
            if (r9.ᛴᛱᛲᛵ()) {
                return null;
            }
            r3.getClass();
            return new ᛲᲈᲇᛲ();
        }
        Object obj2 = r15.ᲇᛲᛲᛳ(false);
        if (!zContains2 || !r9.ᛴᛱᛲᛵ()) {
            return obj2;
        }
        r3.getClass();
        ᛲᲈᲇᛲ r16 = new ᛲᲈᲇᛲ();
        r2.ᛳᲈᲁᛲ(r16, 0, obj2);
        return r16;
    }
}
