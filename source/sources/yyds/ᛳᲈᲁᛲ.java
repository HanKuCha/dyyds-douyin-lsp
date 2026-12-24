package yyds;

import android.R;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.text.Editable;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᛳᲈᲁᛲ implements ᲀᛸᲁᛱ {
    public final /* synthetic */ Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ Object ᛸᛳᛱᛷ;
    public final /* synthetic */ Object ᲁᲈᲁᛶ;

    public /* synthetic */ ᛳᲈᲁᛲ(Context context, ᛶᲀᛳᛲ r3, ᛶᲈᲇᛸ r4) {
        this.ᛴᛱᛲᛵ = (byte) 16;
        this.ᛲᛲᛸᲈ = context;
        this.ᛸᛳᛱᛷ = r3;
        this.ᲁᲈᲁᛶ = r4;
    }

    @Override // yyds.ᲀᛸᲁᛱ
    public final Object ᲁᲈᲁᛶ(Object obj) {
        Object next;
        UrlModel urlModel;
        UrlModel urlModel2;
        ᛲᛸᛳᛱ r0;
        Long l;
        String string;
        int color;
        byte b = this.ᛴᛱᛲᛵ;
        byte b2 = 2;
        byte b3 = 10;
        byte b4 = 3;
        String string2 = null;
        byte b5 = 1;
        ᛲᛱᛴᲀ r9 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        Object obj2 = this.ᛸᛳᛱᛷ;
        Object obj3 = this.ᲁᲈᲁᛶ;
        Object obj4 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-374796570857472L);
                ᲈᲀᛳᛷ.ᲇᲈᛷᲈ((Context) obj4, (ᲇᛸᛵᛶ) obj, new ᲁᛵᲀᛵ((ᲈᲇᛱᲁ) obj3, (ᛶᲀᛳᛲ) obj2, b5));
                return r9;
            case 1:
                ᛸᛵᛳᛳ r1 = (ᛸᛵᛳᛳ) obj4;
                ᛲᲈᲇᛷ r11 = (ᛲᲈᲇᛷ) obj3;
                ᲇᲇᛱᛱ r10 = (ᲇᲇᛱᛱ) obj2;
                ᲇᛵᛵᛷ r2 = (ᲇᛵᛵᛷ) obj;
                ᛶᛵᲈ.ᲁᛱᲀᲈ(r2, r1.ᛶᛴᛵᲁ);
                ᛳᛷᲀᛴ r3 = r2.ᛸᛲᛵᲁ;
                Object obj5 = r1.ᲈᛵᲇᛶ(r3.getValue());
                if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj5, r3.getValue())) {
                    r1.ᛶᛴᛵᲁ.ᛲᛲᛸᲈ.setValue(obj5);
                    r11.ᛲᛲᛸᲈ.setValue(obj5);
                    r2.ᲁᲈᲁᛶ.setValue(Boolean.FALSE);
                    r2.ᲇᛲᛲᛳ.ᲈᛵᲇᛶ();
                    r10.ᛴᛱᛲᛵ = true;
                }
                return r9;
            case 2:
                Comment comment = (Comment) obj2;
                Context context = (Context) obj4;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1007844685516800L);
                ((PopupWindow) obj3).dismiss();
                ᛳᛵᛵᛵ.ᛲᛲᛸᲈ.getClass();
                Emoji emoji = comment.emoji;
                ᛴᛸᲇᛶ r4 = new ᛴᛸᲇᛶ(ᲇᛸᛴᲇ.ᛶᛱᛸᛲ(ᲇᛸᛴᲇ.ᛴᛸᲁᛷ(ᲁᲇᲁᲈ.ᲁᛱᲀᲈ(new List[]{(emoji == null || (urlModel2 = emoji.animateUrl) == null) ? null : urlModel2.urlList, (emoji == null || (urlModel = emoji.staticUrl) == null) ? null : urlModel.urlList})), new ᲈᲈᛶᛱ((byte) 25)));
                while (true) {
                    if (r4.hasNext()) {
                        next = r4.next();
                        String str = (String) next;
                        if (str == null || ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str)) {
                        }
                    } else {
                        next = null;
                    }
                }
                String str2 = (String) next;
                if (str2 == null || ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str2)) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1003120221491200L));
                } else {
                    ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᲁᲇᲇᛵ.ᲈᛵᲇᛶ(), new ᛱᲀᛸᲈ(context, str2, comment, ᛵᲀᛲᲀ.ᲀᛱᛶ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1003158876196864L)), null, (byte) 0));
                }
                return r9;
            case 3:
                EditText editText = (EditText) obj4;
                View view = (View) obj3;
                View view2 = (View) obj2;
                Integer num = (Integer) obj;
                if (num != null) {
                    String str3 = ᲁᛸᛵᛴ.ᲁᲈᛳᛸ(new Object[]{Integer.valueOf(num.intValue() & 16777215)}, 1, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1325646495617024L), -1325672265420800L);
                    editText.setText(str3);
                    ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-14972800733184L);
                    ᛷᛸᛵᛴ.ᛲᲈᛳᲀ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[78], str3);
                    ᛴᛵᛵᛶ.ᲀᛵᛵᲁ(view, view2, str3);
                }
                return r9;
            case 4:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1099799935324160L);
                ᛲᛳᲁᛲ.ᲀᲈᛳᲁ((ᲈᲇᛱᲁ) obj3, (Context) obj4, (String) obj2);
                return r9;
            case 5:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-301395579768832L);
                ᲇᲇᛶ.ᛲᛲᛸᲈ((LinkedHashSet) obj4, (LinkedHashMap) obj3, (LinkedHashMap) obj2);
                return r9;
            case 6:
                ᛶᲀᛳᛲ r12 = (ᛶᲀᛳᛲ) obj2;
                ᲁᲀᛵᲇ r13 = (ᲁᲀᛵᲇ) obj3;
                Context context2 = (Context) obj4;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-337816902438912L);
                ArrayList arrayList = ᲈᛴᛱᛵ.ᲈᛵᛷᛶ((Collection) r12.ᛴᛱᛲᛵ, (List) obj);
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj6 : arrayList) {
                    if (hashSet.add(((ᛷᲇᲁᲇ) obj6).ᲈᛵᲇᛶ())) {
                        arrayList2.add(obj6);
                    }
                }
                r12.ᛴᛱᛲᛵ = new ArrayList(arrayList2);
                ᛳᛷᲁᲈ.ᲁᲈᲁᛶ(r13, r12);
                ᛳᛷᲁᲈ.ᲇᛸᛵᛶ(context2, r12, r13);
                return r9;
            case 7:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-742205253226496L);
                ᲇᛸᛲᲁ.ᛴᛱᛲᛵ((ᲇᛴᲀᲈ) obj3, (Context) obj4, (String) obj2);
                return r9;
            case 8:
                ᛶᲈᛸᛲ r5 = (ᛶᲈᛸᛲ) obj4;
                ᛲᛲᲈᲀ r14 = (ᛲᛲᲈᲀ) obj3;
                ᲈᲈᛸᛳ r15 = (ᲈᲈᛸᛳ) obj2;
                if (r5.ᲇᛸᛵᛶ != null) {
                    ᛶᲀᲁᛲ.ᲁᲈᛳᛸ("NavigationEventState '", r5, "' is already registered with a NavigationEventHandler '", r14, "'.");
                    return null;
                }
                r5.ᲇᛸᛵᛶ = r14;
                if (r15.ᛶᛴᛵᲁ) {
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("This NavigationEventDispatcher has already been disposed and cannot be used.");
                    return null;
                }
                if (r15.ᛸᛲᛵᲁ.ᛶᛴᛵᲁ(r14)) {
                    ᛷᛸᛶᛳ r6 = r15.ᲈᛵᲇᛶ;
                    r6.getClass();
                    if (r14.ᛴᛱᛲᛵ != null) {
                        ᛶᲀᲁᛲ.ᛸᛴᲈᛳ(r14, "Handler '", "' is already registered with a dispatcher");
                        return null;
                    }
                    r6.ᲇᛲᛲᛳ.addFirst(r14);
                    r14.ᛴᛱᛲᛵ = r15;
                    r6.ᛶᛴᛵᲁ();
                }
                return new ᲈᛱᛴᛸ(r14, r5, b2);
            case 9:
                Field field = (Field) obj3;
                Method method = (Method) obj2;
                ᲀᛲᲁᛸ r7 = (ᲀᛲᲁᛸ) obj;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1040297458405376L);
                ArrayList arrayList3 = r7.ᲈᛵᲇᛶ;
                Object obj7 = r7.ᛶᛴᛵᲁ;
                Object obj8 = ((Field) obj4).get(obj7);
                TextView textView = obj8 instanceof TextView ? (TextView) obj8 : null;
                if (textView != null && (r0 = (ᛲᛸᛳᛱ) ᲈᛴᛸᛸ.ᲁᲈᲁᛶ.get(textView)) != null) {
                    ᲁᛴᛱᛵ r8 = r0.ᛶᛴᛵᲁ;
                    String str4 = (String) r8.ᛴᛱᛲᛵ;
                    User user = (User) r0.ᲈᛵᲇᛶ.get();
                    if (user != null) {
                        ᛵᛸᛶᛳ.ᛶᛴᛵᲁ.getClass();
                        if (r0.ᛶᛴᛵᲁ(ᛵᛸᛶᛳ.ᲁᛱᲇᛳ())) {
                            boolean z = field.getBoolean(obj7);
                            Object obj9 = arrayList3.get(0);
                            String str5 = obj9 instanceof String ? (String) obj9 : null;
                            ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                            String str6 = ᛷᛸᛵᛴ.ᲇᛵᲀᛷ();
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1083964390903808L);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1083994455674880L);
                            if (z) {
                                if ((str5 == null || (string = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str5).toString()) == null || (l = ᲇᛱᛴᛱ.ᛶᛵ(10, string)) == null) && (l = ᲈᛴᛸᛸ.ᲀᲈᛳᲁ(method, user, str4)) == null) {
                                    l = (Long) r8.ᛲᛲᛸᲈ;
                                }
                                r8.ᛲᛲᛸᲈ = l;
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1084037405347840L);
                                ᲀᛱᛱᛶ r16 = ᲀᛱᛱᛶ.ᛶᛴᛵᲁ;
                                Long l2 = (Long) r8.ᛲᛲᛸᲈ;
                                r16.getClass();
                                Long l3 = ᲀᛱᛱᛶ.ᲈᛵᲇᛶ(str6, str4, l2);
                                string2 = l3 != null ? l3.toString() : null;
                                r8.ᲁᲈᲁᛶ = string2;
                            }
                            if (string2 != null) {
                                arrayList3.set(0, string2);
                            }
                        }
                    }
                }
                return r9;
            case 10:
                ᛱᛸᲁᛳ r17 = (ᛱᛸᲁᛳ) obj3;
                TextView textView2 = r17.ᛸᛳᛱᛷ;
                Context context3 = (Context) obj4;
                ᛱᛴᛱᛱ r18 = (ᛱᛴᛱᛱ) obj;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-111240197705728L);
                ((ᛶᲀᛳᛲ) obj2).ᛴᛱᛲᛵ = r18;
                boolean z2 = r18.ᲇᛲᛲᛳ;
                String str7 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(z2 ? -111283147378688L : -111296032280576L);
                EditText editText2 = (EditText) r17.ᛲᛴᲁᛷ;
                String str8 = r18.ᛸᛲᛵᲁ;
                if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str8)) {
                    str8 = str7;
                }
                textView2.setText(str8 + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-111308917182464L) + str7);
                textView2.setTextColor(context3.getResources().getColor(1711669495, context3.getTheme()));
                editText2.setText(z2 ? r18.ᲇᛸᛵᛶ : r18.ᛶᛴᛵᲁ);
                Editable text = editText2.getText();
                editText2.setSelection(text != null ? text.length() : 0);
                return r9;
            case 11:
                AlertDialog alertDialog = (AlertDialog) obj3;
                Context context4 = (Context) obj4;
                ᲁᲁᲁᛷ r19 = (ᲁᲁᲁᛷ) obj2;
                ᛳᛷᲁᛱ r20 = (ᛳᛷᲁᛱ) obj;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-372550302961664L);
                if (alertDialog.isShowing()) {
                    if (r20 instanceof ᛸᛱᛵ) {
                        alertDialog.dismiss();
                        ᛸᛱᛵ r21 = (ᛸᛱᛵ) r20;
                        ᛶᲀᲇᛶ.ᛵᲇᛴᲇ(context4, r21.ᛶᛴᛵᲁ, r21.ᲈᛵᲇᛶ);
                    } else if (r20.equals(ᲇᛲᲇᛴ.ᛶᛴᛵᲁ)) {
                        ᛶᛸᛵᛶ.ᛵᛸᛵᛴ(r19, false);
                        ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-372580367732736L));
                    } else if (r20.equals(ᲀᛵᲀᛵ.ᛶᛴᛵᲁ)) {
                        ᛶᛸᛵᛶ.ᛵᛸᛵᛴ(r19, false);
                        ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-372631907340288L));
                    } else {
                        if (!r20.equals(ᛳᛶᛴᛶ.ᛶᛴᛵᲁ)) {
                            ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                            return null;
                        }
                        ᛶᛸᛵᛶ.ᛵᛸᛵᛴ(r19, false);
                        ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-372704921784320L));
                    }
                }
                return r9;
            case 12:
                EditText editText3 = (EditText) obj3;
                View view3 = (View) obj2;
                Context context5 = (Context) obj4;
                Integer num2 = (Integer) obj;
                if (num2 != null) {
                    String str9 = ᲁᛸᛵᛴ.ᲁᲈᛳᛸ(new Object[]{Long.valueOf(((long) num2.intValue()) & 4294967295L)}, 1, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-396610709753856L), -396636479557632L);
                    editText3.setText(str9);
                    ᲈᲀᛸᛱ.ᛷᲈᛸᲀ(context5, view3, str9);
                }
                return r9;
            case 13:
                View view4 = (View) obj3;
                TextView textView3 = (TextView) obj2;
                Integer num3 = (Integer) obj;
                ((ᛷᛷᲈᛸ) obj4).ᛷᲈᛸᲀ();
                if (num3 != null) {
                    String str10 = ᲁᛸᛵᛴ.ᲁᲈᛳᛸ(new Object[]{Integer.valueOf(num3.intValue() & 16777215)}, 1, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-326572678057984L), -326598447861760L);
                    ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-14663563087872L);
                    ᛷᛸᛵᛴ.ᛴᛸᲁᛷ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[39], str10);
                    try {
                        color = Color.parseColor(str10);
                    } catch (Exception unused) {
                        color = -1;
                    }
                    view4.setBackgroundColor(color);
                    textView3.setText(str10);
                    ᲁᛴᛱᛵ.ᛸᛴᲈᛳ();
                    break;
                }
                return r9;
            case 14:
                ᲇᲇᛱᛱ r22 = (ᲇᲇᛱᛱ) obj4;
                Dialog dialog = (Dialog) obj3;
                TextView textView4 = (TextView) obj2;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                if (!r22.ᛴᛱᛲᛵ) {
                    r22.ᛴᛱᛲᛵ = true;
                    if (zBooleanValue) {
                        dialog.dismiss();
                    } else {
                        textView4.setEnabled(true);
                        textView4.setAlpha(1.0f);
                    }
                }
                return r9;
            case 15:
                Context context6 = (Context) obj4;
                ᛶᛱᲇ r110 = (ᛶᛱᲇ) obj3;
                AlertDialog alertDialog2 = (AlertDialog) obj2;
                if (((Boolean) obj).booleanValue()) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1177100756717568L));
                    ᲇᲈᲀᛸ r23 = ᲇᲈᲀᛸ.ᛶᛴᛵᲁ;
                    ᲇᲈᲀᛸ.ᛶᛲᲁᲀ(context6);
                    r110.ᲈᛵᲇᛶ();
                } else {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1177130821488640L));
                }
                alertDialog2.dismiss();
                return r9;
            case 16:
                Context context7 = (Context) obj4;
                ᛶᲈᲇᛸ r111 = (ᛶᲈᲇᛸ) obj3;
                ᛲᲁᛶᛱ r24 = (ᛲᲁᛶᛱ) obj;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1175958295416832L);
                String str11 = r24.ᲈᛵᲇᛶ;
                ᛲᲀᛳᛶ r25 = new ᛲᲀᛳᛶ((ᛶᲀᛳᛲ) obj2, r111);
                ᛶᛱᲇ r112 = new ᛶᛱᲇ(r111, (byte) 0);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲇᛲᛲᛳ(context7);
                AlertDialog.Builder builder = new AlertDialog.Builder(context7);
                View viewInflate = ᛱᲇᲀᲈ.ᛶᛴᛵᲁ(context7).inflate(1712062646, (ViewGroup) null);
                TextView textView5 = (TextView) viewInflate.findViewById(1711867211);
                if (textView5 != null) {
                    textView5.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1173823696670720L));
                }
                Spinner spinner = (Spinner) viewInflate.findViewById(1711867028);
                ᲈᛶᛸᛱ.ᛶᛴᛵᲁ.getClass();
                ArrayList arrayList4 = ᲈᛶᛸᛱ.ᲈᛵᲇᛶ(context7);
                ArrayAdapter arrayAdapter = new ArrayAdapter(context7, 1712062640, arrayList4);
                arrayAdapter.setDropDownViewResource(1712062639);
                spinner.setAdapter((SpinnerAdapter) arrayAdapter);
                int iIndexOf = arrayList4.indexOf(str11);
                if (iIndexOf >= 0) {
                    spinner.setSelection(iIndexOf);
                }
                ᛶᲀᛳᛲ r113 = new ᛶᲀᛳᛲ();
                r113.ᛴᛱᛲᛵ = str11;
                spinner.setOnItemSelectedListener(new ᲈᛳᲀᲀ(r113, arrayList4, (byte) 1));
                ((TextView) viewInflate.findViewById(1711866075)).setOnClickListener(new ᛲᲈᲁᛷ(context7, (Object) spinner, (Object) r113, (Object) r25, (byte) 23));
                EditText editText4 = (EditText) viewInflate.findViewById(1711866378);
                editText4.setText(r24.ᲇᛲᛲᛳ);
                builder.setView(viewInflate);
                AlertDialog alertDialogCreate = builder.create();
                alertDialogCreate.setOnShowListener(new ᛴᛸᛳᛵ(alertDialogCreate, (byte) 4));
                alertDialogCreate.setOnDismissListener(new ᛴᛶᛱᲁ(alertDialogCreate, b4));
                alertDialogCreate.show();
                Window window = alertDialogCreate.getWindow();
                if (window != null) {
                    window.setBackgroundDrawableResource(R.color.transparent);
                }
                ((ImageView) viewInflate.findViewById(1711866556)).setOnClickListener(new ᲈᲁᲀᛶ(alertDialogCreate, (byte) 9));
                ((TextView) viewInflate.findViewById(1711866089)).setOnClickListener(new ᲈᲁᲀᛶ(alertDialogCreate, b3));
                ((TextView) viewInflate.findViewById(1711866090)).setOnClickListener(new ᲇᛴᲁᛸ(r113, editText4, r24, context7, r112, alertDialogCreate));
                return r9;
            default:
                Context topActivity = (Context) obj4;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1176039899795456L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-346054649712640L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-346058944679936L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-346063239647232L);
                String str12 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-346067534614528L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-346071829581824L);
                String str13 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1176078554501120L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-346076124549120L);
                String str14 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1176100029337600L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-346084714483712L);
                String str15 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1176151568945152L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-346187793698816L);
                String str16 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1176164453847040L);
                ᲁᛵᛶᛲ r26 = new ᲁᛵᛶᛲ((ᛸᛴᲇ) obj3, (ᛲᲁᛶᛱ) obj, topActivity, (ᛶᲈᲇᛸ) obj2, (byte) 3);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-346123369189376L);
                if (topActivity == null) {
                    topActivity = ActivityStack.getTopActivity();
                }
                new ᛳᛱᛳᛲ(topActivity, new ᛲᛷᛳᲇ(str13, str14, str16, str12, str15, -1754827, r26, true)).show();
                return r9;
        }
    }

    public /* synthetic */ ᛳᲈᲁᛲ(EditText editText, View view, View view2, ᛴᛵᛵᛶ r4) {
        this.ᛴᛱᛲᛵ = (byte) 3;
        this.ᛲᛲᛸᲈ = editText;
        this.ᲁᲈᲁᛶ = view;
        this.ᛸᛳᛱᛷ = view2;
    }

    public /* synthetic */ ᛳᲈᲁᛲ(EditText editText, View view, ᲈᲀᛸᛱ r3, Context context) {
        this.ᛴᛱᛲᛵ = (byte) 12;
        this.ᲁᲈᲁᛶ = editText;
        this.ᛸᛳᛱᛷ = view;
        this.ᛲᛲᛸᲈ = context;
    }

    public /* synthetic */ ᛳᲈᲁᛲ(PopupWindow popupWindow, Comment comment, Context context) {
        this.ᛴᛱᛲᛵ = (byte) 2;
        this.ᲁᲈᲁᛶ = popupWindow;
        this.ᛸᛳᛱᛷ = comment;
        this.ᛲᛲᛸᲈ = context;
    }

    public /* synthetic */ ᛳᲈᲁᛲ(Object obj, Context context, Object obj2, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᲁᲈᲁᛶ = obj;
        this.ᛲᛲᛸᲈ = context;
        this.ᛸᛳᛱᛷ = obj2;
    }

    public /* synthetic */ ᛳᲈᲁᛲ(Object obj, Object obj2, Object obj3, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
        this.ᲁᲈᲁᛶ = obj2;
        this.ᛸᛳᛱᛷ = obj3;
    }

    public /* synthetic */ ᛳᲈᲁᛲ(ᛶᲀᛳᛲ r1, ᛷᛵᲇᛴ r2, Context context, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛸᛳᛱᛷ = r1;
        this.ᲁᲈᲁᛶ = r2;
        this.ᛲᛲᛸᲈ = context;
    }
}
