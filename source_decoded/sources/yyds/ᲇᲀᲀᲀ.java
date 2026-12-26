package yyds;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᲇᲀᲀᲀ {
    public static final ᲀᛳᲈᲈ ᛶᛴᛵᲁ = ᲈᲀᛳᛷ.ᲈᛶᛱᛳ(1, new ᲁᛲᛷᲁ((byte) 14));

    public static ᛷᲇᛱᛷ ᛶᛴᛵᲁ() {
        Object obj;
        List listSingletonList;
        try {
            File file = new File("/proc/self/stat");
            InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(file), ᛱᛶᛵᛷ.ᛶᛴᛵᲁ);
            try {
                String str = ᛸᲁᛴᛵ.ᲀᲈᛳᲁ(inputStreamReader);
                inputStreamReader.close();
                int iEnd = 0;
                int i = ᛷᛶᲈᛳ.ᛷᲀᛸᛶ(str, ' ', 0, 6);
                int i2 = ᛷᛶᲈᛳ.ᲀᛷᛲᲈ(str, ')', 0, 6);
                if (i <= 0 || i2 <= i) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                int i3 = Integer.parseInt(str.substring(0, i));
                String string = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str.substring(i2 + 1)).toString();
                Pattern patternCompile = Pattern.compile("\\s+");
                ᛷᛶᲈᛳ.ᛶᛵᛵᛷ(0);
                Matcher matcher = patternCompile.matcher(string);
                if (matcher.find()) {
                    ArrayList arrayList = new ArrayList(10);
                    do {
                        arrayList.add(string.subSequence(iEnd, matcher.start()).toString());
                        iEnd = matcher.end();
                    } while (matcher.find());
                    arrayList.add(string.subSequence(iEnd, string.length()).toString());
                    listSingletonList = arrayList;
                } else {
                    listSingletonList = Collections.singletonList(string.toString());
                }
                if (listSingletonList.size() <= 19) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                long j = Long.parseLong((String) listSingletonList.get(19));
                if (i3 <= 0 || j <= 0) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                obj = new ᛷᲇᛱᛷ(i3, j);
                if (obj instanceof ᛴᲇᛴᛶ) {
                    obj = null;
                }
                ᛷᲇᛱᛷ r1 = (ᛷᲇᛱᛷ) obj;
                if (r1 != null) {
                    return r1;
                }
                String property = System.getProperty("java.runtime.name");
                if (property == null) {
                    property = "";
                }
                String property2 = System.getProperty("java.vm.name");
                if (property2 == null) {
                    property2 = "";
                }
                if (ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(property, "Android", true) || ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(property2, "Dalvik", true)) {
                    throw new SecurityException("native process identity is unavailable");
                }
                return (ᛷᲇᛱᛷ) ᛶᛴᛵᲁ.getValue();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    ᲀᛵᛴᛶ.ᛷᲈᛸᲀ(inputStreamReader, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            obj = new ᛴᲇᛴᛶ(th3);
        }
    }
}
