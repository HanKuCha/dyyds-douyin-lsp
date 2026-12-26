package yyds;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛳᛱᲈ {
    public final String ᛲᛲᛸᲈ;
    public final ArrayList ᛴᛱᛲᛵ;
    public final String ᛶᛴᛵᲁ;
    public final String ᛸᛲᛵᲁ;
    public final String ᲁᲈᲁᛶ;
    public final String ᲇᛲᛲᛳ;
    public final int ᲇᛸᛵᛶ;
    public final String ᲈᛵᲇᛶ;

    public ᲀᛳᛱᲈ(String str, String str2, String str3, String str4, int i, ArrayList arrayList, String str5, String str6) {
        this.ᛶᛴᛵᲁ = str;
        this.ᲈᛵᲇᛶ = str2;
        this.ᲇᛲᛲᛳ = str3;
        this.ᛸᛲᛵᲁ = str4;
        this.ᲇᛸᛵᛶ = i;
        this.ᛴᛱᛲᛵ = arrayList;
        this.ᛲᛲᛸᲈ = str5;
        this.ᲁᲈᲁᛶ = str6;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ᲀᛳᛱᲈ) && ((ᲀᛳᛱᲈ) obj).ᲁᲈᲁᛶ.equals(this.ᲁᲈᲁᛶ);
    }

    public final int hashCode() {
        return this.ᲁᲈᲁᛶ.hashCode();
    }

    public final String toString() {
        return this.ᲁᲈᲁᛶ;
    }

    public final URI ᛲᛲᛸᲈ() {
        ᲁᛳᲇ r9 = ᛴᛱᛲᛵ();
        ArrayList arrayList = (ArrayList) r9.ᲁᲈᲁᛶ;
        String str = (String) r9.ᛴᛱᛲᛵ;
        r9.ᛴᛱᛲᛵ = str != null ? Pattern.compile("[\"<>^`{|}]").matcher(str).replaceAll("") : null;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            arrayList.set(i, ᛳᛴᛱᛸ.ᲇᛸᛵᛶ((String) arrayList.get(i), 0, 0, "[]", 99));
        }
        ArrayList arrayList2 = (ArrayList) r9.ᛸᛳᛱᛷ;
        if (arrayList2 != null) {
            int size2 = arrayList2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                String str2 = (String) arrayList2.get(i2);
                arrayList2.set(i2, str2 != null ? ᛳᛴᛱᛸ.ᲇᛸᛵᛶ(str2, 0, 0, "\\^`{|}", 67) : null);
            }
        }
        String str3 = (String) r9.ᛲᛲᛸᲈ;
        r9.ᛲᛲᛸᲈ = str3 != null ? ᛳᛴᛱᛸ.ᲇᛸᛵᛶ(str3, 0, 0, " \"#<>\\^`{|}", 35) : null;
        String string = r9.toString();
        try {
            return new URI(string);
        } catch (URISyntaxException e) {
            try {
                return URI.create(Pattern.compile("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]").matcher(string).replaceAll(""));
            } catch (Exception unused) {
                throw new RuntimeException(e);
            }
        }
    }

    public final ᲁᛳᲇ ᛴᛱᛲᛵ() {
        int i;
        ᲁᛳᲇ r0 = new ᲁᛳᲇ();
        ArrayList arrayList = (ArrayList) r0.ᲁᲈᲁᛶ;
        String str = this.ᛶᛴᛵᲁ;
        r0.ᲇᛲᛲᛳ = str;
        r0.ᛸᛲᛵᲁ = ᲇᛸᛵᛶ();
        r0.ᲇᛸᛵᛶ = ᛶᛴᛵᲁ();
        r0.ᛴᛱᛲᛵ = this.ᛸᛲᛵᲁ;
        if (str.equals("http")) {
            i = 80;
        } else {
            i = str.equals("https") ? 443 : -1;
        }
        int i2 = this.ᲇᛸᛵᛶ;
        r0.ᲈᛵᲇᛶ = i2 != i ? i2 : -1;
        arrayList.clear();
        arrayList.addAll(ᲇᛲᛲᛳ());
        String str2 = ᛸᛲᛵᲁ();
        String strSubstring = null;
        r0.ᛸᛳᛱᛷ = str2 != null ? ᲁᛳᲇ.ᲁᲈᲁᛶ(ᛳᛴᛱᛸ.ᲇᛸᛵᛶ(str2, 0, 0, " \"'<>#", 83)) : null;
        if (this.ᛲᛲᛸᲈ != null) {
            String str3 = this.ᲁᲈᲁᛶ;
            strSubstring = str3.substring(ᛷᛶᲈᛳ.ᛷᲀᛸᛶ(str3, '#', 0, 6) + 1);
        }
        r0.ᛲᛲᛸᲈ = strSubstring;
        return r0;
    }

    public final String ᛶᛴᛵᲁ() {
        if (this.ᲇᛲᛲᛳ.length() == 0) {
            return "";
        }
        int length = this.ᛶᛴᛵᲁ.length() + 3;
        String str = this.ᲁᲈᲁᛶ;
        return str.substring(ᛷᛶᲈᛳ.ᛷᲀᛸᛶ(str, ':', length, 4) + 1, ᛷᛶᲈᛳ.ᛷᲀᛸᛶ(str, '@', 0, 6));
    }

    public final String ᛸᛲᛵᲁ() {
        if (this.ᛴᛱᛲᛵ == null) {
            return null;
        }
        String str = this.ᲁᲈᲁᛶ;
        int i = ᛷᛶᲈᛳ.ᛷᲀᛸᛶ(str, '?', 0, 6) + 1;
        return str.substring(i, ᛷᲇᛱᛳ.ᛸᛲᛵᲁ(str, '#', i, str.length()));
    }

    public final ArrayList ᲇᛲᛲᛳ() {
        int length = this.ᛶᛴᛵᲁ.length() + 3;
        String str = this.ᲁᲈᲁᛶ;
        int i = ᛷᛶᲈᛳ.ᛷᲀᛸᛶ(str, '/', length, 4);
        int i2 = ᛷᲇᛱᛳ.ᲇᛲᛲᛳ(i, str.length(), str, "?#");
        ArrayList arrayList = new ArrayList();
        while (i < i2) {
            int i3 = i + 1;
            int i4 = ᛷᲇᛱᛳ.ᛸᛲᛵᲁ(str, '/', i3, i2);
            arrayList.add(str.substring(i3, i4));
            i = i4;
        }
        return arrayList;
    }

    public final String ᲇᛸᛵᛶ() {
        if (this.ᲈᛵᲇᛶ.length() == 0) {
            return "";
        }
        int length = this.ᛶᛴᛵᲁ.length() + 3;
        String str = this.ᲁᲈᲁᛶ;
        return str.substring(length, ᛷᲇᛱᛳ.ᲇᛲᛲᛳ(length, str.length(), str, ":@"));
    }

    public final String ᲈᛵᲇᛶ() {
        int length = this.ᛶᛴᛵᲁ.length() + 3;
        String str = this.ᲁᲈᲁᛶ;
        int i = ᛷᛶᲈᛳ.ᛷᲀᛸᛶ(str, '/', length, 4);
        return str.substring(i, ᛷᲇᛱᛳ.ᲇᛲᛲᛳ(i, str.length(), str, "?#"));
    }
}
