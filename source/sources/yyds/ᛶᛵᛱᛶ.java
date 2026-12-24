package yyds;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.tencent.mmkv.MMKV;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛶᛵᛱᛶ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ Object ᛶᛲᲁᲀ;
    public /* synthetic */ Object ᛷᲈᛸᲀ;
    public final /* synthetic */ byte ᲀᛵᛵᲁ;
    public final /* synthetic */ Object ᲁᲈᛳᛸ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛶᛵᛱᛶ(Object obj, Object obj2, Object obj3, ᛲᛲᛷ r4, byte b) {
        super(2, r4);
        this.ᲀᛵᛵᲁ = b;
        this.ᛷᲈᛸᲀ = obj;
        this.ᲁᲈᛳᛸ = obj2;
        this.ᛶᛲᲁᲀ = obj3;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) throws IOException {
        Object obj2;
        Object obj3;
        byte[] byteArray;
        Activity topActivity;
        byte b;
        byte b2 = this.ᲀᛵᛵᲁ;
        byte b3 = 7;
        ᛲᛱᛴᲀ r2 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        ᲇᲁᛱᛱ r6 = null;
        Object obj4 = this.ᛶᛲᲁᲀ;
        Object obj5 = this.ᲁᲈᛳᛸ;
        switch (b2) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                String str = (String) obj5;
                String str2 = (String) obj4;
                try {
                    ᲇᲈᲀᛸ r10 = ᲇᲈᲀᛸ.ᛶᛴᛵᲁ;
                    String str3 = ᲇᲈᲀᛸ.ᲇᛸᛵᛶ(str);
                    String str4 = str3;
                    if (str3 == null) {
                        str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-691528934100992L);
                    }
                    int length = str4.length();
                    obj2 = str4;
                    if (length > 0) {
                        ((MMKV) ᲈᛶᲇᛷ.ᛶᛴᛵᲁ.getValue()).putString(str2, str4);
                        obj2 = str4;
                    }
                    break;
                } catch (Throwable th) {
                    obj2 = new ᛴᲇᛴᛶ(th);
                }
                return ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj2) != null ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-691533229068288L) : obj2;
            case 1:
                ArrayList arrayList = (ArrayList) obj5;
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                ᛴᲁᲀᛱ r11 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
                Context context = (Context) this.ᛷᲈᛸᲀ;
                r11.getClass();
                ᛴᲁᲀᛱ.ᲇᛲᛲᛳ(context);
                ᛱᛷᲇᛸ r12 = ᛱᛷᲇᛸ.ᲁᛳᛵᲀ(context);
                r12.ᲁᛱᲀᲈ = false;
                View viewInflate = ᛱᲇᲀᲈ.ᛶᛴᛵᲁ(context).inflate(1712062503, (ViewGroup) null, false);
                if (((LinearLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866354)) == null) {
                    ᛱᛶᲁᛸ.ᛶᛲᲁᲀ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1430641266135040L).concat(viewInflate.getResources().getResourceName(1711866354)));
                    return null;
                }
                ᲀᲈᛸᛸ r1 = new ᲀᲈᛸᛸ((LinearLayout) viewInflate);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-292762695503872L);
                r12.ᛱᛸᛷᛸ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-292818530078720L) + arrayList.size() + ')';
                r12.ᛶᛷᛷᛶ();
                r12.ᲇᲀᛴᛸ = new ᲈᲀᛶ(r1, context, arrayList, (Comment) obj4, (byte) 2);
                r12.ᛶᛷᛷᛶ();
                r12.ᛶᲈᛸ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-292848594849792L);
                r12.ᛶᛷᛷᛶ();
                r12.ᛷᲀᛸᛶ(context);
                return r12;
            case 2:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                Context context2 = (Context) obj5;
                Uri uri = (Uri) obj4;
                try {
                    ᛷᛷᛵᛶ r13 = ᛷᛷᛵᛶ.ᛶᛴᛵᲁ;
                    ᛷᛷᛵᛶ.ᛵᲇᛴᲇ(context2, uri);
                    ᛱᲁᛱᛱ r14 = ᛷᛷᛵᛶ.ᛲᛲᛸᲈ(ᛷᛷᛵᛶ.ᲈᛶᛱᛳ(context2, uri));
                    if (r14 instanceof ᲈᛴᛱᛸ) {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        try {
                            if (!((ᲈᛴᛱᛸ) r14).ᛶᛴᛵᲁ.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream)) {
                                throw new IllegalStateException(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-928933251387392L).toString());
                            }
                            byteArray = byteArrayOutputStream.toByteArray();
                            byteArrayOutputStream.close();
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                ᲀᛵᛴᛶ.ᛷᲈᛸᲀ(byteArrayOutputStream, th2);
                                throw th3;
                            }
                        }
                    } else {
                        if (!(r14 instanceof ᛸᲇᲈᲈ)) {
                            throw new ᲀᛸᛳᲀ();
                        }
                        byteArray = ((ᛸᲇᲈᲈ) r14).ᛶᛴᛵᲁ;
                    }
                    int length2 = byteArray.length;
                    if (1 > length2 || length2 >= 4194305) {
                        throw new IllegalArgumentException(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-928963316158464L).toString());
                    }
                    String strEncodeToString = Base64.encodeToString(byteArray, 2);
                    int length3 = strEncodeToString.length();
                    obj3 = strEncodeToString;
                    if (length3 > 6000000) {
                        throw new IllegalArgumentException(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-929066395373568L).toString());
                    }
                    return new ᲈᲈᲇᛲ(obj3);
                } catch (Throwable th4) {
                    obj3 = new ᛴᲇᛴᛶ(th4);
                }
                break;
            case 3:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                ᛱᲇᛵ r15 = ᛷᛷᲇᲈ.ᛵᛷᛶ;
                byte b4 = 16;
                ᛷᲀᛴᛱ r0 = new ᛷᲀᛴᛱ((ᛶᛴᲁᲇ) obj4, b4);
                r15.getClass();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-386779529613312L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-386813889351680L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-386852544057344L);
                ᛷᛷᲇᲈ r16 = new ᛷᛷᲇᲈ((Context) this.ᛷᲈᛸᲀ, (String) obj5, r0);
                ᛷᛷᲈᛸ r17 = r16.ᛲᛲᛸᲈ;
                if ((r17 == null || !r17.ᛴᛱᛲᛵ) && (topActivity = ActivityStack.getTopActivity()) != null) {
                    ᛷᛷᲈᛸ r3 = new ᛷᛷᲈᛸ(topActivity);
                    r3.ᛲᛲᛸᲈ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-378331328942080L);
                    FrameLayout frameLayout = r16.ᛴᛱᛲᛵ;
                    r3.ᛴᛱᛲᛵ(frameLayout);
                    r3.ᲀᛵᛵᲁ = new ᛴᛶᛲᲀ((byte) 27);
                    ᛴᲀᲁᛴ r4 = new ᛴᲀᲁᛴ();
                    r4.ᲁᲈᲁᛶ = new ᛶᲀᛸᛱ(r16, b4);
                    r3.ᛸᛳᛱᛷ(r4);
                    r3.ᲁᲈᲁᛶ();
                    r16.ᛲᛲᛸᲈ = r3;
                    try {
                        r3.ᛷᲈᛸᲀ();
                        frameLayout.post(new ᲀᛱᛶ(r16, b3));
                        break;
                    } catch (Exception unused) {
                    }
                }
                String str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-941036469227520L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-378430113189888L);
                if (!r16.ᲁᲈᲁᛶ) {
                    ((TextView) r16.ᲇᛲᛲᛳ.ᲀᛵᛵᲁ).setText(ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(str5, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-378460177960960L), false) ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-378473062862848L) : ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(str5, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-378490242732032L), false) ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-378503127633920L) : ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-378520307503104L));
                }
                return r16;
            case 4:
                ᛱᛷᛴᛷ r7 = (ᛱᛷᛴᛷ) obj4;
                List list = (List) obj5;
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                if (((Boolean) ((ᛶᛴᛶᛵ) this.ᛷᲈᛸᲀ).getValue()).booleanValue()) {
                    if (list == null || !list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            if (((ᛱᛷᛴᛷ) it.next()).ᛶᛴᛵᲁ == r7.ᛶᛴᛵᲁ) {
                            }
                        }
                        list.add(r7);
                    } else {
                        list.add(r7);
                    }
                }
                return r2;
            case 5:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                ᛶᛱᛴᛶ r18 = (ᛶᛱᛴᛶ) this.ᛷᲈᛸᲀ;
                ᛴᛳᲁᛱ r8 = (ᛴᛳᲁᛱ) obj4;
                ᛲᲁᛴᛸ r19 = ᛶᛱᛴᛶ.ᲇᛸᛵᛶ;
                InputStream inputStreamOpenInputStream = r18.ᛶᛴᛵᲁ.getContentResolver().openInputStream((Uri) obj5);
                if (inputStreamOpenInputStream != null) {
                    try {
                        BufferedInputStream bufferedInputStream = new BufferedInputStream(new ᛷᲇᲁᲁ(inputStreamOpenInputStream, 85983232L, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-78052985409536L)));
                        bufferedInputStream.mark(4);
                        byte[] bArr = new byte[4];
                        int i = bufferedInputStream.read(bArr);
                        bufferedInputStream.reset();
                        if (i == 4 && bArr[0] == 80 && bArr[1] == 75 && (((b = bArr[2]) == 3 && bArr[3] == 4) || ((b == 5 && bArr[3] == 6) || (b == 7 && bArr[3] == 8)))) {
                            r6 = ᛶᛱᛴᛶ.ᲇᛲᛲᛳ(bufferedInputStream);
                        } else {
                            JSONObject jSONObject = ᛶᛱᛴᛶ.ᲈᛵᲇᛶ(bufferedInputStream, r8 == ᛴᛳᲁᛱ.ᛶᛲᲁᲀ ? 16777216L : 67108864L, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-78074460246016L)).ᛶᛴᛵᲁ;
                            r6 = (r8 == ᛴᛳᲁᛱ.ᲁᛱᲇᛳ || jSONObject.has(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-78108819984384L))) ? new ᲇᲁᛱᛱ(null, jSONObject) : new ᲇᲁᛱᛱ(jSONObject, null);
                        }
                        inputStreamOpenInputStream.close();
                    } catch (Throwable th5) {
                        try {
                            throw th5;
                        } catch (Throwable th6) {
                            ᲀᛵᛴᛶ.ᛷᲈᛸᲀ(inputStreamOpenInputStream, th5);
                            throw th6;
                        }
                    }
                } else {
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-78010035736576L));
                }
                return r6;
            case 6:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                AtomicLong atomicLong = ᛷᛴᛸᛴ.ᛶᛴᛵᲁ;
                return Boolean.valueOf(ᛷᛴᛸᛴ.ᲇᛲᛲᛳ((Context) this.ᛷᲈᛸᲀ, (String) obj5, (Aweme) obj4));
            default:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                OutputStream outputStreamOpenOutputStream = ((Context) this.ᛷᲈᛸᲀ).getContentResolver().openOutputStream((Uri) obj5);
                if (outputStreamOpenOutputStream == null) {
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-703365863968768L));
                    return null;
                }
                try {
                    String string = ((ᛱᛲᛴᛸ) obj4).ᛶᛴᛵᲁ.toString(2);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-703408813641728L);
                    byte[] bytes = string.getBytes(ᛱᛶᛵᛷ.ᛶᛴᛵᲁ);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-703468943183872L);
                    outputStreamOpenOutputStream.write(bytes);
                    outputStreamOpenOutputStream.close();
                    return r2;
                } catch (Throwable th7) {
                    try {
                        throw th7;
                    } catch (Throwable th8) {
                        ᲀᛵᛴᛶ.ᛷᲈᛸᲀ(outputStreamOpenOutputStream, th7);
                        throw th8;
                    }
                }
        }
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) throws IOException {
        byte b = this.ᲀᛵᛵᲁ;
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        ᛷᲈᛱᲈ r3 = (ᛷᲈᛱᲈ) obj;
        ᛲᛲᛷ r4 = (ᛲᛲᛷ) obj2;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ((ᛶᛵᛱᛶ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
            case 1:
                return ((ᛶᛵᛱᛶ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
            case 2:
                return ((ᛶᛵᛱᛶ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
            case 3:
                return ((ᛶᛵᛱᛶ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
            case 4:
                ((ᛶᛵᛱᛶ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
                return r1;
            case 5:
                return ((ᛶᛵᛱᛶ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
            case 6:
                return ((ᛶᛵᛱᛶ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
            default:
                ((ᛶᛵᛱᛶ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
                return r1;
        }
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r12) {
        byte b = this.ᲀᛵᛵᲁ;
        Object obj2 = this.ᛶᛲᲁᲀ;
        Object obj3 = this.ᲁᲈᛳᛸ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛶᛵᛱᛶ r10 = new ᛶᛵᛱᛶ((String) obj3, (String) obj2, r12, (byte) 0);
                r10.ᛷᲈᛸᲀ = obj;
                return r10;
            case 1:
                return new ᛶᛵᛱᛶ((Context) this.ᛷᲈᛸᲀ, (ArrayList) obj3, (Comment) obj2, r12, (byte) 1);
            case 2:
                ᛶᛵᛱᛶ r11 = new ᛶᛵᛱᛶ((Context) obj3, (Uri) obj2, r12, (byte) 2);
                r11.ᛷᲈᛸᲀ = obj;
                return r11;
            case 3:
                return new ᛶᛵᛱᛶ((Context) this.ᛷᲈᛸᲀ, (String) obj3, (ᛶᛴᲁᲇ) obj2, r12, (byte) 3);
            case 4:
                return new ᛶᛵᛱᛶ((ᛶᛴᛶᛵ) this.ᛷᲈᛸᲀ, (List) obj3, (ᛱᛷᛴᛷ) obj2, r12, (byte) 4);
            case 5:
                return new ᛶᛵᛱᛶ((ᛶᛱᛴᛶ) this.ᛷᲈᛸᲀ, (Uri) obj3, (ᛴᛳᲁᛱ) obj2, r12, (byte) 5);
            case 6:
                return new ᛶᛵᛱᛶ((Context) this.ᛷᲈᛸᲀ, (String) obj3, (Aweme) obj2, r12, (byte) 6);
            default:
                return new ᛶᛵᛱᛶ((Context) this.ᛷᲈᛸᲀ, (Uri) obj3, (ᛱᛲᛴᛸ) obj2, r12, (byte) 7);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛶᛵᛱᛶ(Object obj, Comparable comparable, ᛲᛲᛷ r3, byte b) {
        super(2, r3);
        this.ᲀᛵᛵᲁ = b;
        this.ᲁᲈᛳᛸ = obj;
        this.ᛶᛲᲁᲀ = comparable;
    }
}
