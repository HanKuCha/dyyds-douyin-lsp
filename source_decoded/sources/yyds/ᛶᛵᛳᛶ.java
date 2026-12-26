package yyds;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛵᛳᛶ {
    public final ᛷᛲᛴᛵ ᛲᛲᛸᲈ;
    public final ᲇᛳᛵᛶ ᛴᛱᛲᛵ;
    public final ᲇᛱᛳᛶ ᛶᛴᛵᲁ;
    public final ᲇᛳᛵᛶ ᛸᛲᛵᲁ;
    public final ᛸᲀᲈᛷ ᲀᛵᛵᲁ;
    public final ᲇᛱᛳᛶ ᲇᛲᛲᛳ;
    public final ᛴᛱᛴᛳ ᲇᛸᛵᛶ;
    public final ᲇᛳᛵᛶ ᲈᛵᲇᛶ;
    public final ᲇᛱᛳᛶ ᲁᲈᲁᛶ = new ᲇᛱᛳᛶ((byte) 1);
    public final ᛶᛳᲀᲇ ᛸᛳᛱᛷ = new ᛶᛳᲀᲇ();

    public ᛶᛵᛳᛶ() {
        ᛸᲀᲈᛷ r2 = new ᛸᲀᲈᛷ(new ᛳᲀᲈᛳ(20), new ᛴᛳᛳᛵ((byte) 29), new ᛱᲇᛵ((byte) 29), (byte) 18, false);
        this.ᲀᛵᛵᲁ = r2;
        this.ᛶᛴᛵᲁ = new ᲇᛱᛳᛶ(r2);
        this.ᲈᛵᲇᛶ = new ᲇᛳᛵᛶ((byte) 1);
        this.ᲇᛲᛲᛳ = new ᲇᛱᛳᛶ((byte) 12);
        this.ᛸᛲᛵᲁ = new ᲇᛳᛵᛶ((byte) 4);
        this.ᲇᛸᛵᛶ = new ᛴᛱᛴᛳ((byte) 0);
        this.ᛴᛱᛲᛵ = new ᲇᛳᛵᛶ((byte) 6);
        this.ᛲᛲᛸᲈ = new ᛷᛲᛴᛵ((byte) 21);
        List listAsList = Arrays.asList("Animation", "Bitmap", "BitmapDrawable");
        ArrayList arrayList = new ArrayList(listAsList.size());
        arrayList.add("legacy_prepend_all");
        Iterator it = listAsList.iterator();
        while (it.hasNext()) {
            arrayList.add((String) it.next());
        }
        arrayList.add("legacy_append");
        ᲇᛱᛳᛶ r8 = this.ᲇᛲᛲᛳ;
        synchronized (r8) {
            ArrayList<String> arrayList2 = new ArrayList((ArrayList) r8.ᛲᛲᛸᲈ);
            ((ArrayList) r8.ᛲᛲᛸᲈ).clear();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((ArrayList) r8.ᛲᛲᛸᲈ).add((String) it2.next());
            }
            for (String str : arrayList2) {
                if (!arrayList.contains(str)) {
                    ((ArrayList) r8.ᛲᛲᛸᲈ).add(str);
                }
            }
        }
    }

    public final ᛷᛵᛳᲀ ᛲᛲᛸᲈ(Object obj) {
        ᛷᛵᛳᲀ r6;
        ᛴᛱᛴᛳ r5 = this.ᲇᛸᛵᛶ;
        synchronized (r5) {
            ᲀᛵᛴᛶ.ᛸᛳᛱᛷ(obj);
            ᲈᛲᲀᛱ r0 = (ᲈᛲᲀᛱ) r5.ᛶᛴᛵᲁ.get(obj.getClass());
            if (r0 == null) {
                for (ᲈᛲᲀᛱ r2 : r5.ᛶᛴᛵᲁ.values()) {
                    if (r2.ᛶᛴᛵᲁ().isAssignableFrom(obj.getClass())) {
                        r0 = r2;
                        break;
                    }
                }
            }
            if (r0 == null) {
                r0 = ᛴᛱᛴᛳ.ᲈᛵᲇᛶ;
            }
            r6 = r0.ᲈᛵᲇᛶ(obj);
        }
        return r6;
    }

    public final List ᛴᛱᛲᛵ(Object obj) {
        List listUnmodifiableList;
        ᲇᛱᛳᛶ r7 = this.ᛶᛴᛵᲁ;
        r7.getClass();
        Class<?> cls = obj.getClass();
        synchronized (r7) {
            ᛵᛷᛲᲇ r1 = (ᛵᛷᛲᲇ) ((ᛴᛱᛴᛳ) r7.ᲁᲈᲁᛶ).ᛶᛴᛵᲁ.get(cls);
            listUnmodifiableList = r1 == null ? null : r1.ᛶᛴᛵᲁ;
            if (listUnmodifiableList == null) {
                listUnmodifiableList = Collections.unmodifiableList(((ᛸᲀᲈᛷ) r7.ᛲᛲᛸᲈ).ᛴᛱᛲᛵ(cls));
                if (((ᛵᛷᛲᲇ) ((ᛴᛱᛴᛳ) r7.ᲁᲈᲁᛶ).ᛶᛴᛵᲁ.put(cls, new ᛵᛷᛲᲇ(listUnmodifiableList))) != null) {
                    throw new IllegalStateException("Already cached loaders for model: " + cls);
                }
            }
        }
        if (listUnmodifiableList.isEmpty()) {
            throw new ᲀᲁᛱ("Failed to find any ModelLoaders registered for model class: " + obj.getClass());
        }
        int size = listUnmodifiableList.size();
        List arrayList = Collections.EMPTY_LIST;
        boolean z = true;
        for (int i = 0; i < size; i++) {
            ᛲᲇᛶᛲ r5 = (ᛲᲇᛶᛲ) listUnmodifiableList.get(i);
            if (r5.ᲈᛵᲇᛶ(obj)) {
                if (z) {
                    arrayList = new ArrayList(size - i);
                    z = false;
                }
                arrayList.add(r5);
            }
        }
        if (!arrayList.isEmpty()) {
            return arrayList;
        }
        throw new ᲀᲁᛱ("Found ModelLoaders for model class: " + listUnmodifiableList + ", but none that handle this specific model instance: " + obj);
    }

    public final void ᛶᛴᛵᲁ(Class cls, Class cls2, ᛱᲇᛷᛷ r5) {
        ᲇᛱᛳᛶ r2 = this.ᛶᛴᛵᲁ;
        synchronized (r2) {
            ᛸᲀᲈᛷ r0 = (ᛸᲀᲈᛷ) r2.ᛲᛲᛸᲈ;
            synchronized (r0) {
                try {
                    ᛵᛴᲈᛳ r1 = new ᛵᛴᲈᛳ(cls, cls2, r5);
                    ArrayList arrayList = (ArrayList) r0.ᲁᲈᲁᛶ;
                    arrayList.add(arrayList.size(), r1);
                } catch (Throwable th) {
                    throw th;
                }
            }
            ((ᛴᛱᛴᛳ) r2.ᲁᲈᲁᛶ).ᛶᛴᛵᲁ.clear();
        }
    }

    public final void ᛸᛲᛵᲁ(String str, Class cls, Class cls2, ᛷᲀᲁ r5) {
        ᲇᛱᛳᛶ r1 = this.ᲇᛲᛲᛳ;
        synchronized (r1) {
            r1.ᛲᲀᛳᛶ(str).add(new ᲁᛲᛷᲀ(cls, cls2, r5));
        }
    }

    public final void ᛸᛳᛱᛷ(Class cls, Class cls2, ᛶᲁᲀ r5) {
        ᲇᛳᛵᛶ r2 = this.ᛴᛱᛲᛵ;
        synchronized (r2) {
            r2.ᛶᛴᛵᲁ.add(new ᛱᲁᛵᛸ(cls, cls2, r5));
        }
    }

    public final void ᲀᛵᛵᲁ(ᲈᛲᲀᛱ r3) {
        ᛴᛱᛴᛳ r2 = this.ᲇᛸᛵᛶ;
        synchronized (r2) {
            r2.ᛶᛴᛵᲁ.put(r3.ᛶᛴᛵᲁ(), r3);
        }
    }

    public final void ᲁᲈᲁᛶ(Class cls, ᛷᲀᲁ r5) {
        ᲇᛱᛳᛶ r3 = this.ᲇᛲᛲᛳ;
        synchronized (r3) {
            r3.ᛲᲀᛳᛶ("legacy_prepend_all").add(0, new ᲁᛲᛷᲀ(Uri.class, cls, r5));
        }
    }

    public final void ᲇᛲᛲᛳ(Class cls, ᛷᛱᛴᲇ r4) {
        ᲇᛳᛵᛶ r2 = this.ᛸᛲᛵᲁ;
        synchronized (r2) {
            r2.ᛶᛴᛵᲁ.add(new ᲀᛶᲈᛸ(cls, r4));
        }
    }

    public final ArrayList ᲇᛸᛵᛶ() {
        ArrayList arrayList;
        ᛷᛲᛴᛵ r1 = this.ᛲᛲᛸᲈ;
        synchronized (r1) {
            arrayList = (ArrayList) r1.ᛲᛲᛸᲈ;
        }
        if (arrayList.isEmpty()) {
            throw new ᲀᲁᛱ("Failed to find image header parser.");
        }
        return arrayList;
    }

    public final void ᲈᛵᲇᛶ(Class cls, ᛵᲁᲀᲁ r4) {
        ᲇᛳᛵᛶ r2 = this.ᲈᛵᲇᛶ;
        synchronized (r2) {
            r2.ᛶᛴᛵᲁ.add(new ᲇᲀᲁᲁ(cls, r4));
        }
    }
}
