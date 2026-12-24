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
/* JADX INFO: loaded from: classes.dex */
public abstract class ᲇᲀᲀᲀ {
    public static final ᲀᛳᲈᲈ ᛶᛴᛵᲁ = ᲈᲀᛳᛷ.ᲈᛶᛱᛳ(1, new ᲁᛲᛷᲁ((byte) 14));

    public static ᛷᲇᛱᛷ ᛶᛴᛵᲁ() {
        Object obj;
        List listSingletonList;
        try {
            File file = new File(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-824020085248000L));
            InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(file), ᛱᛶᛵᛷ.ᛶᛴᛵᲁ);
            try {
                String str = ᛸᲁᛴᛵ.ᲀᲈᛳᲁ(inputStreamReader);
                inputStreamReader.close();
                int iEnd = 0;
                int i = ᛷᛶᲈᛳ.ᛷᲀᛸᛶ(str, ' ', 0, 6);
                int i2 = ᛷᛶᲈᛳ.ᲀᛷᛲᲈ(str, ')', 0, 6);
                if (i <= 0 || i2 <= i) {
                    throw new IllegalArgumentException(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-824088804724736L).toString());
                }
                String strSubstring = str.substring(0, i);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-824174704070656L);
                int i3 = Integer.parseInt(strSubstring);
                String strSubstring2 = str.substring(i2 + 1);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-824239128580096L);
                String string = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(strSubstring2).toString();
                Pattern patternCompile = Pattern.compile(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-824303553089536L));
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
                    throw new IllegalArgumentException(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-824320732958720L).toString());
                }
                long j = Long.parseLong((String) listSingletonList.get(19));
                if (i3 <= 0 || j <= 0) {
                    throw new IllegalArgumentException(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-824406632304640L).toString());
                }
                obj = new ᛷᲇᛱᛷ(i3, j);
                if (obj instanceof ᛴᲇᛴᛶ) {
                    obj = null;
                }
                ᛷᲇᛱᛷ r1 = (ᛷᲇᛱᛷ) obj;
                if (r1 != null) {
                    return r1;
                }
                String property = System.getProperty(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-823646423093248L));
                if (property == null) {
                    property = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-823723732504576L);
                }
                String property2 = System.getProperty(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-823728027471872L));
                if (property2 == null) {
                    property2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-823783862046720L);
                }
                if (ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(property, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-823788157014016L), true) || ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(property2, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-823822516752384L), true)) {
                    throw new SecurityException(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-823852581523456L));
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
