package yyds;

import java.util.Date;
import java.util.GregorianCalendar;
import java.util.StringTokenizer;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛵᲇᛴ extends ᛱᛸᛶᛷ {
    @Override // yyds.ᛶᛶᛲᛵ
    public final Object ᲈᛵᲇᛶ(Object obj) {
        TreeMap treeMap = ᲇᲈᲈᛲ.ᛶᛴᛵᲁ;
        if (obj == null) {
            return null;
        }
        if (obj instanceof Date) {
            return (Date) obj;
        }
        if (obj instanceof Number) {
            return new Date(((Number) obj).longValue());
        }
        if (!(obj instanceof String)) {
            throw new RuntimeException("Primitive: Can not convert " + obj.getClass().getName() + " to int");
        }
        StringTokenizer stringTokenizer = new StringTokenizer(((String) obj).replace("p.m.", "pm").replace("a.m.", "am"), "  -/:,.+年月日曜時分秒");
        if (!stringTokenizer.hasMoreTokens()) {
            return null;
        }
        String strNextToken = stringTokenizer.nextToken();
        if (strNextToken.length() == 4 && Character.isDigit(strNextToken.charAt(0))) {
            GregorianCalendar gregorianCalendar = ᲇᲈᲈᛲ.ᲇᛸᛵᛶ();
            gregorianCalendar.set(1, Integer.parseInt(strNextToken));
            if (!stringTokenizer.hasMoreTokens()) {
                return gregorianCalendar.getTime();
            }
            gregorianCalendar.set(2, ᲇᲈᲈᛲ.ᛴᛱᛲᛵ(stringTokenizer.nextToken()).intValue());
            if (!stringTokenizer.hasMoreTokens()) {
                return gregorianCalendar.getTime();
            }
            String strNextToken2 = stringTokenizer.nextToken();
            if (!Character.isDigit(strNextToken2.charAt(0))) {
                return gregorianCalendar.getTime();
            }
            if (strNextToken2.length() == 5 && strNextToken2.charAt(2) == 'T') {
                gregorianCalendar.set(5, Integer.parseInt(strNextToken2.substring(0, 2)));
                return ᲇᲈᲈᛲ.ᲈᛵᲇᛶ(strNextToken2.substring(3), gregorianCalendar, stringTokenizer);
            }
            gregorianCalendar.set(5, Integer.parseInt(strNextToken2));
            return ᲇᲈᲈᛲ.ᛶᛴᛵᲁ(stringTokenizer, gregorianCalendar);
        }
        if (ᲇᲈᲈᛲ.ᲈᛵᲇᛶ.containsKey(strNextToken)) {
            if (!stringTokenizer.hasMoreTokens()) {
                return null;
            }
            strNextToken = stringTokenizer.nextToken();
        }
        TreeMap treeMap2 = ᲇᲈᲈᛲ.ᛶᛴᛵᲁ;
        if (!treeMap2.containsKey(strNextToken)) {
            if (!Character.isDigit(strNextToken.charAt(0))) {
                return null;
            }
            GregorianCalendar gregorianCalendar2 = ᲇᲈᲈᛲ.ᲇᛸᛵᛶ();
            gregorianCalendar2.set(5, Integer.parseInt(strNextToken));
            if (!stringTokenizer.hasMoreTokens()) {
                return null;
            }
            gregorianCalendar2.set(2, ᲇᲈᲈᛲ.ᛴᛱᛲᛵ(stringTokenizer.nextToken()).intValue());
            if (!stringTokenizer.hasMoreTokens()) {
                return null;
            }
            gregorianCalendar2.set(1, ᲇᲈᲈᛲ.ᛸᛲᛵᲁ(stringTokenizer.nextToken()));
            return ᲇᲈᲈᛲ.ᛶᛴᛵᲁ(stringTokenizer, gregorianCalendar2);
        }
        GregorianCalendar gregorianCalendar3 = ᲇᲈᲈᛲ.ᲇᛸᛵᛶ();
        Integer num = (Integer) treeMap2.get(strNextToken);
        if (num == null) {
            ᛱᛶᲁᛸ.ᛶᛲᲁᲀ(ᲁᛸᛵᛴ.ᛴᛱᛲᛵ("can not parse ", strNextToken, " as month"));
            return null;
        }
        gregorianCalendar3.set(2, num.intValue());
        if (!stringTokenizer.hasMoreTokens()) {
            return null;
        }
        gregorianCalendar3.set(5, Integer.parseInt(stringTokenizer.nextToken()));
        if (!stringTokenizer.hasMoreTokens()) {
            return null;
        }
        String strNextToken3 = stringTokenizer.nextToken();
        if (Character.isLetter(strNextToken3.charAt(0))) {
            if (!stringTokenizer.hasMoreTokens()) {
                return null;
            }
            strNextToken3 = stringTokenizer.nextToken();
        }
        if (strNextToken3.length() == 4) {
            gregorianCalendar3.set(1, ᲇᲈᲈᛲ.ᛸᛲᛵᲁ(strNextToken3));
        } else if (strNextToken3.length() == 2) {
            return ᲇᲈᲈᛲ.ᲈᛵᲇᛶ(strNextToken3, gregorianCalendar3, stringTokenizer);
        }
        return ᲇᲈᲈᛲ.ᛶᛴᛵᲁ(stringTokenizer, gregorianCalendar3);
    }
}
