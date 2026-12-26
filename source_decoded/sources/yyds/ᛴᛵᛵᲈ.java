package yyds;

import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛵᛵᲈ implements HostnameVerifier {
    public static final ᛴᛵᛵᲈ ᛶᛴᛵᲁ = new ᛴᛵᛵᲈ();

    public static List ᛶᛴᛵᲁ(X509Certificate x509Certificate, int i) {
        Object obj;
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames != null) {
                ArrayList arrayList = new ArrayList();
                for (List<?> list : subjectAlternativeNames) {
                    if (list != null && list.size() >= 2 && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(list.get(0), Integer.valueOf(i)) && (obj = list.get(1)) != null) {
                        arrayList.add((String) obj);
                    }
                }
                return arrayList;
            }
        } catch (CertificateParsingException unused) {
        }
        return ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x00fa  */
    public static boolean ᲇᛲᛲᛳ(String str, X509Certificate x509Certificate) {
        boolean zEquals;
        int length;
        if (ᛸᛶᲈᛳ.ᛶᛴᛵᲁ.ᲇᛲᛲᛳ(str)) {
            String str2 = ᛸᛶᲈᛳ.ᲈᛵᲇᛶ(str);
            if (str2 != null) {
                List list = ᛶᛴᛵᲁ(x509Certificate, 7);
                if (!list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (str2.equals(ᛸᛶᲈᛳ.ᲈᛵᲇᛶ((String) it.next()))) {
                            return true;
                        }
                    }
                }
            }
            return false;
        }
        if (ᲈᛵᲇᛶ(str)) {
            str = str.toLowerCase(Locale.US);
        }
        List<String> list2 = ᛶᛴᛵᲁ(x509Certificate, 2);
        if (!list2.isEmpty()) {
            for (String lowerCase : list2) {
                if (str.length() == 0 || ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(str, ".", false) || ᲇᛱᛴᛱ.ᲁᛱᲀᲈ(str, "..", false) || lowerCase == null || lowerCase.length() == 0 || ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(lowerCase, ".", false) || ᲇᛱᛴᛱ.ᲁᛱᲀᲈ(lowerCase, "..", false)) {
                    zEquals = false;
                } else {
                    String strConcat = !ᲇᛱᛴᛱ.ᲁᛱᲀᲈ(str, ".", false) ? str.concat(".") : str;
                    if (!ᲇᛱᛴᛱ.ᲁᛱᲀᲈ(lowerCase, ".", false)) {
                        lowerCase = lowerCase.concat(".");
                    }
                    if (ᲈᛵᲇᛶ(lowerCase)) {
                        lowerCase = lowerCase.toLowerCase(Locale.US);
                    }
                    if (!ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(lowerCase, "*", false)) {
                        zEquals = strConcat.equals(lowerCase);
                    } else if (!ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(lowerCase, "*.", false) || ᛷᛶᲈᛳ.ᛷᲀᛸᛶ(lowerCase, '*', 1, 4) != -1 || strConcat.length() < lowerCase.length() || "*.".equals(lowerCase)) {
                        zEquals = false;
                    } else {
                        String strSubstring = lowerCase.substring(1);
                        if (!ᲇᛱᛴᛱ.ᲁᛱᲀᲈ(strConcat, strSubstring, false) || ((length = strConcat.length() - strSubstring.length()) > 0 && ᛷᛶᲈᛳ.ᲀᛷᛲᲈ(strConcat, '.', length - 1, 4) != -1)) {
                            zEquals = false;
                        } else {
                            zEquals = true;
                        }
                    }
                }
                if (zEquals) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean ᲈᛵᲇᛶ(String str) {
        long j;
        int length = str.length();
        int length2 = str.length();
        if (length2 < 0) {
            ᛱᛶᲁᛸ.ᛲᛲᛸᲈ(ᲁᛴᛸᛱ.ᲁᛱᲇᛳ("endIndex < beginIndex: ", length2, " < 0"));
            return false;
        }
        if (length2 > str.length()) {
            StringBuilder sb = ᲁᛴᛸᛱ.ᛵᛷᛶ("endIndex > string.length: ", length2, " > ");
            sb.append(str.length());
            throw new IllegalArgumentException(sb.toString().toString());
        }
        long j2 = 0;
        int i = 0;
        while (i < length2) {
            char cCharAt = str.charAt(i);
            if (cCharAt < 128) {
                j2++;
            } else {
                if (cCharAt < 2048) {
                    j = 2;
                } else if (cCharAt < 55296 || cCharAt > 57343) {
                    j = 3;
                } else {
                    int i2 = i + 1;
                    char cCharAt2 = i2 < length2 ? str.charAt(i2) : (char) 0;
                    if (cCharAt > 56319 || cCharAt2 < 56320 || cCharAt2 > 57343) {
                        j2++;
                        i = i2;
                    } else {
                        j2 += 4;
                        i += 2;
                    }
                }
                j2 += j;
            }
            i++;
        }
        return length == ((int) j2);
    }

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(String str, SSLSession sSLSession) {
        if (ᲈᛵᲇᛶ(str)) {
            try {
                return ᲇᛲᛲᛳ(str, (X509Certificate) sSLSession.getPeerCertificates()[0]);
            } catch (SSLException unused) {
            }
        }
        return false;
    }
}
