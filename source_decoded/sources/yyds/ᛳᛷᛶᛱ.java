package yyds;

import com.tencent.mmkv.MMKV;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import org.simpleframework.xml.strategy.Name;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛷᛶᛱ {
    public static final ᛳᛷᛶᛱ ᛶᛴᛵᲁ = new ᛳᛷᛶᛱ();
    public static final ᛷᲀᛲᛶ ᲈᛵᲇᛶ = new ᛷᲀᛲᛶ(new ᲁᛲᛷᲁ((byte) 29));

    public static void ᲇᛲᛲᛳ(ArrayList arrayList) {
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ᛶᲇᲇᲇ r1 = (ᛶᲇᲇᲇ) it.next();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(Name.MARK, r1.ᛶᛴᛵᲁ);
                jSONObject.put("text", r1.ᲈᛵᲇᛶ);
                jSONObject.put("voiceId", r1.ᲇᛲᛲᛳ);
                jSONObject.put("voiceName", r1.ᛸᛲᛵᲁ);
                jSONObject.put("audioFilePath", r1.ᲇᛸᛵᛶ);
                jSONObject.put("duration", r1.ᛴᛱᛲᛵ);
                jSONObject.put("createTime", r1.ᛲᛲᛸᲈ);
                jSONArray.put(jSONObject);
            }
            ((MMKV) ᲈᛵᲇᛶ.getValue()).putString("tts_history_list", jSONArray.toString());
        } catch (Exception e) {
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("保存TTS历史记录失败", e);
        }
    }

    public static List ᲈᛵᲇᛶ() {
        String string = ((MMKV) ᲈᛵᲇᛶ.getValue()).getString("tts_history_list", null);
        ᛶᛳᛲᲇ r1 = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
        if (string == null) {
            return r1;
        }
        try {
            JSONArray jSONArray = new JSONArray(string);
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                long j = jSONObject.getLong(Name.MARK);
                String string2 = jSONObject.getString(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-895484046086144L));
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-895505520922624L);
                String string3 = jSONObject.getString(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-895569945432064L));
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-895604305170432L);
                String string4 = jSONObject.getString(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-895668729679872L));
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-895711679352832L);
                String string5 = jSONObject.getString(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-895776103862272L));
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-895836233404416L);
                ᛶᲇᲇᲇ r13 = new ᛶᲇᲇᲇ(j, string2, string3, string4, string5, jSONObject.optLong(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-895900657913856L), 0L), jSONObject.getLong("createTime"));
                String str = r13.ᲇᛸᛵᛶ;
                if (!new File(str).exists()) {
                    String str2 = "历史记录中的文件不存在: " + str;
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                    if (str2.length() != 0) {
                        int length2 = str2.length();
                        int i2 = 0;
                        while (i2 < length2) {
                            int i3 = i2 + 2000;
                            if (i3 > length2) {
                                i3 = length2;
                            }
                            String strSubstring = str2.substring(i2, i3);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                            i2 = i3;
                        }
                    }
                }
                arrayList.add(r13);
            }
            String str3 = "加载了 " + arrayList.size() + " 条历史记录";
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
            if (str3.length() != 0) {
                int length3 = str3.length();
                int i4 = 0;
                while (i4 < length3) {
                    int i5 = i4 + 2000;
                    if (i5 > length3) {
                        i5 = length3;
                    }
                    String strSubstring2 = str3.substring(i4, i5);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring2);
                    i4 = i5;
                }
            }
            return ᲈᛴᛱᛵ.ᛲᛶᲀᲀ(arrayList, new ᲇᛴᲇᛵ((byte) 4));
        } catch (Exception e) {
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("解析TTS历史记录失败", e);
            return r1;
        }
    }

    public static void ᛶᛴᛵᲁ(String str, String str2, String str3, String str4, long j) {
        ᲀᛵᛴᛶ.ᲁᲈᛳᛸ("添加TTS历史记录: " + str3 + ", 路径: " + str4 + ", 时长: " + j + "ms");
        ArrayList arrayList = new ArrayList(ᲈᛵᲇᛶ());
        ᛶᲇᲇᲇ r0 = new ᛶᲇᲇᲇ(System.currentTimeMillis(), str, str2, str3, str4, j, System.currentTimeMillis());
        File file = new File(str4);
        if (!file.exists()) {
            String str5 = ᲁᛸᛵᛴ.ᲇᛸᛵᛶ(-896433233858560L, str4, -941002109489152L);
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(str5);
        } else {
            ᲀᛵᛴᛶ.ᲁᲈᛳᛸ("文件验证成功: 大小 " + file.length() + " bytes");
        }
        int i = 0;
        arrayList.add(0, r0);
        while (arrayList.size() > 20) {
            ᛶᲇᲇᲇ r13 = (ᛶᲇᲇᲇ) arrayList.remove(arrayList.size() - 1);
            try {
                new File(r13.ᲇᛸᛵᛶ).delete();
                String str6 = "删除旧历史记录音频: " + r13.ᲇᛸᛵᛶ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                if (str6.length() != 0) {
                    int length = str6.length();
                    int i2 = 0;
                    while (i2 < length) {
                        int i3 = i2 + 2000;
                        if (i3 > length) {
                            i3 = length;
                        }
                        String strSubstring = str6.substring(i2, i3);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                        i2 = i3;
                    }
                }
            } catch (Exception e) {
                String str7 = "删除历史音频文件失败: " + e.getMessage();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                if (str7.length() != 0) {
                    int length2 = str7.length();
                    int i4 = 0;
                    while (i4 < length2) {
                        int i5 = i4 + 2000;
                        if (i5 > length2) {
                            i5 = length2;
                        }
                        String strSubstring2 = str7.substring(i4, i5);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring2);
                        i4 = i5;
                    }
                }
            }
        }
        ᲇᛲᛲᛳ(arrayList);
        String str8 = "历史记录已保存，当前总数: " + arrayList.size();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
        if (str8.length() != 0) {
            int length3 = str8.length();
            while (i < length3) {
                int i6 = i + 2000;
                if (i6 > length3) {
                    i6 = length3;
                }
                String strSubstring3 = str8.substring(i, i6);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring3);
                i = i6;
            }
        }
    }
}
