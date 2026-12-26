package yyds;

import android.os.Build;
import android.text.TextUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᲇᛸᛴᲈ {
    public static final String[] ᛶᛴᛵᲁ;
    public static final String ᛷᲈᛸᲀ;
    public static final int ᛸᛳᛱᛷ;
    public static final String ᲀᛵᛵᲁ;
    public static final String[] ᲇᛲᛲᛳ;
    public static final String[] ᲈᛵᲇᛶ;
    public static final String[] ᛸᛲᛵᲁ = {"ro.flyme.published", "ro.flyme.version.id"};
    public static final String[] ᲇᛸᛵᛶ = {"ro.smartisan.sa", "ro.smartisan.version"};
    public static final String[] ᛴᛱᛲᛵ = {"ro.letv.release.version", "ro.letv.release.version_date", "ro.product.letv_model", "ro.product.letv_name", "sys.letv.fmodelaid", "persist.sys.leui.bootreason", "ro.config.leui_ringtone_slot2", "ro.leui_oem_unlock_enable"};
    public static final String[] ᛲᛲᛸᲈ = {"ro.config.lgsi.fp.incremental", "ro.config.lgsi.os.version"};
    public static final String[] ᲁᲈᲁᛶ = {"ro.com.zui.version", "ro.zui.version.status", "ro.zui.hardware.displayid", "persist.radio.zui.feature", "ro.config.zuisdk.enabled"};

    /* JADX WARN: Code duplicated, block: B:111:0x0384  */
    /* JADX WARN: Code duplicated, block: B:123:0x03a6 A[PHI: r1
  0x03a6: PHI (r1v23 java.lang.String) = (r1v22 java.lang.String), (r1v22 java.lang.String), (r1v22 java.lang.String), (r1v39 java.lang.String) binds: [B:98:0x0339, B:100:0x0345, B:102:0x0351, B:121:0x039f] A[DONT_GENERATE, DONT_INLINE]] */
    static {
        int i;
        String[] strArr = {"ro.miui.build.region", "ro.miui.region", "ro.vendor.miui.region"};
        ᛶᛴᛵᲁ = strArr;
        String[] strArr2 = {"ro.miui.ui.version.name", "ro.miui.ui.version.code"};
        ᲈᛵᲇᛶ = strArr;
        String[] strArr3 = {"ro.build.display.id", "ro.build.display.id.show", "persist.sys.oplus.ota_ver_display", "ro.build.version.oplusrom", "ro.build.version.oplusrom.confidential"};
        String[] strArr4 = {"ro.vivo.product.version", "ro.vivo.default.version", "ro.vivo.build.version.incremental", "ro.vivo.product.version.incremental", "ro.vivo.build.version", "ro.vivo.system.product.version", "ro.build.software.version"};
        String[] strArr5 = {"msc.config.magic.version", "ro.build.version.magic"};
        String[] strArr6 = {"ro.product.anco.devicetype", "ro.sys.anco.product.software.version", "ro.product.os.dist.anco.apiversion", "ro.product.os.dist.anco.releasetype"};
        String[] strArr7 = {"ro.honor.build.display.id", "persist.sys.hiview.base_version", "ro.comp.hl.product_base_version", "ro.build.display.id"};
        String[] strArr8 = {"ro.huawei.build.display.id", "ro.comp.hl.product_base_version", "persist.sys.hiview.base_version", "hw_sc.build.platform.version"};
        ᲇᛲᛲᛳ = strArr8;
        String[] strArr9 = {"ro.build.ohos.devicetype", "persist.sys.ohos.osd.cloud.switch"};
        if (ᲁᛲᲇᛳ.ᛵᲇᛴᲇ(new String[]{"ro.mi.os.version.name", "ro.mi.os.version.code", "ro.mi.os.version.incremental"})) {
            ᛸᛳᛱᛷ = -1248529104;
            ᲀᛵᛵᲁ = "HyperOS";
            ᛷᲈᛸᲀ = ᲇᛲᛲᛳ("ro.mi.os.version.incremental");
        } else if (ᲁᛲᲇᛳ.ᛵᲇᛴᲇ(strArr2)) {
            ᛸᛳᛱᛷ = 2366768;
            ᲀᛵᛵᲁ = "MIUI";
            ᛷᲈᛸᲀ = ᲇᛲᛲᛳ("ro.build.version.incremental");
        }
        String str = ᲀᛵᛵᲁ;
        if (str == null) {
            String str2 = ᲁᛲᲇᛳ.ᲁᛱᲇᛳ("ro.build.version.realmeui");
            if (TextUtils.isEmpty(str2)) {
                if (TextUtils.isEmpty(ᲁᛲᲇᛳ.ᲁᛱᲇᛳ("ro.build.version.oplusrom"))) {
                    String str3 = ᲁᛲᲇᛳ.ᲁᛱᲇᛳ("ro.build.version.opporom");
                    if (!TextUtils.isEmpty(str3)) {
                        ᛸᛳᛱᛷ = -1680767897;
                        ᲀᛵᛵᲁ = "ColorOS";
                        ᛷᲈᛸᲀ = ᛸᛲᛵᲁ(str3);
                    }
                } else {
                    ᛸᛳᛱᛷ = -1680767897;
                    ᲀᛵᛵᲁ = "ColorOS";
                    ᛷᲈᛸᲀ = ᲇᛲᛲᛳ(strArr3);
                }
                str = "ColorOS";
            } else {
                ᛸᛳᛱᛷ = -859411254;
                str = "realmeUI";
                ᲀᛵᛵᲁ = "realmeUI";
                ᛷᲈᛸᲀ = ᛸᛲᛵᲁ(str2);
            }
        }
        if (str == null) {
            String str4 = ᲁᛲᲇᛳ.ᲁᛱᲇᛳ("ro.vivo.os.build.display.id");
            if (!TextUtils.isEmpty(str4)) {
                if (str4.toLowerCase().contains("origin")) {
                    ᛸᛳᛱᛷ = 1443687338;
                    str = "OriginOS";
                    ᲀᛵᛵᲁ = "OriginOS";
                    ᛷᲈᛸᲀ = ᲇᛲᛲᛳ(strArr4);
                } else if (str4.toLowerCase().contains("funtouch")) {
                    ᛸᛳᛱᛷ = -294058204;
                    str = "FuntouchOS";
                    ᲀᛵᛵᲁ = "FuntouchOS";
                    ᛷᲈᛸᲀ = ᲇᛲᛲᛳ("ro.vivo.os.build.display.id");
                }
            }
        }
        if (str == null && ᲁᛲᲇᛳ.ᛵᲇᛴᲇ(strArr5)) {
            ᛸᛳᛱᛷ = -1801284559;
            str = "MagicOS";
            ᲀᛵᛵᲁ = "MagicOS";
            ᛷᲈᛸᲀ = ᲇᛲᛲᛳ(strArr7);
        }
        if (str == null && ᲁᛲᲇᛳ.ᛵᲇᛴᲇ(strArr6)) {
            ᛸᛳᛱᛷ = -182666708;
            str = "HarmonyOS NEXT AndroidCompatible";
            ᲀᛵᛵᲁ = "HarmonyOS NEXT AndroidCompatible";
            ᛷᲈᛸᲀ = ᲇᛲᛲᛳ("ro.sys.anco.product.software.version");
        }
        if (str == null && ᲁᛲᲇᛳ.ᛵᲇᛴᲇ(strArr9)) {
            ᛸᛳᛱᛷ = 1583864138;
            ᲀᛵᛵᲁ = "HarmonyOS";
            ᛷᲈᛸᲀ = ᲇᛲᛲᛳ(strArr8);
            str = "HarmonyOS";
        }
        if (str == null) {
            String str5 = ᲁᛲᲇᛳ.ᲁᛱᲇᛳ("ro.build.version.emui");
            if (!TextUtils.isEmpty(str5) && str5.toLowerCase().contains("emotionui")) {
                ᛸᛳᛱᛷ = 2132284;
                str = "EMUI";
                ᲀᛵᛵᲁ = "EMUI";
                ᛷᲈᛸᲀ = ᛸᛲᛵᲁ(str5);
            }
        }
        if (str == null) {
            String str6 = ᲁᛲᲇᛳ.ᲁᛱᲇᛳ("ro.build.version.oneui");
            if (!TextUtils.isEmpty(str6)) {
                ᛸᛳᛱᛷ = 76334938;
                ᲀᛵᛵᲁ = "OneUI";
                if (str6.matches("\\d+")) {
                    try {
                        ᛷᲈᛸᲀ = ᲇᛸᛵᛶ(Integer.parseInt(str6));
                    } catch (Exception unused) {
                    }
                } else if (str6.matches("\\d+(?:\\.\\d+)+")) {
                    ᛷᲈᛸᲀ = str6;
                }
            }
            if (ᲀᛵᛵᲁ == null || TextUtils.isEmpty(ᛷᲈᛸᲀ)) {
                try {
                    Field declaredField = Build.VERSION.class.getDeclaredField("SEM_PLATFORM_INT");
                    declaredField.setAccessible(true);
                    int i2 = declaredField.getInt(null);
                    ᛸᛳᛱᛷ = 76334938;
                    ᲀᛵᛵᲁ = "OneUI";
                    if (i2 >= 90000) {
                        ᛷᲈᛸᲀ = ᲇᛸᛵᛶ(i2 - 90000);
                    }
                } catch (Exception unused2) {
                }
            }
        }
        String str7 = ᲀᛵᛵᲁ;
        if (str7 == null) {
            String str8 = ᲁᛲᲇᛳ.ᲁᛱᲇᛳ("ro.oxygen.version");
            if (!TextUtils.isEmpty(str8)) {
                ᛸᛳᛱᛷ = -1363277916;
                str7 = "OxygenOS";
                ᲀᛵᛵᲁ = "OxygenOS";
                ᛷᲈᛸᲀ = ᛸᛲᛵᲁ(str8);
            }
        }
        if (str7 == null) {
            String str9 = ᲁᛲᲇᛳ.ᲁᛱᲇᛳ("ro.rom.version");
            if (!TextUtils.isEmpty(str9)) {
                ᛸᛳᛱᛷ = 2195534;
                str7 = "H2OS";
                ᲀᛵᛵᲁ = "H2OS";
                ᛷᲈᛸᲀ = ᛸᛲᛵᲁ(str9);
            }
        }
        if (str7 == null && ᲁᛲᲇᛳ.ᛵᲇᛴᲇ(ᛸᛲᛵᲁ)) {
            ᛸᛳᛱᛷ = 67983659;
            str7 = "Flyme";
            ᲀᛵᛵᲁ = "Flyme";
            ᛷᲈᛸᲀ = ᲇᛲᛲᛳ("ro.build.display.id");
        }
        String str10 = "RedMagicOS";
        if (str7 == null && !TextUtils.isEmpty(ᲁᛲᲇᛳ.ᲁᛱᲇᛳ("ro.build.MiFavor_version"))) {
            String str11 = ᲁᛲᲇᛳ.ᲁᛱᲇᛳ("ro.build.display.id");
            if (!TextUtils.isEmpty(str11)) {
                String lowerCase = str11.toLowerCase();
                if (lowerCase.contains("nebulaaios")) {
                    ᛸᛳᛱᛷ = -1668450325;
                    str7 = "NebulaAIOS";
                    ᲀᛵᛵᲁ = "NebulaAIOS";
                    ᛷᲈᛸᲀ = ᛸᛲᛵᲁ(str11);
                } else if (lowerCase.contains("redmagicos")) {
                    ᛸᛳᛱᛷ = -417455456;
                    ᲀᛵᛵᲁ = "RedMagicOS";
                    ᛷᲈᛸᲀ = ᛸᛲᛵᲁ(str11);
                    str7 = "RedMagicOS";
                } else if (lowerCase.contains("myos")) {
                    ᛸᛳᛱᛷ = 2412720;
                    str7 = "MyOS";
                    ᲀᛵᛵᲁ = "MyOS";
                    ᛷᲈᛸᲀ = ᛸᛲᛵᲁ(str11);
                } else if (lowerCase.contains("zte")) {
                    ᛸᛳᛱᛷ = -203064298;
                    str7 = "MifavorUI";
                    ᲀᛵᛵᲁ = "MifavorUI";
                    ᛷᲈᛸᲀ = ᲇᛲᛲᛳ("ro.build.MiFavor_version");
                }
            }
        }
        if (str7 == null) {
            String str12 = ᲁᛲᲇᛳ.ᲁᛱᲇᛳ("ro.build.nubia.rom.name");
            if (TextUtils.isEmpty(str12) || !str12.toLowerCase().contains("nubiaui")) {
                str10 = str7;
            } else {
                ᛸᛳᛱᛷ = -2010470489;
                str7 = "nubiaUI";
                ᲀᛵᛵᲁ = "nubiaUI";
                ᛷᲈᛸᲀ = ᲇᛲᛲᛳ("ro.build.nubia.rom.code");
                String str13 = Build.VERSION.RELEASE;
                int i3 = -1;
                if (str13 == null || str13.isEmpty()) {
                    i = -1;
                } else {
                    String[] strArrSplit = str13.split("\\.");
                    if (strArrSplit.length != 0) {
                        try {
                            i = Integer.parseInt(strArrSplit[0]);
                        } catch (Exception unused3) {
                            i = -1;
                        }
                    } else {
                        i = -1;
                    }
                }
                String str14 = ᛷᲈᛸᲀ;
                if (str14 == null) {
                    str14 = "";
                }
                if (!str14.isEmpty()) {
                    String[] strArrSplit2 = str14.split("\\.");
                    if (strArrSplit2.length != 0) {
                        try {
                            i3 = Integer.parseInt(strArrSplit2[0]);
                        } catch (Exception unused4) {
                        }
                    }
                }
                if (i - i3 >= 5) {
                    ᛸᛳᛱᛷ = -417455456;
                    ᲀᛵᛵᲁ = "RedMagicOS";
                } else {
                    str10 = str7;
                }
            }
        } else {
            str10 = str7;
        }
        if (str10 == null) {
            String str15 = ᲁᛲᲇᛳ.ᲁᛱᲇᛳ("ro.config.lgsi.os.name");
            if (!TextUtils.isEmpty(str15) && str15.toLowerCase().contains("zuxos")) {
                ᛸᛳᛱᛷ = 85736225;
                str10 = "ZUXOS";
                ᲀᛵᛵᲁ = "ZUXOS";
                ᛷᲈᛸᲀ = ᲇᛲᛲᛳ(ᛲᛲᛸᲈ);
            } else if (ᲁᛲᲇᛳ.ᛵᲇᛴᲇ(ᲁᲈᲁᛶ)) {
                ᛸᛳᛱᛷ = 89198;
                str10 = "ZUI";
                ᲀᛵᛵᲁ = "ZUI";
                ᛷᲈᛸᲀ = ᲇᛲᛲᛳ("ro.com.zui.version");
            }
        }
        if (str10 == null && !TextUtils.isEmpty(ᲁᛲᲇᛳ.ᲁᛱᲇᛳ("ro.asus.rog"))) {
            ᛸᛳᛱᛷ = 78153150;
            str10 = "ROGUI";
            ᲀᛵᛵᲁ = "ROGUI";
            ᛷᲈᛸᲀ = ᲇᛲᛲᛳ("ro.build.version.incremental");
        }
        if (str10 == null && ᲁᛲᲇᛳ.ᛵᲇᛴᲇ(ᲇᛸᛵᛶ)) {
            ᛸᛳᛱᛷ = 1805724132;
            str10 = "SmartisanOS";
            ᲀᛵᛵᲁ = "SmartisanOS";
            ᛷᲈᛸᲀ = ᲇᛲᛲᛳ("ro.smartisan.version");
        }
        if (str10 == null && ᲁᛲᲇᛳ.ᛵᲇᛴᲇ(ᛴᛱᛲᛵ)) {
            ᛸᛳᛱᛷ = 69017;
            str10 = "EUI";
            ᲀᛵᛵᲁ = "EUI";
            ᛷᲈᛸᲀ = ᲇᛲᛲᛳ("ro.letv.release.version");
        }
        if (str10 == null) {
            String str16 = ᲁᛲᲇᛳ.ᲁᛱᲇᛳ("ro.build.uiversion");
            if (!TextUtils.isEmpty(str16) && str16.toLowerCase().contains("360ui")) {
                ᛸᛳᛱᛷ = 48757121;
                str10 = "360UI";
                ᲀᛵᛵᲁ = "360UI";
                ᛷᲈᛸᲀ = ᛸᛲᛵᲁ(str16);
            }
        }
        if (str10 == null) {
            try {
                Class<?> cls = Class.forName("com.huawei.system.BuildEx");
                Method method = cls.getMethod("getOsBrand", null);
                method.setAccessible(true);
                Object objInvoke = method.invoke(cls, null);
                if (objInvoke != null && String.valueOf(objInvoke).toLowerCase().contains("harmony")) {
                    ᛸᛳᛱᛷ = 1583864138;
                    ᲀᛵᛵᲁ = "HarmonyOS";
                    ᛷᲈᛸᲀ = ᲇᛲᛲᛳ(ᲇᛲᛲᛳ);
                }
            } catch (Exception unused5) {
            }
        }
        if (ᲀᛵᛵᲁ == null) {
            ᲀᛵᛵᲁ = "";
        }
        if (ᛷᲈᛸᲀ == null) {
            ᛷᲈᛸᲀ = "";
        }
    }

    public static boolean ᛲᛲᛸᲈ() {
        if (ᛸᛳᛱᛷ == 2366768) {
            String[] strArr = new String[3];
            for (int i = 0; i < 3; i++) {
                strArr[i] = ᲁᛲᲇᛳ.ᲁᛱᲇᛳ(ᲈᛵᲇᛶ[i]);
            }
            for (int i2 = 0; i2 < 3; i2++) {
                if (strArr[i2].equalsIgnoreCase("cn")) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean ᛴᛱᛲᛵ() {
        if (ᛸᛳᛱᛷ == -1248529104) {
            String[] strArr = new String[3];
            for (int i = 0; i < 3; i++) {
                strArr[i] = ᲁᛲᲇᛳ.ᲁᛱᲇᛳ(ᛶᛴᛵᲁ[i]);
            }
            for (int i2 = 0; i2 < 3; i2++) {
                if (strArr[i2].equalsIgnoreCase("cn")) {
                    return true;
                }
            }
        }
        return false;
    }

    public static int ᛶᛴᛵᲁ(String str) {
        String strGroup;
        Matcher matcher = Pattern.compile("(\\d+)").matcher(str);
        if (!matcher.find() || matcher.groupCount() <= 0 || (strGroup = matcher.group(1)) == null) {
            return 0;
        }
        try {
            return Integer.parseInt(strGroup);
        } catch (Exception unused) {
            return 0;
        }
    }

    public static String ᛸᛲᛵᲁ(String str) {
        String str2 = ᲈᛵᲇᛶ(str);
        if (!TextUtils.isEmpty(str2)) {
            return str2;
        }
        int i = ᛶᛴᛵᲁ(str);
        if (i <= 0) {
            return "";
        }
        return i + ".0";
    }

    public static boolean ᲁᲈᲁᛶ() {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return Boolean.parseBoolean(String.valueOf(cls.getMethod("getBoolean", String.class, Boolean.TYPE).invoke(cls, "persist.sys.miui_optimization", Boolean.valueOf(!"1".equals(String.valueOf(cls.getMethod("get", String.class, String.class).invoke(cls, "ro.miui.cts", "")))))));
        } catch (Exception unused) {
            return true;
        }
    }

    public static String ᲇᛲᛲᛳ(String... strArr) {
        for (String str : strArr) {
            String str2 = ᲈᛵᲇᛶ(ᲁᛲᲇᛳ.ᲁᛱᲇᛳ(str));
            if (!TextUtils.isEmpty(str2)) {
                return str2;
            }
        }
        for (String str3 : strArr) {
            int i = ᛶᛴᛵᲁ(ᲁᛲᲇᛳ.ᲁᛱᲇᛳ(str3));
            if (i > 0) {
                return i + ".0";
            }
        }
        return "";
    }

    public static String ᲇᛸᛵᛶ(int i) {
        int i2 = i / 10000;
        int i3 = i % 10000;
        int i4 = i % 100;
        if (i4 <= 0) {
            return i2 + "." + (i3 / 100);
        }
        return i2 + "." + (i3 / 100) + "." + i4;
    }

    public static String ᲈᛵᲇᛶ(String str) {
        String strGroup;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        Matcher matcher = Pattern.compile("(\\d+(?:\\.\\d+)+)").matcher(str);
        return (!matcher.find() || matcher.groupCount() <= 0 || (strGroup = matcher.group(1)) == null) ? "" : strGroup;
    }
}
