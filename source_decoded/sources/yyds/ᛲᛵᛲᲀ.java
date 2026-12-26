package yyds;

import android.app.Activity;
import android.app.AppOpsManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.PermissionInfo;
import android.os.Parcelable;
import android.provider.Settings;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛵᛲᲀ extends ᲁᛱᛴᛵ {
    public static final Parcelable.Creator<ᛲᛵᛲᲀ> CREATOR = new ᛸᛳᲈᛵ((byte) 1);

    public static boolean ᛵᛷᛶ(Context context) {
        try {
            PermissionInfo permissionInfo = context.getPackageManager().getPermissionInfo("com.android.permission.GET_INSTALLED_APPS", 0);
            if (permissionInfo != null) {
                return permissionInfo.getProtection() == 1;
            }
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
        }
        try {
            return Settings.Secure.getInt(context.getContentResolver(), "oem_installed_apps_runtime_permission_enable") == 1;
        } catch (Settings.SettingNotFoundException e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public static boolean ᲇᲈᛱᛵ(Context context) {
        if (ᲇᛸᛴᲈ.ᛸᛳᛱᛷ == 76334938) {
            try {
                PermissionInfo permissionInfo = context.getPackageManager().getPermissionInfo("com.samsung.android.permission.GET_APP_LIST", 0);
                return permissionInfo != null && permissionInfo.getProtection() == 1;
            } catch (PackageManager.NameNotFoundException e) {
                e.printStackTrace();
            }
        }
        return false;
    }

    @Override // yyds.ᲁᛱᛴᛵ
    public final boolean ᛲᛴᲁᛷ(Activity activity) {
        boolean z = super.ᛲᛴᲁᛷ(activity);
        if (!z) {
            return z;
        }
        if (ᛵᛷᛶ(activity) || ᲇᲈᛱᛵ(activity)) {
            return true;
        }
        int i = ᲇᛸᛴᲈ.ᛸᛳᛱᛷ;
        if (i != 2366768 || i != 2366768) {
            return z;
        }
        try {
            Class.forName(AppOpsManager.class.getName()).getDeclaredField("OP_GET_INSTALLED_APPS");
            return ᲇᛸᛴᲈ.ᲁᲈᲁᛶ();
        } catch (Exception unused) {
            return z;
        }
    }

    @Override // yyds.ᲁᛱᛴᛵ
    public final ArrayList ᛷᲈᛸᲀ(Activity activity) {
        ArrayList arrayList = new ArrayList();
        if ((ᲇᛸᛴᲈ.ᛴᛱᛲᛵ() && ᲇᛸᛴᲈ.ᲁᲈᲁᛶ()) || (ᲇᛸᛴᲈ.ᛲᛲᛸᲈ() && ᲇᛸᛴᲈ.ᲁᲈᲁᛶ())) {
            arrayList.add(new Intent("miui.intent.action.APP_PERM_EDITOR").putExtra("extra_pkgname", activity.getPackageName()));
        } else if (ᲇᛸᛴᲈ.ᛸᛳᛱᛷ == 67983659) {
            arrayList.add(new Intent("com.meizu.safe.security.SHOW_APPSEC").putExtra("packageName", activity.getPackageName()));
        }
        arrayList.add(ᲁᛲᲇᛳ.ᛸᛳᛱᛷ(activity, this));
        arrayList.add(new Intent("android.settings.MANAGE_APPLICATIONS_SETTINGS"));
        arrayList.add(new Intent("android.settings.APPLICATION_SETTINGS"));
        arrayList.add(new Intent("android.settings.SETTINGS"));
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0048  */
    @Override // yyds.ᲁᛱᛴᛵ
    public final boolean ᲁᲈᛳᛸ(Context context, boolean z) {
        int iIntValue;
        int iIntValue2;
        int i;
        if (ᛵᛷᛶ(context)) {
            return context.checkSelfPermission("com.android.permission.GET_INSTALLED_APPS") == 0;
        }
        if (ᲇᲈᛱᛵ(context)) {
            return context.checkSelfPermission("com.samsung.android.permission.GET_APP_LIST") == 0;
        }
        if (ᲇᛸᛴᲈ.ᛸᛳᛱᛷ == 67983659) {
            String str = ᲇᛸᛴᲈ.ᛷᲈᛸᲀ;
            if (str == null) {
                str = "";
            }
            if (str.isEmpty()) {
                i = -1;
            } else {
                String[] strArrSplit = str.split("\\.");
                if (strArrSplit.length != 0) {
                    try {
                        i = Integer.parseInt(strArrSplit[0]);
                    } catch (Exception unused) {
                        i = -1;
                    }
                } else {
                    i = -1;
                }
            }
            if (i >= 9) {
                int i2 = Settings.Secure.getInt(context.getContentResolver(), context.getPackageName() + "_op_56", -1);
                return i2 == 4 || i2 == 6;
            }
        }
        if (ᲇᛸᛴᲈ.ᛸᛳᛱᛷ != 2366768) {
            return true;
        }
        try {
            Class.forName(AppOpsManager.class.getName()).getDeclaredField("OP_GET_INSTALLED_APPS");
            if (!ᲇᛸᛴᲈ.ᲁᲈᲁᛶ()) {
                return true;
            }
            AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService(AppOpsManager.class);
            if (appOpsManager == null) {
                iIntValue2 = -1;
            } else {
                try {
                    Class<?> cls = Class.forName(AppOpsManager.class.getName());
                    try {
                        iIntValue = ((Integer) cls.getDeclaredField("OP_GET_INSTALLED_APPS").get(Integer.class)).intValue();
                    } catch (NoSuchFieldException unused2) {
                        iIntValue = 10022;
                    }
                    Class cls2 = Integer.TYPE;
                    iIntValue2 = ((Integer) cls.getMethod("checkOpNoThrow", cls2, cls2, String.class).invoke(appOpsManager, Integer.valueOf(iIntValue), Integer.valueOf(context.getApplicationInfo().uid), context.getPackageName())).intValue();
                } catch (Exception e) {
                    e.printStackTrace();
                    iIntValue2 = -1;
                }
            }
            if (iIntValue2 != -1) {
                return iIntValue2 == 0;
            }
            return true;
        } catch (Exception unused3) {
            return true;
        }
    }

    @Override // yyds.ᲁᛱᛴᛵ
    public final int ᲁᲈᲁᛶ(Activity activity) {
        if (ᛵᛷᛶ(activity)) {
            return 1;
        }
        if (ᲇᲈᛱᛵ(activity) || ᲇᛸᛴᲈ.ᛸᛳᛱᛷ != 67983659) {
            return 2;
        }
        String str = ᲇᛸᛴᲈ.ᛷᲈᛸᲀ;
        if (str == null) {
            str = "";
        }
        if (str.isEmpty()) {
            return 2;
        }
        String[] strArrSplit = str.split("\\.");
        if (strArrSplit.length == 0) {
            return 2;
        }
        try {
            Integer.parseInt(strArrSplit[0]);
            return 2;
        } catch (Exception unused) {
            return 2;
        }
    }

    @Override // yyds.ᲁᛱᛴᛵ
    public final void ᲈᛵᲇᛶ(Activity activity, ArrayList arrayList, ᲁᲁᲁᛷ r3, ArrayList arrayList2, ᲈᲇᛶᲇ r5) {
        super.ᲈᛵᲇᛶ(activity, arrayList, r3, arrayList2, r5);
        if (activity.getApplicationInfo().targetSdkVersion >= 30 && ᲁᛱᛴᛵ.ᛸᛲᛵᲁ("android.permission.QUERY_ALL_PACKAGES", arrayList2) == null && ((ArrayList) r3.ᛸᛳᛱᛷ).isEmpty()) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Please register permissions in the AndroidManifest.xml file <uses-permission android:name=\"android.permission.QUERY_ALL_PACKAGES\" />, or add the app package name to the <queries> tag in the AndroidManifest.xml file");
        }
    }
}
