package yyds;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.os.Handler;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import com.android.NativeUtil;
import com.android.app.CustomRecyclerView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᛲᲈᲁᛷ implements View.OnClickListener {
    public final /* synthetic */ Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ Object ᛸᛳᛱᛷ;
    public final /* synthetic */ Object ᲀᛵᛵᲁ;
    public final /* synthetic */ Object ᲁᲈᲁᛶ;

    public /* synthetic */ ᛲᲈᲁᛷ(Context context, List list, Dialog dialog, ᛶᲀᛳᛲ r5) {
        this.ᛴᛱᛲᛵ = (byte) 20;
        this.ᲁᲈᲁᛶ = context;
        this.ᛲᛲᛸᲈ = list;
        this.ᲀᛵᛵᲁ = dialog;
        this.ᛸᛳᛱᛷ = r5;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int color;
        int color2;
        byte b = this.ᛴᛱᛲᛵ;
        byte b2 = 1;
        int i = 0;
        Object obj = this.ᲀᛵᛵᲁ;
        Object obj2 = this.ᛸᛳᛱᛷ;
        Object obj3 = this.ᛲᛲᛸᲈ;
        Object obj4 = this.ᲁᲈᲁᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                List list = (List) obj3;
                Context context = (Context) obj4;
                ᛶᲀᛳᛲ r10 = (ᛶᲀᛳᛲ) obj2;
                ᲈᲇᛱᲁ r9 = (ᲈᲇᛱᲁ) obj;
                ArrayList arrayList = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((ᲀᛷᛶᛳ) it.next()).ᲁᲈᛳᛸ());
                }
                new AlertDialog.Builder(context).setTitle(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-109595225231360L)).setItems((String[]) arrayList.toArray(new String[0]), new ᛲᛸᲇᲇ(r10, list, r9, (byte) 0)).show();
                return;
            case 1:
                RadioGroup radioGroup = (RadioGroup) obj4;
                AlertDialog alertDialog = (AlertDialog) obj2;
                ᲁᛸᛲᛶ r11 = (ᲁᛸᛲᛶ) obj;
                String string = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(ᲇᛱᛴᛱ.ᛶᛲᲈᲈ(ᲇᛱᛴᛱ.ᛶᛲᲈᲈ(((EditText) obj3).getText().toString(), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-107933072887808L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-107941662822400L)), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-107945957789696L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-107954547724288L))).toString();
                if (string.length() <= 0) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-107997497397248L));
                    return;
                }
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-16978550460416L);
                ᲈᲀᲈᲀ r3 = ᛷᛸᛵᛴ.ᛲᛸᛱᲇ;
                ᛳᛲᲇᲇ[] r4 = ᛷᛸᛵᛴ.ᲈᛵᲇᛶ;
                r3.ᲇᛲᛲᛳ(r4[217], string);
                ᛷᛸᛵᛴ.ᲇᛳᛷ.ᲇᛲᛲᛳ(r4[219], Integer.valueOf(radioGroup.getCheckedRadioButtonId() != 1711866849 ? 1 : 2));
                ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-107958842691584L));
                alertDialog.dismiss();
                r11.ᛶᛴᛵᲁ();
                return;
            case 2:
                ((Dialog) obj3).dismiss();
                ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᲁᲇᲇᛵ.ᲈᛵᲇᛶ(), new ᲇᛱᲈᛵ(obj4, obj2, obj, (ᛲᛲᛷ) null, (byte) 3));
                return;
            case 3:
                View view2 = (View) obj3;
                EditText editText = (EditText) obj4;
                View view3 = (View) obj2;
                ᛴᛵᛵᛶ r12 = (ᛴᛵᛵᛶ) obj;
                try {
                    ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                    color = ᛷᛸᛵᛴ.ᛸᛴᲈᛳ().length() > 0 ? Color.parseColor(ᛷᛸᛵᛴ.ᛸᛴᲈᛳ()) : -1;
                    break;
                } catch (Exception unused) {
                }
                ᲈᛳᛲᲁ r1 = ᲈᛳᛲᲁ.ᛶᛴᛵᲁ;
                Context context2 = view2.getContext();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1325723805028352L);
                ᛳᲈᲁᛲ r5 = new ᛳᲈᲁᛲ(editText, view2, view3, r12);
                r1.getClass();
                ᲈᛳᛲᲁ.ᛶᛴᛵᲁ(context2, color, r5);
                return;
            case 4:
                final List list2 = (List) obj3;
                View view4 = (View) obj4;
                View view5 = (View) obj2;
                ᛷᲇᛷᛴ r13 = (ᛷᲇᛷᛴ) obj;
                ArrayList arrayList2 = new ArrayList();
                int i2 = 0;
                for (Object obj5 : list2) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        ᛸᲁᛴᛵ.ᛵᛱᛲᛴ();
                        throw null;
                    }
                    Integer numValueOf = Integer.valueOf(i2);
                    ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                    if (!((Set) ᛷᛸᛵᛴ.ᛱᛳᲀᲀ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[142])).contains(String.valueOf(((Number) ((ᲇᲀᛶᛲ) obj5).ᛴᛱᛲᛵ).intValue()))) {
                        numValueOf = null;
                    }
                    if (numValueOf != null) {
                        arrayList2.add(numValueOf);
                    }
                    i2 = i3;
                }
                ᛴᲁᲀᛱ r2 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
                Context context3 = view4.getContext();
                r2.getClass();
                ᛴᲁᲀᛱ.ᲇᛲᛲᛳ(context3);
                ᛴᲈᲁᛷ r0 = ᛴᲈᲁᛷ.ᲀᛷᛲᲈ(view4.getContext());
                ArrayList arrayList3 = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(list2, 10));
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList3.add((String) ((ᲇᲀᛶᛲ) it2.next()).ᛲᛲᛸᲈ);
                }
                r0.ᛳᛵᲀᛶ(arrayList3);
                r0.ᛱᛸᛷᛸ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1326685877702656L);
                r0.ᛸᲀᲇᛲ();
                final byte b3 = 0;
                r0.ᛸᛷᛶᛳ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1326724532408320L), new ᛵᛷᛳᲁ() { // from class: yyds.ᲈᲀᲁᛶ
                    static {
                        NativeUtil.classesInit0(21);
                    }

                    @Override // yyds.ᛵᛷᛳᲁ
                    public final native boolean ᛶᛴᛵᲁ(ᛱᛴᲀᲁ r6);
                });
                r0.ᛵᛵᛴ();
                r0.ᲈᲇᛱᲀ = 3;
                r0.ᛷᲇᛲᛷ = -1;
                r0.ᛲᲁᛷᛶ = new ArrayList(arrayList2);
                r0.ᛶᛵᛵᛷ = null;
                r0.ᛸᲀᲇᛲ();
                r0.ᲈᛵᛷᛶ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1326737417310208L), new ᛳᲀᛲᛳ(list2, r13, (byte) 0));
                r0.ᲀᲈᛳᲁ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1326750302212096L);
                r0.ᛸᲀᲇᛲ();
                r0.ᛷᲀᛸᛶ(view5.getContext());
                return;
            case 5:
                final ᲇᲀᛶᛲ[] r14 = (ᲇᲀᛶᛲ[]) obj3;
                View view6 = (View) obj4;
                View view7 = (View) obj2;
                ᛷᲇᛷᛴ r15 = (ᛷᲇᛷᛴ) obj;
                ArrayList arrayList4 = new ArrayList();
                int length = r14.length;
                int i4 = 0;
                int i5 = 0;
                while (i4 < length) {
                    ᲇᲀᛶᛲ r8 = r14[i4];
                    int i6 = i5 + 1;
                    Integer numValueOf2 = Integer.valueOf(i5);
                    ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                    if (!ᛷᛸᛵᛴ.ᛵᲇᛴᲇ().contains(r8.ᛴᛱᛲᛵ)) {
                        numValueOf2 = null;
                    }
                    if (numValueOf2 != null) {
                        arrayList4.add(numValueOf2);
                    }
                    i4++;
                    i5 = i6;
                }
                ᛴᲁᲀᛱ r6 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
                Context context4 = view6.getContext();
                r6.getClass();
                ᛴᲁᲀᛱ.ᲇᛲᛲᛳ(context4);
                ᛴᲈᲁᛷ r7 = ᛴᲈᲁᛷ.ᲀᛷᛲᲈ(view6.getContext());
                ArrayList arrayList5 = new ArrayList(r14.length);
                for (ᲇᲀᛶᛲ r16 : r14) {
                    arrayList5.add((String) r16.ᛲᛲᛸᲈ);
                }
                r7.ᛳᛵᲀᛶ(arrayList5);
                r7.ᛱᛸᛷᛸ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1326840496525312L);
                r7.ᛸᲀᲇᛲ();
                r7.ᛵᛵᛴ();
                final byte b4 = 0;
                r7.ᛸᛷᛶᛳ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1326874856263680L), new ᛵᛷᛳᲁ() { // from class: yyds.ᲁᛲᛴᲈ
                    static {
                        NativeUtil.classesInit0(170);
                    }

                    @Override // yyds.ᛵᛷᛳᲁ
                    public final native boolean ᛶᛴᛵᲁ(ᛱᛴᲀᲁ r17);
                });
                r7.ᲈᲇᛱᲀ = 3;
                r7.ᛷᲇᛲᛷ = -1;
                r7.ᛲᲁᛷᛶ = new ArrayList(arrayList4);
                r7.ᛶᛵᛵᛷ = null;
                r7.ᛸᲀᲇᛲ();
                r7.ᲈᛵᛷᛶ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1326887741165568L), new ᛳᲀᛲᛳ(r14, r15, (byte) 1));
                r7.ᲀᲈᛳᲁ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1326900626067456L);
                r7.ᛸᲀᲇᛲ();
                r7.ᛷᲀᛸᛶ(view7.getContext());
                return;
            case 6:
                String str = (String) obj3;
                TextView textView = (TextView) obj2;
                Context context5 = (Context) obj4;
                AlertDialog alertDialog2 = (AlertDialog) obj;
                if (str == null || ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str)) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-332027286523904L));
                    return;
                }
                textView.setEnabled(false);
                textView.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-332074531164160L));
                ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᲁᲇᲇᛵ.ᲈᛵᲇᛶ(), new ᲈᲈᛳᛵ(context5, str, alertDialog2, textView, (ᛲᛲᛷ) null));
                return;
            case 7:
                ᲈᲇᛱᲁ r17 = (ᲈᲇᛱᲁ) obj3;
                ᲇᲇᛱᛱ r18 = (ᲇᲇᛱᛱ) obj4;
                AlertDialog alertDialog3 = (AlertDialog) obj2;
                ᛶᲈᛱᛸ r19 = (ᛶᲈᛱᛸ) obj;
                String str2 = ᲁᛲᲀᛸ.ᲇᛸᛵᛶ((EditText) r17.ᲁᲈᛳᛸ);
                String str3 = ᲁᛲᲀᛸ.ᲇᛸᛵᛶ((EditText) r17.ᛷᲈᛸᲀ);
                if (str2.length() == 0) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-363440677326848L));
                    return;
                }
                if (str3.length() == 0) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-363479332032512L));
                    return;
                } else {
                    if (Pattern.compile(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-363513691770880L)).matcher(str3).find()) {
                        ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-363569526345728L));
                        return;
                    }
                    r18.ᛴᛱᛲᛵ = true;
                    alertDialog3.dismiss();
                    r19.ᛴᛱᛲᛵ(str2, str3);
                    return;
                }
            case 8:
                ᲈᛶᛶᛱ r110 = (ᲈᛶᛶᛱ) obj3;
                new AlertDialog.Builder((Context) obj4).setTitle(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-403663046053888L)).setMessage(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-403684520890368L) + r110.ᛸᛳᛱᛷ() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-403714585661440L) + r110.ᛸᛲᛵᲁ() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-403761830301696L)).setPositiveButton(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-403804779974656L), new ᛲᛸᲇᲇ(r110, (AlertDialog) obj2, (ᛷᛲᲁᛶ) obj, b2)).setNegativeButton(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-403826254811136L), (DialogInterface.OnClickListener) null).show();
                return;
            case 9:
                ᲀᛸᲁᛱ r111 = (ᲀᛸᲁᛱ) obj3;
                Dialog dialog = (Dialog) obj2;
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj;
                List list3 = ᲈᛴᛱᛵ.ᛵᲈᛲᛴ(((ᛳᲇᲁᛱ) obj4).ᲁᲈᲁᛶ);
                ArrayList arrayList6 = new ArrayList();
                for (Object obj6 : list3) {
                    if (linkedHashSet.contains(((ᛳᛵᛳ) obj6).ᲇᛲᛲᛳ())) {
                        arrayList6.add(obj6);
                    }
                }
                r111.ᲁᲈᲁᛶ(arrayList6);
                dialog.dismiss();
                return;
            case 10:
                Map map = (Map) obj3;
                final ᛶᲀᛳᛲ r112 = (ᛶᲀᛳᛲ) obj2;
                Context context6 = (Context) obj4;
                ᲁᲀᛵᲇ r20 = (ᲁᲀᛵᲇ) obj;
                final List<String> list4 = ᲈᛴᛱᛵ.ᛵᲈᛲᛴ(map.keySet());
                ArrayList arrayList7 = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(list4, 10));
                for (String str4 : list4) {
                    String str5 = (String) map.get(str4);
                    if (str5 != null) {
                        str4 = str5;
                    }
                    arrayList7.add(str4);
                }
                String[] strArr = (String[]) arrayList7.toArray(new String[0]);
                Iterable iterable = (Iterable) r112.ᛴᛱᛲᛵ;
                ArrayList arrayList8 = new ArrayList();
                Iterator it3 = iterable.iterator();
                while (it3.hasNext()) {
                    int iIndexOf = list4.indexOf((String) it3.next());
                    Integer numValueOf3 = Integer.valueOf(iIndexOf);
                    if (iIndexOf < 0) {
                        numValueOf3 = null;
                    }
                    if (numValueOf3 != null) {
                        arrayList8.add(numValueOf3);
                    }
                }
                int[] iArr = ᲈᛴᛱᛵ.ᲈᛸᲇᛴ(arrayList8);
                AlertDialog.Builder title = new AlertDialog.Builder(context6).setTitle(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-338714550603776L));
                String[] strArr2 = strArr;
                int length2 = strArr.length;
                boolean[] zArr = new boolean[length2];
                int i7 = 0;
                while (i7 < length2) {
                    int length3 = iArr.length;
                    int i8 = i;
                    while (true) {
                        if (i8 >= length3) {
                            i8 = -1;
                        } else if (i7 != iArr[i8]) {
                            i8++;
                        }
                    }
                    zArr[i7] = i8 >= 0;
                    i7++;
                    i = 0;
                }
                title.setMultiChoiceItems(strArr2, zArr, new DialogInterface.OnMultiChoiceClickListener() { // from class: yyds.ᛱᲁᛶᛱ
                    @Override // android.content.DialogInterface.OnMultiChoiceClickListener
                    public final void onClick(DialogInterface dialogInterface, int i9, boolean z) {
                        String str6 = (String) list4.get(i9);
                        ᛶᲀᛳᛲ r21 = r112;
                        Object obj7 = r21.ᛴᛱᛲᛵ;
                        if (!z) {
                            ((List) obj7).remove(str6);
                        } else {
                            if (((List) obj7).contains(str6)) {
                                return;
                            }
                            ((List) r21.ᛴᛱᛲᛵ).add(str6);
                        }
                    }
                }).setPositiveButton(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-338744615374848L), new ᛲᛵᛵᛶ(r112, r20, context6, map)).setNegativeButton(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-338757500276736L), (DialogInterface.OnClickListener) null).show();
                return;
            case 11:
                Context context7 = (Context) obj4;
                ᲀᛷᛶᛳ r113 = (ᲀᛷᛶᛳ) obj3;
                Dialog dialog2 = (Dialog) obj2;
                ᛷᛲᲁᛶ r21 = (ᛷᛲᲁᛶ) obj;
                AlertDialog.Builder title2 = new AlertDialog.Builder(context7).setTitle(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-338817629818880L));
                StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-338839104655360L));
                sb.append(r113 != null ? r113.ᲁᲈᛳᛸ() : null);
                sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-338877759361024L));
                title2.setMessage(sb.toString()).setPositiveButton(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-338959363739648L), new ᛲᛵᛵᛶ(r113, context7, dialog2, r21)).setNegativeButton(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-338972248641536L), (DialogInterface.OnClickListener) null).show();
                return;
            case 12:
                Context context8 = (Context) obj4;
                ᛳᛷᲁᲈ.ᲇᛲᛲᛳ(context8, null, new ᛱᛷᛲᛴ((byte) 0, context8, (LinearLayout) obj, (TextView) obj3, (CustomRecyclerView) obj2));
                return;
            case 13:
                Context context9 = (Context) obj4;
                new AlertDialog.Builder(context9).setTitle(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-337254261723136L)).setMessage(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-337275736559616L)).setPositiveButton(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-337353045970944L), new ᛲᛵᛵᛶ(context9, (ᲁᲀᛵᲇ) obj, (ᛷᲇᲁᲇ) obj3, (ᛶᲀᛳᛲ) obj2)).setNegativeButton(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-337365930872832L), (DialogInterface.OnClickListener) null).show();
                return;
            case 14:
                Context context10 = (Context) obj4;
                List list5 = (List) obj3;
                Dialog dialog3 = (Dialog) obj2;
                Aweme aweme = (Aweme) obj;
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲇᛲᛲᛳ(context10);
                if (list5.isEmpty()) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1121480930234368L));
                    return;
                } else {
                    dialog3.dismiss();
                    ᛴᛳᛳᛵ.ᛸᲁᲈᲀ(context10, list5, aweme);
                    return;
                }
            case 15:
                ᛸᛴᲇ r22 = (ᛸᛴᲇ) obj4;
                User user = (User) obj2;
                ᛶᛴᛲᲀ r23 = (ᛶᛴᛲᲀ) obj;
                Map map2 = ᛷᛱᛱ.ᛶᛴᛵᲁ;
                Context context11 = ((ViewGroup) obj3).getContext();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1065049354932224L);
                String str6 = user.uid;
                if (str6 == null) {
                    str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1065118074408960L);
                }
                ᛷᛱᛱ.ᛷᲈᛸᲀ(context11, null, null, r22.ᲁᛵᛵᛶ(str6, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1065130959310848L)), user, new ᛱᛴᛴᛵ(r22, user, r23, (byte) 10), 6);
                return;
            case 16:
                ᲇᲇᛱᛱ r114 = (ᲇᲇᛱᛱ) obj3;
                ᛶᲀᛳᛲ r115 = (ᛶᲀᛳᛲ) obj2;
                ᲀᛱᛷ r24 = (ᲀᛱᛷ) obj4;
                ᛲᛷᛷᲈ r25 = (ᛲᛷᛷᲈ) obj;
                if (r114.ᛴᛱᛲᛵ) {
                    return;
                }
                ᛶᛷᛳᲀ r26 = (ᛶᛷᛳᲀ) r115.ᛴᛱᛲᛵ;
                if (r26.ᲈᛵᲇᛶ) {
                    r114.ᛴᛱᛲᛵ = true;
                    ᛴᛸᛳᛶ.ᛸᛴᲈᛳ(r115, r24, r25, r114, r26);
                    ᛶᲀᛸᲁ r27 = ᛶᲀᛸᲁ.ᛲᛲᛸᲈ;
                    ᲇᛳᛱᲀ r28 = new ᲇᛳᛱᲀ(r25, r24, r114, r115);
                    ᲇᲁᛶᛷ r29 = new ᲇᲁᛶᛷ(r25, r24, r114, r115);
                    r27.getClass();
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-990626161627136L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-990664816332800L);
                    if (ᛶᲀᛸᲁ.ᛳᲁᲇ == null || ᛶᲀᛸᲁ.ᛶᛱᛸᛲ == null || ᛶᲀᛸᲁ.ᛸᛲᲁᲀ == null || ᛶᲀᛸᲁ.ᛶᛷᛷᛶ == null || ᛶᲀᛸᲁ.ᲀᛱᛶ == null) {
                        r29.ᲁᲈᲁᛶ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-990712060973056L));
                        return;
                    }
                    ᲁᲇᲁᛷ r30 = ᛶᲀᛸᲁ.ᛶᛲᲈᲈ(null);
                    Object obj7 = r30 != null ? r30.ᛶᛴᛵᲁ.get() : null;
                    if (obj7 == null) {
                        r29.ᲁᲈᲁᛶ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-990755010646016L));
                        return;
                    }
                    if (ᛶᲀᛸᲁ.ᲁᛵᲀᛵ) {
                        ᛶᲀᛸᲁ.ᛸᛲᛱᲀ(r27, null, 2);
                    }
                    ᛶᲀᛸᲁ.ᲁᛵᛵᛶ = false;
                    Handler handler = ᛶᲀᛸᲁ.ᲁᲈᲁᛶ;
                    ᲈᛳᲈᛳ r31 = ᛶᲀᛸᲁ.ᛸᲀᲇᛲ;
                    handler.removeCallbacks(r31);
                    ᛶᲀᛸᲁ.ᲁᛳᛵᲀ.clear();
                    ᛶᲀᛸᲁ.ᛶᛵ = null;
                    ᛶᲀᛸᲁ.ᛴᛸᲁᛷ = null;
                    ᛶᲀᛸᲁ.ᲀᛱᛶ();
                    ᛶᲀᛸᲁ.ᲀᛱᛶ();
                    ᛶᛷᛳᲀ r32 = ᛶᲀᛸᲁ.ᛶᛱᛸᛲ(obj7, true);
                    if (r32 == null) {
                        r29.ᲁᲈᲁᛶ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-990806550253568L));
                        return;
                    }
                    ᛶᲀᛸᲁ.ᲁᛳᛵᲀ = new WeakReference(obj7);
                    ᛶᲀᛸᲁ.ᛶᛵ = r28;
                    ᛶᲀᛸᲁ.ᛴᛸᲁᛷ = r29;
                    ᛶᲀᛸᲁ.ᲁᛵᛵᛶ = true;
                    ᛶᲀᛸᲁ.ᲇᲀᛴᛸ = r32.ᛶᛴᛵᲁ.size();
                    ᛶᲀᛸᲁ.ᛱᛸᛷᛸ = SystemClock.elapsedRealtime();
                    ᛶᲀᛸᲁ.ᲇᛵᲀᛷ = 0L;
                    ᛶᲀᛸᲁ.ᲇᛱᲈᛵ = null;
                    ᛶᲀᛸᲁ.ᛶᲈᛸ(r32);
                    if (!r32.ᲈᛵᲇᛶ) {
                        ᛶᲀᛸᲁ.ᲇᛱᲈᛵ(null);
                        return;
                    } else {
                        handler.removeCallbacks(r31);
                        handler.post(r31);
                        return;
                    }
                }
                return;
            case 17:
                Context context12 = (Context) obj4;
                ᛸᲀᛱᛳ.ᲁᲈᛳᛸ((EditText) obj3, false);
                ᛲᲈᛴᛵ.ᲈᛶᛱᛳ(context12, ᛸᲀᛱᛳ.ᲀᛵᛵᲁ(context12), new ᛲᛳᛱ((View) obj, context12, (ᛸᲀᛱᛳ) obj2));
                return;
            case 18:
                Context context13 = (Context) obj4;
                final List list6 = (List) obj3;
                final ᛴᛵᛶᛸ r116 = (ᛴᛵᛶᛸ) obj2;
                final View view8 = (View) obj;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-308258937507840L);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                boolean z = ᛴᲁᲀᛱ.ᲇᛲᛲᛳ(context13);
                Context topActivity = ActivityStack.getTopActivity();
                if (topActivity == null) {
                    topActivity = context13;
                }
                if (topActivity != context13 && !ᛴᲁᲀᛱ.ᲇᛲᛲᛳ(topActivity)) {
                    b2 = 0;
                }
                if (!z || b2 == 0) {
                    Toast.makeText(topActivity, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-308293297246208L), 0).show();
                    topActivity = null;
                }
                if (topActivity != null) {
                    ᛱᲈᲈ r33 = ᛱᲈᲈ.ᛷᲀᛸᛶ(topActivity);
                    r33.ᛸᲀᲇᛲ = list6;
                    r33.ᛸᛲᛱᲀ = null;
                    r33.ᛷᲇᛲᛷ();
                    r33.ᲁᛱᲀᲈ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-121372025556992L);
                    r33.ᛷᲇᛲᛷ();
                    ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                    int iIntValue = ((Number) ᛷᛸᛵᛴ.ᛷᲈᲈᛳ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[160])).intValue();
                    r33.ᲈᛵᛷᛶ = 2;
                    r33.ᛷᲇᛲᛷ = iIntValue;
                    r33.ᛲᲁᛷᛶ = null;
                    r33.ᛸᛲᛱᲀ = null;
                    r33.ᛷᲇᛲᛷ();
                    r33.ᛷᲀᛴᛱ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-121393500393472L);
                    r33.ᛷᲇᛲᛷ();
                    String str7 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-121475104772096L);
                    ᛵᛷᛳᲁ r34 = new ᛵᛷᛳᲁ() { // from class: yyds.ᲇᛶᲀᛴ
                        @Override // yyds.ᛵᛷᛳᲁ
                        public final boolean ᛶᛴᛵᲁ(ᛱᛴᲀᲁ r35) {
                            int i9 = ((ᛱᲈᲈ) r35).ᛷᲇᛲᛷ;
                            ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                            ᛷᛸᛵᛴ.ᛷᲈᲈᛳ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[160], Integer.valueOf(i9));
                            r116.ᲇᛱᲈᛵ.setText((CharSequence) list6.get(i9));
                            view8.getContext();
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-121213111767040L);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-308632599662592L);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-361254538973184L);
                            int i10 = 1;
                            if (i9 != 1) {
                                i10 = 2;
                                if (i9 != 2) {
                                    i10 = 3;
                                }
                            }
                            try {
                                ᛱᲇᲇᲈ.ᛷᲈᛸᲀ = i10;
                            } catch (Exception e) {
                                String str8 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-361288898711552L);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str8, e);
                            }
                            ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-121281831243776L));
                            return false;
                        }
                    };
                    r33.ᛵᛱᛲᛴ = str7;
                    r33.ᛸᛲᲁᲀ = r34;
                    r33.ᛶᛲᲈᲈ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-121487989673984L);
                    r33.ᛷᲇᛲᛷ();
                    r33.ᲀᛱᛶ(topActivity);
                    return;
                }
                return;
            case 19:
                ((Dialog) obj3).dismiss();
                ᛸᛴᛷᛷ.ᛲᲀᛳᛶ((Context) obj4, (Aweme) ((ᛶᲀᛳᛲ) obj2).ᛴᛱᛲᛵ, (ᲀᛳᛱᲈ) obj);
                return;
            case 20:
                Context context14 = (Context) obj4;
                List list7 = (List) obj3;
                Dialog dialog4 = (Dialog) obj;
                ᛶᲀᛳᛲ r117 = (ᛶᲀᛳᛲ) obj2;
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲇᛲᛲᛳ(context14);
                if (list7.isEmpty()) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1156721136898048L));
                    return;
                } else {
                    dialog4.dismiss();
                    ᛴᛳᛳᛵ.ᛸᲁᲈᲀ(context14, list7, (Aweme) r117.ᛴᛱᛲᛵ);
                    return;
                }
            case 21:
                ᛷᛷᲈᛸ r118 = (ᛷᛷᲈᛸ) obj3;
                Context context15 = (Context) obj4;
                View view9 = (View) obj2;
                TextView textView2 = (TextView) obj;
                r118.ᛶᛴᛵᲁ();
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                try {
                    color2 = Color.parseColor(ᛷᛸᛵᛴ.ᛲᛶᲀᲀ());
                    break;
                } catch (Exception unused2) {
                    color2 = -1;
                }
                ᛲᲈᛴᛵ.ᲈᛶᛱᛳ(context15, color2, new ᛳᲈᲁᛲ((Object) r118, (Object) view9, (Object) textView2, (byte) 13));
                return;
            case 22:
                TextView textView3 = (TextView) obj3;
                EditText editText2 = (EditText) obj4;
                ᛶᲀᲇᲁ r119 = (ᛶᲀᲇᲁ) obj2;
                Dialog dialog5 = (Dialog) obj;
                if (textView3.isEnabled()) {
                    String string2 = editText2.getVisibility() == 0 ? editText2.getText().toString() : null;
                    textView3.setEnabled(false);
                    textView3.setAlpha(0.6f);
                    r119.ᛴᛱᛲᛵ(string2, new ᛳᲈᲁᛲ((Object) new ᲇᲇᛱᛱ(), (Object) dialog5, (Object) textView3, (byte) 14));
                    return;
                }
                return;
            default:
                Context context16 = (Context) obj4;
                ᛶᲀᲇᛶ.ᲇᲈᛷᲈ(context16, new ᛸᛲᛶᛷ(context16, (Spinner) obj3, (ᛶᲀᛳᛲ) obj2, (ᛲᲀᛳᛶ) obj, (byte) 3), new ᲈᲇᲀᛶ((byte) 3));
                return;
        }
    }

    public /* synthetic */ ᛲᲈᲁᛷ(Context context, Object obj, Object obj2, Object obj3, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᲁᲈᲁᛶ = context;
        this.ᛲᛲᛸᲈ = obj;
        this.ᛸᛳᛱᛷ = obj2;
        this.ᲀᛵᛵᲁ = obj3;
    }

    public /* synthetic */ ᛲᲈᲁᛷ(Context context, ᲁᲀᛵᲇ r3, ᛷᲇᲁᲇ r4, ᛶᲀᛳᛲ r5) {
        this.ᛴᛱᛲᛵ = (byte) 13;
        this.ᲁᲈᲁᛶ = context;
        this.ᛸᛳᛱᛷ = r5;
        this.ᛲᛲᛸᲈ = r4;
        this.ᲀᛵᛵᲁ = r3;
    }

    public /* synthetic */ ᛲᲈᲁᛷ(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
        this.ᲁᲈᲁᛶ = obj2;
        this.ᛸᛳᛱᛷ = obj3;
        this.ᲀᛵᛵᲁ = obj4;
    }

    public /* synthetic */ ᛲᲈᲁᛷ(Object obj, Object obj2, Object obj3, Object obj4, byte b, boolean z) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
        this.ᛸᛳᛱᛷ = obj2;
        this.ᲁᲈᲁᛶ = obj3;
        this.ᲀᛵᛵᲁ = obj4;
    }
}
