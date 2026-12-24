package com.ss.android.ugc.awemes.wrapper;

import io.github.libxposed.api.XposedModule;
import io.github.libxposed.api.XposedModuleInterface;
import yyds.ᛳᛳᲁᛲ;
import yyds.ᛶᛵᲇᛳ;
import yyds.ᲁᛱᛶᛷ;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public class ModuleMainWrapper extends XposedModule {
    public ModuleMainWrapper() {
        System.loadLibrary(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-953539119026176L));
        System.loadLibrary(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-953569183797248L));
    }

    public native byte[] e(byte[] bArr);

    public final void onModuleLoaded(XposedModuleInterface.ModuleLoadedParam moduleLoadedParam) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-953667968045056L);
        ᛶᛴᛵᲁ(new ᛶᛵᲇᛳ(moduleLoadedParam));
    }

    public void onPackageLoaded(XposedModuleInterface.PackageLoadedParam packageLoadedParam) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-953590658633728L);
        ᲈᛵᲇᛶ(new ᛳᛳᲁᛲ(packageLoadedParam));
    }

    public void ᛶᛴᛵᲁ(ᛶᛵᲇᛳ r1) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-953642198241280L);
    }

    public void ᲈᛵᲇᛶ(ᛳᛳᲁᛲ r1) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-953616428437504L);
    }
}
