package yyds;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛲᛶ {
    public boolean ᛶᛴᛵᲁ = true;
    public Serializable ᛸᛲᛵᲁ;
    public Object ᲇᛲᛲᛳ;
    public boolean ᲈᛵᲇᛶ;

    public final ᛵᛱᲈᛶ ᛶᛴᛵᲁ() {
        return new ᛵᛱᲈᛶ(this.ᛶᛴᛵᲁ, this.ᲈᛵᲇᛶ, (String[]) this.ᲇᛲᛲᛳ, (String[]) this.ᛸᛲᛵᲁ);
    }

    /* JADX WARN: Type inference failed for: r7v7, types: [java.io.Serializable, java.lang.String[]] */
    public final void ᲇᛲᛲᛳ(ᲈᲀᲀᲇ... r7) {
        if (!this.ᛶᛴᛵᲁ) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("no TLS versions for cleartext connections");
            return;
        }
        ArrayList arrayList = new ArrayList(r7.length);
        for (ᲈᲀᲀᲇ r0 : r7) {
            arrayList.add(r0.ᛴᛱᛲᛵ);
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        if (!this.ᛶᛴᛵᲁ) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("no TLS versions for cleartext connections");
        } else if (strArr2.length != 0) {
            this.ᛸᛲᛵᲁ = (String[]) Arrays.copyOf(strArr2, strArr2.length);
        } else {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("At least one TLS version is required");
        }
    }

    public final void ᲈᛵᲇᛶ(ᛱᛴᲇᛲ... r7) {
        if (!this.ᛶᛴᛵᲁ) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("no cipher suites for cleartext connections");
            return;
        }
        ArrayList arrayList = new ArrayList(r7.length);
        for (ᛱᛴᲇᛲ r0 : r7) {
            arrayList.add(r0.ᛶᛴᛵᲁ);
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        if (!this.ᛶᛴᛵᲁ) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("no cipher suites for cleartext connections");
        } else if (strArr2.length != 0) {
            this.ᲇᛲᛲᛳ = (String[]) Arrays.copyOf(strArr2, strArr2.length);
        } else {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("At least one cipher suite is required");
        }
    }
}
