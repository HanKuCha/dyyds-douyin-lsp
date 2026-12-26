package yyds;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛳᛵᛳ extends ᲁᛱᛴᛵ {
    public static final Parcelable.Creator<ᲁᛳᛵᛳ> CREATOR = new ᛸᛳᲈᛵ((byte) 8);

    @Override // yyds.ᲁᛱᛴᛵ
    public final String ᛸᛳᛱᛷ() {
        return "storage_group";
    }

    @Override // yyds.ᲁᛱᛴᛵ
    public final String ᲀᛵᛵᲁ() {
        return "android.permission.READ_EXTERNAL_STORAGE";
    }

    @Override // yyds.ᲁᛱᛴᛵ
    public final boolean ᲁᛱᲇᛳ(Context context, boolean z) {
        if (Build.VERSION.SDK_INT < 33 || context.getApplicationInfo().targetSdkVersion < 33) {
            return super.ᲁᛱᲇᛳ(context, z);
        }
        ᲁᛱᛴᛵ r0 = ᲁᛵᛶᛵ.ᛶᛴᛵᲁ("android.permission.READ_MEDIA_IMAGES");
        if (r0 == null) {
            r0 = new ᲇᲀᲁᲇ();
            ᲁᛵᛶᛵ.ᛶᛴᛵᲁ.ᲇᛲᛲᛳ("android.permission.READ_MEDIA_IMAGES", r0);
        }
        if (!r0.ᲁᲈᛳᛸ(context, z)) {
            return false;
        }
        ᲁᛱᛴᛵ r1 = ᲁᛵᛶᛵ.ᛶᛴᛵᲁ("android.permission.READ_MEDIA_VIDEO");
        if (r1 == null) {
            r1 = new ᛳᲀᛷᛴ();
            ᲁᛵᛶᛵ.ᛶᛴᛵᲁ.ᲇᛲᛲᛳ("android.permission.READ_MEDIA_VIDEO", r1);
        }
        return r1.ᲁᲈᛳᛸ(context, z) && ᲁᛵᛶᛵ.ᲇᛲᛲᛳ().ᲁᲈᛳᛸ(context, z);
    }

    @Override // yyds.ᲁᛱᛴᛵ
    public final void ᲇᛲᛲᛳ(Activity activity, ArrayList arrayList) {
        if (activity.getApplicationInfo().targetSdkVersion < 33) {
            return;
        }
        ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("When the project targetSdkVersion >= 33, the \"android.permission.READ_EXTERNAL_STORAGE\" permission cannot be applied for, and some problems will occur.Because after testing, if targetSdkVersion >= 33 applies for \"android.permission.READ_EXTERNAL_STORAGE\" or \"android.permission.WRITE_EXTERNAL_STORAGE\", it will be directly rejected by the system and no authorization dialog box will be displayed.If the App has been adapted for scoped storage, the should be requested \"android.permission.READ_MEDIA_IMAGES\" or \"android.permission.READ_MEDIA_VIDEO\" or \"android.permission.READ_MEDIA_AUDIO\" permission.If the App does not need to adapt scoped storage, the should be requested \"android.permission.MANAGE_EXTERNAL_STORAGE\" permission");
    }

    @Override // yyds.ᲁᛱᛴᛵ
    public final int ᲇᛸᛵᛶ() {
        return 23;
    }

    @Override // yyds.ᲁᛱᛴᛵ
    public final void ᲈᛵᲇᛶ(Activity activity, ArrayList arrayList, ᲁᲁᲁᛷ r3, ArrayList arrayList2, ᲈᲇᛶᲇ r5) {
        ᛷᛲᲈᛲ r0;
        boolean z;
        super.ᲈᛵᲇᛶ(activity, arrayList, r3, arrayList2, r5);
        if (ᲈᲀᛳᛷ.ᲁᲈᲁᛶ("android.permission.ACCESS_MEDIA_LOCATION", arrayList) || (r0 = (ᛷᛲᲈᛲ) r3.ᛶᛲᲁᲀ) == null) {
            return;
        }
        int i = activity.getApplicationInfo().targetSdkVersion;
        ArrayList arrayList3 = (ArrayList) r0.ᲈᛵᲇᛶ;
        if (arrayList3 == null) {
            z = false;
            break;
        }
        Iterator it = arrayList3.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            ᛲᛶᲈ r4 = (ᛲᛶᲈ) it.next();
            if ("ScopedStorage".equals(r4.ᛶᛴᛵᲁ)) {
                z = Boolean.parseBoolean(r4.ᲈᛵᲇᛶ);
                break;
            }
        }
        if (i >= 29 && !r0.ᛶᛴᛵᲁ && !z) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Please register the android:requestLegacyExternalStorage=\"true\" attribute in the AndroidManifest.xml file, otherwise it will cause incompatibility with the old version");
        } else {
            if (i < 30 || z) {
                return;
            }
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("The storage permission application is abnormal. If you have adapted the scope storage, please register the <meta-data android:name=\"ScopedStorage\" android:value=\"true\" /> attribute in the AndroidManifest.xml file. If there is no adaptation scope storage, please use \"android.permission.MANAGE_EXTERNAL_STORAGE\" to apply for permission");
        }
    }
}
