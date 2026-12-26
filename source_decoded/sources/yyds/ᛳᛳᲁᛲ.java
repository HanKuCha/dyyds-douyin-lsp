package yyds;

import android.content.pm.ApplicationInfo;
import io.github.libxposed.api.XposedModuleInterface;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛳᲁᛲ implements XposedModuleInterface.PackageLoadedParam {
    public final XposedModuleInterface.PackageLoadedParam ᛶᛴᛵᲁ;

    public final ApplicationInfo getApplicationInfo() {
        return this.ᛶᛴᛵᲁ.getApplicationInfo();
    }

    public final ClassLoader getDefaultClassLoader() {
        return this.ᛶᛴᛵᲁ.getDefaultClassLoader();
    }

    public final String getPackageName() {
        return this.ᛶᛴᛵᲁ.getPackageName();
    }

    public final boolean isFirstPackage() {
        return this.ᛶᛴᛵᲁ.isFirstPackage();
    }

    public ᛳᛳᲁᛲ(XposedModuleInterface.PackageLoadedParam packageLoadedParam) {
        this.ᛶᛴᛵᲁ = packageLoadedParam;
    }
}
