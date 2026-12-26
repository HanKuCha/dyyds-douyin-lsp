package androidx.profileinstaller;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.util.Log;
import java.io.File;
import yyds.ᛳᛴᛱᛸ;
import yyds.ᛴᛱᛴᲇ;
import yyds.ᛶᛱᛱᛸ;
import yyds.ᲁᲀᛵᲀ;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ProfileInstallReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Bundle extras;
        if (intent != null) {
            String action = intent.getAction();
            if ("androidx.profileinstaller.action.INSTALL_PROFILE".equals(action)) {
                ᛳᛴᛱᛸ.ᲁᛱᲀᲈ(context, new ᛴᛱᛴᲇ((byte) 1), new ᲁᲀᛵᲀ(this, false), true);
                return;
            }
            if ("androidx.profileinstaller.action.SKIP_FILE".equals(action)) {
                Bundle extras2 = intent.getExtras();
                if (extras2 != null) {
                    String string = extras2.getString("EXTRA_SKIP_FILE_OPERATION");
                    if (!"WRITE_SKIP_FILE".equals(string)) {
                        if ("DELETE_SKIP_FILE".equals(string)) {
                            new File(context.getFilesDir(), "profileinstaller_profileWrittenFor_lastUpdateTime.dat").delete();
                            Log.d("ProfileInstaller", "RESULT_DELETE_SKIP_FILE_SUCCESS");
                            setResultCode(11);
                            return;
                        }
                        return;
                    }
                    ᲁᲀᛵᲀ r8 = new ᲁᲀᛵᲀ(this, false);
                    try {
                        ᛳᛴᛱᛸ.ᲈᛴᛱᲇ(context.getPackageManager().getPackageInfo(context.getApplicationContext().getPackageName(), 0), context.getFilesDir());
                        r8.ᛸᛲᛵᲁ(10, null);
                        return;
                    } catch (PackageManager.NameNotFoundException e) {
                        r8.ᛸᛲᛵᲁ(7, e);
                        return;
                    }
                }
                return;
            }
            if ("androidx.profileinstaller.action.SAVE_PROFILE".equals(action)) {
                Process.sendSignal(Process.myPid(), 10);
                Log.d("ProfileInstaller", "");
                setResultCode(12);
            } else {
                if (!"androidx.profileinstaller.action.BENCHMARK_OPERATION".equals(action) || (extras = intent.getExtras()) == null) {
                    return;
                }
                String string2 = extras.getString("EXTRA_BENCHMARK_OPERATION");
                ᲁᲀᛵᲀ r0 = new ᲁᲀᛵᲀ(this, false);
                if (!"DROP_SHADER_CACHE".equals(string2)) {
                    r0.ᛸᛲᛵᲁ(16, null);
                    return;
                }
                if (ᛶᛱᛱᛸ.ᲁᲈᲁᛶ(Build.VERSION.SDK_INT >= 34 ? context.createDeviceProtectedStorageContext().getCacheDir() : context.createDeviceProtectedStorageContext().getCodeCacheDir())) {
                    r0.ᛸᛲᛵᲁ(14, null);
                } else {
                    r0.ᛸᛲᛵᲁ(15, null);
                }
            }
        }
    }
}
