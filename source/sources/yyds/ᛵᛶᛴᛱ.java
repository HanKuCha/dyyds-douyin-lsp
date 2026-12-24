package yyds;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛵᛶᛴᛱ {
    public static final ᛵᛶᛴᛱ ᛶᛴᛵᲁ;

    static {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-950051605581824L);
        ᛶᛴᛵᲁ = new ᛵᛶᛴᛱ();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0090, code lost:
    
        if (r3.equals(yyds.ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-949798202511360L)) == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00a0, code lost:
    
        if (r3.equals(yyds.ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-949845447151616L)) == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00b5, code lost:
    
        return yyds.ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-949995771006976L);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String ᛶᛴᛵᲁ(String str) {
        Locale locale = Locale.ROOT;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-949574864211968L);
        String lowerCase = str.toLowerCase(locale);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-949596339048448L);
        switch (lowerCase.hashCode()) {
            case -1487464693:
                break;
            case -1487464690:
                break;
            case -1487018032:
                if (lowerCase.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-949892691791872L))) {
                    return ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-949974296170496L);
                }
                return ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-950034425712640L);
            case -879272239:
                if (lowerCase.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-949712303165440L))) {
                    return ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-950017245843456L);
                }
                return ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-950034425712640L);
            case -879267568:
                if (lowerCase.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-949755252838400L))) {
                    return ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-949957116301312L);
                }
                return ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-950034425712640L);
            case -879258763:
                if (lowerCase.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-949669353492480L))) {
                    return ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-949939936432128L);
                }
                return ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-950034425712640L);
            default:
                return ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-950034425712640L);
        }
    }

    public static void ᲈᛵᲇᛶ(Context context) {
        Object obj;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-949321461141504L);
        try {
            List list = ᛵᛷᛳᛵ.ᲇᛲᛲᛳ();
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                List list2 = ((ᲀᛷᛶᛳ) it.next()).ᛷᲈᛸᲀ();
                if (list2 == null) {
                    list2 = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
                }
                ᲁᛱᛶᛶ.ᛳᲁᲇ(list2, arrayList);
            }
            ArrayList arrayList2 = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((ᛷᲇᲁᲇ) it2.next()).ᲇᛲᛲᛳ());
            }
            Set set = ᲈᛴᛱᛵ.ᛳᛷᲀᛵ(arrayList2);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-948857604673536L);
            File file = new File(context.getFilesDir(), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-948891964411904L));
            if (!file.exists()) {
                file.mkdirs();
            }
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                ArrayList arrayList3 = new ArrayList();
                for (File file2 : fileArrListFiles) {
                    if (file2.isFile() && !set.contains(file2.getAbsolutePath())) {
                        arrayList3.add(file2);
                    }
                }
                Iterator it3 = arrayList3.iterator();
                while (it3.hasNext()) {
                    ((File) it3.next()).delete();
                }
                obj = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            } else {
                obj = null;
            }
        } catch (Throwable th) {
            obj = new ᛴᲇᛴᛶ(th);
        }
        Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj);
        if (th2 != null) {
            String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-949355820879872L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str, th2);
        }
    }
}
