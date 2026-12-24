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
/* JADX INFO: loaded from: classes.dex */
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

    /* JADX WARN: Code duplicated, block: B:134:0x0245 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:0x0261 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:141:0x024e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0243 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x0254 A[Catch: Exception -> 0x02e7, all -> 0x03b1, TryCatch #0 {all -> 0x03b1, blocks: (B:7:0x001e, B:61:0x0225, B:64:0x0245, B:65:0x024e, B:67:0x0254, B:69:0x0261, B:70:0x0265, B:71:0x0269, B:95:0x02e9, B:96:0x02ef, B:100:0x02fe, B:104:0x030b, B:108:0x0318, B:109:0x031c, B:111:0x0322, B:112:0x032c, B:114:0x0334, B:116:0x0347, B:117:0x034a, B:115:0x033e, B:107:0x0315, B:103:0x0308, B:99:0x02fb, B:73:0x0275, B:75:0x0284, B:77:0x0293, B:80:0x029a, B:82:0x02a2, B:84:0x02bc, B:86:0x02c3, B:89:0x02c8, B:124:0x0373, B:125:0x03b0, B:15:0x004a, B:17:0x0061, B:19:0x006a, B:21:0x0079, B:23:0x008c, B:24:0x009e, B:25:0x009f, B:27:0x00b8, B:29:0x00be, B:31:0x00e1, B:33:0x00e9, B:35:0x00ef, B:36:0x00f9, B:37:0x011a, B:38:0x011b, B:39:0x0149, B:40:0x014a, B:41:0x0174, B:42:0x0175, B:44:0x0184, B:46:0x018c, B:48:0x0197, B:50:0x01a3, B:51:0x01a9, B:52:0x01bb, B:53:0x01bc, B:57:0x01da, B:54:0x01c6, B:55:0x01d8, B:118:0x034b, B:119:0x035d, B:120:0x035e, B:121:0x036c), top: B:129:0x000e, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0299  */
    /* JADX WARN: Code duplicated, block: B:84:0x02bc A[Catch: Exception -> 0x036d, all -> 0x03b1, TryCatch #1 {Exception -> 0x036d, blocks: (B:7:0x001e, B:61:0x0225, B:95:0x02e9, B:108:0x0318, B:109:0x031c, B:111:0x0322, B:112:0x032c, B:114:0x0334, B:116:0x0347, B:117:0x034a, B:115:0x033e, B:107:0x0315, B:103:0x0308, B:99:0x02fb, B:82:0x02a2, B:84:0x02bc, B:86:0x02c3, B:89:0x02c8, B:15:0x004a, B:17:0x0061, B:19:0x006a, B:21:0x0079, B:23:0x008c, B:24:0x009e, B:25:0x009f, B:27:0x00b8, B:29:0x00be, B:31:0x00e1, B:33:0x00e9, B:35:0x00ef, B:36:0x00f9, B:37:0x011a, B:38:0x011b, B:39:0x0149, B:40:0x014a, B:41:0x0174, B:42:0x0175, B:44:0x0184, B:46:0x018c, B:48:0x0197, B:50:0x01a3, B:51:0x01a9, B:52:0x01bb, B:53:0x01bc, B:57:0x01da, B:54:0x01c6, B:55:0x01d8, B:118:0x034b, B:119:0x035d, B:120:0x035e, B:121:0x036c), top: B:129:0x000e, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x02c3 A[Catch: Exception -> 0x036d, all -> 0x03b1, TryCatch #1 {Exception -> 0x036d, blocks: (B:7:0x001e, B:61:0x0225, B:95:0x02e9, B:108:0x0318, B:109:0x031c, B:111:0x0322, B:112:0x032c, B:114:0x0334, B:116:0x0347, B:117:0x034a, B:115:0x033e, B:107:0x0315, B:103:0x0308, B:99:0x02fb, B:82:0x02a2, B:84:0x02bc, B:86:0x02c3, B:89:0x02c8, B:15:0x004a, B:17:0x0061, B:19:0x006a, B:21:0x0079, B:23:0x008c, B:24:0x009e, B:25:0x009f, B:27:0x00b8, B:29:0x00be, B:31:0x00e1, B:33:0x00e9, B:35:0x00ef, B:36:0x00f9, B:37:0x011a, B:38:0x011b, B:39:0x0149, B:40:0x014a, B:41:0x0174, B:42:0x0175, B:44:0x0184, B:46:0x018c, B:48:0x0197, B:50:0x01a3, B:51:0x01a9, B:52:0x01bb, B:53:0x01bc, B:57:0x01da, B:54:0x01c6, B:55:0x01d8, B:118:0x034b, B:119:0x035d, B:120:0x035e, B:121:0x036c), top: B:129:0x000e, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x02c7  */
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
                        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-894062411911168L));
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
                            throw new IllegalStateException(arrayList4.isEmpty() ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-893761764200448L) : ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-893843368579072L), e);
                        }
                    }
                    ᲈᛶᛸᛱ.ᛶᛴᛵᲁ.getClass();
                    ᲈᛶᛸᛱ.ᛴᛱᛲᛵ(context, list);
                }
                if (jSONObject.has(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-893581375574016L)) && !jSONObject.isNull(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-893671569887232L))) {
                    if (str.length() <= 0) {
                        str = null;
                    }
                    ᲈᛶᛸᛱ.ᲇᛸᛵᛶ(context, str);
                }
                str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-893924972957696L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                if (str2.length() != 0) {
                    length = str2.length();
                    i2 = i;
                    while (i2 < length) {
                        i3 = i2 + 2000;
                        if (i3 > length) {
                            i3 = length;
                        }
                        String strSubstring = str2.substring(i2, i3);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                        i2 = i3;
                    }
                }
                ᲈᛴ.ᲇᛲᛲᛳ.ᲇᛸᛵᛶ(null);
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                zOptBoolean = jSONObject.optBoolean(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-892679432441856L), false);
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-892739561984000L));
                if (jSONArrayOptJSONArray == null) {
                    throw new IllegalArgumentException(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-892782511656960L));
                }
                if (jSONArrayOptJSONArray.length() > 200000) {
                    throw new IllegalArgumentException(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-892864116035584L).toString());
                }
                if (jSONObject.has(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-892911360675840L)) && jSONObject.getInt(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-892975785185280L)) != jSONArrayOptJSONArray.length()) {
                    throw new IllegalArgumentException(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-893040209694720L).toString());
                }
                HashSet hashSet = new HashSet(jSONArrayOptJSONArray.length());
                arrayList = new ArrayList(jSONArrayOptJSONArray.length());
                int length2 = jSONArrayOptJSONArray.length();
                for (int i4 = 0; i4 < length2; i4++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i4);
                    if (jSONObjectOptJSONObject == null) {
                        throw new IllegalArgumentException(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-893087454334976L) + (i4 + 1) + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-893100339236864L));
                    }
                    String strOptString = jSONObjectOptJSONObject.optString(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-893147583877120L));
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-893160468779008L);
                    String string = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(strOptString).toString();
                    if (string.length() <= 0 || string.length() > 256) {
                        throw new IllegalArgumentException((ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-893224893288448L) + (i4 + 1) + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-893237778190336L)).toString());
                    }
                    if (!hashSet.add(string)) {
                        throw new IllegalArgumentException((ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-893293612765184L) + string).toString());
                    }
                    arrayList.add(ᛷᛵᛷᛳ.ᛶᛲᲁᲀ(jSONObjectOptJSONObject));
                }
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-893353742307328L));
                if (jSONArrayOptJSONArray2 == null) {
                    list = null;
                } else {
                    if (jSONArrayOptJSONArray2.length() > 1000) {
                        throw new IllegalArgumentException(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-893400986947584L).toString());
                    }
                    ᛸᛴᛵᲈ r7 = ᛸᲁᛴᛵ.ᲁᲈᛳᛸ();
                    int length3 = jSONArrayOptJSONArray2.length();
                    for (int i5 = 0; i5 < length3; i5++) {
                        String string2 = jSONArrayOptJSONArray2.getString(i5);
                        if (string2.length() > 200) {
                            throw new IllegalArgumentException(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-893448231587840L).toString());
                        }
                        r7.add(string2);
                    }
                    list = ᲈᛴᛱᛵ.ᛳᛱᲈᛳ(ᛸᲁᛴᛵ.ᛸᛲᛵᲁ(r7));
                }
                String strOptString2 = jSONObject.optString(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-893486886293504L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-893577080606720L));
                WardDatabase wardDatabase2 = WardDatabase.ᛷᲈᛸᲀ.ᲈᛵᲇᛶ(context);
                ᲈᲀᲇᛳ r10 = wardDatabase2.ᲁᛱᲇᛳ();
                this.ᛷᲈᛸᲀ = arrayList;
                this.ᲁᲈᛳᛸ = list;
                this.ᛶᛲᲁᲀ = strOptString2;
                this.ᲁᛱᲇᛳ = wardDatabase2;
                this.ᲀᛵᛵᲁ = zOptBoolean;
                this.ᛲᛴᲁᛷ = (byte) 2;
                r10.getClass();
                String str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1344991028318208L);
                WardDatabase wardDatabase3 = r10.ᛶᛴᛵᲁ;
                ᛱᲈᛳᛸ r13 = new ᛱᲈᛳᛸ(str4, (byte) 9);
                i = 0;
                obj2 = ᛸᛴᛷᛷ.ᲁᛵᲀᛵ(wardDatabase3, this, r13, true, false);
                if (obj2 != r8) {
                    str = strOptString2;
                    wardDatabase = wardDatabase2;
                    List list4 = (List) obj2;
                    ᲈᛶᛸᛱ.ᛶᛴᛵᲁ.getClass();
                    list2 = ᲈᛴᛱᛵ.ᛵᲈᛲᛴ(ᲈᛶᛸᛱ.ᲈᛵᲇᛶ(context));
                    String str5 = ᲈᛶᛸᛱ.ᲇᛲᛲᛳ(context);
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
                    if (jSONObject.has(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-893581375574016L))) {
                        if (str.length() <= 0) {
                            str = null;
                        }
                        ᲈᛶᛸᛱ.ᲇᛸᛵᛶ(context, str);
                    }
                    str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-893924972957696L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                    if (str2.length() != 0) {
                        length = str2.length();
                        i2 = i;
                        while (i2 < length) {
                            i3 = i2 + 2000;
                            if (i3 > length) {
                                i3 = length;
                            }
                            String strSubstring2 = str2.substring(i2, i3);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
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
                String str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-893963627663360L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940924800077824L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940959159816192L);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str6, e5);
                throw new Exception(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-894015167270912L) + e5.getMessage(), e5);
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
