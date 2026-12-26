package yyds;

import java.text.DateFormatSymbols;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashSet;
import java.util.Locale;
import java.util.StringTokenizer;
import java.util.TimeZone;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᲇᲈᲈᛲ {
    public static final TreeMap ᛶᛴᛵᲁ;
    public static final TreeMap ᛸᛲᛵᲁ;
    public static final HashSet ᲇᛲᛲᛳ;
    public static final TreeMap ᲈᛵᲇᛶ;

    static {
        byte b = 19;
        ᛶᛴᛵᲁ = new TreeMap(new ᲁᛶᛳᲈ(b));
        ᲈᛵᲇᛶ = new TreeMap(new ᲁᛶᛳᲈ(b));
        HashSet hashSet = new HashSet();
        ᲇᛲᛲᛳ = hashSet;
        ᛸᛲᛵᲁ = new TreeMap();
        hashSet.add("à");
        hashSet.add("at");
        hashSet.add("MEZ");
        hashSet.add("Uhr");
        hashSet.add("h");
        hashSet.add("pm");
        hashSet.add("PM");
        hashSet.add("am");
        hashSet.add("AM");
        hashSet.add("min");
        hashSet.add("um");
        hashSet.add("o'clock");
        for (String str : TimeZone.getAvailableIDs()) {
            ᛸᛲᛵᲁ.put(str, TimeZone.getTimeZone(str));
        }
        for (Locale locale : DateFormatSymbols.getAvailableLocales()) {
            if (!"ja".equals(locale.getLanguage()) && !"ko".equals(locale.getLanguage()) && !"zh".equals(locale.getLanguage())) {
                DateFormatSymbols dateFormatSymbols = DateFormatSymbols.getInstance(locale);
                String[] months = dateFormatSymbols.getMonths();
                for (int i = 0; i < months.length; i++) {
                    if (months[i].length() != 0) {
                        ᲇᛲᛲᛳ(ᛶᛴᛵᲁ, months[i], Integer.valueOf(i));
                    }
                }
                String[] shortMonths = dateFormatSymbols.getShortMonths();
                for (int i2 = 0; i2 < shortMonths.length; i2++) {
                    String str2 = shortMonths[i2];
                    if (str2.length() != 0 && !Character.isDigit(str2.charAt(str2.length() - 1))) {
                        TreeMap treeMap = ᛶᛴᛵᲁ;
                        ᲇᛲᛲᛳ(treeMap, shortMonths[i2], Integer.valueOf(i2));
                        ᲇᛲᛲᛳ(treeMap, shortMonths[i2].replace(".", ""), Integer.valueOf(i2));
                    }
                }
                String[] weekdays = dateFormatSymbols.getWeekdays();
                for (int i3 = 0; i3 < weekdays.length; i3++) {
                    String str3 = weekdays[i3];
                    if (str3.length() != 0) {
                        TreeMap treeMap2 = ᲈᛵᲇᛶ;
                        ᲇᛲᛲᛳ(treeMap2, str3, Integer.valueOf(i3));
                        ᲇᛲᛲᛳ(treeMap2, str3.replace(".", ""), Integer.valueOf(i3));
                    }
                }
                String[] shortWeekdays = dateFormatSymbols.getShortWeekdays();
                for (int i4 = 0; i4 < shortWeekdays.length; i4++) {
                    String str4 = shortWeekdays[i4];
                    if (str4.length() != 0) {
                        TreeMap treeMap3 = ᲈᛵᲇᛶ;
                        ᲇᛲᛲᛳ(treeMap3, str4, Integer.valueOf(i4));
                        ᲇᛲᛲᛳ(treeMap3, str4.replace(".", ""), Integer.valueOf(i4));
                    }
                }
            }
        }
    }

    public static String ᛲᛲᛸᲈ(String str, GregorianCalendar gregorianCalendar, StringTokenizer stringTokenizer) {
        while (true) {
            TimeZone timeZone = (TimeZone) ᛸᛲᛵᲁ.get(str);
            if (timeZone != null) {
                gregorianCalendar.setTimeZone(timeZone);
                if (!stringTokenizer.hasMoreTokens()) {
                    return null;
                }
                str = stringTokenizer.nextToken();
            } else {
                if (!ᲇᛲᛲᛳ.contains(str)) {
                    return str;
                }
                if (str.equalsIgnoreCase("pm")) {
                    gregorianCalendar.add(9, 1);
                }
                if (str.equalsIgnoreCase("am")) {
                    gregorianCalendar.add(9, 0);
                }
                if (!stringTokenizer.hasMoreTokens()) {
                    return null;
                }
                str = stringTokenizer.nextToken();
            }
        }
    }

    public static Integer ᛴᛱᛲᛵ(String str) {
        if (Character.isDigit(str.charAt(0))) {
            return Integer.valueOf(Integer.parseInt(str) - 1);
        }
        Integer num = (Integer) ᛶᛴᛵᲁ.get(str);
        if (num != null) {
            return num;
        }
        ᛱᛶᲁᛸ.ᛶᛲᲁᲀ(ᲁᛸᛵᛴ.ᛴᛱᛲᛵ("can not parse ", str, " as month"));
        return null;
    }

    public static Date ᛶᛴᛵᲁ(StringTokenizer stringTokenizer, GregorianCalendar gregorianCalendar) {
        return !stringTokenizer.hasMoreTokens() ? gregorianCalendar.getTime() : ᲈᛵᲇᛶ(stringTokenizer.nextToken(), gregorianCalendar, stringTokenizer);
    }

    public static int ᛸᛲᛵᲁ(String str) {
        int i = Integer.parseInt(str);
        if (i < 100) {
            return i > 30 ? i + 2000 : i + 1900;
        }
        return i;
    }

    public static void ᲇᛲᛲᛳ(TreeMap treeMap, String str, Integer num) {
        treeMap.put(str, num);
        treeMap.put(str.replace("é", "e").replace("û", "u"), num);
    }

    public static GregorianCalendar ᲇᛸᛵᛶ() {
        GregorianCalendar gregorianCalendar = new GregorianCalendar(2000, 0, 0, 0, 0, 0);
        TimeZone timeZone = gregorianCalendar.getTimeZone();
        if (timeZone == null) {
            timeZone = TimeZone.getDefault();
        }
        gregorianCalendar.setTimeInMillis(-timeZone.getRawOffset());
        return gregorianCalendar;
    }

    public static Date ᲈᛵᲇᛶ(String str, GregorianCalendar gregorianCalendar, StringTokenizer stringTokenizer) {
        gregorianCalendar.set(11, Integer.parseInt(ᛲᛲᛸᲈ(str, gregorianCalendar, stringTokenizer)));
        if (!stringTokenizer.hasMoreTokens()) {
            return gregorianCalendar.getTime();
        }
        String str2 = ᛲᛲᛸᲈ(stringTokenizer.nextToken(), gregorianCalendar, stringTokenizer);
        if (str2 == null) {
            return gregorianCalendar.getTime();
        }
        gregorianCalendar.set(12, Integer.parseInt(str2));
        if (!stringTokenizer.hasMoreTokens()) {
            return gregorianCalendar.getTime();
        }
        String str3 = ᛲᛲᛸᲈ(stringTokenizer.nextToken(), gregorianCalendar, stringTokenizer);
        if (str3 == null) {
            return gregorianCalendar.getTime();
        }
        gregorianCalendar.set(13, Integer.parseInt(str3));
        if (!stringTokenizer.hasMoreTokens()) {
            return gregorianCalendar.getTime();
        }
        String str4 = ᛲᛲᛸᲈ(stringTokenizer.nextToken(), gregorianCalendar, stringTokenizer);
        if (str4 == null) {
            return gregorianCalendar.getTime();
        }
        String str5 = ᛲᛲᛸᲈ(str4, gregorianCalendar, stringTokenizer);
        if (str5.length() == 4 && Character.isDigit(str5.charAt(0))) {
            gregorianCalendar.set(1, ᛸᛲᛵᲁ(str5));
        }
        return gregorianCalendar.getTime();
    }
}
