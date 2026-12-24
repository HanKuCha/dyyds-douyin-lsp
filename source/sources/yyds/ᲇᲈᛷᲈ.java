package yyds;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TextView;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᲇᲈᛷᲈ implements View.OnClickListener {
    public final /* synthetic */ Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ Object ᛷᲈᛸᲀ;
    public final /* synthetic */ Object ᛸᛳᛱᛷ;
    public final /* synthetic */ Object ᲀᛵᛵᲁ;
    public final /* synthetic */ Object ᲁᲈᲁᛶ;

    public /* synthetic */ ᲇᲈᛷᲈ(Dialog dialog, Context context, Object obj, Serializable serializable, Object obj2, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᲀᛵᛵᲁ = dialog;
        this.ᛲᛲᛸᲈ = context;
        this.ᲁᲈᲁᛶ = obj;
        this.ᛸᛳᛱᛷ = serializable;
        this.ᛷᲈᛸᲀ = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:19:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:61:0x022d  */
    /* JADX WARN: Code duplicated, block: B:62:0x0236  */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj;
        String string;
        ᲈᛶᛶᛱ r5;
        ᲀᲀᛴᲁ r0;
        ᲈᛶᛶᛱ r6;
        byte b = this.ᛴᛱᛲᛵ;
        byte b2 = 4;
        Object obj2 = null;
        Object obj3 = null;
        Object obj4 = this.ᛷᲈᛸᲀ;
        Object obj5 = this.ᲀᛵᛵᲁ;
        Object obj6 = this.ᛸᛳᛱᛷ;
        Object obj7 = this.ᲁᲈᲁᛶ;
        Object obj8 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛶᛸᲁᛳ r1 = (ᛶᛸᲁᛳ) obj8;
                ᛴᛱᛳᲁ r9 = (ᛴᛱᛳᲁ) obj7;
                ᛷᛲᲁᛶ r8 = (ᛷᛲᲁᛶ) obj6;
                Dialog dialog = (Dialog) obj5;
                ᛸᛲᛵᲁ r7 = (ᛸᛲᛵᲁ) obj4;
                EditText editText = (EditText) r1.ᲁᛱᲇᛳ;
                TextView textView = (TextView) r1.ᲁᲈᲁᛶ;
                Editable text = editText.getText();
                String string2 = (text == null || (string = text.toString()) == null) ? null : ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(string).toString();
                if (string2 == null) {
                    string2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-375165938044928L);
                }
                String str = string2;
                ᛱᛸᛷᛸ r2 = (ᛱᛸᛷᛸ) ᲈᛴᛱᛵ.ᛸᛲᛱᲀ(((Spinner) r1.ᲇᲈᛱᛵ).getSelectedItemPosition(), r9);
                if (r2 == null) {
                    r2 = ᛱᛸᛷᛸ.ᛸᛳᛱᛷ;
                }
                ᛱᛸᛷᛸ r12 = r2;
                Editable text2 = ((EditText) r1.ᛲᛴᲁᛷ).getText();
                String string3 = text2 != null ? text2.toString() : null;
                if (string3 == null) {
                    string3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-375170233012224L);
                }
                String str2 = string3;
                try {
                    ᛸᛳᛶᲁ r3 = ᛸᛳᛶᲁ.ᛶᛴᛵᲁ;
                    ᛸᛲᛵᲁ r10 = new ᛸᛲᛵᲁ(str, r12, str2, ((Switch) r1.ᛶᛲᲁᲀ).isChecked(), System.currentTimeMillis());
                    String str3 = r7 != null ? r7.ᛶᛴᛵᲁ : null;
                    r3.getClass();
                    ᛸᛳᛶᲁ.ᲁᲈᲁᛶ(r10, str3);
                    obj = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                } catch (Throwable th) {
                    obj = new ᛴᲇᛴᛶ(th);
                }
                Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj);
                if (th2 != null) {
                    String message = th2.getMessage();
                    if (message == null) {
                        message = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-375174527979520L);
                    }
                    textView.setText(message);
                    textView.setVisibility(0);
                } else {
                    r8.ᲈᛵᲇᛶ();
                    dialog.dismiss();
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-375196002816000L));
                }
                break;
            case 1:
                ᛷᛷᲈᛸ r13 = (ᛷᛷᲈᛸ) obj8;
                Context context = (Context) obj7;
                ᲇᲇᛱᛱ r14 = (ᲇᲇᛱᛱ) obj6;
                EditText editText2 = (EditText) obj5;
                View view2 = (View) obj4;
                r13.ᛶᛴᛵᲁ();
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                Integer num = ᛴᛷᲇᲈ.ᲈᛵᲇᛶ(ᛷᛸᛵᛴ.ᲁᛵᲀᛵ());
                int iIntValue = num != null ? num.intValue() : -1;
                ᲈᛳᛲᲁ r4 = ᲈᛳᛲᲁ.ᛶᛴᛵᲁ;
                ᲇᲁᛶᛷ r11 = new ᲇᲁᛶᛷ(r13, r14, editText2, view2, (byte) 0);
                r4.getClass();
                ᲈᛳᛲᲁ.ᛶᛴᛵᲁ(context, iIntValue, r11);
                break;
            case 2:
                ((Dialog) obj5).dismiss();
                ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᲁᲇᲇᛵ.ᲈᛵᲇᛶ(), new ᛵᲇᛶᲇ((Context) obj8, (Comment) obj7, (Integer) obj6, (String) obj4, (ᛲᛲᛷ) null));
                break;
            case 3:
                ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᲁᲇᲇᛵ.ᲈᛵᲇᛶ(), new ᛴᛷᲀᲁ((Context) obj8, (String) obj7, (String) obj6, (Comment) obj5, (Integer) obj4, null, (byte) 1));
                break;
            case 4:
                Context context2 = (Context) obj8;
                String str4 = (String) obj7;
                String str5 = (String) obj6;
                String str6 = (String) obj5;
                ᲈᲇᛱᲁ r15 = (ᲈᲇᛱᲁ) obj4;
                for (Object obj9 : ᛵᛷᛳᛵ.ᲈᛵᲇᛶ()) {
                    ᲈᛶᛶᛱ r16 = (ᲈᛶᛶᛱ) obj9;
                    if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r16.ᛷᲈᛸᲀ(), str6) && r16.ᲀᛵᛵᲁ() == ᛵᛲᲈᲀ.ᛸᛳᛱᛷ) {
                        obj3 = obj9;
                        r5 = (ᲈᛶᛶᛱ) obj3;
                        if (r5 != null) {
                            ᛲᛸᛸᛲ.ᲈᛶᛱᛳ(context2, r5, new ᛱᛴᛴᛵ(r15, context2, str6, (byte) 4));
                        } else {
                            ᛴᛶᛲᲀ.ᛲᲀᛳᛶ(context2, str4, str5, str6, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1099812820226048L), new ᛳᲈᲁᛲ((Object) r15, context2, (Object) str6, b2));
                        }
                        break;
                    }
                }
                r5 = (ᲈᛶᛶᛱ) obj3;
                if (r5 != null) {
                    ᛲᛸᛸᛲ.ᲈᛶᛱᛳ(context2, r5, new ᛱᛴᛴᛵ(r15, context2, str6, (byte) 4));
                } else {
                    ᛴᛶᛲᲀ.ᛲᲀᛳᛶ(context2, str4, str5, str6, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1099812820226048L), new ᛳᲈᲁᛲ((Object) r15, context2, (Object) str6, b2));
                }
                break;
            case 5:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj8;
                linkedHashSet.clear();
                ((ᛳᲇᲁᛱ) obj7).ᲇᛲᛲᛳ();
                ᛴᛵᲈᛷ.ᲈᛶᛱᛳ(linkedHashSet, (TextView) obj6, (TextView) obj5, (ᲇᲇᛱᛱ) obj4);
                break;
            case 6:
                Context context3 = (Context) obj8;
                ArrayList arrayList = (ArrayList) obj7;
                Aweme aweme = (Aweme) obj4;
                ((Dialog) obj5).dismiss();
                Object obj10 = ((ᛶᲀᛳᛲ) obj6).ᛴᛱᛲᛵ;
                if (obj10 == null) {
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-99179929538560L);
                    r0 = null;
                } else {
                    r0 = (ᲀᲀᛴᲁ) obj10;
                }
                List list = ᲈᛴᛱᛵ.ᛲᛸᛱᛷ(r0.ᛸᛲᛵᲁ);
                if (arrayList.isEmpty()) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-98308051177472L));
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj11 : list) {
                        int iIntValue2 = ((Number) obj11).intValue();
                        if (iIntValue2 >= 0 && iIntValue2 < arrayList.size()) {
                            arrayList2.add(obj11);
                        }
                    }
                    boolean zIsEmpty = arrayList2.isEmpty();
                    List list2 = arrayList2;
                    if (zIsEmpty) {
                        list2 = ᲈᛴᛱᛵ.ᛵᲈᛲᛴ(ᛸᲁᛴᛵ.ᲇᲈᛱᛵ(arrayList));
                    }
                    ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᲁᲇᲇᛵ.ᲈᛵᲇᛶ(), new ᛱᛵᲀᲈ(list2, arrayList, context3, aweme, null));
                }
                break;
            case 7:
                final ᛶᲀᛳᛲ r17 = (ᛶᲀᛳᛲ) obj8;
                final Context context4 = (Context) obj7;
                final ᲁᲀᛵᲇ r18 = (ᲁᲀᛵᲇ) obj6;
                final ᛶᲀᛳᛲ r19 = (ᛶᲀᛳᛲ) obj5;
                final ᛶᲀᛳᛲ r110 = (ᛶᲀᛳᛲ) obj4;
                final String[] strArr = {ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-337619333943296L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-337640808779776L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-337666578583552L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-337692348387328L)};
                ᲁᲇᛵᛱ r20 = ᲁᲇᛵᛱ.ᛶᛴᛵᲁ;
                ArrayList arrayList3 = new ArrayList(4);
                for (int i = 0; i < 4; i++) {
                    String str7 = strArr[i];
                    r20.getClass();
                    arrayList3.add(ᲁᲇᛵᛱ.ᛶᛴᛵᲁ(str7));
                }
                String[] strArr2 = (String[]) arrayList3.toArray(new String[0]);
                int i2 = ᲁᲇᲁᲈ.ᛷᲇᛲᛷ(r17.ᛴᛱᛲᛵ, strArr);
                new AlertDialog.Builder(context4).setTitle(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-337718118191104L)).setSingleChoiceItems(strArr2, i2 >= 0 ? i2 : 0, new DialogInterface.OnClickListener() { // from class: yyds.ᛶᛱᲁᛳ
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i3) {
                        String str8 = strArr[i3];
                        ᛶᲀᛳᛲ r21 = r17;
                        r21.ᛴᛱᛲᛵ = str8;
                        ᛳᛷᲁᲈ.ᛴᛱᛲᛵ(r21, r18, r19, r110, context4);
                        dialogInterface.dismiss();
                    }
                }).show();
                break;
            case 8:
                Context context5 = (Context) obj8;
                String str8 = (String) obj7;
                String str9 = (String) obj6;
                String str10 = (String) obj5;
                ᲇᛴᲀᲈ r21 = (ᲇᛴᲀᲈ) obj4;
                for (Object obj12 : ᛵᛷᛳᛵ.ᲈᛵᲇᛶ()) {
                    ᲈᛶᛶᛱ r22 = (ᲈᛶᛶᛱ) obj12;
                    if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r22.ᛷᲈᛸᲀ(), str10) && r22.ᲀᛵᛵᲁ() == ᛵᛲᲈᲀ.ᲁᲈᲁᛶ) {
                        obj2 = obj12;
                        r6 = (ᲈᛶᛶᛱ) obj2;
                        if (r6 != null) {
                            ᛲᛸᛸᛲ.ᲈᛶᛱᛳ(context5, r6, new ᛱᛴᛴᛵ(r21, context5, str10, (byte) 6));
                        } else {
                            ᛴᛶᛲᲀ.ᛲᲀᛳᛶ(context5, str8, str9, str10, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-742218138128384L), new ᛳᲈᲁᛲ((Object) r21, context5, (Object) str10, (byte) 7));
                        }
                        break;
                    }
                }
                r6 = (ᲈᛶᛶᛱ) obj2;
                if (r6 != null) {
                    ᛲᛸᛸᛲ.ᲈᛶᛱᛳ(context5, r6, new ᛱᛴᛴᛵ(r21, context5, str10, (byte) 6));
                } else {
                    ᛴᛶᛲᲀ.ᛲᲀᛳᛶ(context5, str8, str9, str10, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-742218138128384L), new ᛳᲈᲁᛲ((Object) r21, context5, (Object) str10, (byte) 7));
                }
                break;
            case 9:
                ᲇᲇᛱᛱ r23 = (ᲇᲇᛱᛱ) obj8;
                ᛸᲀᛱᛳ.ᲇᲈᛱᛵ(r23, (LinearLayout) obj7, (TextView) obj6, (ImageView) obj5, (LinearLayout) obj4, !r23.ᛴᛱᛲᛵ);
                break;
            default:
                String[] strArr3 = (String[]) obj8;
                ᛴᲈᲁᛷ r24 = ᛴᲈᲁᛷ.ᛲᲁᛷᛶ();
                r24.ᛱᲀᛲᲀ(strArr3);
                r24.ᛲᛸᛱᛷ();
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                r24.ᛳᛶᲇᛵ(ᛲᛸᛸᛲ.ᛸᛲᛵᲁ(ᛷᛸᛵᛴ.ᲇᲇᛸᲁ(), 0, 2));
                r24.ᛱᛸᛷᛸ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-119881671905280L);
                r24.ᛸᲀᲇᛲ();
                r24.ᲇᛵᲀᛷ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-119911736676352L);
                r24.ᛸᲀᲇᛲ();
                r24.ᛸᲁᲈᲀ = new ᲁᛸᛶ((TextView) obj6, strArr3, (View) obj5, (Switch) obj4);
                r24.ᲀᲈᛳᲁ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-119993341054976L);
                r24.ᛸᲀᲇᛲ();
                r24.ᛷᲀᛸᛶ((Context) obj7);
                break;
        }
    }

    public /* synthetic */ ᲇᲈᛷᲈ(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
        this.ᲁᲈᲁᛶ = obj2;
        this.ᛸᛳᛱᛷ = obj3;
        this.ᲀᛵᛵᲁ = obj4;
        this.ᛷᲈᛸᲀ = obj5;
    }
}
