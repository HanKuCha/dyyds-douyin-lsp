package yyds;

import android.content.Context;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛲᲁᲈ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ Aweme ᛲᛴᲁᛷ;
    public final /* synthetic */ Context ᛵᛷᛶ;
    public byte ᛶᛲᲁᲀ;
    public String ᛷᲈᛸᲀ;
    public String ᲀᛵᛵᲁ;
    public final /* synthetic */ ImageUrlStruct ᲁᛱᲇᛳ;
    public int ᲁᲈᛳᛸ;
    public final /* synthetic */ Integer ᲇᲈᛱᛵ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛶᛲᲁᲈ(ImageUrlStruct imageUrlStruct, Aweme aweme, Integer num, Context context, ᛲᛲᛷ r5) {
        super(2, r5);
        this.ᲁᛱᲇᛳ = imageUrlStruct;
        this.ᛲᛴᲁᛷ = aweme;
        this.ᲇᲈᛱᛵ = num;
        this.ᛵᛷᛶ = context;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x0111 A[Catch: Exception -> 0x014d, TryCatch #0 {Exception -> 0x014d, blocks: (B:7:0x0018, B:60:0x013b, B:12:0x002b, B:53:0x010c, B:55:0x0111, B:57:0x011b, B:13:0x0034, B:46:0x00d7, B:48:0x00e3, B:16:0x003e, B:17:0x0049, B:19:0x0050, B:21:0x0066, B:23:0x0075, B:25:0x0084, B:26:0x0088, B:29:0x008f, B:31:0x0095, B:34:0x00a6, B:36:0x00b0, B:38:0x00ba, B:44:0x00c9, B:50:0x00ed, B:32:0x009e), top: B:65:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x011b A[Catch: Exception -> 0x014d, TryCatch #0 {Exception -> 0x014d, blocks: (B:7:0x0018, B:60:0x013b, B:12:0x002b, B:53:0x010c, B:55:0x0111, B:57:0x011b, B:13:0x0034, B:46:0x00d7, B:48:0x00e3, B:16:0x003e, B:17:0x0049, B:19:0x0050, B:21:0x0066, B:23:0x0075, B:25:0x0084, B:26:0x0088, B:29:0x008f, B:31:0x0095, B:34:0x00a6, B:36:0x00b0, B:38:0x00ba, B:44:0x00c9, B:50:0x00ed, B:32:0x009e), top: B:65:0x0010 }] */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00d5, code lost:
    
        if (r0 != r9) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0138, code lost:
    
        if (r0 == r9) goto L59;
     */
    @Override // yyds.ᛲᛲᛷᛲ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object ᛲᛴᲁᛷ(Object obj) throws Throwable {
        String str;
        Object obj2;
        String str2;
        int i;
        String str3;
        Object obj3;
        String str4;
        Object obj4;
        ImageUrlStruct imageUrlStruct = this.ᲁᛱᲇᛳ;
        byte b = this.ᛶᛲᲁᲀ;
        Aweme aweme = this.ᛲᛴᲁᛷ;
        Context context = this.ᛵᛷᛶ;
        ᛱᲇᛶ r9 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        try {
            if (b != 0) {
                if (b == 1) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    obj3 = obj;
                    ᛵᲈᛲᛷ r0 = (ᛵᲈᛲᛷ) obj3;
                    if (((Boolean) r0.ᛴᛱᛲᛵ).booleanValue()) {
                        ᲇᲈᲀᛸ r1 = ᲇᲈᲀᛸ.ᛶᛴᛵᲁ;
                        ᲇᲈᲀᛸ.ᛷᲈᛸᲀ(context, (String) r0.ᲁᲈᲁᛶ);
                    }
                    return r0;
                }
                if (b == 2) {
                    i = this.ᲁᲈᛳᛸ;
                    String str5 = this.ᛷᲈᛸᲀ;
                    String str6 = this.ᲀᛵᛵᲁ;
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    str2 = str5;
                    str3 = str6;
                    obj2 = obj;
                    str4 = (String) obj2;
                    if (str4 == null) {
                        return new ᛵᲈᛲᛷ(Boolean.FALSE, "已取消", null);
                    }
                    Context context2 = this.ᛵᛷᛶ;
                    ᛴᛲᲀᲈ r15 = ᲀᛷᲇᛵ.ᲈᛴᛱᲇ(aweme, null);
                    this.ᲀᛵᛵᲁ = null;
                    this.ᛷᲈᛸᲀ = null;
                    this.ᲁᲈᛳᛸ = i;
                    this.ᛶᛲᲁᲀ = (byte) 3;
                    ᛳᛶᲈᲇ r2 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                    obj4 = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(ᛷᲀᛸᛱ.ᛲᛲᛸᲈ, new ᛲᛷᲈᲀ(str3, str2, str4, context2, r15, null), this);
                } else {
                    if (b != 3) {
                        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    obj4 = obj;
                }
                ᲈᛵᛴᛴ r3 = (ᲈᛵᛴᛴ) obj4;
                return new ᛵᲈᛲᛷ(Boolean.valueOf(r3.ᛶᛴᛵᲁ), r3.ᲈᛵᲇᛶ, r3.ᲇᛲᛲᛳ);
            }
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            List list = imageUrlStruct.urlList;
            ArrayList arrayList = new ArrayList();
            for (Object obj5 : list) {
                String str7 = (String) obj5;
                if (ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(str7, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-706518369964032L), false) || ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(str7, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-706544139767808L), false) || ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(str7, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-706565614604288L), false)) {
                    arrayList.add(obj5);
                }
            }
            if (!arrayList.isEmpty()) {
                list = arrayList;
            }
            if (list.isEmpty()) {
                Map map = ᛷᛱᛱ.ᛶᛴᛵᲁ;
                str = ᛷᛱᛱ.ᛲᛲᛸᲈ(imageUrlStruct.video);
            } else {
                str = (String) ᲈᛴᛱᛵ.ᲀᛷᛲᲈ(list);
            }
            if (str == null) {
                return new ᛵᲈᛲᛷ(Boolean.FALSE, "获取链接失败", null);
            }
            Map map2 = ᛷᛱᛱ.ᛶᛴᛵᲁ;
            List list2 = ᛷᛱᛱ.ᛸᛳᛱᛷ(imageUrlStruct.video);
            int i2 = (list2 == null || list2.isEmpty()) ? 1 : 0;
            int i3 = i2 ^ 1;
            Integer num = this.ᲇᲈᛱᛵ;
            if (i2 != 0) {
                ᲇᲈᲀᛸ r4 = ᲇᲈᲀᛸ.ᛶᛴᛵᲁ;
                this.ᲀᛵᛵᲁ = null;
                this.ᲁᲈᛳᛸ = i3;
                this.ᛶᛲᲁᲀ = (byte) 1;
                obj3 = ᲇᲈᲀᛸ.ᛶᛴᛵᲁ.ᲈᛵᲇᛶ(str, aweme, null, num, context, false, false, this);
            } else {
                String str8 = (String) ᲈᛴᛱᛵ.ᲀᛷᛲᲈ(list2);
                String absolutePath = ᛴᛳᛳᛵ.ᲇᲀᛴᛸ(aweme, null, num).getAbsolutePath();
                this.ᲀᛵᛵᲁ = str;
                this.ᛷᲈᛸᲀ = str8;
                this.ᲁᲈᛳᛸ = i3;
                this.ᛶᛲᲁᲀ = (byte) 2;
                obj2 = ᛴᛳᛳᛵ.ᛵᛷᛶ(context, absolutePath, false, this);
                if (obj2 != r9) {
                    str2 = str8;
                    i = i3;
                    str3 = str;
                    str4 = (String) obj2;
                    if (str4 == null) {
                        return new ᛵᲈᛲᛷ(Boolean.FALSE, "已取消", null);
                    }
                    Context context3 = this.ᛵᛷᛶ;
                    ᛴᛲᲀᲈ r16 = ᲀᛷᲇᛵ.ᲈᛴᛱᲇ(aweme, null);
                    this.ᲀᛵᛵᲁ = null;
                    this.ᛷᲈᛸᲀ = null;
                    this.ᲁᲈᛳᛸ = i;
                    this.ᛶᛲᲁᲀ = (byte) 3;
                    ᛳᛶᲈᲇ r5 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                    obj4 = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(ᛷᲀᛸᛱ.ᛲᛲᛸᲈ, new ᛲᛷᲈᲀ(str3, str2, str4, context3, r16, null), this);
                }
            }
            return r9;
        } catch (Exception e) {
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("saveImage error", e);
            return new ᛵᲈᛲᛷ(Boolean.FALSE, e.getMessage(), null);
        }
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        return ((ᛶᛲᲁᲈ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r8) {
        return new ᛶᛲᲁᲈ(this.ᲁᛱᲇᛳ, this.ᛲᛴᲁᛷ, this.ᲇᲈᛱᛵ, this.ᛵᛷᛶ, r8);
    }
}
