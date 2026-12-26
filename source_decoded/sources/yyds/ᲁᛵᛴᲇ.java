package yyds;

import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ᲁᛵᛴᲇ extends ᛲᲁᛵᲈ {
    public static final ᲁᛵᛴᲇ ᛶᛴᛵᲁ = new ᲁᛵᛴᲇ();

    private ᲁᛵᛴᲇ() {
    }

    public static void ᛴᛱᛲᛵ(ᛴᛴᛶᛲ r2, ᛷᛳᲈᛲ r3) throws IOException {
        if (r3 == null || (r3 instanceof ᛴᲈᛳᛶ)) {
            r2.ᲇᲈᛱᛵ();
            return;
        }
        if (r3 instanceof ᛶᲇᛱᲈ) {
            ᛶᲇᛱᲈ r4 = (ᛶᲇᛱᲈ) r3;
            Serializable serializable = r4.ᛴᛱᛲᛵ;
            if (serializable instanceof Number) {
                r2.ᛳᲈᲁᛲ(r4.ᲇᛸᛵᛶ());
                return;
            } else if (serializable instanceof Boolean) {
                r2.ᛱᛸᛷᛸ(serializable instanceof Boolean ? ((Boolean) serializable).booleanValue() : Boolean.parseBoolean(r4.ᲇᛲᛲᛳ()));
                return;
            } else {
                r2.ᲇᲀᛴᛸ(r4.ᲇᛲᛲᛳ());
                return;
            }
        }
        if (r3 instanceof ᲁᛴᛵᲇ) {
            r2.ᲇᛲᛲᛳ();
            Iterator it = ((ᲁᛴᛵᲇ) r3).ᛴᛱᛲᛵ.iterator();
            while (it.hasNext()) {
                ᛴᛱᛲᛵ(r2, (ᛷᛳᲈᛲ) it.next());
            }
            r2.ᛴᛱᛲᛵ();
            return;
        }
        if (!(r3 instanceof ᛱᛷᲇᛲ)) {
            ᛶᲀᲁᛲ.ᲇᲈᛷᲈ(r3.getClass(), "Couldn't write ");
            return;
        }
        r2.ᛸᛲᛵᲁ();
        Iterator it2 = ((ᲈᛷᛱᛲ) r3.ᲈᛵᲇᛶ().ᛴᛱᛲᛵ.entrySet()).iterator();
        while (((ᛱᛸᛴᛶ) it2).hasNext()) {
            ᲀᛲᛲᛷ r0 = ((ᛱᛸᛴᛶ) it2).ᛶᛴᛵᲁ();
            r2.ᲁᛱᲇᛳ((String) r0.getKey());
            ᛴᛱᛲᛵ(r2, (ᛷᛳᲈᛲ) r0.getValue());
        }
        r2.ᲀᛵᛵᲁ();
    }

    public static ᛷᛳᲈᛲ ᛸᛲᛵᲁ(ᛳᛷᛳᛱ r8) throws IOException {
        ᛷᛳᲈᛲ r1;
        ᛷᛳᲈᛲ r6;
        boolean z;
        int i = r8.ᛷᲀᛴᛱ();
        int i2 = ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(i);
        if (i2 == 0) {
            r8.ᲈᛵᲇᛶ();
            r1 = new ᲁᛴᛵᲇ();
        } else if (i2 != 2) {
            r1 = null;
        } else {
            r8.ᲇᛲᛲᛳ();
            r1 = new ᛱᛷᲇᛲ();
        }
        if (r1 == null) {
            return ᲇᛸᛵᛶ(i, r8);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            if (r8.ᲇᲈᛱᛵ()) {
                String str = r1 instanceof ᛱᛷᲇᛲ ? r8.ᛱᛸᛷᛸ() : null;
                int i3 = r8.ᛷᲀᛴᛱ();
                int i4 = ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(i3);
                if (i4 == 0) {
                    r8.ᲈᛵᲇᛶ();
                    r6 = new ᲁᛴᛵᲇ();
                } else if (i4 != 2) {
                    r6 = null;
                } else {
                    r8.ᲇᛲᛲᛳ();
                    r6 = new ᛱᛷᲇᛲ();
                }
                if (r6 != null) {
                    z = true;
                } else {
                    r6 = ᲇᛸᛵᛶ(i3, r8);
                    z = false;
                }
                if (r1 instanceof ᲁᛴᛵᲇ) {
                    ((ᲁᛴᛵᲇ) r1).ᛴᛱᛲᛵ.add(r6);
                } else {
                    ((ᛱᛷᲇᛲ) r1).ᛴᛱᛲᛵ.put(str, r6);
                }
                if (z) {
                    arrayDeque.addLast(r1);
                    r1 = r6;
                }
            } else {
                if (r1 instanceof ᲁᛴᛵᲇ) {
                    r8.ᛴᛱᛲᛵ();
                } else {
                    r8.ᲀᛵᛵᲁ();
                }
                if (arrayDeque.isEmpty()) {
                    return r1;
                }
                r1 = (ᛷᛳᲈᛲ) arrayDeque.removeLast();
            }
        }
    }

    public static ᛷᛳᲈᛲ ᲇᛸᛵᛶ(int i, ᛳᛷᛳᛱ r3) throws IOException {
        int i2 = ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(i);
        if (i2 == 5) {
            return new ᛶᲇᛱᲈ(r3.ᛵᛸᛵᛴ());
        }
        if (i2 == 6) {
            return new ᛶᲇᛱᲈ(new ᛸᛲᲇᲈ(r3.ᛵᛸᛵᛴ()));
        }
        if (i2 == 7) {
            return new ᛶᲇᛱᲈ(Boolean.valueOf(r3.ᛸᛴᲈᛳ()));
        }
        if (i2 == 8) {
            r3.ᲀᲈᛳᲁ();
            return ᛴᲈᛳᛶ.ᛴᛱᛲᛵ;
        }
        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Unexpected token: ".concat(ᲁᛴᛸᛱ.ᛳᲈᲁᛲ(i)));
        return null;
    }

    @Override // yyds.ᛲᲁᛵᲈ
    public final /* bridge */ /* synthetic */ void ᲇᛲᛲᛳ(ᛴᛴᛶᛲ r1, Object obj) throws IOException {
        ᛴᛱᛲᛵ(r1, (ᛷᛳᲈᛲ) obj);
    }

    @Override // yyds.ᛲᲁᛵᲈ
    public final /* bridge */ /* synthetic */ Object ᲈᛵᲇᛶ(ᛳᛷᛳᛱ r1) {
        return ᛸᛲᛵᲁ(r1);
    }
}
