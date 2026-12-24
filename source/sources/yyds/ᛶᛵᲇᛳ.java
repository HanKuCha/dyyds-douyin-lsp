package yyds;

import io.github.libxposed.api.XposedModuleInterface;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛶᛵᲇᛳ implements XposedModuleInterface.ModuleLoadedParam {
    public final XposedModuleInterface.ModuleLoadedParam ᛶᛴᛵᲁ;

    public ᛶᛵᲇᛳ(XposedModuleInterface.ModuleLoadedParam moduleLoadedParam) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-953427449876480L);
        this.ᛶᛴᛵᲁ = moduleLoadedParam;
    }

    public final String getProcessName() {
        String processName = this.ᛶᛴᛵᲁ.getProcessName();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-953453219680256L);
        return processName;
    }

    public final boolean isSystemServer() {
        return this.ᛶᛴᛵᲁ.isSystemServer();
    }
}
