package yyds;

import android.net.Uri;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᲀᛷᛴ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public boolean ᛲᛴᲁᛷ;
    public /* synthetic */ Object ᛵᛷᛶ;
    public JSONObject ᛶᛲᲁᲀ;
    public List ᛷᲈᛸᲀ;
    public final /* synthetic */ ᛶᛱᛴᛶ ᛸᛳᛶᲁ;
    public ᲇᲁᛱᛱ ᲀᛵᛵᲁ;
    public Exception ᲁᛱᲇᛳ;
    public final /* synthetic */ ᛴᛳᲁᛱ ᲁᛵᲀᛵ;
    public ArrayList ᲁᲈᛳᛸ;
    public byte ᲇᲈᛱᛵ;
    public final /* synthetic */ Uri ᲈᛶᛱᛳ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛱᲀᛷᛴ(Uri uri, ᛲᛲᛷ r2, ᛴᛳᲁᛱ r3, ᛶᛱᛴᛶ r4) {
        super(2, r2);
        this.ᛸᛳᛶᲁ = r4;
        this.ᲁᛵᲀᛵ = r3;
        this.ᲈᛶᛱᛳ = uri;
    }

    /* JADX WARN: Code duplicated, block: B:118:0x0292 A[Catch: Exception -> 0x02b2, TryCatch #5 {Exception -> 0x02b2, blocks: (B:116:0x028c, B:118:0x0292, B:121:0x029e, B:122:0x02a5, B:123:0x02a6, B:124:0x02b0, B:115:0x0286, B:78:0x01d0, B:80:0x01d6, B:85:0x01e6, B:88:0x01f6, B:90:0x0229, B:92:0x0230, B:95:0x0235, B:96:0x0243, B:97:0x024a, B:104:0x0255, B:125:0x02b1, B:21:0x005e, B:41:0x00e9, B:22:0x0065, B:27:0x00a5, B:31:0x00b0, B:32:0x00b7, B:33:0x00b8, B:35:0x00c6, B:38:0x00cc, B:25:0x0073), top: B:135:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:120:0x029c  */
    /* JADX WARN: Code duplicated, block: B:123:0x02a6 A[Catch: Exception -> 0x02b2, TryCatch #5 {Exception -> 0x02b2, blocks: (B:116:0x028c, B:118:0x0292, B:121:0x029e, B:122:0x02a5, B:123:0x02a6, B:124:0x02b0, B:115:0x0286, B:78:0x01d0, B:80:0x01d6, B:85:0x01e6, B:88:0x01f6, B:90:0x0229, B:92:0x0230, B:95:0x0235, B:96:0x0243, B:97:0x024a, B:104:0x0255, B:125:0x02b1, B:21:0x005e, B:41:0x00e9, B:22:0x0065, B:27:0x00a5, B:31:0x00b0, B:32:0x00b7, B:33:0x00b8, B:35:0x00c6, B:38:0x00cc, B:25:0x0073), top: B:135:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:140:0x0235 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x00f7 A[Catch: Exception -> 0x024e, TryCatch #0 {Exception -> 0x024e, blocks: (B:44:0x00f3, B:46:0x00f7, B:48:0x00fb, B:59:0x0170, B:61:0x0174, B:62:0x017b), top: B:130:0x00f3 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00fb A[Catch: Exception -> 0x024e, TRY_LEAVE, TryCatch #0 {Exception -> 0x024e, blocks: (B:44:0x00f3, B:46:0x00f7, B:48:0x00fb, B:59:0x0170, B:61:0x0174, B:62:0x017b), top: B:130:0x00f3 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0170 A[Catch: Exception -> 0x024e, TRY_ENTER, TryCatch #0 {Exception -> 0x024e, blocks: (B:44:0x00f3, B:46:0x00f7, B:48:0x00fb, B:59:0x0170, B:61:0x0174, B:62:0x017b), top: B:130:0x00f3 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0174 A[Catch: Exception -> 0x024e, TryCatch #0 {Exception -> 0x024e, blocks: (B:44:0x00f3, B:46:0x00f7, B:48:0x00fb, B:59:0x0170, B:61:0x0174, B:62:0x017b), top: B:130:0x00f3 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0182 A[Catch: Exception -> 0x024b, TryCatch #3 {Exception -> 0x024b, blocks: (B:15:0x003d, B:71:0x01b7, B:18:0x0050, B:64:0x017e, B:66:0x0182, B:68:0x0186, B:73:0x01c1, B:75:0x01c5, B:76:0x01cc), top: B:135:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0186 A[Catch: Exception -> 0x024b, TryCatch #3 {Exception -> 0x024b, blocks: (B:15:0x003d, B:71:0x01b7, B:18:0x0050, B:64:0x017e, B:66:0x0182, B:68:0x0186, B:73:0x01c1, B:75:0x01c5, B:76:0x01cc), top: B:135:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:73:0x01c1 A[Catch: Exception -> 0x024b, TryCatch #3 {Exception -> 0x024b, blocks: (B:15:0x003d, B:71:0x01b7, B:18:0x0050, B:64:0x017e, B:66:0x0182, B:68:0x0186, B:73:0x01c1, B:75:0x01c5, B:76:0x01cc), top: B:135:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x01c5 A[Catch: Exception -> 0x024b, TryCatch #3 {Exception -> 0x024b, blocks: (B:15:0x003d, B:71:0x01b7, B:18:0x0050, B:64:0x017e, B:66:0x0182, B:68:0x0186, B:73:0x01c1, B:75:0x01c5, B:76:0x01cc), top: B:135:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x01d6 A[Catch: Exception -> 0x02b2, TryCatch #5 {Exception -> 0x02b2, blocks: (B:116:0x028c, B:118:0x0292, B:121:0x029e, B:122:0x02a5, B:123:0x02a6, B:124:0x02b0, B:115:0x0286, B:78:0x01d0, B:80:0x01d6, B:85:0x01e6, B:88:0x01f6, B:90:0x0229, B:92:0x0230, B:95:0x0235, B:96:0x0243, B:97:0x024a, B:104:0x0255, B:125:0x02b1, B:21:0x005e, B:41:0x00e9, B:22:0x0065, B:27:0x00a5, B:31:0x00b0, B:32:0x00b7, B:33:0x00b8, B:35:0x00c6, B:38:0x00cc, B:25:0x0073), top: B:135:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:83:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:85:0x01e6 A[Catch: Exception -> 0x02b2, TryCatch #5 {Exception -> 0x02b2, blocks: (B:116:0x028c, B:118:0x0292, B:121:0x029e, B:122:0x02a5, B:123:0x02a6, B:124:0x02b0, B:115:0x0286, B:78:0x01d0, B:80:0x01d6, B:85:0x01e6, B:88:0x01f6, B:90:0x0229, B:92:0x0230, B:95:0x0235, B:96:0x0243, B:97:0x024a, B:104:0x0255, B:125:0x02b1, B:21:0x005e, B:41:0x00e9, B:22:0x0065, B:27:0x00a5, B:31:0x00b0, B:32:0x00b7, B:33:0x00b8, B:35:0x00c6, B:38:0x00cc, B:25:0x0073), top: B:135:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:90:0x0229 A[Catch: Exception -> 0x02b2, TryCatch #5 {Exception -> 0x02b2, blocks: (B:116:0x028c, B:118:0x0292, B:121:0x029e, B:122:0x02a5, B:123:0x02a6, B:124:0x02b0, B:115:0x0286, B:78:0x01d0, B:80:0x01d6, B:85:0x01e6, B:88:0x01f6, B:90:0x0229, B:92:0x0230, B:95:0x0235, B:96:0x0243, B:97:0x024a, B:104:0x0255, B:125:0x02b1, B:21:0x005e, B:41:0x00e9, B:22:0x0065, B:27:0x00a5, B:31:0x00b0, B:32:0x00b7, B:33:0x00b8, B:35:0x00c6, B:38:0x00cc, B:25:0x0073), top: B:135:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0230 A[Catch: Exception -> 0x02b2, TryCatch #5 {Exception -> 0x02b2, blocks: (B:116:0x028c, B:118:0x0292, B:121:0x029e, B:122:0x02a5, B:123:0x02a6, B:124:0x02b0, B:115:0x0286, B:78:0x01d0, B:80:0x01d6, B:85:0x01e6, B:88:0x01f6, B:90:0x0229, B:92:0x0230, B:95:0x0235, B:96:0x0243, B:97:0x024a, B:104:0x0255, B:125:0x02b1, B:21:0x005e, B:41:0x00e9, B:22:0x0065, B:27:0x00a5, B:31:0x00b0, B:32:0x00b7, B:33:0x00b8, B:35:0x00c6, B:38:0x00cc, B:25:0x0073), top: B:135:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x0234  */
    /* JADX WARN: Code duplicated, block: B:96:0x0243 A[Catch: Exception -> 0x02b2, TryCatch #5 {Exception -> 0x02b2, blocks: (B:116:0x028c, B:118:0x0292, B:121:0x029e, B:122:0x02a5, B:123:0x02a6, B:124:0x02b0, B:115:0x0286, B:78:0x01d0, B:80:0x01d6, B:85:0x01e6, B:88:0x01f6, B:90:0x0229, B:92:0x0230, B:95:0x0235, B:96:0x0243, B:97:0x024a, B:104:0x0255, B:125:0x02b1, B:21:0x005e, B:41:0x00e9, B:22:0x0065, B:27:0x00a5, B:31:0x00b0, B:32:0x00b7, B:33:0x00b8, B:35:0x00c6, B:38:0x00cc, B:25:0x0073), top: B:135:0x0015 }] */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0126, code lost:
    
        if (r2 != r15) goto L51;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [byte] */
    /* JADX WARN: Type inference failed for: r2v25, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v14, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v2, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v9 */
    @Override // yyds.ᛲᛲᛷᛲ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object ᛲᛴᲁᛷ(Object obj) {
        ?? r3;
        ?? r4;
        Exception exc;
        Exception exc2;
        Object obj2;
        Object obj3;
        Throwable th;
        String message;
        Object obj4;
        ᲇᲁᛱᛱ r9;
        ᲇᲁᛱᛱ r11;
        ArrayList arrayList;
        List list;
        Object obj5;
        List list2;
        ArrayList arrayList2;
        JSONObject jSONObject;
        Object obj6;
        ?? r5;
        ?? r2;
        ArrayList arrayList3;
        List list3;
        JSONObject jSONObject2;
        ᛷᲀᛸᛱ r6;
        ᛵᛱᛲᛴ r7;
        List list4;
        ArrayList arrayList4;
        String str;
        String strConcat;
        int length;
        int i;
        int i2;
        ᛷᲈᛱᲈ r0 = (ᛷᲈᛱᲈ) this.ᛵᛷᛶ;
        ?? r8 = this.ᲇᲈᛱᛵ;
        byte b = 3;
        boolean z = true;
        z = true;
        z = true;
        ᛴᛳᲁᛱ r12 = this.ᲁᛵᲀᛵ;
        ᛶᛱᛴᛶ r10 = this.ᛸᛳᛶᲁ;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        ᛱᲇᛶ r15 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        try {
            try {
                if (r8 == 0) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    String str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-357474967752704L);
                    ᛲᲁᛴᛸ r13 = ᛶᛱᛴᛶ.ᲇᛸᛵᛶ;
                    r10.ᛶᛴᛵᲁ.runOnUiThread(new ᲈᲁᛲᲀ(r10, str2, (byte) 0));
                    r10.ᲁᲈᲁᛶ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-357526507360256L));
                    ᛳᛶᲈᲇ r14 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                    ᛷᲀᛸᛱ r16 = ᛷᲀᛸᛱ.ᛲᛲᛸᲈ;
                    ᛶᛵᛱᛶ r17 = new ᛶᛵᛱᛶ(r10, this.ᲈᛶᛱᛳ, r12, z2 ? 1 : 0, (byte) 5);
                    this.ᛵᛷᛶ = r0;
                    this.ᲇᲈᛱᛵ = (byte) 1;
                    obj4 = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r16, r17, this);
                    if (obj4 != r15) {
                    }
                    return r15;
                }
                if (r8 == 1) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    obj4 = obj;
                } else if (r8 == 2) {
                    arrayList2 = this.ᲁᲈᛳᛸ;
                    list2 = this.ᛷᲈᛸᲀ;
                    r9 = this.ᲀᛵᛵᲁ;
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    obj5 = obj;
                    r11 = r9;
                    list = list2;
                    arrayList = arrayList2;
                    r3 = (JSONObject) obj5;
                    try {
                        if (r12.ᲀᛵᛵᲁ) {
                            jSONObject = r11.ᛶᛴᛵᲁ;
                            if (jSONObject != null) {
                                String str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-357633881542656L);
                                ᛲᲁᛴᛸ r18 = ᛶᛱᛴᛶ.ᲇᛸᛵᛶ;
                                r10.ᲁᲈᲁᛶ(str3);
                                try {
                                    ᛳᛶᲈᲇ r19 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                                    ᛷᲀᛸᛱ r20 = ᛷᲀᛸᛱ.ᛲᛲᛸᲈ;
                                    ᛸᲀᛳᲈ r110 = new ᛸᲀᛳᲈ(r10, jSONObject, z4 ? 1 : 0, z ? (byte) 1 : (byte) 0);
                                    this.ᛵᛷᛶ = r0;
                                    this.ᲀᛵᛵᲁ = r11;
                                    this.ᛷᲈᛸᲀ = list;
                                    this.ᲁᲈᛳᛸ = arrayList;
                                    this.ᛶᛲᲁᲀ = r3;
                                    this.ᲁᛱᲇᛳ = null;
                                    this.ᛲᛴᲁᛷ = true;
                                    this.ᲇᲈᛱᛵ = (byte) 3;
                                    obj6 = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r20, r110, this);
                                    r3 = r3;
                                } catch (Exception e) {
                                    e = e;
                                    exc = e;
                                    r4 = r3;
                                    if (z) {
                                        throw exc;
                                    }
                                    throw exc;
                                }
                            } else if (r12 == ᛴᛳᲁᛱ.ᛶᛲᲁᲀ) {
                                throw new IllegalArgumentException("文件中未找到配置数据");
                            }
                            return r15;
                        }
                        z = false;
                        r5 = r3;
                        r2 = r5;
                        if (r12.ᛷᲈᛸᲀ) {
                            jSONObject2 = r11.ᲈᛵᲇᛶ;
                            if (jSONObject2 != null) {
                                String str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-357797090299904L);
                                ᛲᲁᛴᛸ r21 = ᛶᛱᛴᛶ.ᲇᛸᛵᛶ;
                                r10.ᲁᲈᲁᛶ(str4);
                                ᛳᛶᲈᲇ r22 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                                r6 = ᛷᲀᛸᛱ.ᛲᛲᛸᲈ;
                                r7 = new ᛵᛱᛲᛴ(r10, jSONObject2, z6 ? 1 : 0, (byte) 13);
                                this.ᛵᛷᛶ = r0;
                                this.ᲀᛵᛵᲁ = null;
                                this.ᛷᲈᛸᲀ = list;
                                this.ᲁᲈᛳᛸ = arrayList;
                                this.ᛶᛲᲁᲀ = r2;
                                this.ᲁᛱᲇᛳ = null;
                                this.ᛲᛴᲁᛷ = z;
                                this.ᲇᲈᛱᛵ = (byte) 4;
                                if (ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r6, r7, this) != r15) {
                                    arrayList3 = arrayList;
                                    list4 = list;
                                }
                                return r15;
                            }
                            if (r12 == ᛴᛳᲁᛱ.ᲁᛱᲇᛳ) {
                                throw new IllegalArgumentException("文件中未找到插眼数据");
                            }
                        }
                        arrayList3 = arrayList;
                        list3 = list;
                        if (list3.isEmpty()) {
                            throw new IllegalArgumentException("文件中未找到可恢复的数据");
                        }
                        ᛲᲁᛴᛸ r1 = ᛶᛱᛴᛶ.ᲇᛸᛵᛶ;
                        r10.ᛶᛴᛵᲁ();
                        if (arrayList3.isEmpty()) {
                            arrayList4 = null;
                        } else {
                            arrayList4 = arrayList3;
                        }
                        if (arrayList4 != null) {
                        }
                        if (str == null) {
                            str = "";
                        }
                        ᛱᛶᲀᲁ.ᛶᲈᛸ("恢复成功: " + ᲈᛴᛱᛵ.ᛲᛲᛱᲀ(list3, "、", null, null, null, 62) + str);
                        strConcat = r12.ᛴᛱᛲᛵ.concat("恢复成功");
                        if (strConcat.length() != 0) {
                            length = strConcat.length();
                            i = 0;
                            while (i < length) {
                                i2 = i + 2000;
                                if (i2 > length) {
                                    i2 = length;
                                }
                                String strSubstring = strConcat.substring(i, i2);
                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                                i = i2;
                            }
                        }
                        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                    } catch (Exception e2) {
                        exc = e2;
                        z = false;
                        r4 = r3;
                        if (z || r4 == 0) {
                            throw exc;
                        }
                        ᛲᲁᛴᛸ r23 = ᛶᛱᛴᛶ.ᲇᛸᛵᛶ;
                        r10.ᲁᲈᲁᛶ("恢复失败，正在回滚模块配置...");
                        try {
                            ᛳᛶᲈᲇ r24 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                            ᛷᲀᛸᛱ r25 = ᛷᲀᛸᛱ.ᛲᛲᛸᲈ;
                            ᛸᲀᛳᲈ r26 = new ᛸᲀᛳᲈ(r10, r4, z5 ? 1 : 0, (byte) 0);
                            this.ᛵᛷᛶ = null;
                            this.ᲀᛵᛵᲁ = null;
                            this.ᛷᲈᛸᲀ = null;
                            this.ᲁᲈᛳᛸ = null;
                            this.ᛶᛲᲁᲀ = null;
                            this.ᲁᛱᲇᛳ = exc;
                            this.ᛲᛴᲁᛷ = z;
                            this.ᲇᲈᛱᛵ = (byte) 5;
                            obj2 = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r25, r26, this);
                            if (obj2 != r15) {
                                exc2 = exc;
                                obj3 = (ᲁᲈᲈᛴ) obj2;
                                th = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj3);
                                if (th == null) {
                                    ᛷᛵᛷᛳ.ᲇᛸᛵᛶ(exc2, th);
                                    throw new IllegalStateException("恢复失败且模块配置回滚失败，请重新导入备份", exc2);
                                }
                                message = exc2.getMessage();
                                if (message == null) {
                                    message = "未知错误";
                                }
                                throw new IllegalStateException("后续数据恢复失败，模块配置已回滚: ".concat(message), exc2);
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            exc2 = exc;
                            obj3 = new ᛴᲇᛴᛶ(th);
                        }
                    }
                } else {
                    if (r8 == 3) {
                        z = this.ᛲᛴᲁᛷ;
                        JSONObject jSONObject3 = this.ᛶᛲᲁᲀ;
                        arrayList = this.ᲁᲈᛳᛸ;
                        list = this.ᛷᲈᛸᲀ;
                        r11 = this.ᲀᛵᛵᲁ;
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                        r3 = jSONObject3;
                        obj6 = obj;
                        ᲁᲈᲈᛴ r27 = (ᲁᲈᲈᛴ) obj6;
                        if (!r27.ᛶᛴᛵᲁ.isEmpty()) {
                            arrayList.add(ᲈᛴᛱᛵ.ᛲᛲᛱᲀ(r27.ᛶᛴᛵᲁ, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-357685421150208L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-357694011084800L), null, new ᛴᲈᛶᛱ(b), 28));
                        }
                        list.add(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-357736960757760L));
                        r5 = r3;
                        r2 = r5;
                        if (r12.ᛷᲈᛸᲀ) {
                            jSONObject2 = r11.ᲈᛵᲇᛶ;
                            if (jSONObject2 != null) {
                                String str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-357797090299904L);
                                ᛲᲁᛴᛸ r28 = ᛶᛱᛴᛶ.ᲇᛸᛵᛶ;
                                r10.ᲁᲈᲁᛶ(str5);
                                ᛳᛶᲈᲇ r29 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                                r6 = ᛷᲀᛸᛱ.ᛲᛲᛸᲈ;
                                r7 = new ᛵᛱᛲᛴ(r10, jSONObject2, z6 ? 1 : 0, (byte) 13);
                                this.ᛵᛷᛶ = r0;
                                this.ᲀᛵᛵᲁ = null;
                                this.ᛷᲈᛸᲀ = list;
                                this.ᲁᲈᛳᛸ = arrayList;
                                this.ᛶᛲᲁᲀ = r2;
                                this.ᲁᛱᲇᛳ = null;
                                this.ᛲᛴᲁᛷ = z;
                                this.ᲇᲈᛱᛵ = (byte) 4;
                                if (ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r6, r7, this) != r15) {
                                    arrayList3 = arrayList;
                                    list4 = list;
                                }
                                return r15;
                            }
                            if (r12 == ᛴᛳᲁᛱ.ᲁᛱᲇᛳ) {
                                throw new IllegalArgumentException("文件中未找到插眼数据");
                            }
                        }
                        arrayList3 = arrayList;
                        list3 = list;
                        if (list3.isEmpty()) {
                            throw new IllegalArgumentException("文件中未找到可恢复的数据");
                        }
                        ᛲᲁᛴᛸ r30 = ᛶᛱᛴᛶ.ᲇᛸᛵᛶ;
                        r10.ᛶᛴᛵᲁ();
                        if (arrayList3.isEmpty()) {
                            arrayList4 = arrayList3;
                        } else {
                            arrayList4 = null;
                        }
                        str = arrayList4 != null ? ᲈᛴᛱᛵ.ᛲᛲᛱᲀ(arrayList4, "\n", "\n", null, null, 60) : null;
                        if (str == null) {
                            str = "";
                        }
                        ᛱᛶᲀᲁ.ᛶᲈᛸ("恢复成功: " + ᲈᛴᛱᛵ.ᛲᛲᛱᲀ(list3, "、", null, null, null, 62) + str);
                        strConcat = r12.ᛴᛱᛲᛵ.concat("恢复成功");
                        if (strConcat.length() != 0) {
                            length = strConcat.length();
                            i = 0;
                            while (i < length) {
                                i2 = i + 2000;
                                if (i2 > length) {
                                    i2 = length;
                                }
                                String strSubstring2 = strConcat.substring(i, i2);
                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring2);
                                i = i2;
                            }
                        }
                        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                    }
                    if (r8 != 4) {
                        if (r8 != 5) {
                            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        exc2 = this.ᲁᛱᲇᛳ;
                        try {
                            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                            obj2 = obj;
                            obj3 = (ᲁᲈᲈᛴ) obj2;
                        } catch (Throwable th3) {
                            th = th3;
                            obj3 = new ᛴᲇᛴᛶ(th);
                        }
                        th = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj3);
                        if (th == null) {
                            ᛷᛵᛷᛳ.ᲇᛸᛵᛶ(exc2, th);
                            throw new IllegalStateException("恢复失败且模块配置回滚失败，请重新导入备份", exc2);
                        }
                        message = exc2.getMessage();
                        if (message == null) {
                            message = "未知错误";
                        }
                        throw new IllegalStateException("后续数据恢复失败，模块配置已回滚: ".concat(message), exc2);
                    }
                    boolean z7 = this.ᛲᛴᲁᛷ;
                    JSONObject jSONObject4 = this.ᛶᛲᲁᲀ;
                    arrayList3 = this.ᲁᲈᛳᛸ;
                    list4 = this.ᛷᲈᛸᲀ;
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                }
                list4.add("插眼");
                list3 = list4;
                if (list3.isEmpty()) {
                    throw new IllegalArgumentException("文件中未找到可恢复的数据");
                }
                ᛲᲁᛴᛸ r31 = ᛶᛱᛴᛶ.ᲇᛸᛵᛶ;
                r10.ᛶᛴᛵᲁ();
                if (arrayList3.isEmpty()) {
                    arrayList4 = arrayList3;
                } else {
                    arrayList4 = null;
                }
                if (arrayList4 != null) {
                }
                if (str == null) {
                    str = "";
                }
                ᛱᛶᲀᲁ.ᛶᲈᛸ("恢复成功: " + ᲈᛴᛱᛵ.ᛲᛲᛱᲀ(list3, "、", null, null, null, 62) + str);
                strConcat = r12.ᛴᛱᛲᛵ.concat("恢复成功");
                if (strConcat.length() != 0) {
                    length = strConcat.length();
                    i = 0;
                    while (i < length) {
                        i2 = i + 2000;
                        if (i2 > length) {
                            i2 = length;
                        }
                        String strSubstring3 = strConcat.substring(i, i2);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring3);
                        i = i2;
                    }
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                r9 = (ᲇᲁᛱᛱ) obj4;
                JSONObject jSONObject5 = r9.ᛶᛴᛵᲁ;
                JSONObject jSONObject6 = r9.ᲈᛵᲇᛶ;
                if (jSONObject5 == null && jSONObject6 == null) {
                    throw new IllegalArgumentException("文件中未找到可恢复的数据");
                }
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                if (r12 != ᛴᛳᲁᛱ.ᲁᲈᛳᛸ || r9.ᛶᛴᛵᲁ == null || jSONObject6 == null) {
                    r11 = r9;
                    r3 = 0;
                    arrayList = arrayList6;
                    list = arrayList5;
                    if (r12.ᲀᛵᛵᲁ) {
                        jSONObject = r11.ᛶᛴᛵᲁ;
                        if (jSONObject != null) {
                            String str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-357633881542656L);
                            ᛲᲁᛴᛸ r111 = ᛶᛱᛴᛶ.ᲇᛸᛵᛶ;
                            r10.ᲁᲈᲁᛶ(str6);
                            ᛳᛶᲈᲇ r112 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                            ᛷᲀᛸᛱ r210 = ᛷᲀᛸᛱ.ᛲᛲᛸᲈ;
                            ᛸᲀᛳᲈ r113 = new ᛸᲀᛳᲈ(r10, jSONObject, z4 ? 1 : 0, z ? (byte) 1 : (byte) 0);
                            this.ᛵᛷᛶ = r0;
                            this.ᲀᛵᛵᲁ = r11;
                            this.ᛷᲈᛸᲀ = list;
                            this.ᲁᲈᛳᛸ = arrayList;
                            this.ᛶᛲᲁᲀ = r3;
                            this.ᲁᛱᲇᛳ = null;
                            this.ᛲᛴᲁᛷ = true;
                            this.ᲇᲈᛱᛵ = (byte) 3;
                            obj6 = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r210, r113, this);
                            r3 = r3;
                        } else if (r12 == ᛴᛳᲁᛱ.ᛶᛲᲁᲀ) {
                            throw new IllegalArgumentException("文件中未找到配置数据");
                        }
                    }
                    z = false;
                    r5 = r3;
                    r2 = r5;
                    if (r12.ᛷᲈᛸᲀ) {
                        jSONObject2 = r11.ᲈᛵᲇᛶ;
                        if (jSONObject2 != null) {
                            String str7 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-357797090299904L);
                            ᛲᲁᛴᛸ r211 = ᛶᛱᛴᛶ.ᲇᛸᛵᛶ;
                            r10.ᲁᲈᲁᛶ(str7);
                            ᛳᛶᲈᲇ r212 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                            r6 = ᛷᲀᛸᛱ.ᛲᛲᛸᲈ;
                            r7 = new ᛵᛱᛲᛴ(r10, jSONObject2, z6 ? 1 : 0, (byte) 13);
                            this.ᛵᛷᛶ = r0;
                            this.ᲀᛵᛵᲁ = null;
                            this.ᛷᲈᛸᲀ = list;
                            this.ᲁᲈᛳᛸ = arrayList;
                            this.ᛶᛲᲁᲀ = r2;
                            this.ᲁᛱᲇᛳ = null;
                            this.ᛲᛴᲁᛷ = z;
                            this.ᲇᲈᛱᛵ = (byte) 4;
                            if (ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r6, r7, this) != r15) {
                                arrayList3 = arrayList;
                                list4 = list;
                                list4.add("插眼");
                                list3 = list4;
                                if (list3.isEmpty()) {
                                    throw new IllegalArgumentException("文件中未找到可恢复的数据");
                                }
                                ᛲᲁᛴᛸ r32 = ᛶᛱᛴᛶ.ᲇᛸᛵᛶ;
                                r10.ᛶᛴᛵᲁ();
                                if (arrayList3.isEmpty()) {
                                    arrayList4 = arrayList3;
                                } else {
                                    arrayList4 = null;
                                }
                                if (arrayList4 != null) {
                                }
                                if (str == null) {
                                    str = "";
                                }
                                ᛱᛶᲀᲁ.ᛶᲈᛸ("恢复成功: " + ᲈᛴᛱᛵ.ᛲᛲᛱᲀ(list3, "、", null, null, null, 62) + str);
                                strConcat = r12.ᛴᛱᛲᛵ.concat("恢复成功");
                                if (strConcat.length() != 0) {
                                    length = strConcat.length();
                                    i = 0;
                                    while (i < length) {
                                        i2 = i + 2000;
                                        if (i2 > length) {
                                            i2 = length;
                                        }
                                        String strSubstring4 = strConcat.substring(i, i2);
                                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                        ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring4);
                                        i = i2;
                                    }
                                }
                                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                            }
                        } else if (r12 == ᛴᛳᲁᛱ.ᲁᛱᲇᛳ) {
                            throw new IllegalArgumentException("文件中未找到插眼数据");
                        }
                    }
                    arrayList3 = arrayList;
                    list3 = list;
                    if (list3.isEmpty()) {
                        throw new IllegalArgumentException("文件中未找到可恢复的数据");
                    }
                    ᛲᲁᛴᛸ r33 = ᛶᛱᛴᛶ.ᲇᛸᛵᛶ;
                    r10.ᛶᛴᛵᲁ();
                    if (arrayList3.isEmpty()) {
                        arrayList4 = arrayList3;
                    } else {
                        arrayList4 = null;
                    }
                    if (arrayList4 != null) {
                    }
                    if (str == null) {
                        str = "";
                    }
                    ᛱᛶᲀᲁ.ᛶᲈᛸ("恢复成功: " + ᲈᛴᛱᛵ.ᛲᛲᛱᲀ(list3, "、", null, null, null, 62) + str);
                    strConcat = r12.ᛴᛱᛲᛵ.concat("恢复成功");
                    if (strConcat.length() != 0) {
                        length = strConcat.length();
                        i = 0;
                        while (i < length) {
                            i2 = i + 2000;
                            if (i2 > length) {
                                i2 = length;
                            }
                            String strSubstring5 = strConcat.substring(i, i2);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring5);
                            i = i2;
                        }
                    }
                    return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                }
                ᛳᛶᲈᲇ r34 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                ᛷᲀᛸᛱ r35 = ᛷᲀᛸᛱ.ᛲᛲᛸᲈ;
                ᛷᲁᲇᛱ r114 = new ᛷᲁᲇᛱ(r10, z3 ? 1 : 0, (byte) 9);
                this.ᛵᛷᛶ = r0;
                this.ᲀᛵᛵᲁ = r9;
                this.ᛷᲈᛸᲀ = arrayList5;
                this.ᲁᲈᛳᛸ = arrayList6;
                this.ᲇᲈᛱᛵ = (byte) 2;
                obj5 = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r35, r114, this);
                if (obj5 != r15) {
                    list2 = arrayList5;
                    arrayList2 = arrayList6;
                    r11 = r9;
                    list = list2;
                    arrayList = arrayList2;
                    r3 = (JSONObject) obj5;
                    if (r12.ᲀᛵᛵᲁ) {
                        jSONObject = r11.ᛶᛴᛵᲁ;
                        if (jSONObject != null) {
                            String str8 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-357633881542656L);
                            ᛲᲁᛴᛸ r115 = ᛶᛱᛴᛶ.ᲇᛸᛵᛶ;
                            r10.ᲁᲈᲁᛶ(str8);
                            ᛳᛶᲈᲇ r116 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                            ᛷᲀᛸᛱ r213 = ᛷᲀᛸᛱ.ᛲᛲᛸᲈ;
                            ᛸᲀᛳᲈ r117 = new ᛸᲀᛳᲈ(r10, jSONObject, z4 ? 1 : 0, z ? (byte) 1 : (byte) 0);
                            this.ᛵᛷᛶ = r0;
                            this.ᲀᛵᛵᲁ = r11;
                            this.ᛷᲈᛸᲀ = list;
                            this.ᲁᲈᛳᛸ = arrayList;
                            this.ᛶᛲᲁᲀ = r3;
                            this.ᲁᛱᲇᛳ = null;
                            this.ᛲᛴᲁᛷ = true;
                            this.ᲇᲈᛱᛵ = (byte) 3;
                            obj6 = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r213, r117, this);
                            r3 = r3;
                        } else if (r12 == ᛴᛳᲁᛱ.ᛶᛲᲁᲀ) {
                            throw new IllegalArgumentException("文件中未找到配置数据");
                        }
                    }
                    z = false;
                    r5 = r3;
                    r2 = r5;
                    if (r12.ᛷᲈᛸᲀ) {
                        jSONObject2 = r11.ᲈᛵᲇᛶ;
                        if (jSONObject2 != null) {
                            String str9 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-357797090299904L);
                            ᛲᲁᛴᛸ r214 = ᛶᛱᛴᛶ.ᲇᛸᛵᛶ;
                            r10.ᲁᲈᲁᛶ(str9);
                            ᛳᛶᲈᲇ r215 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                            r6 = ᛷᲀᛸᛱ.ᛲᛲᛸᲈ;
                            r7 = new ᛵᛱᛲᛴ(r10, jSONObject2, z6 ? 1 : 0, (byte) 13);
                            this.ᛵᛷᛶ = r0;
                            this.ᲀᛵᛵᲁ = null;
                            this.ᛷᲈᛸᲀ = list;
                            this.ᲁᲈᛳᛸ = arrayList;
                            this.ᛶᛲᲁᲀ = r2;
                            this.ᲁᛱᲇᛳ = null;
                            this.ᛲᛴᲁᛷ = z;
                            this.ᲇᲈᛱᛵ = (byte) 4;
                            if (ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r6, r7, this) != r15) {
                                arrayList3 = arrayList;
                                list4 = list;
                                list4.add("插眼");
                                list3 = list4;
                                if (list3.isEmpty()) {
                                    throw new IllegalArgumentException("文件中未找到可恢复的数据");
                                }
                                ᛲᲁᛴᛸ r36 = ᛶᛱᛴᛶ.ᲇᛸᛵᛶ;
                                r10.ᛶᛴᛵᲁ();
                                if (arrayList3.isEmpty()) {
                                    arrayList4 = arrayList3;
                                } else {
                                    arrayList4 = null;
                                }
                                if (arrayList4 != null) {
                                }
                                if (str == null) {
                                    str = "";
                                }
                                ᛱᛶᲀᲁ.ᛶᲈᛸ("恢复成功: " + ᲈᛴᛱᛵ.ᛲᛲᛱᲀ(list3, "、", null, null, null, 62) + str);
                                strConcat = r12.ᛴᛱᛲᛵ.concat("恢复成功");
                                if (strConcat.length() != 0) {
                                    length = strConcat.length();
                                    i = 0;
                                    while (i < length) {
                                        i2 = i + 2000;
                                        if (i2 > length) {
                                            i2 = length;
                                        }
                                        String strSubstring6 = strConcat.substring(i, i2);
                                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                        ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring6);
                                        i = i2;
                                    }
                                }
                                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                            }
                        } else if (r12 == ᛴᛳᲁᛱ.ᲁᛱᲇᛳ) {
                            throw new IllegalArgumentException("文件中未找到插眼数据");
                        }
                    }
                    arrayList3 = arrayList;
                    list3 = list;
                    if (list3.isEmpty()) {
                        throw new IllegalArgumentException("文件中未找到可恢复的数据");
                    }
                    ᛲᲁᛴᛸ r37 = ᛶᛱᛴᛶ.ᲇᛸᛵᛶ;
                    r10.ᛶᛴᛵᲁ();
                    if (arrayList3.isEmpty()) {
                        arrayList4 = arrayList3;
                    } else {
                        arrayList4 = null;
                    }
                    if (arrayList4 != null) {
                    }
                    if (str == null) {
                        str = "";
                    }
                    ᛱᛶᲀᲁ.ᛶᲈᛸ("恢复成功: " + ᲈᛴᛱᛵ.ᛲᛲᛱᲀ(list3, "、", null, null, null, 62) + str);
                    strConcat = r12.ᛴᛱᛲᛵ.concat("恢复成功");
                    if (strConcat.length() != 0) {
                        length = strConcat.length();
                        i = 0;
                        while (i < length) {
                            i2 = i + 2000;
                            if (i2 > length) {
                                i2 = length;
                            }
                            String strSubstring7 = strConcat.substring(i, i2);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring7);
                            i = i2;
                        }
                    }
                    return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                }
                return r15;
            } catch (Exception e3) {
                e = e3;
                r3 = r8;
            }
        } catch (Exception e4) {
            ᛲᲁᛴᛸ r38 = ᛶᛱᛴᛶ.ᲇᛸᛵᛶ;
            r10.ᛶᛴᛵᲁ();
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("导入备份失败", e4);
            ᛱᛶᲀᲁ.ᛶᲈᛸ("导入失败: " + e4.getMessage());
        }
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        return ((ᛱᲀᛷᛴ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r5) {
        ᛱᲀᛷᛴ r0 = new ᛱᲀᛷᛴ(this.ᲈᛶᛱᛳ, r5, this.ᲁᛵᲀᛵ, this.ᛸᛳᛶᲁ);
        r0.ᛵᛷᛶ = obj;
        return r0;
    }
}
