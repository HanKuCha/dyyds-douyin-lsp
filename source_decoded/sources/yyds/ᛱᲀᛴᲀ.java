package yyds;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᲀᛴᲀ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ ᲇᲀᛲᲇ ᛶᛲᲁᲀ;
    public byte ᛷᲈᛸᲀ;
    public final /* synthetic */ byte ᲀᛵᛵᲁ;
    public final /* synthetic */ Context ᲁᲈᛳᛸ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛱᲀᛴᲀ(Context context, ᲇᲀᛲᲇ r2, ᛲᛲᛷ r3, byte b) {
        super(2, r3);
        this.ᲀᛵᛵᲁ = b;
        this.ᲁᲈᛳᛸ = context;
        this.ᛶᛲᲁᲀ = r2;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) {
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        byte b = this.ᲀᛵᛵᲁ;
        ᲇᲀᛲᲇ r1 = this.ᛶᛲᲁᲀ;
        Context context = this.ᲁᲈᛳᛸ;
        ᛲᛱᛴᲀ r3 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        ᛱᲇᛶ r4 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        byte b2 = 1;
        ᛲᛲᛷ r7 = null;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                byte b3 = this.ᛷᲈᛸᲀ;
                if (b3 == 0) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    ᲈᛴ r15 = ᲈᛴ.ᛶᛴᛵᲁ;
                    this.ᛷᲈᛸᲀ = (byte) 1;
                    obj2 = r15.ᛷᲈᛸᲀ(context, this);
                    if (obj2 != r4) {
                    }
                    return r4;
                }
                if (b3 != 1) {
                    if (b3 == 2) {
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                        return r3;
                    }
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                obj2 = ((ᲈᲈᲇᛲ) obj).ᛴᛱᛲᛵ;
                ᛳᛶᲈᲇ r0 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                ᛶᛴᛴᲇ r2 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                ᛷᲈᛷᛶ r5 = new ᛷᲈᛷᛶ(obj2, r1, r7, (byte) 0);
                this.ᛷᲈᛸᲀ = (byte) 2;
                if (ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r2, r5, this) != r4) {
                    return r3;
                }
                return r4;
            case 1:
                byte b4 = this.ᛷᲈᛸᲀ;
                if (b4 == 0) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    ᲈᛴ r16 = ᲈᛴ.ᛶᛴᛵᲁ;
                    this.ᛷᲈᛸᲀ = (byte) 1;
                    obj3 = r16.ᲁᲈᛳᛸ(context, this);
                    if (obj3 != r4) {
                    }
                    return r4;
                }
                if (b4 != 1) {
                    if (b4 == 2) {
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                        return r3;
                    }
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                obj3 = ((ᲈᲈᲇᛲ) obj).ᛴᛱᛲᛵ;
                ᛳᛶᲈᲇ r6 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                ᛶᛴᛴᲇ r8 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                ᛷᲈᛷᛶ r9 = new ᛷᲈᛷᛶ(obj3, r1, r7, b2);
                this.ᛷᲈᛸᲀ = (byte) 2;
                if (ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r8, r9, this) != r4) {
                    return r3;
                }
                return r4;
            case 2:
                byte b5 = this.ᛷᲈᛸᲀ;
                Context context2 = this.ᲁᲈᛳᛸ;
                if (b5 == 0) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    ᛵᲀᛲᲀ.ᲀᛱᛶ("备份中...");
                    ᲈᛴ r17 = ᲈᛴ.ᛶᛴᛵᲁ;
                    this.ᛷᲈᛸᲀ = (byte) 1;
                    obj4 = r17.ᛸᛲᛵᲁ(context2, this);
                    if (obj4 != r4) {
                    }
                    return r4;
                }
                if (b5 != 1) {
                    if (b5 == 2) {
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                        return r3;
                    }
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                obj4 = ((ᲈᲈᲇᛲ) obj).ᛴᛱᛲᛵ;
                Object obj8 = obj4;
                ᛵᲀᛲᲀ.ᛶᛵ();
                ᛳᛶᲈᲇ r18 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                ᛶᛴᛴᲇ r19 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                ᲈᲁᛳᛸ r10 = new ᲈᲁᛳᛸ(obj8, context2, this.ᛶᛲᲁᲀ, null, (byte) 0);
                this.ᛷᲈᛸᲀ = (byte) 2;
                if (ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r19, r10, this) != r4) {
                    return r3;
                }
                return r4;
            case 3:
                byte b6 = this.ᛷᲈᛸᲀ;
                Context context3 = this.ᲁᲈᛳᛸ;
                if (b6 == 0) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    ᛵᲀᛲᲀ.ᲀᛱᛶ("备份插眼数据中...");
                    ᲈᛴ r110 = ᲈᛴ.ᛶᛴᛵᲁ;
                    this.ᛷᲈᛸᲀ = (byte) 1;
                    obj5 = r110.ᲇᛸᛵᛶ(context3, this);
                    if (obj5 != r4) {
                    }
                    return r4;
                }
                if (b6 != 1) {
                    if (b6 == 2) {
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                        return r3;
                    }
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                obj5 = ((ᲈᲈᲇᛲ) obj).ᛴᛱᛲᛵ;
                Object obj9 = obj5;
                ᛵᲀᛲᲀ.ᛶᛵ();
                ᛳᛶᲈᲇ r111 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                ᛶᛴᛴᲇ r112 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                ᲈᲁᛳᛸ r11 = new ᲈᲁᛳᛸ(obj9, context3, this.ᛶᛲᲁᲀ, null, (byte) 1);
                this.ᛷᲈᛸᲀ = (byte) 2;
                if (ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r112, r11, this) != r4) {
                    return r3;
                }
                return r4;
            case 4:
                byte b7 = this.ᛷᲈᛸᲀ;
                Context context4 = this.ᲁᲈᛳᛸ;
                if (b7 == 0) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    ᛵᲀᛲᲀ.ᲀᛱᛶ("备份当前数据中...");
                    ᲈᛴ r113 = ᲈᛴ.ᛶᛴᛵᲁ;
                    this.ᛷᲈᛸᲀ = (byte) 1;
                    obj6 = r113.ᛴᛱᛲᛵ(context4, this);
                    if (obj6 != r4) {
                    }
                    return r4;
                }
                if (b7 != 1) {
                    if (b7 == 2) {
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                        return r3;
                    }
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                obj6 = ((ᲈᲈᲇᛲ) obj).ᛴᛱᛲᛵ;
                Object obj10 = obj6;
                ᛵᲀᛲᲀ.ᛶᛵ();
                ᛳᛶᲈᲇ r114 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                ᛶᛴᛴᲇ r115 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                ᲈᲁᛳᛸ r12 = new ᲈᲁᛳᛸ(obj10, context4, this.ᛶᛲᲁᲀ, null, (byte) 2);
                this.ᛷᲈᛸᲀ = (byte) 2;
                if (ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r115, r12, this) != r4) {
                    return r3;
                }
                return r4;
            default:
                byte b8 = this.ᛷᲈᛸᲀ;
                Context context5 = this.ᲁᲈᛳᛸ;
                if (b8 == 0) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    ᛵᲀᛲᲀ.ᲀᛱᛶ("恢复插眼数据中...");
                    ᲈᛴ r116 = ᲈᛴ.ᛶᛴᛵᲁ;
                    this.ᛷᲈᛸᲀ = (byte) 1;
                    obj7 = r116.ᲇᲈᛱᛵ(context5, this);
                    if (obj7 != r4) {
                    }
                    return r4;
                }
                if (b8 != 1) {
                    if (b8 == 2) {
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                        return r3;
                    }
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                obj7 = ((ᲈᲈᲇᛲ) obj).ᛴᛱᛲᛵ;
                Object obj11 = obj7;
                ᛵᲀᛲᲀ.ᛶᛵ();
                ᛳᛶᲈᲇ r117 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                ᛶᛴᛴᲇ r118 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                ᲈᲁᛳᛸ r13 = new ᲈᲁᛳᛸ(obj11, context5, this.ᛶᛲᲁᲀ, null, (byte) 3);
                this.ᛷᲈᛸᲀ = (byte) 2;
                if (ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r118, r13, this) != r4) {
                    return r3;
                }
                return r4;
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
            case 3:
                break;
            case 4:
                break;
        }
        return ((ᛱᲀᛴᲀ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r4) {
        byte b = this.ᲀᛵᛵᲁ;
        ᲇᲀᛲᲇ r0 = this.ᛶᛲᲁᲀ;
        Context context = this.ᲁᲈᛳᛸ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return new ᛱᲀᛴᲀ(context, r0, r4, (byte) 0);
            case 1:
                return new ᛱᲀᛴᲀ(context, r0, r4, (byte) 1);
            case 2:
                return new ᛱᲀᛴᲀ(context, r0, r4, (byte) 2);
            case 3:
                return new ᛱᲀᛴᲀ(context, r0, r4, (byte) 3);
            case 4:
                return new ᛱᲀᛴᲀ(context, r0, r4, (byte) 4);
            default:
                return new ᛱᲀᛴᲀ(context, r0, r4, (byte) 5);
        }
    }
}
