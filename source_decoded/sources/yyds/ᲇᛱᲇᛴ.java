package yyds;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛱᲇᛴ {
    public static final ᲇᛱᲇᛴ ᛶᛴᛵᲁ = new ᲇᛱᲇᛴ();
    public static final Set ᲈᛵᲇᛶ = ᛱᛲᛷᲀ.ᲁᛵᛵᛶ("YuePanel视频口令", "YuePanel评论口令", "YuePanel主页口令");
    public static final Map ᲇᛲᛲᛳ = ᛲᲈᛴᛵ.ᲁᲈᛳᛸ(new ᲇᲀᛶᛲ("YuePanel视频口令", 1), new ᲇᲀᛶᛲ("YuePanel评论口令", 2), new ᲇᲀᛶᛲ("YuePanel主页口令", 3));
    public static final ᛵᛶᛱᛱ ᛸᛲᛵᲁ = new ᛵᛶᛱᛱ("【([^:：】]+)(?::|：)([A-Za-z0-9_+\\-/=]+)】");
    public static final ᛵᛶᛱᛱ ᲇᛸᛵᛶ = new ᛵᛶᛱᛱ("【(YuePanel(?:评论|视频|主页)口令)】([A-Za-z0-9_+\\-/=]+)");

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
            JSONObject jSONObject = new JSONObject(new String((byte[]) objDecode, StandardCharsets.UTF_8));
            obj = ᲈᛵᲇᛶ.contains(str2) ? ᛸᛲᛵᲁ(jSONObject, str2, matcher.group()) : ᲇᛸᛵᛶ(jSONObject, matcher.group());
        } catch (Throwable th2) {
            obj = new ᛴᲇᛴᛶ(th2);
        }
        return (ᛷᛴ) (obj instanceof ᛴᲇᛴᛶ ? null : obj);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0031  */
    /* JADX WARN: Code duplicated, block: B:12:0x0037  */
    /* JADX WARN: Code duplicated, block: B:14:0x003a  */
    /* JADX WARN: Code duplicated, block: B:36:0x008f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0092  */
    /* JADX WARN: Code duplicated, block: B:39:0x009a  */
    /* JADX WARN: Code duplicated, block: B:40:0x009d  */
    /* JADX WARN: Code duplicated, block: B:43:0x00af  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:47:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:9:0x002f A[DONT_INVERT] */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003b, code lost:
    
        if (r8 != null) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String ᛶᛴᛵᲁ(String str, String str2, String str3, String str4) {
        String str5;
        String str6;
        String str7 = ᲈᛵᲇᛶ(str3);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("v", 1);
        jSONObject.put("source", "yyds");
        jSONObject.put("type", str7);
        if (str7.equals("user")) {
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
            jSONObject.put("uid", str4);
            String strEncodeToString = Base64.getUrlEncoder().encodeToString(jSONObject.toString().getBytes(StandardCharsets.UTF_8));
            if (str7.equals("video")) {
                str5 = "分享一条抖音视频给你，复制后打开抖音即可查看。";
            } else if (str7.equals("user")) {
                str5 = "分享一条抖音用户给你，复制后打开抖音即可查看。";
            } else {
                str5 = "分享一条抖音评论给你，复制后打开抖音即可查看。";
            }
            StringBuilder sb = new StringBuilder(str5);
            sb.append('\n');
            if (str7.equals("video")) {
                str6 = "【YYDS视频口令:";
            } else if (str7.equals("user")) {
                str6 = "【YYDS\u2009用户口令:";
            } else {
                str6 = "【YYDS评论口令:";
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
                    jSONObject.put("awemeId", str);
                    jSONObject.put("cid", str2);
                    if (str4 != null) {
                        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str4)) {
                            str4 = null;
                        }
                        if (str4 != null) {
                            jSONObject.put("uid", str4);
                        }
                    }
                    String strEncodeToString2 = Base64.getUrlEncoder().encodeToString(jSONObject.toString().getBytes(StandardCharsets.UTF_8));
                    if (str7.equals("video")) {
                        str5 = "分享一条抖音视频给你，复制后打开抖音即可查看。";
                    } else if (str7.equals("user")) {
                        str5 = "分享一条抖音用户给你，复制后打开抖音即可查看。";
                    } else {
                        str5 = "分享一条抖音评论给你，复制后打开抖音即可查看。";
                    }
                    StringBuilder sb2 = new StringBuilder(str5);
                    sb2.append('\n');
                    if (str7.equals("video")) {
                        str6 = "【YYDS视频口令:";
                    } else if (str7.equals("user")) {
                        str6 = "【YYDS\u2009用户口令:";
                    } else {
                        str6 = "【YYDS评论口令:";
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
        String str3;
        String str4;
        String str5;
        String str6;
        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(jSONObject.optString("module_name"), "YuePanel")) {
            int iOptInt = jSONObject.optInt("type", -1);
            Integer num = (Integer) ᲇᛲᛲᛳ.get(str);
            if (num != null && num.intValue() == iOptInt) {
                if (iOptInt != 1) {
                    if (iOptInt != 2) {
                        if (iOptInt == 3) {
                            String strOptString = jSONObject.optString("user_id");
                            if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(strOptString)) {
                                str6 = strOptString;
                            } else {
                                str6 = null;
                            }
                            if (str6 != null) {
                                return new ᛷᛴ(str6, null, str2, "user", str6);
                            }
                        }
                    } else {
                        String strOptString2 = jSONObject.optString("video_id");
                        if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(strOptString2)) {
                            str4 = strOptString2;
                        } else {
                            str4 = null;
                        }
                        if (str4 != null) {
                            String strOptString3 = jSONObject.optString("comment_id");
                            if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(strOptString3)) {
                                str5 = strOptString3;
                            } else {
                                str5 = null;
                            }
                            if (str5 != null) {
                                return new ᛷᛴ(str4, str5, str2, "comment", null);
                            }
                        }
                    }
                } else {
                    String strOptString4 = jSONObject.optString("video_id");
                    if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(strOptString4)) {
                        str3 = strOptString4;
                    } else {
                        str3 = null;
                    }
                    if (str3 != null) {
                        return new ᛷᛴ(str3, null, str2, "video", null);
                    }
                }
            }
        }
        return null;
    }

    public static ᛷᛴ ᲇᛸᛵᛶ(JSONObject jSONObject, String str) {
        String str2;
        String str3;
        String str4;
        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(jSONObject.optString("source"), "yyds")) {
            String strOptString = jSONObject.optString("type", "comment");
            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(strOptString, "comment") || ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(strOptString, "video") || ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(strOptString, "user")) {
                String str5 = ᲈᛵᲇᛶ(strOptString);
                if (str5.equals("user")) {
                    String strOptString2 = jSONObject.optString("uid");
                    if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(strOptString2)) {
                        str4 = strOptString2;
                    } else {
                        str4 = null;
                    }
                    if (str4 != null) {
                        return new ᛷᛴ(str4, null, str, "user", str4);
                    }
                } else {
                    String strOptString3 = jSONObject.optString("awemeId");
                    if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(strOptString3)) {
                        str2 = strOptString3;
                    } else {
                        str2 = null;
                    }
                    if (str2 != null) {
                        String strOptString4 = jSONObject.optString("cid");
                        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(strOptString4)) {
                            strOptString4 = null;
                        }
                        if (strOptString4 != null) {
                            String strOptString5 = jSONObject.optString("uid");
                            if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(strOptString5)) {
                                str3 = strOptString5;
                            } else {
                                str3 = null;
                            }
                            return new ᛷᛴ(str2, strOptString4, str, str5, str3);
                        }
                    }
                }
            }
        }
        return null;
    }

    public static String ᲈᛵᲇᛶ(String str) {
        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str, "video")) {
            return "video";
        }
        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str, "user")) {
            return "user";
        }
        return "comment";
    }
}
