package yyds;

import android.content.Context;
import android.view.View;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.awemes.WardDatabase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛵᛱᛲᛴ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ Object ᛶᛲᲁᲀ;
    public boolean ᛷᲈᛸᲀ;
    public final /* synthetic */ byte ᲀᛵᛵᲁ;
    public Object ᲁᲈᛳᛸ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛵᛱᛲᛴ(Object obj, Object obj2, ᛲᛲᛷ r3, byte b) {
        super(2, r3);
        this.ᲀᛵᛵᲁ = b;
        this.ᲁᲈᛳᛸ = obj;
        this.ᛶᛲᲁᲀ = obj2;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) throws Throwable {
        Object obj2;
        Object obj3;
        JSONObject jSONObject;
        Object obj4;
        byte b = this.ᲀᛵᛵᲁ;
        byte b2 = 2;
        int i = 0;
        ᛲᛱᛴᲀ r7 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        Object obj5 = this.ᛶᛲᲁᲀ;
        ᛱᲇᛶ r8 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        byte b3 = 1;
        ᛲᛲᛷ r9 = null;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                boolean z = this.ᛷᲈᛸᲀ;
                if (!z) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    this.ᛷᲈᛸᲀ = true;
                    return ((ᛶᛵᲁᛵ) this.ᲁᲈᛳᛸ).ᛶᛴᛵᲁ((ᛵᛷᲇᲁ) obj5, this) == r8 ? r8 : r7;
                }
                if (z) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    return r7;
                }
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                boolean z2 = this.ᛷᲈᛸᲀ;
                if (!z2) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    this.ᛷᲈᛸᲀ = true;
                    return ((ᛶᛵᲁᛵ) this.ᲁᲈᛳᛸ).ᛶᛴᛵᲁ((ᛸᛴᲀᛵ) obj5, this) == r8 ? r8 : r7;
                }
                if (z2) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    return r7;
                }
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                boolean z3 = this.ᛷᲈᛸᲀ;
                if (!z3) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    this.ᛷᲈᛸᲀ = true;
                    if (ᛱᲈᛳᛲ.ᛸᛳᛱᛷ(180L, this) == r8) {
                        return r8;
                    }
                } else {
                    if (!z3) {
                        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-130150938710016L));
                        return null;
                    }
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                }
                ᲁᛸᛲᛶ r0 = (ᲁᛸᛲᛶ) this.ᲁᲈᛳᛸ;
                if (r0.ᲇᛱᲈᛵ) {
                    return r7;
                }
                r0.ᲇᛲᛲᛳ((String) obj5);
                return r7;
            case 3:
                boolean z4 = this.ᛷᲈᛸᲀ;
                if (z4) {
                    if (z4) {
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                        return r7;
                    }
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                ᛵᛲᛵᛳ r1 = (ᛵᛲᛵᛳ) ((ᛲᛲᛷ) this.ᲁᲈᛳᛸ);
                this.ᛷᲈᛸᲀ = true;
                Object obj6 = ((ᛲᛸᛶᛲ) obj5).ᛶᛴᛵᲁ(new ᲀᛲᲁᛶ(r1), this);
                if (obj6 != r8) {
                    obj6 = r7;
                }
                return obj6 == r8 ? r8 : r7;
            case 4:
                boolean z5 = this.ᛷᲈᛸᲀ;
                if (!z5) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    ᛷᲁᲈᲈ r2 = (ᛷᲁᲈᲈ) this.ᲁᲈᛳᛸ;
                    this.ᛷᲈᛸᲀ = true;
                    return ((ᛲᛸᛶᛲ) obj5).ᛶᛴᛵᲁ(r2, this) == r8 ? r8 : r7;
                }
                if (z5) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    return r7;
                }
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 5:
                WardDatabase wardDatabase = (WardDatabase) this.ᲁᲈᛳᛸ;
                boolean z6 = this.ᛷᲈᛸᲀ;
                if (z6) {
                    if (z6) {
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                        return obj;
                    }
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                ᛶᲀᲁ r3 = new ᛶᲀᲁ((wardDatabase.ᲁᲈᲁᛶ() && wardDatabase.ᛸᛳᛱᛷ()) ? false : true, wardDatabase, null, (ᲀᛸᲁᛱ) obj5);
                this.ᛷᲈᛸᲀ = true;
                Object obj7 = wardDatabase.ᛶᛲᲁᲀ(false, r3, this);
                return obj7 == r8 ? r8 : obj7;
            case 6:
                boolean z7 = this.ᛷᲈᛸᲀ;
                if (z7) {
                    if (z7) {
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                        return r7;
                    }
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                ᛷᛸᛱ r4 = (ᛷᛸᛱ) this.ᲁᲈᛳᛸ;
                ᛲᛶᛵᛸ r5 = r4.ᲇᛲᛲᛳ;
                ᛲᲀᲀᛶ r6 = r4.ᲈᛵᲇᛶ;
                this.ᛷᲈᛸᲀ = true;
                r5.getClass();
                return ᲀᛷᛷᛱ.ᲁᛱᲇᛳ(new ᛷᛶᛳᲇ(r5, (ᲇᛱᲈᛵ) obj5, r6, null), this) == r8 ? r8 : r7;
            case 7:
                boolean z8 = this.ᛷᲈᛸᲀ;
                try {
                    if (z8) {
                        if (z8) {
                            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                            return r7;
                        }
                        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1124852479561728L));
                        return null;
                    }
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    List list = ((UrlModel) this.ᲁᲈᛳᛸ).urlList;
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1124689270804480L);
                    String str = (String) ᲈᛴᛱᛵ.ᲀᛷᛲᲈ(list);
                    String str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1124723630542848L) + str;
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                    if (str2.length() != 0) {
                        int length = str2.length();
                        while (i < length) {
                            int i2 = i + 2000;
                            if (i2 > length) {
                                i2 = length;
                            }
                            String strSubstring = str2.substring(i, i2);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                            i = i2;
                        }
                    }
                    this.ᛷᲈᛸᲀ = true;
                    ᲇᲈᲀᛸ r10 = ᲇᲈᲀᛸ.ᛶᛴᛵᲁ;
                    Object obj8 = ᲇᲈᲀᛸ.ᛸᛳᛱᛷ((Context) obj5, str, null, null, null, this, 124);
                    if (obj8 != r8) {
                        obj8 = r7;
                    }
                    return obj8 == r8 ? r8 : r7;
                } catch (Exception e) {
                    String str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1124753695313920L) + e.getMessage();
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str3, e);
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1124822414790656L) + e.getMessage());
                    return r7;
                }
            case 8:
                ᛴᛲᛱᲈ r11 = (ᛴᛲᛱᲈ) this.ᲁᲈᛳᛸ;
                boolean z9 = this.ᛷᲈᛸᲀ;
                if (z9) {
                    if (z9) {
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                        return r7;
                    }
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-899718883840000L));
                    return null;
                }
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                ᛳᛶᲈᲇ r12 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                ᛶᛴᛴᲇ r13 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                ᛷᲁᛷᛷ r14 = new ᛷᲁᛷᛷ((ᛷᛷᲇᲈ) obj5, r11, null, (byte) 12);
                this.ᲁᲈᛳᛸ = null;
                this.ᛷᲈᛸᲀ = true;
                return ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r13, r14, this) == r8 ? r8 : r7;
            case 9:
                boolean z10 = this.ᛷᲈᛸᲀ;
                if (z10) {
                    if (z10) {
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                        return r7;
                    }
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                ᛸᛵᛳᛳ r15 = ((ᛳᛸᛸᛸ) this.ᲁᲈᛳᛸ).ᲇᲈᛷᲈ;
                Float f = new Float(((ᲁᛱᛲ) obj5).ᛴᛱᛲᛵ);
                ᲈᛸᛸᛵ r16 = ᛳᲁᛲᲁ.ᛱᛸᛷᛸ(120, ᛴᲈᛲᛱ.ᲈᛵᲇᛶ, 2);
                this.ᛷᲈᛸᲀ = true;
                return ᛸᛵᛳᛳ.ᛶᛴᛵᲁ(r15, f, r16, this) == r8 ? r8 : r7;
            case 10:
                boolean z11 = this.ᛷᲈᛸᲀ;
                if (!z11) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    ᲀᛳᛳᛶ r17 = (ᲀᛳᛳᛶ) this.ᲁᲈᛳᛸ;
                    ᛸᛷᲇᛶ r18 = new ᛸᛷᲇᛶ((ᛶᛱᲁᛲ) obj5, b2);
                    this.ᛷᲈᛸᲀ = true;
                    if (r17.ᲁᛱᲇᛳ(r18, this) == r8) {
                        return r8;
                    }
                } else {
                    if (!z11) {
                        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                }
                throw new ᲀᛸᛳᲀ();
            case 11:
                boolean z12 = this.ᛷᲈᛸᲀ;
                if (!z12) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    this.ᛷᲈᛸᲀ = true;
                    Object obj9 = ((ᛶᲀᲇᲁ) this.ᲁᲈᛳᛸ).ᛴᛱᛲᛵ((ᛶᛲᲈᲁ) obj5, this);
                    return obj9 == r8 ? r8 : obj9;
                }
                if (z12) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    return obj;
                }
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 12:
                boolean z13 = this.ᛷᲈᛸᲀ;
                if (z13) {
                    if (z13) {
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                        return obj;
                    }
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                if (((ᛷᲈᛱᲈ) this.ᲁᲈᛳᛸ).ᛸᛳᛱᛷ().ᛳᲈᲁᛲ(ᲈᛱᛴᛳ.ᛲᛲᛸᲈ) == null) {
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Expected a TransactionElement in the CoroutineContext but none was found.");
                    return null;
                }
                this.ᛷᲈᛸᲀ = true;
                Object obj10 = ((ᲀᛸᲁᛱ) obj5).ᲁᲈᲁᛶ(this);
                return obj10 == r8 ? r8 : obj10;
            case 13:
                boolean z14 = this.ᛷᲈᛸᲀ;
                if (!z14) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    ᛶᛱᛴᛶ r19 = (ᛶᛱᛴᛶ) this.ᲁᲈᛳᛸ;
                    this.ᛷᲈᛸᲀ = true;
                    return r19.ᲇᛸᛵᛶ(r19.ᛶᛴᛵᲁ, (JSONObject) obj5, this) == r8 ? r8 : r7;
                }
                if (z14) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    return r7;
                }
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-103320278011904L));
                return null;
            case 14:
                boolean z15 = this.ᛷᲈᛸᲀ;
                if (z15) {
                    if (z15) {
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                        return obj;
                    }
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                ᲈᛳᛱᛱ r20 = (ᲈᛳᛱᛱ) this.ᲁᲈᛳᛸ;
                this.ᛷᲈᛸᲀ = true;
                Object obj11 = ((ᛸᲀᲁᛳ) obj5).ᲈᛵᲇᛶ(r20, this);
                return obj11 == r8 ? r8 : obj11;
            case 15:
                boolean z16 = this.ᛷᲈᛸᲀ;
                if (!z16) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    ᛸᲀᲁᛳ r21 = (ᛸᲀᲁᛳ) this.ᲁᲈᛳᛸ;
                    this.ᛷᲈᛸᲀ = true;
                    obj2 = r21.ᛸᛲᛵᲁ(this);
                    if (obj2 == r8) {
                        return r8;
                    }
                } else {
                    if (!z16) {
                        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    obj2 = obj;
                }
                return r7;
            case 16:
                boolean z17 = this.ᛷᲈᛸᲀ;
                if (!z17) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    Object obj12 = this.ᲁᲈᛳᛸ;
                    this.ᛷᲈᛸᲀ = true;
                    return ((ᛷᲁᲈᲈ) obj5).ᛸᛲᛵᲁ(obj12, this) == r8 ? r8 : r7;
                }
                if (z17) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    return r7;
                }
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 17:
                String str4 = (String) obj5;
                boolean z18 = this.ᛷᲈᛸᲀ;
                if (!z18) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    ᲈᲀᲇᛳ r22 = WardDatabase.ᛷᲈᛸᲀ.ᲈᛵᲇᛶ((Context) this.ᲁᲈᛳᛸ).ᲁᛱᲇᛳ();
                    this.ᛷᲈᛸᲀ = true;
                    r22.getClass();
                    obj3 = ᛸᛴᛷᛷ.ᲁᛵᲀᛵ(r22.ᛶᛴᛵᲁ, this, new ᛳᲁᛷᲁ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1345197186748416L), str4, (byte) 11), true, false);
                    if (obj3 == r8) {
                        return r8;
                    }
                } else {
                    if (!z18) {
                        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-832116098600960L));
                        return null;
                    }
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    obj3 = obj;
                }
                List list2 = (List) obj3;
                ᲈᲇᛸᛸ r23 = ᲈᲇᛸᛸ.ᛶᛴᛵᲁ;
                return ᲈᲇᛸᛸ.ᛶᛴᛵᲁ((Context) this.ᲁᲈᛳᛸ, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-832047379124224L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-832086033829888L), str4, ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str4) ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-832098918731776L) : str4, list2);
            case 18:
                Context context = (Context) obj5;
                boolean z19 = this.ᛷᲈᛸᲀ;
                if (!z19) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    jSONObject = new JSONObject();
                    ᲈᛶᛸᛱ.ᛶᛴᛵᲁ.getClass();
                    ArrayList arrayList = ᲈᛶᛸᛱ.ᲈᛵᲇᛶ(context);
                    JSONArray jSONArray = new JSONArray();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        jSONArray.put((String) it.next());
                    }
                    jSONObject.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-652534926020608L), jSONArray);
                    ᲈᛶᛸᛱ.ᛶᛴᛵᲁ.getClass();
                    String str5 = ᲈᛶᛸᛱ.ᲇᛲᛲᛳ(context);
                    String str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-652582170660864L);
                    if (str5 == null) {
                        str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-652672364974080L);
                    }
                    jSONObject.put(str6, str5);
                    ᲈᲀᲇᛳ r24 = WardDatabase.ᛷᲈᛸᲀ.ᲈᛵᲇᛶ(context).ᲁᛱᲇᛳ();
                    this.ᲁᲈᛳᛸ = jSONObject;
                    this.ᛷᲈᛸᲀ = true;
                    r24.getClass();
                    obj4 = ᛸᛴᛷᛷ.ᲁᛵᲀᛵ(r24.ᛶᛴᛵᲁ, this, new ᛱᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1344991028318208L), (byte) 9), true, false);
                    if (obj4 == r8) {
                        return r8;
                    }
                } else {
                    if (!z19) {
                        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-652947242881024L));
                        return null;
                    }
                    jSONObject = (JSONObject) this.ᲁᲈᛳᛸ;
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    obj4 = obj;
                }
                JSONObject jSONObject2 = jSONObject;
                List list3 = (List) obj4;
                JSONArray jSONArray2 = new JSONArray();
                Iterator it2 = list3.iterator();
                while (it2.hasNext()) {
                    jSONArray2.put(((ᛲᲁᛶᛱ) it2.next()).ᛶᛴᛵᲁ());
                }
                jSONObject2.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-652676659941376L), jSONArray2);
                jSONObject2.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-652719609614336L), list3.size());
                jSONObject2.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-652784034123776L), System.currentTimeMillis());
                jSONObject2.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-652831278764032L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-652891408306176L));
                return jSONObject2;
            default:
                ᛴᛸᛸᛱ r25 = (ᛴᛸᛸᛱ) this.ᲁᲈᛳᛸ;
                View view = (View) obj5;
                boolean z20 = this.ᛷᲈᛸᲀ;
                try {
                    if (!z20) {
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                        this.ᛷᲈᛸᲀ = true;
                        Object obj13 = ᲀᛵᛴᛶ.ᲁᛱᲇᛳ(r25.ᛵᲇᛴᲇ, new ᛱᛷᲀᛶ(b2, r9, b3), this);
                        if (obj13 != r8) {
                            obj13 = r7;
                        }
                        if (obj13 == r8) {
                            return r8;
                        }
                    } else {
                        if (!z20) {
                            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    }
                    if (ᛱᛷᲇᛱ.ᛶᛴᛵᲁ(view) != r25) {
                        return r7;
                    }
                    view.setTag(1711865965, null);
                    return r7;
                } catch (Throwable th) {
                    if (ᛱᛷᲇᛱ.ᛶᛴᛵᲁ(view) == r25) {
                        view.setTag(1711865965, null);
                    }
                    throw th;
                }
        }
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) throws Throwable {
        byte b = this.ᲀᛵᛵᲁ;
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ((ᛵᛱᛲᛴ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(r1);
            case 1:
                return ((ᛵᛱᛲᛴ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(r1);
            case 2:
                return ((ᛵᛱᛲᛴ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(r1);
            case 3:
                return ((ᛵᛱᛲᛴ) ᲁᲈᛳᛸ((ᛵᛲᛵᛳ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(r1);
            case 4:
                return ((ᛵᛱᛲᛴ) ᲁᲈᛳᛸ((ᛷᲁᲈᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(r1);
            case 5:
                return ((ᛵᛱᛲᛴ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(r1);
            case 6:
                return ((ᛵᛱᛲᛴ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(r1);
            case 7:
                return ((ᛵᛱᛲᛴ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(r1);
            case 8:
                return ((ᛵᛱᛲᛴ) ᲁᲈᛳᛸ((ᛴᛲᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(r1);
            case 9:
                return ((ᛵᛱᛲᛴ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(r1);
            case 10:
                ((ᛵᛱᛲᛴ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(r1);
                return ᛱᲇᛶ.ᛴᛱᛲᛵ;
            case 11:
                return ((ᛵᛱᛲᛴ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(r1);
            case 12:
                return ((ᛵᛱᛲᛴ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(r1);
            case 13:
                return ((ᛵᛱᛲᛴ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(r1);
            case 14:
                return ((ᛵᛱᛲᛴ) ᲁᲈᛳᛸ((ᲈᛳᛱᛱ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(r1);
            case 15:
                return ((ᛵᛱᛲᛴ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(r1);
            case 16:
                return ((ᛵᛱᛲᛴ) ᲁᲈᛳᛸ(obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(r1);
            case 17:
                return ((ᛵᛱᛲᛴ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(r1);
            case 18:
                return ((ᛵᛱᛲᛴ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(r1);
            default:
                return ((ᛵᛱᛲᛴ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(r1);
        }
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r4) {
        byte b = this.ᲀᛵᛵᲁ;
        Object obj2 = this.ᛶᛲᲁᲀ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return new ᛵᛱᛲᛴ((ᛶᛵᲁᛵ) this.ᲁᲈᛳᛸ, (ᛵᛷᲇᲁ) obj2, r4, (byte) 0);
            case 1:
                return new ᛵᛱᛲᛴ((ᛶᛵᲁᛵ) this.ᲁᲈᛳᛸ, (ᛸᛴᲀᛵ) obj2, r4, (byte) 1);
            case 2:
                return new ᛵᛱᛲᛴ((ᲁᛸᛲᛶ) this.ᲁᲈᛳᛸ, (String) obj2, r4, (byte) 2);
            case 3:
                ᛵᛱᛲᛴ r2 = new ᛵᛱᛲᛴ((ᛲᛸᛶᛲ) obj2, r4, (byte) 3);
                r2.ᲁᲈᛳᛸ = (ᛲᛲᛷ) obj;
                return r2;
            case 4:
                ᛵᛱᛲᛴ r3 = new ᛵᛱᛲᛴ((ᛲᛸᛶᛲ) obj2, r4, (byte) 4);
                r3.ᲁᲈᛳᛸ = obj;
                return r3;
            case 5:
                return new ᛵᛱᛲᛴ((WardDatabase) this.ᲁᲈᛳᛸ, (ᲀᛸᲁᛱ) obj2, r4, (byte) 5);
            case 6:
                return new ᛵᛱᛲᛴ((ᛷᛸᛱ) this.ᲁᲈᛳᛸ, (ᲇᛱᲈᛵ) obj2, r4, (byte) 6);
            case 7:
                return new ᛵᛱᛲᛴ((UrlModel) this.ᲁᲈᛳᛸ, (Context) obj2, r4, (byte) 7);
            case 8:
                ᛵᛱᛲᛴ r5 = new ᛵᛱᛲᛴ((ᛷᛷᲇᲈ) obj2, r4, (byte) 8);
                r5.ᲁᲈᛳᛸ = obj;
                return r5;
            case 9:
                return new ᛵᛱᛲᛴ((ᛳᛸᛸᛸ) this.ᲁᲈᛳᛸ, (ᲁᛱᛲ) obj2, r4, (byte) 9);
            case 10:
                return new ᛵᛱᛲᛴ((ᲀᛳᛳᛶ) this.ᲁᲈᛳᛸ, (ᛶᛱᲁᛲ) obj2, r4, (byte) 10);
            case 11:
                return new ᛵᛱᛲᛴ((ᛶᲀᲇᲁ) this.ᲁᲈᛳᛸ, (ᛶᛲᲈᲁ) obj2, r4, (byte) 11);
            case 12:
                ᛵᛱᛲᛴ r6 = new ᛵᛱᛲᛴ((ᲀᛸᲁᛱ) obj2, r4, (byte) 12);
                r6.ᲁᲈᛳᛸ = obj;
                return r6;
            case 13:
                return new ᛵᛱᛲᛴ((ᛶᛱᛴᛶ) this.ᲁᲈᛳᛸ, (JSONObject) obj2, r4, (byte) 13);
            case 14:
                ᛵᛱᛲᛴ r7 = new ᛵᛱᛲᛴ((ᛸᲀᲁᛳ) obj2, r4, (byte) 14);
                r7.ᲁᲈᛳᛸ = obj;
                return r7;
            case 15:
                return new ᛵᛱᛲᛴ((ᛸᲀᲁᛳ) this.ᲁᲈᛳᛸ, (ᛸᛴᛴᲁ) obj2, r4, (byte) 15);
            case 16:
                ᛵᛱᛲᛴ r8 = new ᛵᛱᛲᛴ((ᛷᲁᲈᲈ) obj2, r4, (byte) 16);
                r8.ᲁᲈᛳᛸ = obj;
                return r8;
            case 17:
                return new ᛵᛱᛲᛴ((Context) this.ᲁᲈᛳᛸ, (String) obj2, r4, (byte) 17);
            case 18:
                return new ᛵᛱᛲᛴ((Context) obj2, r4, (byte) 18);
            default:
                return new ᛵᛱᛲᛴ((ᛴᛸᛸᛱ) this.ᲁᲈᛳᛸ, (View) obj2, r4, (byte) 19);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛵᛱᛲᛴ(Object obj, ᛲᛲᛷ r2, byte b) {
        super(2, r2);
        this.ᲀᛵᛵᲁ = b;
        this.ᛶᛲᲁᲀ = obj;
    }
}
