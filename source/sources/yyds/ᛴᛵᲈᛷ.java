package yyds;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.inputmethodservice.InputMethodService;
import android.os.Build;
import android.text.Editable;
import android.view.View;
import android.view.ViewParent;
import android.widget.EditText;
import android.widget.TextView;
import com.android.app.CustomRecyclerView;
import java.io.EOFException;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public abstract class ᛴᛵᲈᛷ {
    public static final Object[] ᛶᛴᛵᲁ = new Object[0];
    public static final ᲇᛵᛲᛴ ᲈᛵᲇᛶ = new ᲇᛵᛲᛴ(1);
    public static final ᲇᛵᛲᛴ ᲇᛲᛲᛳ = new ᲇᛵᛲᛴ(2);
    public static final StackTraceElement[] ᛸᛲᛵᲁ = new StackTraceElement[0];
    public static final ᲁᛳᲀᛸ ᲇᛸᛵᛶ = new ᲁᛳᲀᛸ((byte) 20);

    public static ᛱᛷᲀᲇ ᛲᛲᛸᲈ(String str) {
        ᲀᲈᲈᛴ r0 = ᛱᛷᲀᲇ.ᲇᛲᛲᛳ.ᲈᛵᲇᛶ(0, str);
        if (r0 == null) {
            throw new IllegalArgumentException("No subtype found for: \"" + str + '\"');
        }
        String str2 = (String) ((ᛱᛳᛷᛱ) r0.ᛶᛴᛵᲁ()).get(1);
        Locale locale = Locale.ROOT;
        str2.toLowerCase(locale);
        ((String) ((ᛱᛳᛷᛱ) r0.ᛶᛴᛵᲁ()).get(2)).toLowerCase(locale);
        ArrayList arrayList = new ArrayList();
        int i = r0.ᲈᛵᲇᛶ().ᛲᛲᛸᲈ;
        while (true) {
            int i2 = i + 1;
            if (i2 >= str.length()) {
                return new ᛱᛷᲀᲇ((String[]) arrayList.toArray(new String[0]), str);
            }
            ᲀᲈᲈᛴ r5 = ᛱᛷᲀᲇ.ᛸᛲᛵᲁ.ᲈᛵᲇᛶ(i2, str);
            if (r5 == null) {
                throw new IllegalArgumentException(("Parameter is not formatted correctly: \"" + str.substring(i2) + "\" for: \"" + str + '\"').toString());
            }
            ᛲᛴᛸᛴ r1 = r5.ᲇᛲᛲᛳ;
            ᛶᲈᛵᲁ r7 = r1.ᲈᛵᲇᛶ(1);
            String str3 = r7 != null ? r7.ᛶᛴᛵᲁ : null;
            if (str3 == null) {
                i = r5.ᲈᛵᲇᛶ().ᛲᛲᛸᲈ;
            } else {
                ᛶᲈᛵᲁ r9 = r1.ᲈᛵᲇᛶ(2);
                String strSubstring = r9 != null ? r9.ᛶᛴᛵᲁ : null;
                if (strSubstring == null) {
                    strSubstring = r1.ᲈᛵᲇᛶ(3).ᛶᛴᛵᲁ;
                } else if (strSubstring.length() > 0 && ᛶᛸᛵᛶ.ᲁᛱᲇᛳ(strSubstring.charAt(0), '\'', false) && strSubstring.length() > 0 && ᛶᛸᛵᛶ.ᲁᛱᲇᛳ(strSubstring.charAt(ᛷᛶᲈᛳ.ᛶᛷᛷᛶ(strSubstring)), '\'', false) && strSubstring.length() > 2) {
                    strSubstring = strSubstring.substring(1, strSubstring.length() - 1);
                }
                arrayList.add(str3);
                arrayList.add(strSubstring);
                i = r5.ᲈᛵᲇᛶ().ᛲᛲᛸᲈ;
            }
        }
    }

    public static final ᲀᛷᲈᲁ ᛲᛴᲁᛷ(ᛳᲈᲀᛳ r0) {
        ᛴᛶᛴᲀ r1 = ((ᲁᛱᛵᲁ) r0).ᛴᛱᛲᛵ.ᛶᛲᲁᲀ;
        if (r1 != null) {
            return r1.ᲁᛵᲀᛵ;
        }
        throw ᲁᛸᛵᛴ.ᲁᛱᲇᛳ("Cannot obtain node coordinator. Is the Modifier.Node attached?");
    }

    public static final int ᛳᲈᲁᛲ(int i) {
        int i2 = 306783378 & i;
        int i3 = 613566756 & i;
        return (i & (-920350135)) | (i3 >> 1) | i2 | ((i2 << 1) & i3);
    }

    public static ᛶᛴᛵᛸ ᛴᛱᛲᛵ(SSLSession sSLSession) throws IOException {
        List list;
        String cipherSuite = sSLSession.getCipherSuite();
        if (cipherSuite == null) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("cipherSuite == null");
            return null;
        }
        if (cipherSuite.equals("TLS_NULL_WITH_NULL_NULL") || cipherSuite.equals("SSL_NULL_WITH_NULL_NULL")) {
            ᛶᲀᲁᛲ.ᲀᛵᛵᲁ("cipherSuite == ".concat(cipherSuite));
            return null;
        }
        ᛱᛴᲇᛲ r0 = ᛱᛴᲇᛲ.ᲈᛵᲇᛶ.ᛵᛷᛶ(cipherSuite);
        String protocol = sSLSession.getProtocol();
        if (protocol == null) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("tlsVersion == null");
            return null;
        }
        if ("NONE".equals(protocol)) {
            ᛶᲀᲁᛲ.ᲀᛵᛵᲁ("tlsVersion == NONE");
            return null;
        }
        ᲈᲀᲀᲇ r1 = ᲀᛷᛷᛱ.ᲁᛵᲀᛵ(protocol);
        try {
            list = ᲀᛶᛱᛵ.ᛷᲈᛸᲀ(sSLSession.getPeerCertificates());
        } catch (SSLPeerUnverifiedException unused) {
            list = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
        }
        return new ᛶᛴᛵᛸ(r1, r0, ᲀᛶᛱᛵ.ᛷᲈᛸᲀ(sSLSession.getLocalCertificates()), new ᛳᛷᲁᲇ(list, (byte) 0));
    }

    public static final void ᛵᛷᛶ(ᛶᲀᛳᛲ r17, ᛷᲈᛱᲈ r18, ᲇᲇᛱᛱ r19, ᲇᲇᛱᛱ r20, ᛶᲀᛳᛲ r21, LinkedHashSet linkedHashSet, ᛶᲀᛳᛲ r23, ᛳᲇᲁᛱ r24, TextView textView, CustomRecyclerView customRecyclerView, TextView textView2, EditText editText, TextView textView3, TextView textView4, boolean z) {
        ᛵᛳᛵᛶ r1 = (ᛵᛳᛵᛶ) r17.ᛴᛱᛲᛵ;
        if (r1 != null) {
            r1.ᲇᛲᛲᛳ(null);
        }
        ᛳᛶᲈᲇ r2 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
        r17.ᛴᛱᛲᛵ = ᛸᲁᲇᛱ.ᛵᛷᛶ(2, ᛷᲀᛸᛱ.ᛲᛲᛸᲈ, r18, new ᛳᛳᛵᛵ(r19, r20, z, r21, linkedHashSet, r23, r24, textView, customRecyclerView, textView2, editText, textView3, textView4, null));
    }

    public static final long ᛵᲇᛴᲇ(ᲀᛸᛱᲇ r6) {
        float f = r6.ᲇᛲᛲᛳ - r6.ᛶᛴᛵᲁ;
        float f2 = r6.ᛸᛲᛵᲁ - r6.ᲈᛵᲇᛶ;
        return (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [yyds.ᲀᛸᲁᛱ] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13, types: [yyds.ᲁᛱᛵᲁ] */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [yyds.ᲁᛱᛵᲁ] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [yyds.ᛵᲈᛴᛳ] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [yyds.ᛵᲈᛴᛳ] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v6 */
    public static final void ᛶᛱᛳᛸ(ᲁᛱᛵᲁ r9, Object obj, ᲀᛸᲁᛱ r11) {
        ᛶᛸᲁᛳ r0;
        if (!r9.ᛴᛱᛲᛵ.ᲁᛵᲀᛵ) {
            ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("visitAncestors called on an unattached node");
        }
        ᲁᛱᛵᲁ r1 = r9.ᛴᛱᛲᛵ.ᲀᛵᛵᲁ;
        ᲀᛷᲈᲁ r10 = ᛲᛴᲁᛷ(r9);
        while (r10 != null) {
            if ((((ᲁᛱᛵᲁ) r10.ᛶᲈᛸ.ᛷᲈᛸᲀ).ᛸᛳᛱᛷ & 262144) != 0) {
                while (r1 != null) {
                    if ((r1.ᲁᲈᲁᛶ & 262144) != 0) {
                        ?? r2 = r1;
                        ?? r4 = 0;
                        while (r2 != 0) {
                            if (r2 instanceof ᛵᛵᛵ) {
                                ᛵᛵᛵ r3 = (ᛵᛵᛵ) r2;
                                if (!(obj.equals(r3.ᛶᛲᲁᲀ()) ? ((Boolean) r11.ᲁᲈᲁᛶ(r3)).booleanValue() : true)) {
                                    return;
                                }
                            } else if ((r2.ᲁᲈᲁᛶ & 262144) != 0 && (r2 instanceof ᛵᛶᛴ)) {
                                ᲁᛱᛵᲁ r5 = ((ᛵᛶᛴ) r2).ᛵᲇᛴᲇ;
                                int i = 0;
                                r2 = r2;
                                r4 = r4;
                                while (r5 != null) {
                                    if ((r5.ᲁᲈᲁᛶ & 262144) != 0) {
                                        i++;
                                        r4 = r4;
                                        if (i == 1) {
                                            r2 = r5;
                                        } else {
                                            if (r4 == 0) {
                                                r4 = new ᛵᲈᛴᛳ(new ᲁᛱᛵᲁ[16]);
                                            }
                                            if (r2 != 0) {
                                                r4.ᲈᛵᲇᛶ(r2);
                                                r2 = 0;
                                            }
                                            r4.ᲈᛵᲇᛶ(r5);
                                        }
                                    }
                                    r5 = r5.ᛷᲈᛸᲀ;
                                    r2 = r2;
                                    r4 = r4;
                                }
                                if (i != 1) {
                                }
                            }
                            r2 = ᛷᲈᛸᲀ(r4);
                        }
                    }
                    r1 = r1.ᲀᛵᛵᲁ;
                }
            }
            r10 = r10.ᛸᛳᛶᲁ();
            r1 = (r10 == null || (r0 = r10.ᛶᲈᛸ) == null) ? null : (ᛸᲈᛸᛶ) r0.ᲀᛵᛵᲁ;
        }
    }

    public static final ᛴᛶᛴᲀ ᛶᛲᲁᲀ(ᛳᲈᲀᛳ r2, int i) {
        ᛴᛶᛴᲀ r0 = ((ᲁᛱᛵᲁ) r2).ᛴᛱᛲᛵ.ᛶᛲᲁᲀ;
        return (r0.ᛲᲈᛳᲀ() == r2 && ᛵᛵᲁᲇ.ᛴᛱᛲᛵ(i)) ? r0.ᲈᛶᛱᛳ : r0;
    }

    public static final long ᛶᛴᛵᲁ(int i) {
        long j = ((long) i) << 32;
        int i2 = ᛷᲀᛴᛴ.ᲇᲈᛱᛵ;
        return j;
    }

    public static final ᲁᛱᛵᲁ ᛷᲈᛸᲀ(ᛵᲈᛴᛳ r1) {
        int i;
        if (r1 == null || (i = r1.ᲁᲈᲁᛶ) == 0) {
            return null;
        }
        return (ᲁᛱᛵᲁ) r1.ᛷᲈᛸᲀ(i - 1);
    }

    public static final ᛵᛳᲁ ᛸᛲᛵᲁ(View view) {
        Context context = view.getContext();
        Context baseContext = context;
        while (true) {
            if (baseContext instanceof ContextWrapper) {
                if ((baseContext instanceof Activity) || (baseContext instanceof InputMethodService) || (baseContext instanceof Application)) {
                    break;
                }
                ContextWrapper contextWrapper = (ContextWrapper) baseContext;
                if (contextWrapper.getBaseContext() != null) {
                    baseContext = contextWrapper.getBaseContext();
                }
            }
            baseContext = null;
            break;
        }
        if (baseContext == null) {
            Configuration configuration = context.getResources().getConfiguration();
            ᲁᛸᛶᛵ r10 = ᛲᲈᛴᛵ.ᛶᛴᛵᲁ(context);
            long j = ᛱᛶᲀᲁ.ᲈᛵᲇᛶ(configuration.screenWidthDp, configuration.screenHeightDp);
            long j2 = r10.ᛵᛸᛵᛴ(j);
            return new ᛵᛳᲁ((((long) ((int) Float.intBitsToFloat((int) (j2 >> 32)))) << 32) | (((long) ((int) Float.intBitsToFloat((int) (j2 & 4294967295L)))) & 4294967295L), j);
        }
        ᛸᲁᲀᲁ.ᛶᛴᛵᲁ.getClass();
        ᲇᛴᛲᲈ r11 = ᲇᛴᛲᲈ.ᛶᛴᛵᲁ;
        ᲇᛴᛲᲈ r12 = ᲇᛴᛲᲈ.ᛶᛴᛵᲁ;
        ᛱᛵᛱᛸ r13 = (Build.VERSION.SDK_INT >= 34 ? ᲇᲇᲁᛷ.ᛴᛱᛲᛵ : ᛴᛳᛳᛵ.ᛸᛳᛶᲁ).ᛷᲈᛸᲀ((ContextWrapper) baseContext);
        long jWidth = (((long) r13.ᛶᛴᛵᲁ().width()) << 32) | (((long) r13.ᛶᛴᛵᲁ().height()) & 4294967295L);
        return new ᛵᛳᲁ(jWidth, ᛲᲈᛴᛵ.ᛶᛴᛵᲁ(baseContext).ᛸᛳᛶᲁ(ᛶᛱᛱᛸ.ᛸᛴᲈᛳ(jWidth)));
    }

    /* JADX WARN: Code duplicated, block: B:102:0x00fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:104:0x0062 A[EDGE_INSN: B:104:0x0062->B:20:0x0062 BREAK  A[LOOP:2: B:15:0x0047->B:18:0x0057], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:105:0x005c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:14:0x0042  */
    /* JADX WARN: Code duplicated, block: B:16:0x0049  */
    /* JADX WARN: Code duplicated, block: B:18:0x0057 A[LOOP:2: B:15:0x0047->B:18:0x0057, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:46:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:51:0x0100  */
    /* JADX WARN: Code duplicated, block: B:53:0x0108  */
    /* JADX WARN: Code duplicated, block: B:54:0x010c  */
    /* JADX WARN: Code duplicated, block: B:56:0x0114  */
    /* JADX WARN: Code duplicated, block: B:58:0x011b  */
    /* JADX WARN: Code duplicated, block: B:60:0x0124  */
    /* JADX WARN: Code duplicated, block: B:61:0x0129  */
    /* JADX WARN: Code duplicated, block: B:63:0x0131  */
    /* JADX WARN: Code duplicated, block: B:64:0x0135  */
    /* JADX WARN: Code duplicated, block: B:66:0x013d  */
    /* JADX WARN: Code duplicated, block: B:67:0x0141  */
    /* JADX WARN: Code duplicated, block: B:69:0x0149  */
    /* JADX WARN: Code duplicated, block: B:70:0x014d  */
    /* JADX WARN: Code duplicated, block: B:72:0x0155  */
    /* JADX WARN: Code duplicated, block: B:73:0x015d  */
    /* JADX WARN: Code duplicated, block: B:75:0x0165  */
    /* JADX WARN: Code duplicated, block: B:76:0x016b  */
    /* JADX WARN: Code duplicated, block: B:78:0x0173  */
    /* JADX WARN: Code duplicated, block: B:79:0x0177  */
    /* JADX WARN: Code duplicated, block: B:81:0x017f  */
    /* JADX WARN: Code duplicated, block: B:82:0x0184  */
    /* JADX WARN: Code duplicated, block: B:84:0x018d  */
    public static ᛷᛲᛸᛳ ᛸᛳᛱᛷ(ᛱᛳᛸᲈ r26) {
        int i;
        int length;
        int length2;
        int i2;
        String string;
        int i3;
        String string2;
        ᛱᛳᛸᲈ r0 = r26;
        int size = r0.size();
        int i4 = 0;
        boolean z = true;
        String str = null;
        boolean z2 = false;
        boolean z3 = false;
        int i5 = -1;
        int i6 = -1;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        int i7 = -1;
        int i8 = -1;
        boolean z7 = false;
        boolean z8 = false;
        boolean z9 = false;
        while (i4 < size) {
            String str2 = ᛸᲁᛴᛵ.ᛲᛲᛸᲈ(r0, i4);
            String str3 = ᛸᲁᛴᛵ.ᛸᛳᛱᛷ(r0, i4);
            if (str2.equalsIgnoreCase("Cache-Control")) {
                if (str == null) {
                    str = str3;
                }
                i = 0;
                while (i < str3.length()) {
                    length = str3.length();
                    length2 = i;
                    while (true) {
                        if (length2 < length) {
                            i2 = size;
                            length2 = str3.length();
                            break;
                        }
                        i2 = size;
                        if (!ᛷᛶᲈᛳ.ᛳᲁᲇ("=,;", str3.charAt(length2))) {
                            break;
                        }
                        length2++;
                        size = i2;
                    }
                    string = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str3.substring(i, length2)).toString();
                    if (length2 != str3.length() || str3.charAt(length2) == ',' || str3.charAt(length2) == ';') {
                        i3 = length2 + 1;
                        string2 = null;
                    } else {
                        int length3 = length2 + 1;
                        byte[] bArr = ᛷᲇᛱᛳ.ᛶᛴᛵᲁ;
                        int length4 = str3.length();
                        while (true) {
                            if (length3 < length4) {
                                char cCharAt = str3.charAt(length3);
                                if (cCharAt != ' ' && cCharAt != '\t') {
                                    break;
                                }
                                length3++;
                            } else {
                                length3 = str3.length();
                                break;
                            }
                        }
                        if (length3 >= str3.length() || str3.charAt(length3) != '\"') {
                            int length5 = str3.length();
                            int length6 = length3;
                            while (true) {
                                if (length6 >= length5) {
                                    length6 = str3.length();
                                    break;
                                }
                                int i9 = length5;
                                if (ᛷᛶᲈᛳ.ᛳᲁᲇ(",;", str3.charAt(length6))) {
                                    break;
                                }
                                length6++;
                                length5 = i9;
                            }
                            int i10 = length6;
                            string2 = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str3.substring(length3, length6)).toString();
                            i3 = i10;
                        } else {
                            int i11 = length3 + 1;
                            int i12 = ᛷᛶᲈᛳ.ᛷᲀᛸᛶ(str3, '\"', i11, 4);
                            string2 = str3.substring(i11, i12);
                            i3 = i12 + 1;
                        }
                    }
                    if ("no-cache".equalsIgnoreCase(string)) {
                        i = i3;
                        z2 = true;
                    } else if ("no-store".equalsIgnoreCase(string)) {
                        i = i3;
                        z3 = true;
                    } else {
                        if ("max-age".equalsIgnoreCase(string)) {
                            i5 = ᛷᲇᛱᛳ.ᲁᛱᲇᛳ(-1, string2);
                        } else if ("s-maxage".equalsIgnoreCase(string)) {
                            i6 = ᛷᲇᛱᛳ.ᲁᛱᲇᛳ(-1, string2);
                        } else if ("private".equalsIgnoreCase(string)) {
                            i = i3;
                            z4 = true;
                        } else if ("public".equalsIgnoreCase(string)) {
                            i = i3;
                            z5 = true;
                        } else if ("must-revalidate".equalsIgnoreCase(string)) {
                            i = i3;
                            z6 = true;
                        } else if ("max-stale".equalsIgnoreCase(string)) {
                            i7 = ᛷᲇᛱᛳ.ᲁᛱᲇᛳ(Integer.MAX_VALUE, string2);
                        } else if ("min-fresh".equalsIgnoreCase(string)) {
                            i8 = ᛷᲇᛱᛳ.ᲁᛱᲇᛳ(-1, string2);
                        } else if ("only-if-cached".equalsIgnoreCase(string)) {
                            i = i3;
                            z7 = true;
                        } else if ("no-transform".equalsIgnoreCase(string)) {
                            i = i3;
                            z8 = true;
                        } else {
                            i = i3;
                            if ("immutable".equalsIgnoreCase(string)) {
                                z9 = true;
                            }
                        }
                        i = i3;
                    }
                    size = i2;
                }
                i4++;
                r0 = r26;
                size = size;
            } else {
                if (str2.equalsIgnoreCase("Pragma")) {
                }
                i4++;
                r0 = r26;
                size = size;
            }
            z = false;
            i = 0;
            while (i < str3.length()) {
                length = str3.length();
                length2 = i;
                while (true) {
                    if (length2 < length) {
                        i2 = size;
                        length2 = str3.length();
                        break;
                    }
                    i2 = size;
                    if (!ᛷᛶᲈᛳ.ᛳᲁᲇ("=,;", str3.charAt(length2))) {
                        break;
                        break;
                    }
                    length2++;
                    size = i2;
                }
                string = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str3.substring(i, length2)).toString();
                if (length2 != str3.length()) {
                    i3 = length2 + 1;
                    string2 = null;
                } else {
                    i3 = length2 + 1;
                    string2 = null;
                }
                if ("no-cache".equalsIgnoreCase(string)) {
                    i = i3;
                    z2 = true;
                } else if ("no-store".equalsIgnoreCase(string)) {
                    i = i3;
                    z3 = true;
                } else {
                    if ("max-age".equalsIgnoreCase(string)) {
                        i5 = ᛷᲇᛱᛳ.ᲁᛱᲇᛳ(-1, string2);
                    } else if ("s-maxage".equalsIgnoreCase(string)) {
                        i6 = ᛷᲇᛱᛳ.ᲁᛱᲇᛳ(-1, string2);
                    } else if ("private".equalsIgnoreCase(string)) {
                        i = i3;
                        z4 = true;
                    } else if ("public".equalsIgnoreCase(string)) {
                        i = i3;
                        z5 = true;
                    } else if ("must-revalidate".equalsIgnoreCase(string)) {
                        i = i3;
                        z6 = true;
                    } else if ("max-stale".equalsIgnoreCase(string)) {
                        i7 = ᛷᲇᛱᛳ.ᲁᛱᲇᛳ(Integer.MAX_VALUE, string2);
                    } else if ("min-fresh".equalsIgnoreCase(string)) {
                        i8 = ᛷᲇᛱᛳ.ᲁᛱᲇᛳ(-1, string2);
                    } else if ("only-if-cached".equalsIgnoreCase(string)) {
                        i = i3;
                        z7 = true;
                    } else if ("no-transform".equalsIgnoreCase(string)) {
                        i = i3;
                        z8 = true;
                    } else {
                        i = i3;
                        if ("immutable".equalsIgnoreCase(string)) {
                            z9 = true;
                        }
                    }
                    i = i3;
                }
                size = i2;
            }
            i4++;
            r0 = r26;
            size = size;
        }
        return new ᛷᛲᛸᛳ(z2, z3, i5, i6, z4, z5, z6, i7, i8, z7, z8, z9, !z ? null : str);
    }

    public static final void ᛸᛳᛶᲁ(ᛶᲀᛳᛲ r14, LinkedHashSet linkedHashSet, ᛶᲀᛳᛲ r16, ᛳᲇᲁᛱ r17, TextView textView, CustomRecyclerView customRecyclerView, TextView textView2, ᲇᲇᛱᛱ r21, EditText editText, TextView textView3, TextView textView4, List list, boolean z) {
        String lowerCase;
        List list2;
        String str;
        String string;
        String string2;
        if (list != null) {
            r14.ᛴᛱᛲᛵ = list;
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                linkedHashSet2.add(((ᛳᛵᛳ) it.next()).ᲇᛲᛲᛳ());
            }
            linkedHashSet.retainAll(linkedHashSet2);
        }
        Editable text = editText.getText();
        if (text == null || (string = text.toString()) == null || (string2 = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(string).toString()) == null) {
            lowerCase = null;
        } else {
            lowerCase = string2.toLowerCase(Locale.ROOT);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-342768999731200L);
        }
        if (lowerCase == null) {
            lowerCase = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-342842014175232L);
        }
        boolean z2 = ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(lowerCase);
        Object obj = r14.ᛴᛱᛲᛵ;
        if (z2) {
            list2 = (List) obj;
        } else {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : (Iterable) obj) {
                ᛳᛵᛳ r9 = (ᛳᛵᛳ) obj2;
                String str2 = r9.ᛶᛴᛵᲁ();
                Locale locale = Locale.ROOT;
                String lowerCase2 = str2.toLowerCase(locale);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-342846309142528L);
                if (!ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(lowerCase2, lowerCase, false)) {
                    String lowerCase3 = r9.ᲇᛲᛲᛳ().toLowerCase(locale);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-342919323586560L);
                    if (!ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(lowerCase3, lowerCase, false)) {
                        ᛵᛸᛶᛳ.ᛶᛴᛵᲁ.getClass();
                        String lowerCase4 = ᛵᛸᛶᛳ.ᲇᲈᛱᛵ(r9).ᛶᛴᛵᲁ.toLowerCase(locale);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-342992338030592L);
                        if (ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(lowerCase4, lowerCase, false)) {
                        }
                    }
                }
                arrayList.add(obj2);
            }
            list2 = arrayList;
        }
        r16.ᛴᛱᛲᛵ = list2;
        r17.ᛸᛳᛱᛷ(list2);
        ᲈᛶᛱᛳ(linkedHashSet, textView3, textView4, r21);
        boolean zIsEmpty = ((Collection) r16.ᛴᛱᛲᛵ).isEmpty();
        textView.setVisibility(!zIsEmpty ? 8 : 0);
        customRecyclerView.setVisibility(zIsEmpty ? 8 : 0);
        if (r21.ᛴᛱᛲᛵ) {
            str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-343138366918656L);
        } else if (z || !((List) r14.ᛴᛱᛲᛵ).isEmpty()) {
            Editable text2 = editText.getText();
            if (text2 != null && (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(text2))) {
                str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-343215676329984L) + ((List) r16.ᛴᛱᛲᛵ).size() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-343232856199168L) + ((List) r14.ᛴᛱᛲᛵ).size() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-343250036068352L);
            } else if (((Collection) r14.ᛴᛱᛲᛵ).isEmpty()) {
                str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-343305870643200L);
            } else {
                str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-343271510904832L) + ((List) r14.ᛴᛱᛲᛵ).size() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-343284395806720L);
            }
        } else {
            str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-343172726657024L);
        }
        textView2.setText(str);
        textView.setText((z || !((List) r14.ᛴᛱᛲᛵ).isEmpty()) ? (((Collection) r14.ᛴᛱᛲᛵ).isEmpty() || !((List) r16.ᛴᛱᛲᛵ).isEmpty()) ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-343421834760192L) : ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-343387475021824L) : ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-343344525348864L));
    }

    public static final Object[] ᛸᛴᲈᛳ(Collection collection) {
        int size = collection.size();
        if (size != 0) {
            Iterator it = collection.iterator();
            if (it.hasNext()) {
                Object[] objArrCopyOf = new Object[size];
                int i = 0;
                while (true) {
                    int i2 = i + 1;
                    objArrCopyOf[i] = it.next();
                    if (i2 >= objArrCopyOf.length) {
                        if (!it.hasNext()) {
                            return objArrCopyOf;
                        }
                        int i3 = ((i2 * 3) + 1) >>> 1;
                        if (i3 <= i2) {
                            i3 = 2147483645;
                            if (i2 >= 2147483645) {
                                throw new OutOfMemoryError();
                            }
                        }
                        objArrCopyOf = Arrays.copyOf(objArrCopyOf, i3);
                    } else if (!it.hasNext()) {
                        return Arrays.copyOf(objArrCopyOf, i2);
                    }
                    i = i2;
                }
            }
        }
        return ᛶᛴᛵᲁ;
    }

    public static ᛷᛳᲈᛲ ᲀᛵᛵᲁ(ᛳᛷᛳᛱ r2) {
        boolean z;
        try {
            try {
                r2.ᛷᲀᛴᛱ();
                z = false;
                try {
                    ᲁᛵᛴᲇ.ᛶᛴᛵᲁ.getClass();
                    return ᲁᛵᛴᲇ.ᛸᛲᛵᲁ(r2);
                } catch (EOFException e) {
                    e = e;
                    if (z) {
                        return ᛴᲈᛳᛶ.ᛴᛱᛲᛵ;
                    }
                    throw new ᲁᛶᲇᛲ(e);
                }
            } catch (EOFException e2) {
                e = e2;
                z = true;
            }
        } catch (ᲇᲇᲁᲀ e3) {
            throw new ᲁᛶᲇᛲ(e3);
        } catch (IOException e4) {
            throw new ᲁᛶᲇᛲ(e4);
        } catch (NumberFormatException e5) {
            throw new ᲁᛶᲇᛲ(e5);
        }
    }

    public static final ᛴᛶᛴᲀ ᲁᛱᲇᛳ(ᛳᲈᲀᛳ r1) {
        if (!((ᲁᛱᛵᲁ) r1).ᛴᛱᛲᛵ.ᲁᛵᲀᛵ) {
            ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("Cannot get LayoutCoordinates, Modifier.Node is not attached.");
        }
        ᛴᛶᛴᲀ r2 = ᛶᛲᲁᲀ(r1, 2);
        r2.getClass();
        if (!r2.ᛲᲈᛳᲀ().ᲁᛵᲀᛵ) {
            ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("LayoutCoordinates is not attached.");
        }
        return r2;
    }

    public static final ᲁᛶᲈᛲ ᲁᲈᛳᛸ(ᛶᲁᲀᲁ r9) {
        ᛶᲁᲀᲁ r3;
        r9.ᲀᛱᛶ(206, ᛱᛶᛲᛵ.ᲇᛸᛵᛶ);
        if (r9.ᛸᛲᲁᲀ) {
            ᛱᛵᲇᛱ.ᲇᲈᛷᲈ(r9.ᲁᛱᲀᲈ);
        }
        Object obj = r9.ᛱᛸᛷᛸ();
        ᛷᲇᛸᛲ r0 = obj instanceof ᛷᲇᛸᛲ ? (ᛷᲇᛸᛲ) obj : null;
        if (r0 == null) {
            r3 = r9;
            r0 = new ᛷᛱᛶᲇ(new ᛱᛵᲈᛴ(new ᲁᛶᲈᛲ(r3, r9.ᛶᛷᛷᛶ, r9.ᛵᛷᛶ, r9.ᲇᲀᛴᛸ, r9.ᲁᲈᲁᛶ.ᲈᛴᛱᲇ)), -1);
            r3.ᛲᛲᛱᲀ(r0);
        } else {
            r3 = r9;
        }
        ᲁᛶᲈᛲ r10 = ((ᛱᛵᲈᛴ) r0.ᛶᛴᛵᲁ).ᛴᛱᛲᛵ;
        r10.ᛴᛱᛲᛵ.setValue(r3.ᲁᲈᛳᛸ());
        r3.ᲇᲈᛱᛵ(false);
        return r10;
    }

    public static final ViewParent ᲁᲈᲁᛶ(View view) {
        ViewParent parent = view.getParent();
        if (parent != null) {
            return parent;
        }
        Object tag = view.getTag(1711867430);
        if (tag instanceof ViewParent) {
            return (ViewParent) tag;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final ᛶᲀᛲᛶ ᲇᛲᛲᛳ(ᲁᛱᛵᲁ r2) {
        if ((r2.ᲁᲈᲁᛶ & 2) != 0) {
            if (r2 instanceof ᛶᲀᛲᛶ) {
                return (ᛶᲀᛲᛶ) r2;
            }
            if (r2 instanceof ᛵᛶᛴ) {
                ᲁᛱᛵᲁ r3 = ((ᛵᛶᛴ) r2).ᛵᲇᛴᲇ;
                while (r3 != 0) {
                    if (r3 instanceof ᛶᲀᛲᛶ) {
                        return (ᛶᲀᛲᛶ) r3;
                    }
                    r3 = (!(r3 instanceof ᛵᛶᛴ) || (r3.ᲁᲈᲁᛶ & 2) == 0) ? r3.ᛷᲈᛸᲀ : ((ᛵᛶᛴ) r3).ᛵᲇᛴᲇ;
                }
            }
        }
        return null;
    }

    public static final ᛵᛵᛵ ᲇᛸᛵᛶ(ᛵᛶᛴ r9, Object obj) {
        ᛶᛸᲁᛳ r0;
        if (!r9.ᛴᛱᛲᛵ.ᲁᛵᲀᛵ) {
            ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("visitAncestors called on an unattached node");
        }
        ᲁᛱᛵᲁ r1 = r9.ᛴᛱᛲᛵ.ᲀᛵᛵᲁ;
        ᲀᛷᲈᲁ r10 = ᛲᛴᲁᛷ(r9);
        while (r10 != null) {
            if ((((ᲁᛱᛵᲁ) r10.ᛶᲈᛸ.ᛷᲈᛸᲀ).ᛸᛳᛱᛷ & 262144) != 0) {
                while (r1 != null) {
                    if ((r1.ᲁᲈᲁᛶ & 262144) != 0) {
                        ᲁᛱᛵᲁ r2 = r1;
                        ᛵᲈᛴᛳ r4 = null;
                        while (r2 != null) {
                            if (r2 instanceof ᛵᛵᛵ) {
                                ᛵᛵᛵ r5 = (ᛵᛵᛵ) r2;
                                if (obj.equals(r5.ᛶᛲᲁᲀ())) {
                                    return r5;
                                }
                            }
                            if ((r2.ᲁᲈᲁᛶ & 262144) != 0 && (r2 instanceof ᛵᛶᛴ)) {
                                int i = 0;
                                for (ᲁᛱᛵᲁ r6 = ((ᛵᛶᛴ) r2).ᛵᲇᛴᲇ; r6 != null; r6 = r6.ᛷᲈᛸᲀ) {
                                    if ((r6.ᲁᲈᲁᛶ & 262144) != 0) {
                                        i++;
                                        if (i == 1) {
                                            r2 = r6;
                                        } else {
                                            if (r4 == null) {
                                                r4 = new ᛵᲈᛴᛳ(new ᲁᛱᛵᲁ[16]);
                                            }
                                            if (r2 != null) {
                                                r4.ᲈᛵᲇᛶ(r2);
                                                r2 = null;
                                            }
                                            r4.ᲈᛵᲇᛶ(r6);
                                        }
                                    }
                                }
                                if (i != 1) {
                                }
                            }
                            r2 = ᛷᲈᛸᲀ(r4);
                        }
                    }
                    r1 = r1.ᲀᛵᛵᲁ;
                }
            }
            r10 = r10.ᛸᛳᛶᲁ();
            r1 = (r10 == null || (r0 = r10.ᛶᲈᛸ) == null) ? null : (ᛸᲈᛸᛶ) r0.ᲀᛵᛵᲁ;
        }
        return null;
    }

    public static final ᲈᛲᛵᛷ ᲇᲈᛱᛵ(ᛳᲈᲀᛳ r0) {
        ᲈᛲᛵᛷ r1 = ᛲᛴᲁᛷ(r0).ᲁᛵᲀᛵ;
        if (r1 != null) {
            return r1;
        }
        throw ᲁᛸᛵᛴ.ᲁᛱᲇᛳ("This node does not have an owner.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.Object, yyds.ᛵᛵᛵ] */
    /* JADX WARN: Type inference failed for: r13v0, types: [yyds.ᲀᛸᲁᛱ] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [yyds.ᲁᛱᛵᲁ] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [yyds.ᲁᛱᛵᲁ] */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [yyds.ᛵᲈᛴᛳ] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [yyds.ᛵᲈᛴᛳ] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public static final void ᲇᲈᛷᲈ(ᛵᛵᛵ r12, ᲀᛸᲁᛱ r13) {
        ᲁᛱᛵᲁ r0 = (ᲁᛱᛵᲁ) r12;
        if (!r0.ᛴᛱᛲᛵ.ᲁᛵᲀᛵ) {
            ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("visitSubtreeIf called on an unattached node");
        }
        ᛵᲈᛴᛳ r1 = new ᛵᲈᛴᛳ(new ᲁᛱᛵᲁ[16]);
        ᲁᛱᛵᲁ r2 = r0.ᛴᛱᛲᛵ;
        ᲁᛱᛵᲁ r3 = r2.ᛷᲈᛸᲀ;
        if (r3 == null) {
            ᲈᛵᲇᛶ(r1, r2);
        } else {
            r1.ᲈᛵᲇᛶ(r3);
        }
        while (true) {
            int i = r1.ᲁᲈᲁᛶ;
            if (i == 0) {
                return;
            }
            ᲁᛱᛵᲁ r4 = (ᲁᛱᛵᲁ) r1.ᛷᲈᛸᲀ(i - 1);
            if ((r4.ᛸᛳᛱᛷ & 262144) != 0) {
                ᲁᛱᛵᲁ r5 = r4;
                while (true) {
                    if (r5 != null && r5.ᲁᛵᲀᛵ) {
                        if ((r5.ᲁᲈᲁᛶ & 262144) != 0) {
                            ?? r6 = r5;
                            ?? r7 = 0;
                            while (r6 != 0) {
                                if (r6 instanceof ᛵᛵᛵ) {
                                    ᛵᛵᛵ r8 = (ᛵᛵᛵ) r6;
                                    ᛲᛸᛲᛶ r9 = (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r12.ᛶᛲᲁᲀ(), r8.ᛶᛲᲁᲀ()) && r12.getClass() == r8.getClass()) ? (ᛲᛸᛲᛶ) r13.ᲁᲈᲁᛶ(r8) : ᛲᛸᛲᛶ.ᛴᛱᛲᛵ;
                                    if (r9 == ᛲᛸᛲᛶ.ᲁᲈᲁᛶ) {
                                        return;
                                    }
                                    if (r9 == ᛲᛸᛲᛶ.ᛲᛲᛸᲈ) {
                                        break;
                                    }
                                } else if ((r6.ᲁᲈᲁᛶ & 262144) != 0 && (r6 instanceof ᛵᛶᛴ)) {
                                    ᲁᛱᛵᲁ r10 = ((ᛵᛶᛴ) r6).ᛵᲇᛴᲇ;
                                    int i2 = 0;
                                    r6 = r6;
                                    r7 = r7;
                                    while (r10 != null) {
                                        if ((r10.ᲁᲈᲁᛶ & 262144) != 0) {
                                            i2++;
                                            r7 = r7;
                                            if (i2 == 1) {
                                                r6 = r10;
                                            } else {
                                                if (r7 == 0) {
                                                    r7 = new ᛵᲈᛴᛳ(new ᲁᛱᛵᲁ[16]);
                                                }
                                                if (r6 != 0) {
                                                    r7.ᲈᛵᲇᛶ(r6);
                                                    r6 = 0;
                                                }
                                                r7.ᲈᛵᲇᛶ(r10);
                                            }
                                        }
                                        r10 = r10.ᛷᲈᛸᲀ;
                                        r6 = r6;
                                        r7 = r7;
                                    }
                                    if (i2 != 1) {
                                    }
                                }
                                r6 = ᛷᲈᛸᲀ(r7);
                            }
                        }
                        r5 = r5.ᛷᲈᛸᲀ;
                    }
                }
            }
            ᲈᛵᲇᛶ(r1, r4);
        }
    }

    public static final Object[] ᲈᛴᛱᲇ(Collection collection, Object[] objArr) {
        objArr.getClass();
        int size = collection.size();
        int i = 0;
        if (size != 0) {
            Iterator it = collection.iterator();
            if (it.hasNext()) {
                Object[] objArrCopyOf = size <= objArr.length ? objArr : (Object[]) Array.newInstance(objArr.getClass().getComponentType(), size);
                while (true) {
                    int i2 = i + 1;
                    objArrCopyOf[i] = it.next();
                    if (i2 >= objArrCopyOf.length) {
                        if (!it.hasNext()) {
                            return objArrCopyOf;
                        }
                        int i3 = ((i2 * 3) + 1) >>> 1;
                        if (i3 <= i2) {
                            i3 = 2147483645;
                            if (i2 >= 2147483645) {
                                throw new OutOfMemoryError();
                            }
                        }
                        objArrCopyOf = Arrays.copyOf(objArrCopyOf, i3);
                    } else if (!it.hasNext()) {
                        if (objArrCopyOf != objArr) {
                            return Arrays.copyOf(objArrCopyOf, i2);
                        }
                        objArr[i2] = null;
                        return objArr;
                    }
                    i = i2;
                }
            } else if (objArr.length > 0) {
                objArr[0] = null;
            }
        } else if (objArr.length > 0) {
            objArr[0] = null;
            return objArr;
        }
        return objArr;
    }

    public static final void ᲈᛵᲇᛶ(ᛵᲈᛴᛳ r2, ᲁᛱᛵᲁ r3) {
        ᛵᲈᛴᛳ r4 = ᛲᛴᲁᛷ(r3).ᲈᛴᛱᲇ();
        int i = r4.ᲁᲈᲁᛶ - 1;
        Object[] objArr = r4.ᛴᛱᛲᛵ;
        if (i < objArr.length) {
            while (i >= 0) {
                r2.ᲈᛵᲇᛶ((ᲁᛱᛵᲁ) ((ᲀᛷᲈᲁ) objArr[i]).ᛶᲈᛸ.ᛷᲈᛸᲀ);
                i--;
            }
        }
    }

    public static final void ᲈᛶᛱᛳ(LinkedHashSet linkedHashSet, TextView textView, TextView textView2, ᲇᲇᛱᛱ r6) {
        int size = linkedHashSet.size();
        textView.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-343065352474624L) + size + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-343082532343808L));
        textView2.setText(size == 0 ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-343095417245696L) : ᲁᛸᛵᛴ.ᲁᲈᲁᛶ(new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-343108302147584L)), size, (char) 65289));
        textView2.setEnabled(size > 0 && !r6.ᛴᛱᛲᛵ);
        textView2.setAlpha(textView2.isEnabled() ? 1.0f : 0.55f);
    }
}
