package yyds;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.app.CustomRecyclerView;
import com.ss.android.ugc.aweme.profile.model.User;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᛴᲁᛱᛳ implements ᲀᛸᲁᛱ {
    public final /* synthetic */ Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ Object ᛷᲈᛸᲀ;
    public final /* synthetic */ Object ᛸᛳᛱᛷ;
    public final /* synthetic */ Object ᲀᛵᛵᲁ;
    public final /* synthetic */ Object ᲁᲈᲁᛶ;

    public /* synthetic */ ᛴᲁᛱᛳ(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
        this.ᲁᲈᲁᛶ = obj2;
        this.ᛸᛳᛱᛷ = obj3;
        this.ᲀᛵᛵᲁ = obj4;
        this.ᛷᲈᛸᲀ = obj5;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x013b  */
    /* JADX WARN: Code duplicated, block: B:72:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:76:0x01ff A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x0201  */
    /* JADX WARN: Code duplicated, block: B:82:0x0220  */
    /* JADX WARN: Code duplicated, block: B:84:0x022e  */
    /* JADX WARN: Code duplicated, block: B:85:0x0230  */
    /* JADX WARN: Code duplicated, block: B:87:0x023a  */
    /* JADX WARN: Code duplicated, block: B:89:0x023d  */
    /* JADX WARN: Code duplicated, block: B:90:0x0243  */
    /* JADX WARN: Code duplicated, block: B:92:0x024a  */
    @Override // yyds.ᲀᛸᲁᛱ
    public final Object ᲁᲈᲁᛶ(Object obj) {
        ᛲᛸᛳᛱ r14;
        ᲁᛴᛱᛵ r4;
        String str;
        byte b = this.ᛴᛱᛲᛵ;
        ᛲᛱᛴᲀ r3 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        Object obj2 = this.ᛷᲈᛸᲀ;
        Object obj3 = this.ᲀᛵᛵᲁ;
        Object obj4 = this.ᛸᛳᛱᛷ;
        Object obj5 = this.ᲁᲈᲁᛶ;
        Object obj6 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                Field field = (Field) obj6;
                Method method = (Method) obj5;
                Method method2 = (Method) obj4;
                Method method3 = (Method) obj3;
                Method method4 = (Method) obj2;
                ᲀᛶᲀᛶ r1 = (ᲀᛶᲀᛶ) obj;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1039988220760064L);
                ArrayList arrayList = r1.ᲈᛵᲇᛶ;
                Object obj7 = ᲈᛴᛱᛵ.ᛸᛲᛱᲀ(0, arrayList);
                View view = obj7 instanceof View ? (View) obj7 : null;
                if (view != null) {
                    Object obj8 = field.get(view);
                    TextView textView = obj8 instanceof TextView ? (TextView) obj8 : null;
                    if (textView != null) {
                        WeakHashMap weakHashMap = ᲈᛴᛸᛸ.ᲁᲈᲁᛶ;
                        ᛲᛸᛳᛱ r11 = (ᛲᛸᛳᛱ) weakHashMap.remove(textView);
                        Object obj9 = ᲈᛴᛱᛵ.ᛸᛲᛱᲀ(1, arrayList);
                        if (obj9 != null) {
                            ᲈᛴᛸᛸ r13 = ᲈᛴᛸᛸ.ᛲᛲᛸᲈ;
                            Object obj10 = r1.ᛶᛴᛵᲁ;
                            String name = User.class.getName();
                            r13.getClass();
                            User user = (User) ᛳᛲᛴᲀ.ᛸᛲᛵᲁ(obj10, name);
                            ᛵᛸᛶᛳ.ᛶᛴᛵᲁ.getClass();
                            String str2 = ᛵᛸᛶᛳ.ᲁᛱᲇᛳ();
                            Object objInvoke = method.invoke(obj9, null);
                            String str3 = objInvoke instanceof String ? (String) objInvoke : null;
                            if (r11 == null || !r11.ᛶᛴᛵᲁ(str2)) {
                                r14 = null;
                            } else if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(user != null ? user.uid : null, str2)) {
                                r14 = r11;
                            } else {
                                r14 = null;
                            }
                            if (r14 == null && r11 != null) {
                                ᲁᛴᛱᛵ r12 = r11.ᛶᛴᛵᲁ;
                                String string = textView.getText().toString();
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1084067470118912L);
                                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str3, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1084088944955392L)) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ((String) r12.ᲁᲈᲁᛶ, string)) {
                                    textView.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1040056940236800L));
                                }
                            }
                            if (user != null) {
                                Object objInvoke2 = method2.invoke(obj9, null);
                                Integer num = objInvoke2 instanceof Integer ? (Integer) objInvoke2 : null;
                                String str4 = user.uid;
                                Object objInvoke3 = method3.invoke(obj9, null);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1040065530171392L);
                                Long l = (Long) objInvoke3;
                                l.getClass();
                                ᲁᛴᛱᛵ r8 = r14 != null ? r14.ᛶᛴᛵᲁ : null;
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-957155481489408L);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-957189841227776L);
                                if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str2) || str2.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-957232790900736L)) || !str2.equals(str4)) {
                                    r4 = null;
                                } else if (num == null) {
                                    if (num == null && num.intValue() == 2) {
                                        str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-957284330508288L);
                                    } else if (num == null && num.intValue() == 4) {
                                        str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-957327280181248L);
                                    } else {
                                        r4 = null;
                                    }
                                    if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str3, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-957357344952320L))) {
                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1039885141544960L);
                                        l = ᲈᛴᛸᛸ.ᲀᲈᛳᲁ(method4, user, str);
                                        if (l == null) {
                                            if (r8 == null) {
                                                l = null;
                                            } else {
                                                if (!((String) r8.ᛴᛱᛲᛵ).equals(str)) {
                                                    r8 = null;
                                                }
                                                if (r8 != null) {
                                                    l = (Long) r8.ᛲᛲᛸᲈ;
                                                } else {
                                                    l = null;
                                                }
                                            }
                                        }
                                    }
                                    r4 = new ᲁᛴᛱᛵ(str, l);
                                } else {
                                    if (num.intValue() == 0) {
                                        str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-957241380835328L);
                                    } else if (num.intValue() == 1) {
                                        str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-957262855671808L);
                                    } else if (num == null) {
                                        if (num == null) {
                                        }
                                        r4 = null;
                                    } else {
                                        if (num == null) {
                                        }
                                        r4 = null;
                                    }
                                    if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str3, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-957357344952320L))) {
                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1039885141544960L);
                                        l = ᲈᛴᛸᛸ.ᲀᲈᛳᲁ(method4, user, str);
                                        if (l == null) {
                                            if (r8 == null) {
                                                l = null;
                                            } else {
                                                if (!((String) r8.ᛴᛱᛲᛵ).equals(str)) {
                                                    r8 = null;
                                                }
                                                if (r8 != null) {
                                                    l = (Long) r8.ᛲᛲᛸᲈ;
                                                } else {
                                                    l = null;
                                                }
                                            }
                                        }
                                    }
                                    r4 = new ᲁᛴᛱᛵ(str, l);
                                }
                                if (r4 != null) {
                                    String str5 = (String) r4.ᛴᛱᛲᛵ;
                                    weakHashMap.put(textView, new ᛲᛸᛳᛱ(user, r4));
                                    if (str5.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1040275983568896L)) && !view.hasOnLongClickListeners()) {
                                        view.setOnLongClickListener(new ᛴᲀᲈᲀ(textView, (byte) 3));
                                    }
                                    ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                                    String str6 = ᛷᛸᛵᛴ.ᲇᛵᲀᛷ();
                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1084037405347840L);
                                    ᲀᛱᛱᛶ r2 = ᲀᛱᛱᛶ.ᛶᛴᛵᲁ;
                                    Long l2 = (Long) r4.ᛲᛲᛸᲈ;
                                    r2.getClass();
                                    Long l3 = ᲀᛱᛱᛶ.ᲈᛵᲇᛶ(str6, str5, l2);
                                    String string2 = l3 != null ? l3.toString() : null;
                                    r4.ᲁᲈᲁᛶ = string2;
                                    if (string2 != null && !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(textView.getText().toString(), string2)) {
                                        textView.setText(string2);
                                    }
                                }
                            }
                        }
                    }
                }
                break;
            case 1:
                ᛶᲀᛳᛲ r9 = (ᛶᲀᛳᛲ) obj6;
                ᛷᛷᛳᛸ r10 = (ᛷᛷᛳᛸ) obj5;
                ᛶᲀᛳᛲ r15 = (ᛶᲀᛳᛲ) obj4;
                ᛷᛷᛳᛸ r16 = (ᛷᛷᛳᛸ) obj3;
                ᛸᛴᲇ r17 = (ᛸᛴᲇ) obj2;
                ᛲᲁᛶᛱ r18 = (ᛲᲁᛶᛱ) obj;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1175795086659584L);
                if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r18.ᲁᲈᛳᛸ, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1175833741365248L))) {
                    ᛶᲀᲇᛶ.ᛲᲀᛳᛶ(r9, r10, r15, r16, r17, r18, false);
                }
                break;
            default:
                TextView textView2 = (TextView) obj6;
                Context context = (Context) obj5;
                CustomRecyclerView customRecyclerView = (CustomRecyclerView) obj4;
                CustomRecyclerView customRecyclerView2 = (CustomRecyclerView) obj3;
                LinearLayout linearLayout = (LinearLayout) obj2;
                List list = (List) obj;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1178217448214528L);
                Iterator it = list.iterator();
                int i = 0;
                while (it.hasNext()) {
                    i += ((ᛲᲀᛳᲇ) it.next()).ᛸᛲᛵᲁ;
                }
                textView2.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1178260397887488L) + i + ')');
                if (!list.isEmpty()) {
                    customRecyclerView.setAdapter(new ᲀᲀᛳᲁ(context, list, i, new ᛶᛸᲁᛴ(context, (byte) 6), (byte) 0));
                    customRecyclerView.setVisibility(0);
                    customRecyclerView2.setVisibility(8);
                    linearLayout.setVisibility(8);
                } else {
                    customRecyclerView.setVisibility(8);
                    customRecyclerView2.setVisibility(8);
                    linearLayout.setVisibility(0);
                }
                break;
        }
        return r3;
    }
}
