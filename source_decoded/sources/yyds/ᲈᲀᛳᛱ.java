package yyds;

import android.content.Context;
import com.ss.android.ugc.awemes.WardDatabase;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᲀᛳᛱ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public byte ᛲᛴᲁᛷ;
    public final /* synthetic */ Context ᛵᛷᛶ;
    public String ᛶᛲᲁᲀ;
    public ArrayList ᛷᲈᛸᲀ;
    public boolean ᲀᛵᛵᲁ;
    public WardDatabase ᲁᛱᲇᛳ;
    public List ᲁᲈᛳᛸ;
    public final /* synthetic */ JSONObject ᲇᲈᛱᛵ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᲈᲀᛳᛱ(JSONObject jSONObject, Context context, ᛲᛲᛷ r3) {
        super(2, r3);
        this.ᲇᲈᛱᛵ = jSONObject;
        this.ᛵᛷᛶ = context;
    }

    /* JADX WARN: Code duplicated, block: B:136:0x01d5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:0x01f1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:141:0x01de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x01d3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x01e4 A[Catch: Exception -> 0x0251, all -> 0x02e8, TryCatch #2 {all -> 0x02e8, blocks: (B:7:0x001e, B:61:0x01b5, B:64:0x01d5, B:65:0x01de, B:67:0x01e4, B:69:0x01f1, B:70:0x01f5, B:71:0x01f9, B:95:0x0253, B:96:0x0259, B:100:0x0268, B:104:0x0275, B:108:0x0282, B:109:0x0286, B:111:0x028c, B:112:0x0296, B:116:0x02a3, B:117:0x02a6, B:107:0x027f, B:103:0x0272, B:99:0x0265, B:73:0x0205, B:75:0x020d, B:77:0x0215, B:80:0x021c, B:82:0x0224, B:84:0x022e, B:86:0x0235, B:89:0x023a, B:124:0x02c1, B:125:0x02e7, B:15:0x0043, B:17:0x0053, B:19:0x005c, B:21:0x0064, B:23:0x0070, B:24:0x007b, B:25:0x007c, B:27:0x0095, B:29:0x009b, B:31:0x00be, B:33:0x00c6, B:35:0x00cc, B:36:0x00d6, B:37:0x00f0, B:38:0x00f1, B:39:0x0111, B:40:0x0112, B:41:0x012e, B:42:0x012f, B:44:0x0137, B:46:0x013f, B:48:0x014a, B:50:0x0156, B:51:0x015c, B:52:0x0167, B:53:0x0168, B:57:0x017f, B:54:0x0172, B:55:0x017d, B:118:0x02a7, B:119:0x02b2, B:120:0x02b3, B:121:0x02ba), top: B:131:0x000e, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x021b  */
    /* JADX WARN: Code duplicated, block: B:84:0x022e A[Catch: Exception -> 0x02bb, all -> 0x02e8, TryCatch #1 {Exception -> 0x02bb, blocks: (B:7:0x001e, B:61:0x01b5, B:95:0x0253, B:108:0x0282, B:109:0x0286, B:111:0x028c, B:112:0x0296, B:116:0x02a3, B:117:0x02a6, B:107:0x027f, B:103:0x0272, B:99:0x0265, B:82:0x0224, B:84:0x022e, B:86:0x0235, B:89:0x023a, B:15:0x0043, B:17:0x0053, B:19:0x005c, B:21:0x0064, B:23:0x0070, B:24:0x007b, B:25:0x007c, B:27:0x0095, B:29:0x009b, B:31:0x00be, B:33:0x00c6, B:35:0x00cc, B:36:0x00d6, B:37:0x00f0, B:38:0x00f1, B:39:0x0111, B:40:0x0112, B:41:0x012e, B:42:0x012f, B:44:0x0137, B:46:0x013f, B:48:0x014a, B:50:0x0156, B:51:0x015c, B:52:0x0167, B:53:0x0168, B:57:0x017f, B:54:0x0172, B:55:0x017d, B:118:0x02a7, B:119:0x02b2, B:120:0x02b3, B:121:0x02ba), top: B:131:0x000e, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x0235 A[Catch: Exception -> 0x02bb, all -> 0x02e8, TryCatch #1 {Exception -> 0x02bb, blocks: (B:7:0x001e, B:61:0x01b5, B:95:0x0253, B:108:0x0282, B:109:0x0286, B:111:0x028c, B:112:0x0296, B:116:0x02a3, B:117:0x02a6, B:107:0x027f, B:103:0x0272, B:99:0x0265, B:82:0x0224, B:84:0x022e, B:86:0x0235, B:89:0x023a, B:15:0x0043, B:17:0x0053, B:19:0x005c, B:21:0x0064, B:23:0x0070, B:24:0x007b, B:25:0x007c, B:27:0x0095, B:29:0x009b, B:31:0x00be, B:33:0x00c6, B:35:0x00cc, B:36:0x00d6, B:37:0x00f0, B:38:0x00f1, B:39:0x0111, B:40:0x0112, B:41:0x012e, B:42:0x012f, B:44:0x0137, B:46:0x013f, B:48:0x014a, B:50:0x0156, B:51:0x015c, B:52:0x0167, B:53:0x0168, B:57:0x017f, B:54:0x0172, B:55:0x017d, B:118:0x02a7, B:119:0x02b2, B:120:0x02b3, B:121:0x02ba), top: B:131:0x000e, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x0239  */
    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) {
        boolean zOptBoolean;
        ArrayList arrayList;
        List list;
        int i;
        Object obj2;
        String str;
        WardDatabase wardDatabase;
        List list2;
        String str2;
        int length;
        int i2;
        int i3;
        ArrayList arrayList2;
        byte b = this.ᛲᛴᲁᛷ;
        byte b2 = 2;
        Context context = this.ᛵᛷᛶ;
        JSONObject jSONObject = this.ᲇᲈᛱᛵ;
        ᛱᲇᛶ r8 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        try {
            try {
                if (b == 0) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    ᲈᛶᛶᛳ r1 = ᲈᛴ.ᲇᛲᛲᛳ;
                    this.ᛲᛴᲁᛷ = (byte) 1;
                    if (r1.ᛸᛲᛵᲁ(this) != r8) {
                    }
                    return r8;
                }
                if (b == 1) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                } else {
                    if (b != 2) {
                        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    zOptBoolean = this.ᲀᛵᛵᲁ;
                    wardDatabase = this.ᲁᛱᲇᛳ;
                    str = this.ᛶᛲᲁᲀ;
                    list = this.ᲁᲈᛳᛸ;
                    ArrayList arrayList3 = this.ᛷᲈᛸᲀ;
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    arrayList = arrayList3;
                    i = 0;
                    obj2 = obj;
                }
                List list3 = (List) obj2;
                ᲈᛶᛸᛱ.ᛶᛴᛵᲁ.getClass();
                list2 = ᲈᛴᛱᛵ.ᛵᲈᛲᛴ(ᲈᛶᛸᛱ.ᲈᛵᲇᛶ(context));
                String str3 = ᲈᛶᛸᛱ.ᲇᛲᛲᛳ(context);
                wardDatabase.ᲁᲈᛳᛸ(new ᲀᛲᛳᲁ(b2, wardDatabase, arrayList, zOptBoolean));
                if (list != null) {
                    if (zOptBoolean) {
                        try {
                            arrayList2 = new ArrayList();
                            for (Object obj3 : list2) {
                                if (!list.contains((String) obj3)) {
                                    arrayList2.add(obj3);
                                }
                            }
                            list = ᲈᛴᛱᛵ.ᲈᛵᛷᛶ(list, arrayList2);
                        } catch (Exception e) {
                            ArrayList arrayList4 = new ArrayList(3);
                            try {
                                wardDatabase.ᲁᲈᛳᛸ(new ᲈᲈᲁᲀ(wardDatabase, list3, (byte) 25));
                            } catch (Exception e2) {
                                arrayList4.add(e2);
                            }
                            try {
                                ᲈᛶᛸᛱ.ᛶᛴᛵᲁ.getClass();
                                ᲈᛶᛸᛱ.ᛴᛱᛲᛵ(context, list2);
                            } catch (Exception e3) {
                                arrayList4.add(e3);
                            }
                            try {
                                ᲈᛶᛸᛱ.ᛶᛴᛵᲁ.getClass();
                                ᲈᛶᛸᛱ.ᲇᛸᛵᛶ(context, str3);
                            } catch (Exception e4) {
                                arrayList4.add(e4);
                            }
                            Iterator it = arrayList4.iterator();
                            while (it.hasNext()) {
                                e.addSuppressed((Throwable) it.next());
                            }
                            throw new IllegalStateException(arrayList4.isEmpty() ? "分类恢复失败，插眼数据库和分类已回滚" : "分类恢复失败，且运行时补偿回滚不完整", e);
                        }
                    }
                    ᲈᛶᛸᛱ.ᛶᛴᛵᲁ.getClass();
                    ᲈᛶᛸᛱ.ᛴᛱᛲᛵ(context, list);
                }
                if (jSONObject.has("lastSelectedCategory") && !jSONObject.isNull("lastSelectedCategory")) {
                    if (str.length() <= 0) {
                        str = null;
                    }
                    ᲈᛶᛸᛱ.ᲇᛸᛵᛶ(context, str);
                }
                str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-893924972957696L);
                if (str2.length() != 0) {
                    length = str2.length();
                    i2 = i;
                    while (i2 < length) {
                        i3 = i2 + 2000;
                        if (i3 > length) {
                            i3 = length;
                        }
                        String strSubstring = str2.substring(i2, i3);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                        i2 = i3;
                    }
                }
                ᲈᛴ.ᲇᛲᛲᛳ.ᲇᛸᛵᛶ(null);
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                zOptBoolean = jSONObject.optBoolean(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-892679432441856L), false);
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("wardItems");
                if (jSONArrayOptJSONArray == null) {
                    throw new IllegalArgumentException("备份中缺少 wardItems 数组");
                }
                if (jSONArrayOptJSONArray.length() > 200000) {
                    throw new IllegalArgumentException("插眼数据条数超过上限".toString());
                }
                if (jSONObject.has("wardItemsCount") && jSONObject.getInt("wardItemsCount") != jSONArrayOptJSONArray.length()) {
                    throw new IllegalArgumentException("插眼数据条数校验失败".toString());
                }
                HashSet hashSet = new HashSet(jSONArrayOptJSONArray.length());
                arrayList = new ArrayList(jSONArrayOptJSONArray.length());
                int length2 = jSONArrayOptJSONArray.length();
                for (int i4 = 0; i4 < length2; i4++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i4);
                    if (jSONObjectOptJSONObject == null) {
                        throw new IllegalArgumentException("第 " + (i4 + 1) + " 条插眼数据格式无效");
                    }
                    String strOptString = jSONObjectOptJSONObject.optString(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-893147583877120L));
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-893160468779008L);
                    String string = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(strOptString).toString();
                    if (string.length() <= 0 || string.length() > 256) {
                        throw new IllegalArgumentException(("第 " + (i4 + 1) + " 条插眼数据 ID 无效").toString());
                    }
                    if (!hashSet.add(string)) {
                        throw new IllegalArgumentException(("插眼数据包含重复 ID: " + string).toString());
                    }
                    arrayList.add(ᛷᛵᛷᛳ.ᛶᛲᲁᲀ(jSONObjectOptJSONObject));
                }
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("categories");
                if (jSONArrayOptJSONArray2 == null) {
                    list = null;
                } else {
                    if (jSONArrayOptJSONArray2.length() > 1000) {
                        throw new IllegalArgumentException("插眼分类数量超过上限".toString());
                    }
                    ᛸᛴᛵᲈ r7 = ᛸᲁᛴᛵ.ᲁᲈᛳᛸ();
                    int length3 = jSONArrayOptJSONArray2.length();
                    for (int i5 = 0; i5 < length3; i5++) {
                        String string2 = jSONArrayOptJSONArray2.getString(i5);
                        if (string2.length() > 200) {
                            throw new IllegalArgumentException("插眼分类名称过长".toString());
                        }
                        r7.add(string2);
                    }
                    list = ᲈᛴᛱᛵ.ᛳᛱᲈᛳ(ᛸᲁᛴᛵ.ᛸᛲᛵᲁ(r7));
                }
                String strOptString2 = jSONObject.optString("lastSelectedCategory", "");
                WardDatabase wardDatabase2 = WardDatabase.ᛷᲈᛸᲀ.ᲈᛵᲇᛶ(context);
                ᲈᲀᲇᛳ r10 = wardDatabase2.ᲁᛱᲇᛳ();
                this.ᛷᲈᛸᲀ = arrayList;
                this.ᲁᲈᛳᛸ = list;
                this.ᛶᛲᲁᲀ = strOptString2;
                this.ᲁᛱᲇᛳ = wardDatabase2;
                this.ᲀᛵᛵᲁ = zOptBoolean;
                this.ᛲᛴᲁᛷ = (byte) 2;
                r10.getClass();
                i = 0;
                obj2 = ᛸᛴᛷᛷ.ᲁᛵᲀᛵ(r10.ᛶᛴᛵᲁ, this, new ᛱᲈᛳᛸ("SELECT * FROM ward_items ORDER BY saveTime DESC", (byte) 9), true, false);
                if (obj2 != r8) {
                    str = strOptString2;
                    wardDatabase = wardDatabase2;
                    List list4 = (List) obj2;
                    ᲈᛶᛸᛱ.ᛶᛴᛵᲁ.getClass();
                    list2 = ᲈᛴᛱᛵ.ᛵᲈᛲᛴ(ᲈᛶᛸᛱ.ᲈᛵᲇᛶ(context));
                    String str4 = ᲈᛶᛸᛱ.ᲇᛲᛲᛳ(context);
                    wardDatabase.ᲁᲈᛳᛸ(new ᲀᛲᛳᲁ(b2, wardDatabase, arrayList, zOptBoolean));
                    if (list != null) {
                        if (zOptBoolean) {
                            arrayList2 = new ArrayList();
                            while (r1.hasNext()) {
                                if (!list.contains((String) obj3)) {
                                    arrayList2.add(obj3);
                                }
                            }
                            list = ᲈᛴᛱᛵ.ᲈᛵᛷᛶ(list, arrayList2);
                        }
                        ᲈᛶᛸᛱ.ᛶᛴᛵᲁ.getClass();
                        ᲈᛶᛸᛱ.ᛴᛱᛲᛵ(context, list);
                    }
                    if (jSONObject.has("lastSelectedCategory")) {
                        if (str.length() <= 0) {
                            str = null;
                        }
                        ᲈᛶᛸᛱ.ᲇᛸᛵᛶ(context, str);
                    }
                    str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-893924972957696L);
                    if (str2.length() != 0) {
                        length = str2.length();
                        i2 = i;
                        while (i2 < length) {
                            i3 = i2 + 2000;
                            if (i3 > length) {
                                i3 = length;
                            }
                            String strSubstring2 = str2.substring(i2, i3);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring2);
                            i2 = i3;
                        }
                    }
                    ᲈᛴ.ᲇᛲᛲᛳ.ᲇᛸᛵᛶ(null);
                    return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                }
                return r8;
            } catch (Exception e5) {
                String str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-893963627663360L);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str5, e5);
                throw new Exception("恢复插眼数据失败: " + e5.getMessage(), e5);
            }
        } catch (Throwable th) {
            ᲈᛴ.ᲇᛲᛲᛳ.ᲇᛸᛵᛶ(null);
            throw th;
        }
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        return ((ᲈᲀᛳᛱ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r3) {
        return new ᲈᲀᛳᛱ(this.ᲇᲈᛱᛵ, this.ᛵᛷᛶ, r3);
    }
}
