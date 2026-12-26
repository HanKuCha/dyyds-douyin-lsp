package yyds;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᲇᛴᛷ extends ᛲᲁᛵᲈ {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final Object ᲇᛲᛲᛳ;
    public final Object ᲈᛵᲇᛶ;

    public ᛳᲇᛴᛷ(ᲇᛵᲈᛲ r2, Class cls) {
        this.ᛶᛴᛵᲁ = (byte) 2;
        this.ᲇᛲᛲᛳ = r2;
        this.ᲈᛵᲇᛶ = cls;
    }

    @Override // yyds.ᛲᲁᛵᲈ
    public final void ᲇᛲᛲᛳ(ᛴᛴᛶᛲ r3, Object obj) throws IOException {
        byte b = this.ᛶᛴᛵᲁ;
        Object obj2 = this.ᲈᛵᲇᛶ;
        Object obj3 = this.ᲇᛲᛲᛳ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                Collection collection = (Collection) obj;
                if (collection != null) {
                    r3.ᲇᛲᛲᛳ();
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        ((ᛲᲀᛱᛵ) obj2).ᲇᛲᛲᛳ(r3, it.next());
                    }
                    r3.ᛴᛱᛲᛵ();
                } else {
                    r3.ᲇᲈᛱᛵ();
                }
                break;
            case 1:
                OffsetDateTime offsetDateTime = (OffsetDateTime) obj;
                r3.ᛸᛲᛵᲁ();
                r3.ᲁᛱᲇᛳ("dateTime");
                ((ᛳᲈᛱᛷ) obj2).ᲇᛲᛲᛳ(r3, offsetDateTime.toLocalDateTime());
                r3.ᲁᛱᲇᛳ("offset");
                ((ᛲᲁᛵᲈ) obj3).ᲇᛲᛲᛳ(r3, offsetDateTime.getOffset());
                r3.ᲀᛵᛵᲁ();
                break;
            default:
                ((ᲇᛵᲈᛲ) obj3).ᲁᲈᲁᛶ.ᲇᛲᛲᛳ(r3, obj);
                break;
        }
    }

    @Override // yyds.ᛲᲁᛵᲈ
    public final Object ᲈᛵᲇᛶ(ᛳᛷᛳᛱ r8) throws IOException {
        byte b = this.ᛶᛴᛵᲁ;
        Collection collection = null;
        LocalDateTime localDateTime = null;
        Object obj = this.ᲇᛲᛲᛳ;
        Object obj2 = this.ᲈᛵᲇᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                if (r8.ᛷᲀᛴᛱ() == 9) {
                    r8.ᲀᲈᛳᲁ();
                } else {
                    collection = (Collection) ((ᲀᛴᲁᛴ) obj).ᲈᛵᲇᛶ();
                    r8.ᲈᛵᲇᛶ();
                    while (r8.ᲇᲈᛱᛵ()) {
                        collection.add(((ᛲᲀᛱᛵ) obj2).ᲇᛲᛲᛳ.ᲈᛵᲇᛶ(r8));
                    }
                    r8.ᛴᛱᛲᛵ();
                }
                return collection;
            case 1:
                r8.ᲇᛲᛲᛳ();
                ZoneOffset zoneOffset = null;
                while (r8.ᛷᲀᛴᛱ() != 4) {
                    String str = r8.ᛱᛸᛷᛸ();
                    if (str.equals("offset")) {
                        zoneOffset = (ZoneOffset) ((ᛲᲁᛵᲈ) obj).ᲈᛵᲇᛶ(r8);
                    } else if (str.equals("dateTime")) {
                        localDateTime = (LocalDateTime) ((ᛳᲈᛱᛷ) obj2).ᲈᛵᲇᛶ(r8);
                    } else {
                        r8.ᛴᛸᲁᛷ();
                    }
                }
                r8.ᲀᛵᛵᲁ();
                ᲈᛶᛳᛲ.ᲈᛵᲇᛶ(localDateTime, "dateTime", r8);
                ᲈᛶᛳᛲ.ᲈᛵᲇᛶ(zoneOffset, "offset", r8);
                return OffsetDateTime.of(localDateTime, zoneOffset);
            default:
                Class cls = (Class) obj2;
                Object obj3 = ((ᲇᛵᲈᛲ) obj).ᲁᲈᲁᛶ.ᲈᛵᲇᛶ(r8);
                if (obj3 == null || cls.isInstance(obj3)) {
                    return obj3;
                }
                throw new ᲁᛶᲇᛲ("Expected a " + cls.getName() + " but was " + obj3.getClass().getName() + "; at path " + r8.ᛲᛴᲁᛷ(true));
        }
    }

    public /* synthetic */ ᛳᲇᛴᛷ(ᛲᲁᛵᲈ r1, Object obj, byte b) {
        this.ᛶᛴᛵᲁ = b;
        this.ᲈᛵᲇᛶ = r1;
        this.ᲇᛲᛲᛳ = obj;
    }
}
