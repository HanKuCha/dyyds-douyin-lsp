package yyds;

import android.content.Context;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import com.ss.android.ugc.awemes.MainActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᛶᛱᲇᲇ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ Object ᛸᛳᛱᛷ;
    public final /* synthetic */ Object ᲁᲈᲁᛶ;

    public /* synthetic */ ᛶᛱᲇᲇ(Object obj, Object obj2, Object obj3, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
        this.ᲁᲈᲁᛶ = obj2;
        this.ᛸᛳᛱᛷ = obj3;
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        ᛶᛴᛶᛵ r7;
        byte b = this.ᛴᛱᛲᛵ;
        ᛲᛱᛴᲀ r5 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        Object obj3 = this.ᛸᛳᛱᛷ;
        Object obj4 = this.ᲁᲈᲁᛶ;
        Object obj5 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛶᛴᛶᛵ r0 = (ᛶᛴᛶᛵ) obj5;
                ᛶᛴᛶᛵ r8 = (ᛶᛴᛶᛵ) obj4;
                ᛶᛴᛶᛵ r6 = (ᛶᛴᛶᛵ) obj3;
                ᛶᲁᲀᲁ r1 = (ᛶᲁᲀᲁ) obj;
                int iIntValue = ((Integer) obj2).intValue();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-163492769828864L);
                if (!r1.ᛶᛵ(iIntValue & 1, (iIntValue & 3) != 2)) {
                    r1.ᛶᛱᛸᛲ();
                } else {
                    ᛵᛲᲁᲈ r11 = ᛷᛴᛱᲀ.ᛸᛲᛵᲁ;
                    ᛸᲈᛲᛶ r9 = ᛸᲁᛵᲈ.ᛶᛴᛵᲁ;
                    ᲈᛳᛵᛱ r10 = new ᲈᛳᛵᛱ(16.0f, new ᛱᛶᲁᛸ((byte) 0));
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-164248684072960L);
                    ᛵᛲᛷ r12 = ᛱᲁᛵᛷ.ᛶᛴᛵᲁ(r10, r1, 0);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-164716835508224L);
                    int iHashCode = Long.hashCode(r1.ᛶᛷᛷᛶ);
                    ᲁᲁᛶ r13 = r1.ᲁᲈᛳᛸ();
                    ᛶᲁᛵᛸ r14 = ᛳᛴᛱᛸ.ᲈᛶᛱᛳ(r1, r11);
                    ᛲᲈᲁᲇ.ᲇᛲᛲᛳ.getClass();
                    ᛸᛴᲁᛱ r15 = ᛲᛵᛶᲇ.ᲈᛵᲇᛶ;
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-165073317793792L);
                    r1.ᛷᲇᛲᛷ();
                    if (r1.ᛸᛲᲁᲀ) {
                        r1.ᛷᲈᛸᲀ(r15);
                    } else {
                        r1.ᛳᛵᲀᛶ();
                    }
                    ᛷᛴᛸᛳ r16 = ᛲᛵᛶᲇ.ᲇᛸᛵᛶ;
                    ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(r12, r16, r1);
                    ᛷᛴᛸᛳ r17 = ᛲᛵᛶᲇ.ᛸᛲᛵᲁ;
                    ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(r13, r17, r1);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    ᛷᛴᛸᛳ r18 = ᛲᛵᛶᲇ.ᛴᛱᛲᛵ;
                    ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(numValueOf, r18, r1);
                    ᲀᛷᛱᲁ r19 = ᛲᛵᛶᲇ.ᛲᛲᛸᲈ;
                    ᛱᛶᲀᲁ.ᛳᲈᲁᛲ(r1, r19);
                    ᛷᛴᛸᛳ r2 = ᛲᛵᛶᲇ.ᲇᛲᛲᛳ;
                    ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(r14, r2, r1);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-165425505112064L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-165545764196352L);
                    long j = ((ᲀᛷᛳᲇ) r0.getValue()).ᛶᛴᛵᲁ;
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-165842116939776L);
                    boolean z = r1.ᛴᛱᛲᛵ(r0);
                    Object obj6 = r1.ᛶᛲᲈᲈ();
                    ᛴᛶᛲᲀ r110 = ᛷᲈᲀᛵ.ᛶᛴᛵᲁ;
                    if (z || obj6 == r110) {
                        obj6 = new ᲈᛲᛸᲇ(r0, (byte) 2);
                        r1.ᲇᛴᲈᲈ(obj6);
                    }
                    ᛳᲁᛲᲁ.ᛶᛴᛵᲁ(j, (ᲀᛸᲁᛱ) obj6, r11, 0, 0, false, false, 0.0f, 0.0f, r1, 384);
                    ᲈᛳᛵᛱ r20 = new ᲈᛳᛵᛱ(16.0f, new ᛱᛶᲁᛸ((byte) 0));
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-166039685435392L);
                    ᲇᛶᛵᲁ r21 = ᛶᛴᲀᲀ.ᛶᛴᛵᲁ(r20, ᛶᲀᲇᛶ.ᛸᛳᛶᲁ, r1, 0);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-166486362034176L);
                    int iHashCode2 = Long.hashCode(r1.ᛶᛷᛷᛶ);
                    ᲁᲁᛶ r111 = r1.ᲁᲈᛳᛸ();
                    ᛶᲁᛵᛸ r112 = ᛳᛴᛱᛸ.ᲈᛶᛱᛳ(r1, r11);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-166842844319744L);
                    r1.ᛷᲇᛲᛷ();
                    if (r1.ᛸᛲᲁᲀ) {
                        r1.ᛷᲈᛸᲀ(r15);
                    } else {
                        r1.ᛳᛵᲀᛶ();
                    }
                    ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(r21, r16, r1);
                    ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(r111, r17, r1);
                    ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(Integer.valueOf(iHashCode2), r18, r1);
                    ᛱᛶᲀᲁ.ᛳᲈᲁᛲ(r1, r19);
                    ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(r112, r2, r1);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-167195031638016L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-167306700787712L);
                    ᛶᲁᛵᛸ r113 = ᲇᛴᛲᛱ.ᛶᛴᛵᲁ();
                    String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-167706132746240L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-167719017648128L);
                    Object obj7 = r1.ᛶᛲᲈᲈ();
                    if (obj7 == r110) {
                        r7 = r8;
                        obj7 = new ᛷᛶᛴᛶ(r7, (byte) 4);
                        r1.ᲇᛴᲈᲈ(obj7);
                    } else {
                        r7 = r8;
                    }
                    ᛱᛵᲀᛸ.ᛴᛱᛲᛵ(str, (ᛷᛲᲁᛶ) obj7, r113, false, 0.0f, 0.0f, 0.0f, null, null, null, r1, 54);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-167916586143744L);
                    boolean z2 = r1.ᛴᛱᛲᛵ(r0);
                    Object obj8 = r1.ᛶᛲᲈᲈ();
                    if (z2 || obj8 == r110) {
                        obj8 = new ᛱᛴᛴᛵ(r0, r6, r7, (byte) 7);
                        r1.ᲇᛴᲈᲈ(obj8);
                    }
                    ᛷᛲᲁᛶ r3 = (ᛷᛲᲁᛶ) obj8;
                    ᛶᲁᛵᛸ r22 = ᲇᛴᛲᛱ.ᛶᛴᛵᲁ();
                    ᲈᲈᲀ r4 = ᛶᛶᛷᛶ.ᛶᛴᛵᲁ;
                    long j2 = ((ᲀᛷᛳᲇ) ((ᛶᛱᛱᲈ) r1.ᲀᛵᛵᲁ(r4)).ᛶᛴᛵᲁ.getValue()).ᛶᛴᛵᲁ;
                    long j3 = ((ᲀᛷᛳᲇ) ((ᛶᛱᛱᲈ) r1.ᲀᛵᛵᲁ(r4)).ᛷᲈᛸᲀ.getValue()).ᛶᛴᛵᲁ;
                    long j4 = ((ᲀᛷᛳᲇ) ((ᛶᛱᛱᲈ) r1.ᲀᛵᛵᲁ(r4)).ᲈᛵᲇᛶ.getValue()).ᛶᛴᛵᲁ;
                    long j5 = ((ᲀᛷᛳᲇ) ((ᛶᛱᛱᲈ) r1.ᲀᛵᛵᲁ(r4)).ᲁᲈᛳᛸ.getValue()).ᛶᛴᛵᲁ;
                    boolean z3 = r1.ᲇᛸᛵᛶ(j2) | r1.ᲇᛸᛵᛶ(j3) | r1.ᲇᛸᛵᛶ(j4) | r1.ᲇᛸᛵᛶ(j5);
                    Object obj9 = r1.ᛶᛲᲈᲈ();
                    if (z3 || obj9 == r110) {
                        ᛳᲇᛲᛴ r114 = new ᛳᲇᛲᛴ(j2, j3, j4, j5);
                        r1.ᲇᛴᲈᲈ(r114);
                        obj9 = r114;
                    }
                    ᛱᛵᲀᛸ.ᛶᛴᛵᲁ(r3, r22, false, 0.0f, 0.0f, 0.0f, (ᛳᲇᛲᛴ) obj9, null, null, ᛷᛵᛷᛳ.ᛶᛴᛵᲁ, r1, 0, 956);
                    r1.ᲇᲈᛱᛵ(true);
                    r1.ᲇᲈᛱᛵ(true);
                }
                break;
            case 1:
                Context context = (Context) obj5;
                Spinner spinner = (Spinner) obj4;
                ᛶᲀᛳᛲ r23 = (ᛶᲀᛳᛲ) obj3;
                String str2 = (String) obj2;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-625807344537600L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-625858884145152L);
                ᲈᛶᛸᛱ.ᛶᛴᛵᲁ.getClass();
                ArrayList arrayList = ᲈᛶᛸᛱ.ᲈᛵᲇᛶ(context);
                ArrayAdapter arrayAdapter = new ArrayAdapter(context, 1712062640, arrayList);
                arrayAdapter.setDropDownViewResource(1712062639);
                spinner.setAdapter((SpinnerAdapter) arrayAdapter);
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r23.ᛴᛱᛲᛵ, (String) obj)) {
                    r23.ᛴᛱᛲᛵ = str2;
                }
                int iIndexOf = arrayList.indexOf(r23.ᛴᛱᛲᛵ);
                if (iIndexOf >= 0) {
                    spinner.setSelection(iIndexOf);
                }
                break;
            case 2:
                ((Integer) obj2).getClass();
                ᛳᛲᛵᲁ.ᛶᛴᛵᲁ((ᛶᲁᛵᛸ) obj5, (ᛳᛸᛷᛴ) obj4, (ᲁᛷᛷᛴ) obj3, (ᛶᲁᲀᲁ) obj, ᛴᛵᲈᛷ.ᛳᲈᲁᛲ(3073));
                break;
            case 3:
                ᛱᲈᲁᲀ r24 = (ᛱᲈᲁᲀ) obj5;
                ᲁᛷᛷᛴ r25 = (ᲁᛷᛷᛴ) obj4;
                ᛸᛱᛵᛲ r26 = (ᛸᛱᛵᛲ) obj3;
                ᛶᲁᲀᲁ r27 = (ᛶᲁᲀᲁ) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-173809281273856L);
                if (!r27.ᛶᛵ(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    r27.ᛶᛱᛸᛲ();
                } else {
                    ᛴᛷᛲᲈ r28 = ᲀᛵᛲᛳ.ᛶᛴᛵᲁ;
                    ᛷᛵᛷᛳ.ᛶᛴᛵᲁ(ᲀᛵᛲᛳ.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ(r24.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ), ᛱᲈᛳᛲ.ᛸᛴᲈᛳ(882926226, new ᛲᲀᛳᛶ((Object) r25, (Object) r26, (byte) 9), r27), r27, 56);
                }
                break;
            case 4:
                MainActivity mainActivity = (MainActivity) obj5;
                TextView textView = (TextView) obj3;
                View view = (View) obj2;
                List list = MainActivity.ᛴᛸᲁᛷ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-416685386895360L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-416724041601024L);
                mainActivity.ᲇᛲᛲᛳ((ᛷᲀᛶᲇ) obj);
                Iterator it = ((ArrayList) obj4).iterator();
                while (it.hasNext()) {
                    mainActivity.ᲁᛱᲀᲈ((ᛸᛴᛴᲈ) it.next());
                }
                textView.setBackground(mainActivity.ᛷᲈᛸᲀ());
                textView.setTextColor(MainActivity.ᛲᲀᛳᛶ(mainActivity));
                view.animate().scaleX(0.96f).scaleY(0.96f).setDuration(90L).withEndAction(new ᛴᛴᛱᛳ(view, (byte) 2)).start();
                break;
            case 5:
                ((Integer) obj2).getClass();
                ᛷᛵᛷᛳ.ᲇᛲᛲᛳ((ᛲᛷᛴᛵ) obj5, (ᲈᛴᛸᛱ) obj4, (ᲁᛷᛷᛴ) obj3, (ᛶᲁᲀᲁ) obj, ᛴᛵᲈᛷ.ᛳᲈᲁᛲ(391));
                break;
            case 6:
                String str3 = (String) obj5;
                Context context2 = (Context) obj4;
                ᛷᛲᛸᛶ r115 = (ᛷᛲᛸᛶ) obj3;
                String str4 = (String) obj;
                ᲀᛸᲁᛱ r29 = (ᲀᛸᲁᛱ) obj2;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1177766476648448L);
                if (str4 == null) {
                    str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1177805131354112L);
                }
                String string = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str4).toString();
                if (string.length() == 0) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1177809426321408L));
                    r29.ᲁᲈᲁᛶ(Boolean.FALSE);
                } else if (!string.equals(str3)) {
                    ᲈᛶᛸᛱ.ᛶᛴᛵᲁ.getClass();
                    ArrayList arrayList2 = ᲈᛶᛸᛱ.ᲈᛵᲇᛶ(context2);
                    if (!arrayList2.contains(str3)) {
                        ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1177848081027072L));
                        r29.ᲁᲈᲁᛶ(Boolean.FALSE);
                    } else if (!arrayList2.contains(string)) {
                        ᛸᛴᲇ r30 = ᛸᛴᲇ.ᲈᛶᛱᛳ.ᲇᛸᛵᛶ(context2);
                        ᛷᛱᲁᛳ r31 = new ᛷᛱᲁᛳ(r29, context2, str3, string, r115);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1331809773686784L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1331861313294336L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1331912852901888L);
                        ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, (ᛲᲁᲇᛱ) r30.ᲁᲈᲁᛶ, new ᛲᛱᲁᲈ(r30, str3, string, r31, null, (byte) 8));
                    } else {
                        ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1177882440765440L));
                        r29.ᲁᲈᲁᛶ(Boolean.FALSE);
                    }
                } else {
                    r29.ᲁᲈᲁᛶ(Boolean.TRUE);
                }
                break;
            default:
                Context context3 = (Context) obj5;
                ᛱᲈᛲᲈ r32 = (ᛱᲈᛲᲈ) obj3;
                ᲀᛸᲁᛱ r33 = (ᲀᛸᲁᛱ) obj2;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1177908210569216L);
                ᲈᛶᛸᛱ.ᛶᛴᛵᲁ.getClass();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-417913747542016L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-417948107280384L);
                ArrayList arrayList3 = ᲈᛶᛸᛱ.ᲈᛵᲇᛶ(context3);
                if (!arrayList3.remove((String) obj4)) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1177976930045952L));
                    r33.ᲁᲈᲁᛶ(Boolean.FALSE);
                } else {
                    ᲈᛶᛸᛱ.ᛴᛱᛲᛵ(context3, arrayList3);
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1177946865274880L));
                    ᲇᲈᲀᛸ r34 = ᲇᲈᲀᛸ.ᛶᛴᛵᲁ;
                    ᲇᲈᲀᛸ.ᛶᛲᲁᲀ(context3);
                    r32.ᲈᛵᲇᛶ();
                    r33.ᲁᲈᲁᛶ(Boolean.TRUE);
                }
                break;
        }
        return r5;
    }

    public /* synthetic */ ᛶᛱᲇᲇ(Object obj, Object obj2, ᲁᛷᛷᛴ r3, int i, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
        this.ᲁᲈᲁᛶ = obj2;
        this.ᛸᛳᛱᛷ = r3;
    }
}
