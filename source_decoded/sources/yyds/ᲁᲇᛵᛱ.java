package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᲇᛵᛱ {
    public static final ᲁᲇᛵᛱ ᛶᛴᛵᲁ = new ᲁᲇᛵᛱ();

    public static String ᛶᛴᛵᲁ(String str) {
        String str2 = ᲈᛵᲇᛶ(str);
        int iHashCode = str2.hashCode();
        if (iHashCode == 66095142) {
            return str2.equals("EMOJI") ? "仅表情" : "仅文本";
        }
        if (iHashCode != 69775675) {
            return (iHashCode == 73372635 && str2.equals("MIXED")) ? "文本 / 表情 / 图片（随机）" : "仅文本";
        }
        return str2.equals("IMAGE") ? "仅图片" : "仅文本";
    }

    public static String ᲈᛵᲇᛶ(String str) {
        if (str == null) {
            return "TEXT";
        }
        int iHashCode = str.hashCode();
        if (iHashCode == 66095142) {
            return str.equals("EMOJI") ? "EMOJI" : "TEXT";
        }
        if (iHashCode != 69775675) {
            return (iHashCode == 73372635 && str.equals("MIXED")) ? "MIXED" : "TEXT";
        }
        return str.equals("IMAGE") ? "IMAGE" : "TEXT";
    }
}
