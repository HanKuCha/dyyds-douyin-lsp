package yyds;

import io.github.libxposed.api.XposedModuleInterface;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛵᲇᛳ implements XposedModuleInterface.ModuleLoadedParam {
    public final XposedModuleInterface.ModuleLoadedParam ᛶᛴᛵᲁ;

    public final String getProcessName() {
        return this.ᛶᛴᛵᲁ.getProcessName();
    }

    public final boolean isSystemServer() {
        return this.ᛶᛴᛵᲁ.isSystemServer();
    }

    public ᛶᛵᲇᛳ(XposedModuleInterface.ModuleLoadedParam moduleLoadedParam) {
        this.ᛶᛴᛵᲁ = moduleLoadedParam;
    }
}
