package yyds;

import java.io.IOException;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᲀᛱᛵ extends ᛲᲁᛵᲈ {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final Object ᛸᛲᛵᲁ;
    public final ᛲᲁᛵᲈ ᲇᛲᛲᛳ;
    public final Object ᲈᛵᲇᛶ;

    public ᛲᲀᛱᛵ(ᲀᛸᛶᲁ r1, ᛲᲀᛱᛵ r2, ᛲᲀᛱᛵ r3, ᲀᛴᲁᛴ r4) {
        this.ᛶᛴᛵᲁ = (byte) 1;
        this.ᲈᛵᲇᛶ = r2;
        this.ᲇᛲᛲᛳ = r3;
        this.ᛸᛲᛵᲁ = r4;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0042  */
    @Override // yyds.ᛲᲁᛵᲈ
    public final void ᲇᛲᛲᛳ(ᛴᛴᛶᛲ r4, Object obj) throws IOException {
        ᛲᲁᛵᲈ r2;
        byte b = this.ᛶᛴᛵᲁ;
        Object obj2 = this.ᲈᛵᲇᛶ;
        Object obj3 = this.ᛸᛲᛵᲁ;
        ᛲᲁᛵᲈ r3 = this.ᲇᛲᛲᛳ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ZonedDateTime zonedDateTime = (ZonedDateTime) obj;
                if (zonedDateTime == null) {
                    r4.ᲇᲈᛱᛵ();
                } else {
                    r4.ᛸᛲᛵᲁ();
                    r4.ᲁᛱᲇᛳ("dateTime");
                    ((ᛳᲈᛱᛷ) obj2).ᲇᛲᛲᛳ(r4, zonedDateTime.toLocalDateTime());
                    r4.ᲁᛱᲇᛳ("offset");
                    r3.ᲇᛲᛲᛳ(r4, zonedDateTime.getOffset());
                    r4.ᲁᛱᲇᛳ("zone");
                    ((ᛲᲁᛵᲈ) obj3).ᲇᛲᛲᛳ(r4, zonedDateTime.getZone());
                    r4.ᲀᛵᛵᲁ();
                }
                break;
            case 1:
                Map map = (Map) obj;
                if (map == null) {
                    r4.ᲇᲈᛱᛵ();
                } else {
                    r4.ᛸᛲᛵᲁ();
                    for (Map.Entry entry : map.entrySet()) {
                        r4.ᲁᛱᲇᛳ(String.valueOf(entry.getKey()));
                        ((ᛲᲀᛱᛵ) r3).ᲇᛲᛲᛳ(r4, entry.getValue());
                    }
                    r4.ᲀᛵᛵᲁ();
                }
                break;
            default:
                Type type = (Type) obj3;
                Type type2 = (obj == null || !((type instanceof Class) || (type instanceof TypeVariable))) ? type : obj.getClass();
                if (type2 != type) {
                    ᛲᲁᛵᲈ r0 = ((ᛷᛷᛶᛶ) obj2).ᲇᛸᛵᛶ(new ᛳᛶᲀᛲ(type2));
                    if (r0 instanceof ᲇᛷᲈᛵ) {
                        ᛲᲁᛵᲈ r1 = r3;
                        while ((r1 instanceof ᛴᛴᛲᲈ) && (r2 = ((ᛴᛴᛲᲈ) r1).ᛸᛲᛵᲁ()) != r1) {
                            r1 = r2;
                        }
                        if (r1 instanceof ᲇᛷᲈᛵ) {
                            r3 = r0;
                        }
                    } else {
                        r3 = r0;
                    }
                }
                r3.ᲇᛲᛲᛳ(r4, obj);
                break;
        }
    }

    @Override // yyds.ᛲᲁᛵᲈ
    public final Object ᲈᛵᲇᛶ(ᛳᛷᛳᛱ r11) throws IOException {
        LocalDateTime localDateTime = null;
        Map map = null;
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                r11.ᲇᛲᛲᛳ();
                ZoneOffset zoneOffset = null;
                ZoneId zoneId = null;
                while (r11.ᛷᲀᛴᛱ() != 4) {
                    switch (r11.ᛱᛸᛷᛸ()) {
                        case "offset":
                            zoneOffset = (ZoneOffset) this.ᲇᛲᛲᛳ.ᲈᛵᲇᛶ(r11);
                            break;
                        case "zone":
                            zoneId = (ZoneId) ((ᛲᲁᛵᲈ) this.ᛸᛲᛵᲁ).ᲈᛵᲇᛶ(r11);
                            break;
                        case "dateTime":
                            localDateTime = (LocalDateTime) ((ᛳᲈᛱᛷ) this.ᲈᛵᲇᛶ).ᲈᛵᲇᛶ(r11);
                            break;
                        default:
                            r11.ᛴᛸᲁᛷ();
                            break;
                    }
                }
                r11.ᲀᛵᛵᲁ();
                ᲈᛶᛳᛲ.ᲈᛵᲇᛶ(localDateTime, "dateTime", r11);
                ᲈᛶᛳᛲ.ᲈᛵᲇᛶ(zoneOffset, "offset", r11);
                ᲈᛶᛳᛲ.ᲈᛵᲇᛶ(zoneId, "zone", r11);
                return ZonedDateTime.ofInstant(localDateTime, zoneOffset, zoneId);
            case 1:
                int i = r11.ᛷᲀᛴᛱ();
                if (i == 9) {
                    r11.ᲀᲈᛳᲁ();
                } else {
                    map = (Map) ((ᲀᛴᲁᛴ) this.ᛸᛲᛵᲁ).ᲈᛵᲇᛶ();
                    if (i == 1) {
                        r11.ᲈᛵᲇᛶ();
                        while (r11.ᲇᲈᛱᛵ()) {
                            r11.ᲈᛵᲇᛶ();
                            Object obj = ((ᛲᲀᛱᛵ) this.ᲈᛵᲇᛶ).ᲇᛲᛲᛳ.ᲈᛵᲇᛶ(r11);
                            Object obj2 = ((ᛲᲀᛱᛵ) this.ᲇᛲᛲᛳ).ᲇᛲᛲᛳ.ᲈᛵᲇᛶ(r11);
                            if (map.containsKey(obj)) {
                                throw new ᲁᛶᲇᛲ("duplicate key: " + obj);
                            }
                            map.put(obj, obj2);
                            r11.ᛴᛱᛲᛵ();
                        }
                        r11.ᛴᛱᛲᛵ();
                    } else {
                        r11.ᲇᛲᛲᛳ();
                        while (r11.ᲇᲈᛱᛵ()) {
                            ᲁᛷᛱᲀ.ᛲᛲᛸᲈ.getClass();
                            int i2 = r11.ᲁᲈᛳᛸ;
                            if (i2 == 0) {
                                i2 = r11.ᲇᛸᛵᛶ();
                            }
                            if (i2 == 13) {
                                r11.ᲁᲈᛳᛸ = (byte) 9;
                            } else if (i2 == 12) {
                                r11.ᲁᲈᛳᛸ = (byte) 8;
                            } else {
                                if (i2 != 14) {
                                    throw r11.ᛶᛱᛸᛲ("a name");
                                }
                                r11.ᲁᲈᛳᛸ = (byte) 10;
                            }
                            Object obj3 = ((ᛲᲀᛱᛵ) this.ᲈᛵᲇᛶ).ᲇᛲᛲᛳ.ᲈᛵᲇᛶ(r11);
                            Object obj4 = ((ᛲᲀᛱᛵ) this.ᲇᛲᛲᛳ).ᲇᛲᛲᛳ.ᲈᛵᲇᛶ(r11);
                            if (map.containsKey(obj3)) {
                                throw new ᲁᛶᲇᛲ("duplicate key: " + obj3);
                            }
                            map.put(obj3, obj4);
                        }
                        r11.ᲀᛵᛵᲁ();
                    }
                }
                return map;
            default:
                return this.ᲇᛲᛲᛳ.ᲈᛵᲇᛶ(r11);
        }
    }

    public /* synthetic */ ᛲᲀᛱᛵ(Object obj, ᛲᲁᛵᲈ r2, Object obj2, byte b) {
        this.ᛶᛴᛵᲁ = b;
        this.ᲈᛵᲇᛶ = obj;
        this.ᲇᛲᛲᛳ = r2;
        this.ᛸᛲᛵᲁ = obj2;
    }
}
