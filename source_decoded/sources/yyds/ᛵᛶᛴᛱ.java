package yyds;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛶᛴᛱ {
    public static final ᛵᛶᛴᛱ ᛶᛴᛵᲁ = new ᛵᛶᛴᛱ();

    public static String ᛶᛴᛵᲁ(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        switch (lowerCase.hashCode()) {
            case -1487464693:
                return !lowerCase.equals("image/heic") ? "jpg" : "heic";
            case -1487464690:
                return !lowerCase.equals("image/heif") ? "jpg" : "heic";
            case -1487018032:
                return lowerCase.equals("image/webp") ? "webp" : "jpg";
            case -879272239:
                return lowerCase.equals("image/bmp") ? "bmp" : "jpg";
            case -879267568:
                return lowerCase.equals("image/gif") ? "gif" : "jpg";
            case -879258763:
                return lowerCase.equals("image/png") ? "png" : "jpg";
            default:
                return "jpg";
        }
    }

    public static void ᲈᛵᲇᛶ(Context context) {
        Object obj;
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
            File file = new File(context.getFilesDir(), "keep_fire_images");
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
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("清理未使用续火图片失败", th2);
        }
    }
}
