package yyds;

import android.content.Context;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲁᛷᛵᲀ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ Context ᛶᛲᲁᲀ;
    public ᲇᛱᛳᛶ ᛷᲈᛸᲀ;
    public final /* synthetic */ byte ᲀᛵᛵᲁ;
    public byte ᲁᲈᛳᛸ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᲁᛷᛵᲀ(Context context, ᛲᛲᛷ r2, byte b) {
        super(2, r2);
        this.ᲀᛵᛵᲁ = b;
        this.ᛶᛲᲁᲀ = context;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0115  */
    /* JADX WARN: Code duplicated, block: B:28:0x0117  */
    /* JADX WARN: Code duplicated, block: B:30:0x011a A[Catch: Exception -> 0x0164, TryCatch #3 {Exception -> 0x0164, blocks: (B:8:0x0023, B:25:0x00d3, B:30:0x011a, B:32:0x013f, B:33:0x0148, B:12:0x003b, B:20:0x0085, B:22:0x008d, B:23:0x00a7, B:15:0x0044, B:17:0x004f, B:18:0x0069), top: B:137:0x001d }] */
    /* JADX WARN: Code duplicated, block: B:32:0x013f A[Catch: Exception -> 0x0164, TryCatch #3 {Exception -> 0x0164, blocks: (B:8:0x0023, B:25:0x00d3, B:30:0x011a, B:32:0x013f, B:33:0x0148, B:12:0x003b, B:20:0x0085, B:22:0x008d, B:23:0x00a7, B:15:0x0044, B:17:0x004f, B:18:0x0069), top: B:137:0x001d }] */
    /* JADX WARN: Code duplicated, block: B:64:0x025b A[Catch: Exception -> 0x02be, TryCatch #1 {Exception -> 0x02be, blocks: (B:43:0x01ad, B:62:0x0257, B:64:0x025b, B:65:0x02b4, B:47:0x01c5, B:57:0x0212, B:59:0x021a, B:60:0x022a, B:51:0x01cf, B:53:0x01da, B:54:0x01f4), top: B:135:0x01a7 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x02b4 A[Catch: Exception -> 0x02be, TRY_LEAVE, TryCatch #1 {Exception -> 0x02be, blocks: (B:43:0x01ad, B:62:0x0257, B:64:0x025b, B:65:0x02b4, B:47:0x01c5, B:57:0x0212, B:59:0x021a, B:60:0x022a, B:51:0x01cf, B:53:0x01da, B:54:0x01f4), top: B:135:0x01a7 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x03b5 A[Catch: Exception -> 0x0418, TryCatch #2 {Exception -> 0x0418, blocks: (B:75:0x0307, B:94:0x03b1, B:96:0x03b5, B:97:0x040e, B:79:0x031f, B:89:0x036c, B:91:0x0374, B:92:0x0384, B:83:0x0329, B:85:0x0334, B:86:0x034e), top: B:136:0x0301 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x040e A[Catch: Exception -> 0x0418, TRY_LEAVE, TryCatch #2 {Exception -> 0x0418, blocks: (B:75:0x0307, B:94:0x03b1, B:96:0x03b5, B:97:0x040e, B:79:0x031f, B:89:0x036c, B:91:0x0374, B:92:0x0384, B:83:0x0329, B:85:0x0334, B:86:0x034e), top: B:136:0x0301 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:64:0x025b, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:96:0x03b5, please report this as an issue */
    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) {
        Object obj2;
        ᲇᛱᛳᛶ r0;
        Object obj3;
        ᲇᛱᛳᛶ r1;
        Object obj4;
        Object obj5;
        ᛵᛸᲀᲀ r2;
        Object obj6;
        ᲇᛱᛳᛶ r3;
        Object obj7;
        Object obj8;
        ᛵᛸᲀᲀ r4;
        Object obj9;
        ᲇᛱᛳᛶ r5;
        Object obj10;
        Object obj11;
        ArrayList arrayList;
        ArrayList arrayList2;
        String str;
        byte b = this.ᲀᛵᛵᲁ;
        Context context = this.ᛶᛲᲁᲀ;
        ᛱᲇᛶ r12 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                byte b2 = this.ᲁᲈᛳᛸ;
                Object obj12 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                try {
                    if (b2 != 0) {
                        if (b2 == 1) {
                            r0 = this.ᛷᲈᛸᲀ;
                            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                        } else {
                            if (b2 != 2) {
                                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-699229810462720L));
                                return null;
                            }
                            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                        }
                        obj2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-699126731247616L) + new SimpleDateFormat(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-699040831901696L), Locale.getDefault()).format(new Date());
                        return new ᲈᲈᲇᛲ(obj2);
                    }
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    ᲈᛴ.ᛶᛴᛵᲁ.getClass();
                    r0 = ᲈᛴ.ᛶᛲᲁᲀ(context);
                    if (r0 == null) {
                        return new ᲈᲈᲇᛲ(new ᛴᲇᛴᛶ(new Exception(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-698594155302912L))));
                    }
                    String str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-698637104975872L);
                    String str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-698692939550720L);
                    this.ᛷᲈᛸᲀ = r0;
                    this.ᲁᲈᛳᛸ = (byte) 1;
                    ᛳᛶᲈᲇ r6 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                    Object obj13 = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(ᛷᲀᛸᛱ.ᛲᛲᛸᲈ, new ᲁᲁᛴᛵ(r0, str2, str3, null), this);
                    if (obj13 != r12) {
                        obj13 = obj12;
                    }
                    if (obj13 == r12) {
                        return r12;
                    }
                    ᲇᛱᛳᛶ r15 = r0;
                    ᲈᛴ.ᛶᛴᛵᲁ.getClass();
                    String string = ᲈᛴ.ᲁᲈᲁᛶ().toString();
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-698701529485312L);
                    byte[] bytes = string.getBytes(ᛱᛶᛵᛷ.ᛶᛴᛵᲁ);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-698761659027456L);
                    if (bytes.length > 16777216) {
                        throw new IllegalArgumentException(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-698821788569600L).toString());
                    }
                    String str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-698899097980928L);
                    String str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-698980702359552L);
                    this.ᛷᲈᛸᲀ = null;
                    this.ᲁᲈᛳᛸ = (byte) 2;
                    r15.getClass();
                    ᛳᛶᲈᲇ r7 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                    Object obj14 = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(ᛷᲀᛸᛱ.ᛲᛲᛸᲈ, new ᲈᲈᛳᛵ(r15, str5, str4, bytes, (ᛲᛲᛷ) null), this);
                    if (obj14 == r12) {
                        obj12 = obj14;
                    }
                    if (obj12 == r12) {
                        return r12;
                    }
                    obj2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-699126731247616L) + new SimpleDateFormat(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-699040831901696L), Locale.getDefault()).format(new Date());
                    return new ᲈᲈᲇᛲ(obj2);
                } catch (Exception e) {
                    String str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-699152501051392L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940924800077824L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940959159816192L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str6, e);
                    obj2 = new ᛴᲇᛴᛶ(new Exception(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-699199745691648L) + e.getMessage()));
                }
                break;
            case 1:
                byte b3 = this.ᲁᲈᛳᛸ;
                try {
                    if (b3 != 0) {
                        if (b3 == 1) {
                            r1 = this.ᛷᲈᛸᲀ;
                            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                            obj4 = obj;
                        } else {
                            if (b3 != 2) {
                                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940362159362048L));
                                return null;
                            }
                            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                            obj5 = obj;
                        }
                        r2 = (ᛵᛸᲀᲀ) obj5;
                        if (r2 != null) {
                            ᛸᛴᲇ r8 = r2.ᲈᛵᲇᛶ;
                            obj3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940186065702912L) + new SimpleDateFormat(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940100166356992L), Locale.getDefault()).format((Date) r8.ᛲᛲᛸᲈ) + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940216130473984L) + (((Long) r8.ᲁᲈᲁᛶ).longValue() / 1024) + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940241900277760L);
                        } else {
                            obj3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940254785179648L);
                        }
                        return new ᲈᲈᲇᛲ(obj3);
                    }
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    ᲈᛴ.ᛶᛴᛵᲁ.getClass();
                    r1 = ᲈᛴ.ᛶᛲᲁᲀ(context);
                    if (r1 == null) {
                        return new ᲈᲈᲇᛲ(new ᛴᲇᛴᛶ(new Exception(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-939752274006016L))));
                    }
                    String str7 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-939795223678976L);
                    String str8 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-939876828057600L);
                    this.ᛷᲈᛸᲀ = r1;
                    this.ᲁᲈᛳᛸ = (byte) 1;
                    obj4 = r1.ᛵᲇᛴᲇ(str7, str8, false, this);
                    if (obj4 == r12) {
                        return r12;
                    }
                    ᲇᛱᛳᛶ r14 = r1;
                    if (!((Boolean) obj4).booleanValue()) {
                        return new ᲈᲈᲇᛲ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-939936957599744L));
                    }
                    String str9 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-939958432436224L);
                    this.ᛷᲈᛸᲀ = null;
                    this.ᲁᲈᛳᛸ = (byte) 2;
                    r14.getClass();
                    ᛳᛶᲈᲇ r9 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                    obj5 = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(ᛷᲀᛸᛱ.ᛲᛲᛸᲈ, new ᛷᛸᛳᲈ(r14, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940040036814848L), str9, null, (byte) 1), this);
                    if (obj5 == r12) {
                        return r12;
                    }
                    r2 = (ᛵᛸᲀᲀ) obj5;
                    if (r2 != null) {
                        ᛸᛴᲇ r10 = r2.ᲈᛵᲇᛶ;
                        obj3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940186065702912L) + new SimpleDateFormat(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940100166356992L), Locale.getDefault()).format((Date) r10.ᛲᛲᛸᲈ) + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940216130473984L) + (((Long) r10.ᲁᲈᲁᛶ).longValue() / 1024) + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940241900277760L);
                    } else {
                        obj3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940254785179648L);
                    }
                    return new ᲈᲈᲇᛲ(obj3);
                } catch (Exception e2) {
                    String str10 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940276260016128L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940924800077824L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940959159816192L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str10, e2);
                    obj3 = new ᛴᲇᛴᛶ(new Exception(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940314914721792L) + e2.getMessage()));
                }
                break;
            case 2:
                byte b4 = this.ᲁᲈᛳᛸ;
                try {
                    if (b4 != 0) {
                        if (b4 == 1) {
                            r3 = this.ᛷᲈᛸᲀ;
                            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                            obj7 = obj;
                        } else {
                            if (b4 != 2) {
                                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-684811605250048L));
                                return null;
                            }
                            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                            obj8 = obj;
                        }
                        r4 = (ᛵᛸᲀᲀ) obj8;
                        if (r4 != null) {
                            ᛸᛴᲇ r11 = r4.ᲈᛵᲇᛶ;
                            obj6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-684583971983360L) + new SimpleDateFormat(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-684498072637440L), Locale.getDefault()).format((Date) r11.ᛲᛲᛸᲈ) + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-684614036754432L) + (((Long) r11.ᲁᲈᲁᛶ).longValue() / 1024) + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-684639806558208L);
                        } else {
                            obj6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-684652691460096L);
                        }
                        return new ᲈᲈᲇᛲ(obj6);
                    }
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    ᲈᛴ.ᛶᛴᛵᲁ.getClass();
                    r3 = ᲈᛴ.ᛶᛲᲁᲀ(context);
                    if (r3 == null) {
                        return new ᲈᲈᲇᛲ(new ᛴᲇᛴᛶ(new Exception(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-684107230613504L))));
                    }
                    String str11 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-684150180286464L);
                    String str12 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-684244669566976L);
                    this.ᛷᲈᛸᲀ = r3;
                    this.ᲁᲈᛳᛸ = (byte) 1;
                    obj7 = r3.ᛵᲇᛴᲇ(str11, str12, false, this);
                    if (obj7 == r12) {
                        return r12;
                    }
                    ᲇᛱᛳᛶ r16 = r3;
                    if (!((Boolean) obj7).booleanValue()) {
                        return new ᲈᲈᲇᛲ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-684304799109120L));
                    }
                    String str13 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-684343453814784L);
                    this.ᛷᲈᛸᲀ = null;
                    this.ᲁᲈᛳᛸ = (byte) 2;
                    r16.getClass();
                    ᛳᛶᲈᲇ r13 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                    obj8 = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(ᛷᲀᛸᛱ.ᛲᛲᛸᲈ, new ᛷᛸᛳᲈ(r16, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-684437943095296L), str13, null, (byte) 1), this);
                    if (obj8 == r12) {
                        return r12;
                    }
                    r4 = (ᛵᛸᲀᲀ) obj8;
                    if (r4 != null) {
                        ᛸᛴᲇ r17 = r4.ᲈᛵᲇᛶ;
                        obj6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-684583971983360L) + new SimpleDateFormat(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-684498072637440L), Locale.getDefault()).format((Date) r17.ᛲᛲᛸᲈ) + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-684614036754432L) + (((Long) r17.ᲁᲈᲁᛶ).longValue() / 1024) + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-684639806558208L);
                    } else {
                        obj6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-684652691460096L);
                    }
                    return new ᲈᲈᲇᛲ(obj6);
                } catch (Exception e3) {
                    String str14 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-684691346165760L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940924800077824L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940959159816192L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str14, e3);
                    obj6 = new ᛴᲇᛴᛶ(new Exception(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-684747180740608L) + e3.getMessage()));
                }
                break;
            default:
                byte b5 = this.ᲁᲈᛳᛸ;
                try {
                    if (b5 != 0) {
                        if (b5 == 1) {
                            r5 = this.ᛷᲈᛸᲀ;
                            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                            obj10 = obj;
                        } else {
                            if (b5 != 2) {
                                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-878789508206592L));
                                return null;
                            }
                            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                            obj11 = obj;
                        }
                        JSONObject jSONObject = new JSONObject((String) obj11);
                        ᲈᛴ.ᛶᛴᛵᲁ.getClass();
                        ᲁᲈᲈᛴ r18 = ᲈᛴ.ᛲᛴᲁᛷ(jSONObject);
                        String str15 = new SimpleDateFormat(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-878514630299648L), Locale.getDefault()).format(new Date(jSONObject.optLong(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-878467385659392L), 0L)));
                        arrayList = r18.ᛶᛴᛵᲁ;
                        if (arrayList.isEmpty()) {
                            arrayList2 = null;
                        } else {
                            arrayList2 = arrayList;
                        }
                        str = arrayList2 != null ? ᲈᛴᛱᛵ.ᛲᛲᛱᲀ(arrayList2, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-878600529645568L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-878609119580160L), null, new ᛳᛱᲈᛴ((byte) 29), 28) : null;
                        if (str == null) {
                            str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-878656364220416L);
                        }
                        obj9 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-878660659187712L) + str15 + str;
                        return new ᲈᲈᲇᛲ(obj9);
                    }
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    ᲈᛴ.ᛶᛴᛵᲁ.getClass();
                    r5 = ᲈᛴ.ᛶᛲᲁᲀ(context);
                    if (r5 == null) {
                        return new ᲈᲈᲇᛲ(new ᛴᲇᛴᛶ(new Exception(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-878085133570048L))));
                    }
                    String str16 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-878128083243008L);
                    String str17 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-878209687621632L);
                    this.ᛷᲈᛸᲀ = r5;
                    this.ᲁᲈᛳᛸ = (byte) 1;
                    obj10 = r5.ᛵᲇᛴᲇ(str16, str17, false, this);
                    if (obj10 == r12) {
                        return r12;
                    }
                    if (!((Boolean) obj10).booleanValue()) {
                        return new ᲈᲈᲇᛲ(new ᛴᲇᛴᛶ(new Exception(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-878269817163776L))));
                    }
                    ᲇᛱᛳᛶ r19 = r5;
                    ᲈᛴ r20 = ᲈᛴ.ᛶᛴᛵᲁ;
                    String str18 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-878304176902144L);
                    String str19 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-878385781280768L);
                    String str20 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-878445910822912L);
                    this.ᛷᲈᛸᲀ = null;
                    this.ᲁᲈᛳᛸ = (byte) 2;
                    obj11 = r20.ᲀᛵᛵᲁ(r19, str18, str19, 16777216L, str20, this);
                    if (obj11 == r12) {
                        return r12;
                    }
                    JSONObject jSONObject2 = new JSONObject((String) obj11);
                    ᲈᛴ.ᛶᛴᛵᲁ.getClass();
                    ᲁᲈᲈᛴ r110 = ᲈᛴ.ᛲᛴᲁᛷ(jSONObject2);
                    String str110 = new SimpleDateFormat(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-878514630299648L), Locale.getDefault()).format(new Date(jSONObject2.optLong(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-878467385659392L), 0L)));
                    arrayList = r110.ᛶᛴᛵᲁ;
                    if (arrayList.isEmpty()) {
                        arrayList2 = arrayList;
                    } else {
                        arrayList2 = null;
                    }
                    if (arrayList2 != null) {
                    }
                    if (str == null) {
                        str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-878656364220416L);
                    }
                    obj9 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-878660659187712L) + str110 + str;
                    return new ᲈᲈᲇᛲ(obj9);
                } catch (Exception e4) {
                    String str21 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-878712198795264L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940924800077824L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940959159816192L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str21, e4);
                    obj9 = new ᛴᲇᛴᛶ(new Exception(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-878759443435520L) + e4.getMessage()));
                }
                break;
        }
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        byte b = this.ᲀᛵᛵᲁ;
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        ᛷᲈᛱᲈ r3 = (ᛷᲈᛱᲈ) obj;
        ᛲᛲᛷ r4 = (ᛲᛲᛷ) obj2;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return ((ᲁᛷᛵᲀ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r3) {
        switch (this.ᲀᛵᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return new ᲁᛷᛵᲀ(this.ᛶᛲᲁᲀ, r3, (byte) 0);
            case 1:
                return new ᲁᛷᛵᲀ(this.ᛶᛲᲁᲀ, r3, (byte) 1);
            case 2:
                return new ᲁᛷᛵᲀ(this.ᛶᛲᲁᲀ, r3, (byte) 2);
            default:
                return new ᲁᛷᛵᲀ(this.ᛶᛲᲁᲀ, r3, (byte) 3);
        }
    }
}
