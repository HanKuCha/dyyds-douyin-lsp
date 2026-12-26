package yyds;

import android.app.Activity;
import android.content.Context;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛲᛷᛶ extends ᲁᛱᛴᛵ {
    public static final Parcelable.Creator<ᛱᛲᛷᛶ> CREATOR = new ᛸᛳᲈᛵ((byte) 9);

    @Override // yyds.ᲁᛱᛴᛵ
    public final List ᛲᛲᛸᲈ() {
        return ᲈᲀᛳᛷ.ᛶᛴᛵᲁ(ᲁᛵᛶᛵ.ᲈᛵᲇᛶ());
    }

    @Override // yyds.ᲁᛱᛴᛵ
    public final boolean ᛶᛲᲁᲀ(Context context, boolean z) {
        return ᲁᛵᛶᛵ.ᲈᛵᲇᛶ().ᲁᲈᛳᛸ(context, z);
    }

    @Override // yyds.ᲁᛱᛴᛵ
    public final String ᲀᛵᛵᲁ() {
        return "android.permission.READ_MEDIA_AUDIO";
    }

    @Override // yyds.ᲁᛱᛴᛵ
    public final void ᲇᛲᛲᛳ(Activity activity, ArrayList arrayList) {
        if (ᲈᲀᛳᛷ.ᲁᲈᲁᛶ("android.permission.READ_EXTERNAL_STORAGE", arrayList)) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("You have added the \"android.permission.READ_MEDIA_AUDIO\" permission, please do not add the \"android.permission.READ_EXTERNAL_STORAGE\" permission, this conflicts with the framework's automatic compatibility policy.");
        }
    }

    @Override // yyds.ᲁᛱᛴᛵ
    public final int ᲇᛸᛵᛶ() {
        return 33;
    }

    @Override // yyds.ᲁᛱᛴᛵ
    public final void ᲈᛵᲇᛶ(Activity activity, ArrayList arrayList, ᲁᲁᲁᛷ r3, ArrayList arrayList2, ᲈᲇᛶᲇ r5) {
        super.ᲈᛵᲇᛶ(activity, arrayList, r3, arrayList2, r5);
        if (33 > activity.getApplicationInfo().minSdkVersion) {
            ᲁᛱᛴᛵ.ᛶᛴᛵᲁ(ᲁᛱᛴᛵ.ᛸᛲᛵᲁ("android.permission.READ_EXTERNAL_STORAGE", arrayList2), "android.permission.READ_EXTERNAL_STORAGE", 32);
        }
    }
}
