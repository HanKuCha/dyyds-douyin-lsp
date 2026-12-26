package yyds;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᲁᛱᛴᛵ implements Parcelable {
    public static void ᛶᛴᛵᲁ(ᲈᲇᛶᲇ r3, String str, int i) {
        if (r3 == null) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛸᛵᛴ.ᛴᛱᛲᛵ("Please register permissions in the AndroidManifest.xml file <uses-permission android:name=\"", str, "\" />"));
            return;
        }
        int i2 = r3.ᲈᛵᲇᛶ;
        if (i2 < i) {
            StringBuilder sb = new StringBuilder("The AndroidManifest.xml file <uses-permission android:name=\"");
            sb.append(str);
            sb.append("\" android:maxSdkVersion=\"");
            sb.append(i2);
            sb.append("\" /> does not meet the requirements, ");
            sb.append(i != Integer.MAX_VALUE ? ᲁᛴᛸᛱ.ᲁᲈᛳᛸ(i, "the minimum requirement for maxSdkVersion is ") : ᲁᛴᛸᛱ.ᲁᛱᲇᛳ("please delete the android:maxSdkVersion=\"", i2, "\" attribute"));
            throw new IllegalArgumentException(sb.toString());
        }
    }

    public static ᲈᲇᛶᲇ ᛸᛲᛵᲁ(String str, ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ᲈᲇᛶᲇ r0 = (ᲈᲇᛶᲇ) it.next();
            if (ᲈᲀᛳᛷ.ᲈᛴᛱᲇ(r0.ᛶᛴᛵᲁ, str)) {
                return r0;
            }
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ᲁᛱᛴᛵ) {
            return ᲈᲀᛳᛷ.ᲈᛴᛱᲇ(ᲀᛵᛵᲁ(), ((ᲁᛱᛴᛵ) obj).ᲀᛵᛵᲁ());
        }
        if (!(obj instanceof String)) {
            return false;
        }
        return ᲈᲀᛳᛷ.ᲈᛴᛱᲇ(ᲀᛵᛵᲁ(), (String) obj);
    }

    public final String toString() {
        return ᲀᛵᛵᲁ();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
    }

    public List ᛲᛲᛸᲈ() {
        return null;
    }

    public boolean ᛲᛴᲁᛷ(Activity activity) {
        return ᲇᛸᛵᛶ() <= Build.VERSION.SDK_INT;
    }

    public int ᛴᛱᛲᛵ(Activity activity) {
        return ᲇᛸᛵᛶ();
    }

    public boolean ᛶᛲᲁᲀ(Context context, boolean z) {
        return true;
    }

    public ArrayList ᛷᲈᛸᲀ(Activity activity) {
        ArrayList arrayList = new ArrayList(5);
        if (ᲇᛸᛴᲈ.ᛲᛲᛸᲈ() && ᲇᛸᛴᲈ.ᲁᲈᲁᛶ()) {
            arrayList.add(new Intent("miui.intent.action.APP_PERM_EDITOR").putExtra("extra_pkgname", activity.getPackageName()));
        } else if (ᲇᛸᛴᲈ.ᛴᛱᛲᛵ() && ᲇᛸᛴᲈ.ᲁᲈᲁᛶ()) {
            String str = ᲇᛸᛴᲈ.ᛷᲈᛸᲀ;
            if (str == null) {
                str = "";
            }
            if (!str.matches("^2\\.0\\.[0-5]\\.\\d+$")) {
                arrayList.add(new Intent("miui.intent.action.APP_PERM_EDITOR").putExtra("extra_pkgname", activity.getPackageName()));
            }
        } else if (ᲇᛸᛴᲈ.ᛸᛳᛱᛷ == 67983659) {
            arrayList.add(new Intent("com.meizu.safe.security.SHOW_APPSEC").putExtra("packageName", activity.getPackageName()));
        }
        arrayList.add(ᲁᛲᲇᛳ.ᛸᛳᛱᛷ(activity, this));
        arrayList.add(new Intent("android.settings.MANAGE_APPLICATIONS_SETTINGS"));
        arrayList.add(new Intent("android.settings.APPLICATION_SETTINGS"));
        arrayList.add(new Intent("android.settings.SETTINGS"));
        return arrayList;
    }

    public String ᛸᛳᛱᛷ() {
        return null;
    }

    public String ᲀᛵᛵᲁ() {
        return "com.android.permission.GET_INSTALLED_APPS";
    }

    public boolean ᲁᛱᲇᛳ(Context context, boolean z) {
        return context.checkSelfPermission(ᲀᛵᛵᲁ()) == 0;
    }

    public boolean ᲁᲈᛳᛸ(Context context, boolean z) {
        return ᲇᛸᛵᛶ() > Build.VERSION.SDK_INT ? ᛶᛲᲁᲀ(context, z) : ᲁᛱᲇᛳ(context, z);
    }

    public int ᲁᲈᲁᛶ(Activity activity) {
        return 1;
    }

    public void ᲇᛲᛲᛳ(Activity activity, ArrayList arrayList) {
    }

    public int ᲇᛸᛵᛶ() {
        return 17;
    }

    public void ᲈᛵᲇᛶ(Activity activity, ArrayList arrayList, ᲁᲁᲁᛷ r3, ArrayList arrayList2, ᲈᲇᛶᲇ r5) {
        ᛶᛴᛵᲁ(r5, ᲀᛵᛵᲁ(), Integer.MAX_VALUE);
    }
}
