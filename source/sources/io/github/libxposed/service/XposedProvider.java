package io.github.libxposed.service;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
import com.ss.android.ugc.awemes.MainActivity;
import com.ss.android.ugc.awemes.MainApp;
import java.util.HashSet;
import java.util.concurrent.CopyOnWriteArraySet;
import yyds.ᛲᛶᛵᛳ;
import yyds.ᛲᲇᛶᛱ;
import yyds.ᛵᛶᛴᲁ;
import yyds.ᛵᲈᲀᛷ;
import yyds.ᛶᛵᲀᛱ;
import yyds.ᛷᛳᛲᛴ;
import yyds.ᛸᛲᛱᛱ;
import yyds.ᲁᛱᛶᛷ;
import yyds.ᲁᛷᲀᛵ;
import yyds.ᲈᲈᲁᲀ;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class XposedProvider extends ContentProvider {
    @Override // android.content.ContentProvider
    public final Bundle call(String str, String str2, Bundle bundle) {
        ᲁᛷᲀᛵ r6;
        if (!str.equals("SendBinder") || bundle == null) {
            return null;
        }
        IBinder binder = bundle.getBinder("binder");
        if (binder != null) {
            Log.d("XposedProvider", "binder received: " + binder);
            HashSet hashSet = ᛷᛳᛲᛴ.ᛶᛴᛵᲁ;
            synchronized (hashSet) {
                try {
                    int i = ᛲᛶᛵᛳ.ᲇᛲᛲᛳ;
                    IInterface iInterfaceQueryLocalInterface = binder.queryLocalInterface("io.github.libxposed.service.IXposedService");
                    if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ᲁᛷᲀᛵ)) {
                        ᛵᛶᛴᲁ r7 = new ᛵᛶᛴᲁ();
                        r7.ᲇᛲᛲᛳ = binder;
                        r6 = r7;
                    } else {
                        r6 = (ᲁᛷᲀᛵ) iInterfaceQueryLocalInterface;
                    }
                    ᛶᛵᲀᛱ r5 = new ᛶᛵᲀᛱ(r6);
                    if (ᛷᛳᛲᛴ.ᲈᛵᲇᛶ == null) {
                        hashSet.add(r5);
                    } else {
                        binder.linkToDeath(new ᛲᲇᛶᛱ(r5, (byte) 1), 0);
                        ᛷᛳᛲᛴ.ᲈᛵᲇᛶ.getClass();
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1342809184931840L);
                        MainApp.ᛴᛱᛲᛵ = r5;
                        CopyOnWriteArraySet<ᛵᲈᲀᛷ> copyOnWriteArraySet = MainApp.ᛲᛲᛸᲈ;
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1342727580553216L);
                        for (ᛵᲈᲀᛷ r0 : copyOnWriteArraySet) {
                            if (copyOnWriteArraySet.contains(r0)) {
                                MainActivity mainActivity = (MainActivity) r0;
                                mainActivity.getClass();
                                mainActivity.runOnUiThread(new ᲈᲈᲁᲀ(mainActivity, r5, (byte) 13));
                            }
                        }
                    }
                } catch (Throwable th) {
                    Log.e("XposedServiceHelper", "onBinderReceived", th);
                }
            }
        }
        return new Bundle();
    }

    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        if (getContext().getApplicationInfo().targetSdkVersion >= 30) {
            ᛸᛲᛱᛱ.ᛲᛲᛸᲈ = true;
        }
        return true;
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
