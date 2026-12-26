package yyds;

import android.os.Build;
import android.os.ext.SdkExtensions;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛴᛵᛸᲇ {
    public static final /* synthetic */ int ᛶᛴᛵᲁ = 0;

    static {
        SdkExtensions.getExtensionVersion(30);
        SdkExtensions.getExtensionVersion(31);
        SdkExtensions.getExtensionVersion(33);
        SdkExtensions.getExtensionVersion(1000000);
    }

    public static final boolean ᛶᛴᛵᲁ() {
        Integer num = 0;
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            return true;
        }
        if (i >= 32) {
            String str = Build.VERSION.CODENAME;
            if (!"REL".equals(str)) {
                Locale locale = Locale.ROOT;
                Integer num2 = str.toUpperCase(locale).equals("BAKLAVA") ? num : null;
                num = "Tiramisu".toUpperCase(locale).equals("BAKLAVA") ? 0 : null;
                if (num2 != null) {
                    if (num == null || num2.intValue() >= num.intValue()) {
                        return true;
                    }
                } else if (num == null && str.toUpperCase(locale).compareTo("Tiramisu".toUpperCase(locale)) >= 0) {
                    return true;
                }
            }
        }
        return false;
    }
}
