package yyds;

import android.net.Uri;
import android.text.TextUtils;
import java.net.URL;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᲈᛷᲇ implements ᲀᛱᲀᲀ {
    public volatile byte[] ᛲᛲᛸᲈ;
    public URL ᛴᛱᛲᛵ;
    public final String ᛸᛲᛵᲁ;
    public int ᲁᲈᲁᛶ;
    public final URL ᲇᛲᛲᛳ;
    public String ᲇᛸᛵᛶ;
    public final ᲁᛷᛳᛷ ᲈᛵᲇᛶ;

    public ᲀᲈᛷᲇ(String str) {
        ᲁᛷᛳᛷ r0 = ᲁᛷᛷᛶ.ᛶᛴᛵᲁ;
        this.ᲇᛲᛲᛳ = null;
        if (TextUtils.isEmpty(str)) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Must not be null or empty");
            throw null;
        }
        this.ᛸᛲᛵᲁ = str;
        ᲀᛵᛴᛶ.ᲀᛵᛵᲁ(r0, "Argument must not be null");
        this.ᲈᛵᲇᛶ = r0;
    }

    @Override // yyds.ᲀᛱᲀᲀ
    public final boolean equals(Object obj) {
        if (!(obj instanceof ᲀᲈᛷᲇ)) {
            return false;
        }
        ᲀᲈᛷᲇ r3 = (ᲀᲈᛷᲇ) obj;
        return ᲇᛲᛲᛳ().equals(r3.ᲇᛲᛲᛳ()) && this.ᲈᛵᲇᛶ.equals(r3.ᲈᛵᲇᛶ);
    }

    @Override // yyds.ᲀᛱᲀᲀ
    public final int hashCode() {
        int i = this.ᲁᲈᲁᛶ;
        if (i != 0) {
            return i;
        }
        int iHashCode = ᲇᛲᛲᛳ().hashCode();
        this.ᲁᲈᲁᛶ = iHashCode;
        int iHashCode2 = this.ᲈᛵᲇᛶ.ᲈᛵᲇᛶ.hashCode() + (iHashCode * 31);
        this.ᲁᲈᲁᛶ = iHashCode2;
        return iHashCode2;
    }

    public final String toString() {
        return ᲇᛲᛲᛳ();
    }

    public final URL ᛸᛲᛵᲁ() {
        URL url = this.ᛴᛱᛲᛵ;
        if (url == null) {
            if (TextUtils.isEmpty(this.ᲇᛸᛵᛶ)) {
                String string = this.ᛸᛲᛵᲁ;
                if (TextUtils.isEmpty(string)) {
                    URL url2 = this.ᲇᛲᛲᛳ;
                    ᲀᛵᛴᛶ.ᲀᛵᛵᲁ(url2, "Argument must not be null");
                    string = url2.toString();
                }
                this.ᲇᛸᛵᛶ = Uri.encode(string, "@#&=*+-_.,:!?()/~'%;$[]");
            }
            url = new URL(this.ᲇᛸᛵᛶ);
            this.ᛴᛱᛲᛵ = url;
        }
        return url;
    }

    public final String ᲇᛲᛲᛳ() {
        String str = this.ᛸᛲᛵᲁ;
        if (str != null) {
            return str;
        }
        URL url = this.ᲇᛲᛲᛳ;
        ᲀᛵᛴᛶ.ᲀᛵᛵᲁ(url, "Argument must not be null");
        return url.toString();
    }

    @Override // yyds.ᲀᛱᲀᲀ
    public final void ᲈᛵᲇᛶ(MessageDigest messageDigest) {
        if (this.ᛲᛲᛸᲈ == null) {
            this.ᛲᛲᛸᲈ = ᲇᛲᛲᛳ().getBytes(ᲀᛱᲀᲀ.ᛶᛴᛵᲁ);
        }
        messageDigest.update(this.ᛲᛲᛸᲈ);
    }

    public ᲀᲈᛷᲇ(URL url) {
        ᲁᛷᛳᛷ r0 = ᲁᛷᛷᛶ.ᛶᛴᛵᲁ;
        ᲀᛵᛴᛶ.ᲀᛵᛵᲁ(url, "Argument must not be null");
        this.ᲇᛲᛲᛳ = url;
        this.ᛸᛲᛵᲁ = null;
        ᲀᛵᛴᛶ.ᲀᛵᛵᲁ(r0, "Argument must not be null");
        this.ᲈᛵᲇᛶ = r0;
    }
}
