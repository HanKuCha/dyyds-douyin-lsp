package yyds;

import android.view.ContentInfo;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛵᛲᛲᛳ {
    public static String[] ᛶᛴᛵᲁ(View view) {
        return view.getReceiveContentMimeTypes();
    }

    public static ᛶᲀᛵᲈ ᲈᛵᲇᛶ(View view, ᛶᲀᛵᲈ r2) {
        ContentInfo contentInfo = r2.ᛶᛴᛵᲁ.ᲇᛲᛲᛳ();
        ContentInfo contentInfoPerformReceiveContent = view.performReceiveContent(contentInfo);
        if (contentInfoPerformReceiveContent == null) {
            return null;
        }
        return contentInfoPerformReceiveContent == contentInfo ? r2 : new ᛶᲀᛵᲈ(new ᛴᛸᛶᛸ(contentInfoPerformReceiveContent));
    }
}
