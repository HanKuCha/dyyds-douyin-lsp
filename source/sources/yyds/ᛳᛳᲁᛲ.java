package yyds;

import android.content.pm.ApplicationInfo;
import io.github.libxposed.api.XposedModuleInterface;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛳᛳᲁᛲ implements XposedModuleInterface.PackageLoadedParam {
    public final XposedModuleInterface.PackageLoadedParam ᛶᛴᛵᲁ;

    public ᛳᛳᲁᛲ(XposedModuleInterface.PackageLoadedParam packageLoadedParam) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-953096737394688L);
        this.ᛶᛴᛵᲁ = packageLoadedParam;
    }

    public final ApplicationInfo getApplicationInfo() {
        ApplicationInfo applicationInfo = this.ᛶᛴᛵᲁ.getApplicationInfo();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-953208406544384L);
        return applicationInfo;
    }

    public final ClassLoader getDefaultClassLoader() {
        ClassLoader defaultClassLoader = this.ᛶᛴᛵᲁ.getDefaultClassLoader();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-953311485759488L);
        return defaultClassLoader;
    }

    public final String getPackageName() {
        String packageName = this.ᛶᛴᛵᲁ.getPackageName();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-953122507198464L);
        return packageName;
    }

    public final boolean isFirstPackage() {
        return this.ᛶᛴᛵᲁ.isFirstPackage();
    }
}
