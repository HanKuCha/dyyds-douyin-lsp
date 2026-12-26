package yyds;

import android.app.Activity;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᲀᛷᲁ extends ᲁᛱᛴᛵ {
    public static final Parcelable.Creator<ᲁᲀᛷᲁ> CREATOR = new ᛸᛳᲈᛵ((byte) 12);

    @Override // yyds.ᲁᛱᛴᛵ
    public final int ᛴᛱᛲᛵ(Activity activity) {
        return 33;
    }

    @Override // yyds.ᲁᛱᛴᛵ
    public final String ᛸᛳᛱᛷ() {
        return "image_and_video_media_group";
    }

    @Override // yyds.ᲁᛱᛴᛵ
    public final String ᲀᛵᛵᲁ() {
        return "android.permission.READ_MEDIA_VISUAL_USER_SELECTED";
    }

    @Override // yyds.ᲁᛱᛴᛵ
    public final void ᲇᛲᛲᛳ(Activity activity, ArrayList arrayList) {
        if (ᲈᲀᛳᛷ.ᲁᲈᲁᛶ("android.permission.READ_MEDIA_IMAGES", arrayList) || ᲈᲀᛳᛷ.ᲁᲈᲁᛶ("android.permission.READ_MEDIA_VIDEO", arrayList)) {
            return;
        }
        ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("You cannot request the \"android.permission.READ_MEDIA_VISUAL_USER_SELECTED\" permission alone. must add either \"android.permission.READ_MEDIA_IMAGES\" or \"android.permission.READ_MEDIA_VIDEO\" permission, or maybe both");
    }

    @Override // yyds.ᲁᛱᛴᛵ
    public final int ᲇᛸᛵᛶ() {
        return 34;
    }
}
