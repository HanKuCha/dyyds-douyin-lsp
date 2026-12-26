package com.ss.android.ugc.awemes;

import android.app.Application;
import android.content.Context;
import java.util.concurrent.CopyOnWriteArraySet;
import yyds.ᛶᛵᲀᛱ;
import yyds.ᛷᛳᛲᛴ;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class MainApp extends Application {
    public static final CopyOnWriteArraySet ᛲᛲᛸᲈ = new CopyOnWriteArraySet();
    public static volatile ᛶᛵᲀᛱ ᛴᛱᛲᛵ;

    public MainApp() {
        System.loadLibrary("native");
    }

    @Override // android.app.Application
    public final void onCreate() {
        super.onCreate();
        try {
            ᛷᛳᛲᛴ.ᛶᛴᛵᲁ(this);
        } catch (Throwable unused) {
        }
    }

    @Override // android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }
}
