package yyds;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲇᛱᲇᛴ {
    public static final ᲇᛱᲇᛴ ᛶᛴᛵᲁ;
    public static final ᛵᛶᛱᛱ ᛸᛲᛵᲁ;
    public static final Map ᲇᛲᛲᛳ;
    public static final ᛵᛶᛱᛱ ᲇᛸᛵᛶ;
    public static final Set ᲈᛵᲇᛶ;

    static {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-917336839688192L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-917435623936000L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-917469983674368L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-917495753478144L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-917517228314624L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-917538703151104L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-917547293085696L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-917585947791360L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-917641782366208L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-917697616941056L);
        ᛶᛴᛵᲁ = new ᲇᛱᲇᛴ();
        ᲈᛵᲇᛶ = ᛱᛲᛷᲀ.ᲁᛵᛵᛶ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-917753451515904L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-917809286090752L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-917865120665600L));
        ᲇᛲᛲᛳ = ᛲᲈᛴᛵ.ᲁᲈᛳᛸ(new ᲇᲀᛶᛲ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-917920955240448L), 1), new ᲇᲀᛶᛲ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-917976789815296L), 2), new ᲇᲀᛶᛲ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-918032624390144L), 3));
        ᛸᛲᛵᲁ = new ᛵᛶᛱᛱ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-918088458964992L));
        ᲇᛸᛵᛶ = new ᛵᛶᛱᛱ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-918255962689536L));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x005c  */
    /* JADX WARN: Code duplicated, block: B:12:0x0062  */
    /* JADX WARN: Code duplicated, block: B:14:0x0065  */
    /* JADX WARN: Code duplicated, block: B:36:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:39:0x010e  */
    /* JADX WARN: Code duplicated, block: B:40:0x0118  */
    /* JADX WARN: Code duplicated, block: B:43:0x0138  */
    /* JADX WARN: Code duplicated, block: B:44:0x0142  */
    /* JADX WARN: Code duplicated, block: B:46:0x0151  */
    /* JADX WARN: Code duplicated, block: B:47:0x015b  */
    /* JADX WARN: Code duplicated, block: B:9:0x005a A[DONT_INVERT] */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0066, code lost:
    
        if (r8 != null) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String ᛶᛴᛵᲁ(String str, String str2, String str3, String str4) {
        String str5;
        String str6;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-915507183620096L);
        String str7 = ᲈᛵᲇᛶ(str3);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-915528658456576L), 1);
        jSONObject.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-915537248391168L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-915567313162240L));
        jSONObject.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-915588787998720L), str7);
        if (str7.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-915610262835200L))) {
            if (str4 != null) {
                if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str4)) {
                    str4 = null;
                }
                if (str4 == null) {
                    if (str != null) {
                        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str)) {
                            str = null;
                        }
                        str4 = str;
                    } else {
                        str4 = null;
                    }
                }
            } else if (str != null) {
                if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str)) {
                    str = null;
                }
                str4 = str;
            } else {
                str4 = null;
            }
            jSONObject.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-915631737671680L), str4);
            Base64.Encoder urlEncoder = Base64.getUrlEncoder();
            String string = jSONObject.toString();
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-915717637017600L);
            Charset charset = StandardCharsets.UTF_8;
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-915777766559744L);
            byte[] bytes = string.getBytes(charset);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-915803536363520L);
            String strEncodeToString = urlEncoder.encodeToString(bytes);
            if (str7.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-916769904005120L))) {
                str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-916795673808896L);
            } else if (str7.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-916898753024000L))) {
                str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-916920227860480L);
            } else {
                str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-917023307075584L);
            }
            StringBuilder sb = new StringBuilder(str5);
            sb.append('\n');
            if (str7.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-916576630476800L))) {
                str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-916602400280576L);
            } else if (str7.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-916649644920832L))) {
                str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-916671119757312L);
            } else {
                str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-916722659364864L);
            }
            sb.append(str6);
            sb.append(strEncodeToString);
            sb.append((char) 12305);
            return sb.toString();
        }
        if (str != null) {
            if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str)) {
                str = null;
            }
            if (str != null && str2 != null) {
                if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str2)) {
                    str2 = null;
                }
                if (str2 != null) {
                    jSONObject.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-915648917540864L), str);
                    jSONObject.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-915683277279232L), str2);
                    if (str4 != null) {
                        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str4)) {
                            str4 = null;
                        }
                        if (str4 != null) {
                            jSONObject.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-915700457148416L), str4);
                        }
                    }
                    Base64.Encoder urlEncoder2 = Base64.getUrlEncoder();
                    String string2 = jSONObject.toString();
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-915717637017600L);
                    Charset charset2 = StandardCharsets.UTF_8;
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-915777766559744L);
                    byte[] bytes2 = string2.getBytes(charset2);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-915803536363520L);
                    String strEncodeToString2 = urlEncoder2.encodeToString(bytes2);
                    if (str7.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-916769904005120L))) {
                        str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-916795673808896L);
                    } else if (str7.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-916898753024000L))) {
                        str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-916920227860480L);
                    } else {
                        str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-917023307075584L);
                    }
                    StringBuilder sb2 = new StringBuilder(str5);
                    sb2.append('\n');
                    if (str7.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-916576630476800L))) {
                        str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-916602400280576L);
                    } else if (str7.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-916649644920832L))) {
                        str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-916671119757312L);
                    } else {
                        str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-916722659364864L);
                    }
                    sb2.append(str6);
                    sb2.append(strEncodeToString2);
                    sb2.append((char) 12305);
                    return sb2.toString();
                }
            }
        }
        return null;
    }

    public static ᛷᛴ ᛸᛲᛵᲁ(JSONObject jSONObject, String str, String str2) {
        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(jSONObject.optString(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-916224443158528L)), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-916275982766080L))) {
            int iOptInt = jSONObject.optInt(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-916314637471744L), -1);
            Integer num = (Integer) ᲇᛲᛲᛳ.get(str);
            if (num != null && num.intValue() == iOptInt) {
                if (iOptInt == 1) {
                    String strOptString = jSONObject.optString(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-916336112308224L));
                    String str3 = !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(strOptString) ? strOptString : null;
                    if (str3 != null) {
                        return new ᛷᛴ(str3, null, str2, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-916374767013888L), null);
                    }
                } else if (iOptInt == 2) {
                    String strOptString2 = jSONObject.optString(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-916400536817664L));
                    String str4 = !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(strOptString2) ? strOptString2 : null;
                    if (str4 != null) {
                        String strOptString3 = jSONObject.optString(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-916439191523328L));
                        String str5 = !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(strOptString3) ? strOptString3 : null;
                        if (str5 != null) {
                            return new ᛷᛴ(str4, str5, str2, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-916486436163584L), null);
                        }
                    }
                } else if (iOptInt == 3) {
                    String strOptString4 = jSONObject.optString(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-916520795901952L));
                    String str6 = !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(strOptString4) ? strOptString4 : null;
                    if (str6 != null) {
                        return new ᛷᛴ(str6, null, str2, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-916555155640320L), str6);
                    }
                }
            }
        }
        return null;
    }

    public static ᛷᛴ ᲇᛲᛲᛳ(CharSequence charSequence) {
        String str;
        Object obj;
        Object objDecode;
        String string = charSequence.toString();
        if (string == null) {
            return null;
        }
        ᲀᲈᲈᛴ r1 = ᛵᛶᛱᛱ.ᛶᛴᛵᲁ(ᲇᛸᛵᛶ, string);
        if (r1 == null && (r1 = ᛵᛶᛱᛱ.ᛶᛴᛵᲁ(ᛸᛲᛵᲁ, string)) == null) {
            return null;
        }
        Matcher matcher = r1.ᛶᛴᛵᲁ;
        String str2 = (String) ᲈᛴᛱᛵ.ᛸᛲᛱᲀ(1, r1.ᛶᛴᛵᲁ());
        if (str2 == null) {
            return null;
        }
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str2)) {
            str2 = null;
        }
        if (str2 == null || (str = (String) ᲈᛴᛱᛵ.ᛸᛲᛱᲀ(2, r1.ᛶᛴᛵᲁ())) == null) {
            return null;
        }
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str)) {
            str = null;
        }
        try {
            if (str == null) {
                return null;
            }
            try {
                objDecode = Base64.getUrlDecoder().decode(str);
            } catch (Throwable th) {
                objDecode = new ᛴᲇᛴᛶ(th);
            }
            if (ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(objDecode) != null) {
                objDecode = Base64.getDecoder().decode(str);
            }
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-915923795447808L);
            Charset charset = StandardCharsets.UTF_8;
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-915898025644032L);
            JSONObject jSONObject = new JSONObject(new String((byte[]) objDecode, charset));
            obj = ᲈᛵᲇᛶ.contains(str2) ? ᛸᛲᛵᲁ(jSONObject, str2, matcher.group()) : ᲇᛸᛵᛶ(jSONObject, matcher.group());
        } catch (Throwable th2) {
            obj = new ᛴᲇᛴᛶ(th2);
        }
        return (ᛷᛴ) (obj instanceof ᛴᲇᛴᛶ ? null : obj);
    }

    public static ᛷᛴ ᲇᛸᛵᛶ(JSONObject jSONObject, String str) {
        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(jSONObject.optString(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-915988219957248L)), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-916018284728320L))) {
            String strOptString = jSONObject.optString(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-916039759564800L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-916061234401280L));
            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(strOptString, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-917255235309568L)) || ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(strOptString, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-917289595047936L)) || ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(strOptString, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-917315364851712L))) {
                String str2 = ᲈᛵᲇᛶ(strOptString);
                if (str2.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-916095594139648L))) {
                    String strOptString2 = jSONObject.optString(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-916117068976128L));
                    String str3 = !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(strOptString2) ? strOptString2 : null;
                    if (str3 != null) {
                        return new ᛷᛴ(str3, null, str, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-916134248845312L), str3);
                    }
                } else {
                    String strOptString3 = jSONObject.optString(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-916155723681792L));
                    String str4 = !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(strOptString3) ? strOptString3 : null;
                    if (str4 != null) {
                        String strOptString4 = jSONObject.optString(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-916190083420160L));
                        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(strOptString4)) {
                            strOptString4 = null;
                        }
                        if (strOptString4 != null) {
                            String strOptString5 = jSONObject.optString(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-916207263289344L));
                            return new ᛷᛴ(str4, strOptString4, str, str2, !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(strOptString5) ? strOptString5 : null);
                        }
                    }
                }
            }
        }
        return null;
    }

    public static String ᲈᛵᲇᛶ(String str) {
        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-917126386290688L))) {
            return ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-917152156094464L);
        }
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-917177925898240L)) ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-917199400734720L) : ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-917220875571200L);
    }
}
