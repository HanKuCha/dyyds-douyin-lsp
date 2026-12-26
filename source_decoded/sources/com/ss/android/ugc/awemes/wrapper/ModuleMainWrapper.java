package com.ss.android.ugc.awemes.wrapper;

import io.github.libxposed.api.XposedModule;
import io.github.libxposed.api.XposedModuleInterface;
import yyds.ᛳᛳᲁᛲ;
import yyds.ᛶᛵᲇᛳ;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ModuleMainWrapper extends XposedModule {
    public ModuleMainWrapper() {
        System.loadLibrary("native");
        System.loadLibrary("mmkv");
    }

    public native byte[] e(byte[] bArr);

    public final void onModuleLoaded(XposedModuleInterface.ModuleLoadedParam moduleLoadedParam) {
        ᛶᛴᛵᲁ(new ᛶᛵᲇᛳ(moduleLoadedParam));
    }

    public void onPackageLoaded(XposedModuleInterface.PackageLoadedParam packageLoadedParam) {
        ᲈᛵᲇᛶ(new ᛳᛳᲁᛲ(packageLoadedParam));
    }

    public void ᛶᛴᛵᲁ(ᛶᛵᲇᛳ r1) {
    }

    public void ᲈᛵᲇᛶ(ᛳᛳᲁᛲ r1) {
    }
}
