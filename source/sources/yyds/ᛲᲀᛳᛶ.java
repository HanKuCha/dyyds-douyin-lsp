package yyds;

import android.app.Dialog;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import java.io.File;
import java.util.Collections;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᛲᲀᛳᛶ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ Object ᲁᲈᲁᛶ;

    public /* synthetic */ ᛲᲀᛳᛶ(ᲀᛶᲀᛶ r1, Dialog dialog, Object obj) {
        this.ᛴᛱᛲᛵ = (byte) 10;
        this.ᛲᛲᛸᲈ = dialog;
        this.ᲁᲈᲁᛶ = obj;
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        ᛸᛳᛱᛷ r9;
        Object obj3;
        Object obj4;
        byte b = 2;
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲈᲇᛱᲁ r0 = (ᲈᲇᛱᲁ) this.ᛲᛲᛸᲈ;
                ᛶᲀᛳᛲ r10 = (ᛶᲀᛳᛲ) this.ᲁᲈᲁᛶ;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-374822340661248L);
                ᛸᛳᛶᲁ r11 = ᛸᛳᛶᲁ.ᛶᛴᛵᲁ;
                String str = ((ᲇᛸᛵᛶ) obj).ᛶᛴᛵᲁ;
                r11.getClass();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-707257104338944L);
                synchronized (ᛸᛳᛶᲁ.ᛴᛱᛲᛵ) {
                    ᛸᛲᛵᲁ r1 = (ᛸᛲᛵᲁ) ᛸᛳᛶᲁ.ᲈᛵᲇᛶ().get(str);
                    if (r1 != null) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap(ᛸᛳᛶᲁ.ᲈᛵᲇᛶ());
                        linkedHashMap.put(str, ᛸᛲᛵᲁ.ᛶᛴᛵᲁ(r1, null, zBooleanValue, System.currentTimeMillis(), 7));
                        ᛸᛳᛶᲁ.ᲀᛵᛵᲁ(linkedHashMap);
                    }
                }
                Object obj5 = r10.ᛴᛱᛲᛵ;
                if (obj5 == null) {
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-374848110465024L);
                    r9 = null;
                } else {
                    r9 = (ᛸᛳᛱᛷ) obj5;
                }
                ᲈᲀᛳᛷ.ᛸᛴᲈᛳ(r0, r9);
                ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(zBooleanValue ? -374882470203392L : -374951189680128L));
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 1:
                ᲁᲇᲀᲀ r12 = (ᲁᲇᲀᲀ) obj;
                ᛴᲁᛸᛵ r13 = (ᛴᲁᛸᛵ) obj2;
                return ((ᲁᛱᲈᛷ) this.ᛲᛲᛸᲈ).ᛴᛱᛲᛵ(r12, r12.ᲇᲀᛴᛸ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ, new ᲁᛷᛷᛴ(-431986394, true, new ᛲᲀᛳᛶ((ᲁᛷᛷᛴ) this.ᲁᲈᲁᛶ, new ᛳᲁᛸᛳ(r12, r13.ᛶᛴᛵᲁ), b))), r13.ᛶᛴᛵᲁ);
            case 2:
                ᲁᛷᛷᛴ r2 = (ᲁᛷᛷᛴ) this.ᛲᛲᛸᲈ;
                ᛳᲁᛸᛳ r14 = (ᛳᲁᛸᛳ) this.ᲁᲈᲁᛶ;
                ᛶᲁᲀᲁ r15 = (ᛶᲁᲀᲁ) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (r15.ᛶᛵ(iIntValue & 1, (iIntValue & 3) != 2)) {
                    r2.ᲇᛸᛵᛶ(r14, r15, 0);
                } else {
                    r15.ᛶᛱᛸᛲ();
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 3:
                ᛶᲁᛵᛸ r3 = (ᛶᲁᛵᛸ) this.ᛲᛲᛸᲈ;
                ᲁᛷᛷᛴ r16 = (ᲁᛷᛷᛴ) this.ᲁᲈᲁᛶ;
                ᛶᲁᲀᲁ r17 = (ᛶᲁᲀᲁ) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (r17.ᛶᛵ(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    ᲇᛶᛵᲁ r18 = ᛶᛴᲀᲀ.ᛶᛴᛵᲁ(ᛳᛲᛵᲁ.ᲇᛲᛲᛳ, ᛶᲀᲇᛶ.ᲁᛵᲀᛵ, r17, 54);
                    int iHashCode = Long.hashCode(r17.ᛶᛷᛷᛶ);
                    ᲁᲁᛶ r4 = r17.ᲁᲈᛳᛸ();
                    ᛶᲁᛵᛸ r5 = ᛳᛴᛱᛸ.ᲈᛶᛱᛳ(r17, r3);
                    ᛲᲈᲁᲇ.ᲇᛲᛲᛳ.getClass();
                    ᛸᛴᲁᛱ r6 = ᛲᛵᛶᲇ.ᲈᛵᲇᛶ;
                    r17.ᛷᲇᛲᛷ();
                    if (r17.ᛸᛲᲁᲀ) {
                        r17.ᛷᲈᛸᲀ(r6);
                    } else {
                        r17.ᛳᛵᲀᛶ();
                    }
                    ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(r18, ᛲᛵᛶᲇ.ᲇᛸᛵᛶ, r17);
                    ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(r4, ᛲᛵᛶᲇ.ᛸᛲᛵᲁ, r17);
                    ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(Integer.valueOf(iHashCode), ᛲᛵᛶᲇ.ᛴᛱᛲᛵ, r17);
                    ᛱᛶᲀᲁ.ᛳᲈᲁᛲ(r17, ᛲᛵᛶᲇ.ᛲᛲᛸᲈ);
                    ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(r5, ᛲᛵᛶᲇ.ᲇᛲᛲᛳ, r17);
                    r16.ᲇᛸᛵᛶ(ᲇᛴᛲᛱ.ᛶᛴᛵᲁ, r17, 6);
                    r17.ᲇᲈᛱᛵ(true);
                } else {
                    r17.ᛶᛱᛸᛲ();
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 4:
                ((Integer) obj2).getClass();
                ᲈᛳᛷᛷ.ᛶᛴᛵᲁ((ᛶᲁᛵᛸ) this.ᛲᛲᛸᲈ, (ᲀᛸᲁᛱ) this.ᲁᲈᲁᛶ, (ᛶᲁᲀᲁ) obj, ᛴᛵᲈᛷ.ᛳᲈᲁᛲ(7));
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 5:
                String str2 = (String) this.ᛲᛲᛸᲈ;
                ᲀᛲᲁᛸ r19 = (ᲀᛲᲁᛸ) this.ᲁᲈᲁᛶ;
                File file = (File) obj;
                Dialog dialog = (Dialog) obj2;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1132716564680704L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1132738039517184L);
                try {
                    ᲀᛵᛴᛶ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1132768104288256L) + file.getAbsolutePath() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1132836823764992L) + str2);
                    File file2 = new File(str2);
                    ᲁᲇᲈᛷ.ᲇᛵᲀᛷ(file, file2);
                    ᲀᛵᛴᛶ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1132896953307136L) + file2);
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1132922723110912L));
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ(r19);
                    dialog.dismiss();
                    break;
                } catch (Exception e) {
                    String str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1132944197947392L) + e;
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str3, e);
                    ᛱᛶᲀᲁ.ᲇᛵᲀᛷ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1133025802326016L) + e.getMessage());
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 6:
                ᛸᛳᛱᛸ r7 = (ᛸᛳᛱᛸ) this.ᛲᛲᛸᲈ;
                View view = (View) this.ᲁᲈᲁᛶ;
                File file3 = (File) obj;
                ᛲᛱᛴᲀ r8 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1135280660156416L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1135302134992896L);
                ((Dialog) obj2).dismiss();
                try {
                    Context context = view.getContext();
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1135332199763968L);
                    r7.ᲁᛳᛵᲀ(context, file3);
                    obj3 = r8;
                } catch (Throwable th) {
                    obj3 = new ᛴᲇᛴᛶ(th);
                }
                Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj3);
                if (th2 != null) {
                    String str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1135400919240704L) + th2;
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str4, th2);
                    ᛱᛶᲀᲁ.ᲇᛵᲀᛷ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1135452458848256L) + th2.getMessage());
                }
                return r8;
            case 7:
                ((Integer) obj2).getClass();
                ᛷᛵᛷᛳ.ᛶᛴᛵᲁ((ᛱᛶᛷᛳ) this.ᛲᛲᛸᲈ, (ᲁᛷᛷᛴ) this.ᲁᲈᲁᛶ, (ᛶᲁᲀᲁ) obj, ᛴᛵᲈᛷ.ᛳᲈᲁᛲ(57));
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 8:
                ᲈᲁᛴᛳ r20 = (ᲈᲁᛴᛳ) this.ᛲᛲᛸᲈ;
                ᛱᛵᲇᛱ r21 = (ᛱᛵᲇᛱ) this.ᲁᲈᲁᛶ;
                int iIntValue3 = ((Integer) obj).intValue();
                if (obj2 instanceof ᛸᛱᛲᲁ) {
                    ((ᛵᲈᛴᛳ) r20.ᛷᲈᛸᲀ).ᲈᛵᲇᛶ((ᛸᛱᛲᲁ) obj2);
                } else if (!(obj2 instanceof ᛷᛱᛶᲇ)) {
                    if (obj2 instanceof ᛷᲇᛸᛲ) {
                        ᲈᛳᛷᛷ.ᲁᛵᛵᛶ(r21, iIntValue3, obj2);
                        r20.ᛸᛲᛵᲁ((ᛷᲇᛸᛲ) obj2);
                    } else if (obj2 instanceof ᛸᛳᲇᲇ) {
                        ᲈᛳᛷᛷ.ᲁᛵᛵᛶ(r21, iIntValue3, obj2);
                        ((ᛸᛳᲇᲇ) obj2).ᲇᛲᛲᛳ();
                    }
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 9:
                ᲁᛷᛷᛴ r22 = (ᲁᛷᛷᛴ) this.ᛲᛲᛸᲈ;
                ᛸᛱᛵᛲ r23 = (ᛸᛱᛵᛲ) this.ᲁᲈᲁᛶ;
                ᛶᲁᲀᲁ r110 = (ᛶᲁᲀᲁ) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-173173626114048L);
                if (r110.ᛶᛵ(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    r22.ᲇᛸᛵᛶ(r23, r110, 0);
                } else {
                    r110.ᛶᛱᛸᛲ();
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 10:
                Dialog dialog2 = (Dialog) this.ᛲᛲᛸᲈ;
                Object obj6 = this.ᲁᲈᲁᛶ;
                Context context2 = (Context) obj;
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1287047624527872L);
                try {
                    obj4 = ᲁᛵᛵᲈ.ᛲᛲᛸᲈ.ᛶᲈᛸ(obj6);
                    break;
                } catch (Throwable th3) {
                    obj4 = new ᛴᲇᛴᛶ(th3);
                }
                Throwable th4 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj4);
                if (th4 != null) {
                    String str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1287081984266240L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str5, th4);
                }
                Throwable th5 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj4);
                if (th5 != null) {
                    String str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1287124933939200L);
                    String str7 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1287150703742976L);
                    String str8 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1287172178579456L);
                    String str9 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1287185063481344L);
                    String message = th5.getMessage();
                    if (message == null) {
                        message = th5.getClass().getName();
                    }
                    obj4 = new ᛶᛷᛶᛸ(str6, str7, Collections.singletonList(new ᛳᛱᛴᛸ(str8, Collections.singletonList(new ᲇᲀᛶᛲ(str9, message)))), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1287197948383232L));
                }
                ᛶᛷᛶᛸ r24 = (ᛶᛷᛶᛸ) obj4;
                if (dialog2 != null) {
                    dialog2.dismiss();
                }
                new Handler(Looper.getMainLooper()).post(new ᲀᛲᛳᲁ(context2, r24, zBooleanValue2));
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 11:
                ᲁᛷᛷᛴ r25 = (ᲁᛷᛷᛴ) this.ᛲᛲᛸᲈ;
                ᛳᛱᛵᲀ r26 = (ᛳᛱᛵᲀ) this.ᲁᲈᲁᛶ;
                ᛶᲁᲀᲁ r111 = (ᛶᲁᲀᲁ) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                if (r111.ᛶᛵ(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    ᲇᛲᲁᛸ r112 = ᲇᛲᲁᛸ.ᛶᛴᛵᲁ;
                    ᲁᛱᲈᛷ r27 = ᛵᲀᲇᲇ.ᲇᛲᛲᛳ(ᛶᲀᲇᛶ.ᛸᛳᛱᛷ, false);
                    int iHashCode2 = Long.hashCode(r111.ᛶᛷᛷᛶ);
                    ᲁᲁᛶ r28 = r111.ᲁᲈᛳᛸ();
                    ᛶᲁᛵᛸ r113 = ᛳᛴᛱᛸ.ᲈᛶᛱᛳ(r111, r112);
                    ᛲᲈᲁᲇ.ᲇᛲᛲᛳ.getClass();
                    ᛸᛴᲁᛱ r29 = ᛲᛵᛶᲇ.ᲈᛵᲇᛶ;
                    r111.ᛷᲇᛲᛷ();
                    if (r111.ᛸᛲᲁᲀ) {
                        r111.ᛷᲈᛸᲀ(r29);
                    } else {
                        r111.ᛳᛵᲀᛶ();
                    }
                    ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(r27, ᛲᛵᛶᲇ.ᲇᛸᛵᛶ, r111);
                    ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(r28, ᛲᛵᛶᲇ.ᛸᛲᛵᲁ, r111);
                    ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(Integer.valueOf(iHashCode2), ᛲᛵᛶᲇ.ᛴᛱᛲᛵ, r111);
                    ᛱᛶᲀᲁ.ᛳᲈᲁᛲ(r111, ᛲᛵᛶᲇ.ᛲᛲᛸᲈ);
                    ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(r113, ᛲᛵᛶᲇ.ᲇᛲᛲᛳ, r111);
                    r25.ᲇᛸᛵᛶ(r26, r111, 6);
                    r111.ᲇᲈᛱᛵ(true);
                } else {
                    r111.ᛶᛱᛸᛲ();
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 12:
                ((Integer) obj2).getClass();
                ((ᲀᛳᛶᲁ) this.ᛲᛲᛸᲈ).ᛶᛴᛵᲁ(this.ᲁᲈᲁᛶ, (ᛶᲁᲀᲁ) obj, ᛴᛵᲈᛷ.ᛳᲈᲁᛲ(1));
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            default:
                ᛶᲀᛳᛲ r30 = (ᛶᲀᛳᛲ) this.ᲁᲈᲁᛶ;
                ᛶᲈᲇᛸ r31 = (ᛶᲈᲇᛸ) this.ᛲᛲᛸᲈ;
                String str10 = (String) obj2;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1175855216201728L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1175906755809280L);
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r30.ᛴᛱᛲᛵ, (String) obj)) {
                    r30.ᛴᛱᛲᛵ = str10;
                }
                r31.ᲈᛵᲇᛶ();
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        }
    }

    public /* synthetic */ ᛲᲀᛳᛶ(Object obj, Object obj2, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
        this.ᲁᲈᲁᛶ = obj2;
    }

    public /* synthetic */ ᛲᲀᛳᛶ(byte b, int i, Object obj, Object obj2) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
        this.ᲁᲈᲁᛶ = obj2;
    }

    public /* synthetic */ ᛲᲀᛳᛶ(ᛶᲀᛳᛲ r2, ᛶᲈᲇᛸ r3) {
        this.ᛴᛱᛲᛵ = (byte) 13;
        this.ᲁᲈᲁᛶ = r2;
        this.ᛲᛲᛸᲈ = r3;
    }
}
