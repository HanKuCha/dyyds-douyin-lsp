package yyds;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.text.Editable;
import android.transition.AutoTransition;
import android.transition.TransitionManager;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RadioButton;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.awemes.MainActivity;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.WeakHashMap;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᲈᛶᛱᛳ implements View.OnClickListener {
    public final /* synthetic */ Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ Object ᛸᛳᛱᛷ;
    public final /* synthetic */ Object ᲁᲈᲁᛶ;

    public /* synthetic */ ᲈᛶᛱᛳ(MainActivity mainActivity, ᛶᲀᛳᛲ r3, AlertDialog alertDialog) {
        this.ᛴᛱᛲᛵ = (byte) 2;
        this.ᛲᛲᛸᲈ = mainActivity;
        this.ᛸᛳᛱᛷ = r3;
        this.ᲁᲈᲁᛶ = alertDialog;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x024d  */
    /* JADX WARN: Code duplicated, block: B:58:0x0252  */
    /* JADX WARN: Code duplicated, block: B:95:0x0389  */
    /* JADX WARN: Code duplicated, block: B:98:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:99:0x03b6  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [yyds.ᛲᛲᛷ] */
    /* JADX WARN: Type inference failed for: r6v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX WARN: Type inference failed for: r6v4 */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        Object obj;
        String string;
        String str;
        String string2;
        Object obj2;
        Emoji emoji;
        boolean z;
        byte b = 2;
        byte b2 = 1;
        ?? next = 0;
        Object obj3 = null;
        int i = 0;
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲈᲀᛳᛷ.ᲇᲈᛷᲈ((Context) this.ᛲᛲᛸᲈ, null, new ᲁᛵᲀᛵ((ᲈᲇᛱᲁ) this.ᲁᲈᲁᛶ, (ᛶᲀᛳᛲ) this.ᛸᛳᛱᛷ, false ? 1 : 0));
                return;
            case 1:
                ᛸᛲᛵᲁ r1 = (ᛸᛲᛵᲁ) this.ᛲᛲᛸᲈ;
                ᛷᛲᲁᛶ r2 = (ᛷᛲᲁᛶ) this.ᲁᲈᲁᛶ;
                Dialog dialog = (Dialog) this.ᛸᛳᛱᛷ;
                if (r1 != null) {
                    String str2 = r1.ᛶᛴᛵᲁ;
                    ᛸᛳᛶᲁ.ᛶᛴᛵᲁ.getClass();
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-707274284208128L);
                    synchronized (ᛸᛳᛶᲁ.ᛴᛱᛲᛵ) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap(ᛸᛳᛶᲁ.ᲈᛵᲇᛶ());
                        if (linkedHashMap.remove(str2) != null) {
                            ᛸᛳᛶᲁ.ᲀᛵᛵᲁ(linkedHashMap);
                        }
                        break;
                    }
                    r2.ᲈᛵᲇᛶ();
                    dialog.dismiss();
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-375092923600896L));
                    return;
                }
                return;
            case 2:
                MainActivity mainActivity = (MainActivity) this.ᛲᛲᛸᲈ;
                ᛶᲀᛳᛲ r3 = (ᛶᲀᛳᛲ) this.ᛸᛳᛱᛷ;
                AlertDialog alertDialog = (AlertDialog) this.ᲁᲈᲁᛶ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-346054649712640L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-346058944679936L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-346063239647232L);
                String str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-346067534614528L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-346071829581824L);
                String str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-307146540978176L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-346076124549120L);
                String str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-307176605749248L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-346084714483712L);
                String str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-307262505095168L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-346187793698816L);
                String str7 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-307283979931648L);
                ᛱᛴᛴᛵ r15 = new ᛱᛴᛴᛵ(r3, alertDialog, mainActivity, (byte) 0);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-346123369189376L);
                new ᛳᛱᛳᛲ(mainActivity, new ᛲᛷᛳᲇ(str4, str5, str7, str3, str6, -1754827, r15, false)).show();
                return;
            case 3:
                EditText editText = (EditText) this.ᛲᛲᛸᲈ;
                ᲁᛸᛲᛶ r4 = (ᲁᛸᛲᛶ) this.ᲁᲈᲁᛶ;
                AlertDialog alertDialog2 = (AlertDialog) this.ᛸᛳᛱᛷ;
                String string3 = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(ᲇᛱᛴᛱ.ᛶᛲᲈᲈ(ᲇᛱᛴᛱ.ᛶᛲᲈᲈ(editText.getText().toString(), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-108740526739456L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-108749116674048L)), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-108753411641344L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-108762001575936L))).toString();
                if (string3.length() == 0) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-108766296543232L));
                    return;
                }
                File file = new File(string3);
                if (!file.exists()) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-108804951248896L));
                    return;
                }
                if (!file.isDirectory()) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-108830721052672L));
                    return;
                }
                if (!file.canRead()) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-108860785823744L));
                    return;
                }
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-17047269937152L);
                ᛷᛸᛵᛴ.ᲁᲁᲁᛷ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[220], string3);
                r4.ᛷᲈᛸᲀ(string3);
                alertDialog2.dismiss();
                return;
            case 4:
                Context context = (Context) this.ᛲᛲᛸᲈ;
                Spinner spinner = (Spinner) this.ᲁᲈᲁᛶ;
                ᛶᲀᛳᛲ r0 = (ᛶᲀᛳᛲ) this.ᛸᛳᛱᛷ;
                ᲇᛱᛳᛷ r5 = ᲇᛱᛳᛷ.ᛲᛲᛸᲈ;
                ᛶᛱᲇᲇ r6 = new ᛶᛱᲇᲇ(context, spinner, r0, b2);
                ᛶᲇᲁᲇ r7 = new ᛶᲇᲁᲇ((byte) 0);
                r5.getClass();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1192541164146688L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1192575523885056L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1192652833296384L);
                ᛶᲀᲇᛶ.ᲇᲈᛷᲈ(context, r6, r7);
                return;
            case 5:
                ArrayList arrayList = (ArrayList) this.ᛲᛲᛸᲈ;
                String str8 = (String) this.ᲁᲈᲁᛶ;
                Spinner spinner2 = (Spinner) this.ᛸᛳᛱᛷ;
                int iIndexOf = arrayList.indexOf(str8);
                if (iIndexOf >= 0) {
                    spinner2.setSelection(iIndexOf);
                    return;
                }
                return;
            case 6:
                LinkedHashMap linkedHashMap2 = (LinkedHashMap) this.ᛲᛲᛸᲈ;
                ᲇᲁᲁᲀ r8 = (ᲇᲁᲁᲀ) this.ᲁᲈᲁᛶ;
                Dialog dialog2 = (Dialog) this.ᛸᛳᛱᛷ;
                if (linkedHashMap2.isEmpty()) {
                    return;
                }
                Collection collectionValues = linkedHashMap2.values();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-304612510273536L);
                r8.ᲁᲈᲁᛶ(ᲈᛴᛱᛵ.ᛵᲈᛲᛴ(collectionValues));
                dialog2.dismiss();
                return;
            case 7:
                ᛱᛷᲇᛸ r9 = (ᛱᛷᲇᛸ) this.ᛲᛲᛸᲈ;
                View view2 = (View) this.ᲁᲈᲁᛶ;
                TextView textView = (TextView) this.ᛸᛳᛱᛷ;
                r9.ᛶᛵ();
                ᛱᛴᛲᲀ r10 = ᛱᛴᛲᲀ.ᛶᛴᛵᲁ;
                Context context2 = view2.getContext();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1326020157771776L);
                ᛷᲀᛴᛱ r11 = new ᛷᲀᛴᛱ(textView, (byte) 4);
                r10.getClass();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-352604474839040L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-352638834577408L);
                ArrayList arrayList2 = ᛵᛱᛶᲀ.ᲈᛵᲇᛶ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-352668899348480L));
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-352737618825216L);
                if (arrayList2.isEmpty()) {
                    View viewInflate = ᲁᛸᛵᛴ.ᛸᛲᛵᲁ(ᛴᲁᲀᛱ.ᛶᛴᛵᲁ, context2, context2).inflate(1712062533, (ViewGroup) null, false);
                    int i2 = 1711866052;
                    TextView textView2 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866052);
                    if (textView2 != null) {
                        i2 = 1711866053;
                        ImageView imageView = (ImageView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866053);
                        if (imageView != null) {
                            i2 = 1711866054;
                            TextView textView3 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866054);
                            if (textView3 != null) {
                                i2 = 1711866055;
                                TextView textView4 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866055);
                                if (textView4 != null) {
                                    i2 = 1711866077;
                                    TextView textView5 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866077);
                                    if (textView5 != null) {
                                        i2 = 1711866081;
                                        TextView textView6 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866081);
                                        if (textView6 != null) {
                                            i2 = 1711866082;
                                            TextView textView7 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866082);
                                            if (textView7 != null) {
                                                i2 = 1711866083;
                                                TextView textView8 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866083);
                                                if (textView8 != null) {
                                                    i2 = 1711866084;
                                                    TextView textView9 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866084);
                                                    if (textView9 != null) {
                                                        i2 = 1711866376;
                                                        EditText editText2 = (EditText) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866376);
                                                        if (editText2 != null) {
                                                            i2 = 1711866561;
                                                            ImageView imageView2 = (ImageView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866561);
                                                            if (imageView2 != null) {
                                                                i2 = 1711866616;
                                                                LinearLayout linearLayout = (LinearLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866616);
                                                                if (linearLayout != null) {
                                                                    i2 = 1711866934;
                                                                    SeekBar seekBar = (SeekBar) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866934);
                                                                    if (seekBar != null) {
                                                                        i2 = 1711867054;
                                                                        Switch r20 = (Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867054);
                                                                        if (r20 != null) {
                                                                            i2 = 1711867055;
                                                                            Switch r21 = (Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867055);
                                                                            if (r21 != null) {
                                                                                i2 = 1711867170;
                                                                                TextView textView10 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867170);
                                                                                if (textView10 != null) {
                                                                                    i2 = 1711867425;
                                                                                    View view3 = ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867425);
                                                                                    if (view3 != null) {
                                                                                        LinearLayout linearLayout2 = (LinearLayout) viewInflate;
                                                                                        ᲇᛱᲇᛱ r12 = new ᲇᛱᲇᛱ(linearLayout2, textView2, imageView, textView3, textView4, textView5, textView6, textView7, textView8, textView9, editText2, imageView2, linearLayout, seekBar, r20, r21, textView10, view3);
                                                                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-352866467844096L);
                                                                                        ᛷᛷᲈᛸ r13 = new ᛷᛷᲈᛸ(ActivityStack.getTopActivity());
                                                                                        r13.ᛲᛲᛸᲈ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-352922302418944L);
                                                                                        r13.ᛴᛱᛲᛵ(linearLayout2);
                                                                                        r13.ᛸᛳᛱᛷ(new ᛴᲀᲁᛴ());
                                                                                        r13.ᲁᲈᲁᛶ();
                                                                                        r13.ᛲᛲᛸᲈ();
                                                                                        r13.ᲀᛵᛵᲁ = new ᛴᛷᲇᲈ(r12, context2, r11);
                                                                                        r13.ᛷᲈᛸᲀ();
                                                                                        return;
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    ᛱᛶᲁᛸ.ᛶᛲᲁᲀ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1432191749328896L).concat(viewInflate.getResources().getResourceName(i2)));
                    return;
                }
                return;
            case 8:
                ᛷᛷᛳᛸ r14 = (ᛷᛷᛳᛸ) this.ᛲᛲᛸᲈ;
                ᛲᛲᲁᲀ r16 = (ᛲᛲᲁᲀ) this.ᲁᲈᲁᛶ;
                AlertDialog alertDialog3 = (AlertDialog) this.ᛸᛳᛱᛷ;
                int i3 = r14.ᛴᛱᛲᛵ;
                if (i3 < 0) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1151773334573056L));
                    return;
                } else {
                    r16.ᲁᲈᲁᛶ(Integer.valueOf(i3));
                    alertDialog3.dismiss();
                    return;
                }
            case 9:
                ᛷᛷᛳᛸ r17 = (ᛷᛷᛳᛸ) this.ᛲᛲᛸᲈ;
                ᛲᛲᲁᲀ r18 = (ᛲᛲᲁᲀ) this.ᲁᲈᲁᛶ;
                AlertDialog alertDialog4 = (AlertDialog) this.ᛸᛳᛱᛷ;
                int i4 = r17.ᛴᛱᛲᛵ;
                if (i4 == -1) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1151811989278720L));
                    return;
                } else {
                    r18.ᲁᲈᲁᛶ(Integer.valueOf(i4));
                    alertDialog4.dismiss();
                    return;
                }
            case 10:
                ᲇᲇᛱᛱ r19 = (ᲇᲇᛱᛱ) this.ᛲᛲᛸᲈ;
                MainActivity mainActivity2 = (MainActivity) this.ᲁᲈᲁᛶ;
                AlertDialog alertDialog5 = (AlertDialog) this.ᛸᛳᛱᛷ;
                List list = MainActivity.ᛴᛸᲁᛷ;
                r19.ᛴᛱᛲᛵ = true;
                mainActivity2.getPreferences(0).edit().putString(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-414293090111488L), mainActivity2.ᲁᛵᛵᛶ.ᛶᛴᛵᲁ).apply();
                alertDialog5.dismiss();
                return;
            case 11:
                ᛶᛱᲇᲇ r22 = (ᛶᛱᲇᲇ) this.ᛲᛲᛸᲈ;
                ᛷᲀᛶᲇ r23 = (ᛷᲀᛶᲇ) this.ᲁᲈᲁᛶ;
                LinearLayout linearLayout3 = (LinearLayout) this.ᛸᛳᛱᛷ;
                List list2 = MainActivity.ᛴᛸᲁᛷ;
                r22.ᛴᛱᛲᛵ(r23, linearLayout3);
                return;
            case 12:
                MainActivity mainActivity3 = (MainActivity) this.ᛲᛲᛸᲈ;
                ᛴᛳᛲᛶ r24 = (ᛴᛳᛲᛶ) this.ᲁᲈᲁᛶ;
                Intent intent = (Intent) this.ᛸᛳᛱᛷ;
                TextView textView11 = r24.ᛶᛱᛳᛸ;
                List list3 = MainActivity.ᛴᛸᲁᛷ;
                mainActivity3.ᛲᛲᛸᲈ(textView11);
                try {
                    mainActivity3.startActivity(intent);
                    obj = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                    break;
                } catch (Throwable th) {
                    obj = new ᛴᲇᛴᛶ(th);
                }
                if (ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj) != null) {
                    Toast.makeText(r24.getContext(), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1344733330280448L), 0).show();
                    return;
                }
                return;
            case 13:
                ᲀᛱᛷ r25 = (ᲀᛱᛷ) this.ᲁᲈᲁᛶ;
                Dialog dialog3 = (Dialog) this.ᛸᛳᛱᛷ;
                Context context3 = (Context) this.ᛲᛲᛸᲈ;
                ArrayList arrayList3 = r25.ᲇᛲᛲᛳ;
                ArrayList arrayList4 = new ArrayList();
                for (Object obj4 : arrayList3) {
                    Aweme aweme = (Aweme) obj4;
                    if (r25.ᛸᛲᛵᲁ.contains(ᲀᛱᛷ.ᲀᛵᛵᲁ(aweme)) && r25.ᲁᲈᲁᛶ(aweme)) {
                        arrayList4.add(obj4);
                    }
                }
                if (arrayList4.isEmpty()) {
                    arrayList4 = new ArrayList();
                    for (Object obj5 : arrayList3) {
                        if (r25.ᲁᲈᲁᛶ((Aweme) obj5)) {
                            arrayList4.add(obj5);
                        }
                    }
                }
                if (arrayList4.isEmpty()) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-357380478472192L));
                    return;
                } else {
                    dialog3.dismiss();
                    ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᲁᲇᲇᛵ.ᲈᛵᲇᛶ(), new ᛶᲇᛴᲀ(arrayList4, context3, null));
                    return;
                }
            case 14:
                EditText editText3 = (EditText) this.ᲁᲈᲁᛶ;
                String str9 = (String) this.ᛸᛳᛱᛷ;
                Context context4 = (Context) this.ᛲᛲᛸᲈ;
                String string4 = editText3.getText().toString();
                int i5 = ᛲᛸᛸᛲ.ᛸᛲᛵᲁ(editText3.getSelectionStart(), 0, string4.length());
                String string5 = new StringBuilder(string4).insert(i5, str9).toString();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-86466826342400L);
                editText3.setText(string5);
                editText3.setSelection(str9.length() + i5);
                editText3.requestFocus();
                ᲇᲈᲀᛸ r26 = ᲇᲈᲀᛸ.ᛶᛴᛵᲁ;
                ᲇᲈᲀᛸ.ᛶᛲᲁᲀ(context4);
                return;
            case 15:
                String[] strArr = (String[]) this.ᲁᲈᲁᛶ;
                Context context5 = (Context) this.ᛲᛲᛸᲈ;
                String[] strArr2 = (String[]) this.ᛸᛳᛱᛷ;
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                List list4 = ᛷᛶᲈᛳ.ᛵᛵᛴ(ᛷᛸᛵᛴ.ᛲᛵᛱᛲ(), new String[]{ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-118537347141632L)}, 6);
                ArrayList arrayList5 = new ArrayList();
                Iterator it = list4.iterator();
                while (it.hasNext()) {
                    int i6 = ᲁᲇᲁᲈ.ᛷᲇᛲᛷ((String) it.next(), strArr2);
                    Integer numValueOf = Integer.valueOf(i6);
                    if (i6 < 0) {
                        numValueOf = null;
                    }
                    if (numValueOf != null) {
                        arrayList5.add(numValueOf);
                    }
                }
                int[] iArr = ᲈᛴᛱᛵ.ᲈᛸᲇᛴ(arrayList5);
                ᛴᲈᲁᛷ r27 = ᛴᲈᲁᛷ.ᛲᲁᛷᛶ();
                r27.ᛱᲀᛲᲀ(strArr);
                r27.ᛵᛵᛴ();
                r27.ᛱᛸᛷᛸ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-118545937076224L);
                r27.ᛸᲀᲇᛲ();
                r27.ᛸᛸᛶᲈ(iArr);
                r27.ᲁᛱᲀᲈ = false;
                r27.ᛸᲀᲇᛲ();
                r27.ᲇᛵᲀᛷ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-118576001847296L);
                r27.ᛸᲀᲇᛲ();
                r27.ᲈᛵᛷᛶ = true;
                r27.ᛶᛵᛵᛷ = null;
                r27.ᲇᛴᲈᲈ();
                r27.ᛸᲀᲇᛲ();
                r27.ᛶᛱᲇᛶ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-118631836422144L);
                r27.ᛸᲀᲇᛲ();
                r27.ᛸᛷᛶᛳ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-118661901193216L), new ᛱᲁᲁᛸ(strArr, b2));
                r27.ᲈᛵᛷᛶ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-118674786095104L), new ᛱᲁᲁᛸ(strArr2, b));
                String str10 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-118687670996992L);
                ᛱᛶᛸᛷ r28 = new ᛱᛶᛸᛷ(false ? 1 : 0);
                r27.ᲀᲈᛳᲁ = str10;
                r27.ᛷᲀᛴᛱ = r28;
                r27.ᛸᲀᲇᛲ();
                r27.ᛷᲀᛸᛶ(context5);
                return;
            case 16:
                ᛷᲀᛴᛱ r29 = (ᛷᲀᛴᛱ) this.ᛲᛲᛸᲈ;
                ᛱᛷᲇᛸ r30 = (ᛱᛷᲇᛸ) this.ᲁᲈᲁᛶ;
                LinkedHashMap linkedHashMap3 = (LinkedHashMap) this.ᛸᛳᛱᛷ;
                JSONObject jSONObject = new JSONObject();
                for (Map.Entry entry : linkedHashMap3.entrySet()) {
                    String str11 = (String) entry.getKey();
                    ᛵᛷᛲᛶ r31 = (ᛵᛷᛲᛶ) entry.getValue();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-83640737861632L), r31.ᛴᛱᛲᛵ);
                    String str12 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-83662212698112L);
                    Editable text = r31.ᛶᛴᛵᲁ.getText();
                    String string6 = (text == null || (string = text.toString()) == null) ? null : ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(string).toString();
                    if (string6 == null) {
                        string6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-83687982501888L);
                    }
                    jSONObject2.put(str12, string6);
                    jSONObject.put(str11, jSONObject2);
                }
                ᛷᛸᛵᛴ r32 = ᛷᛸᛵᛴ.ᛶᛴᛵᲁ;
                String string7 = jSONObject.toString();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-83692277469184L);
                r32.getClass();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-16944190722048L);
                ᛷᛸᛵᛴ.ᛷᛷᛷᛶ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[209], string7);
                ᲈᛴᛸᛸ.ᛲᛲᛸᲈ.getClass();
                WeakHashMap weakHashMap = ᲈᛴᛸᛸ.ᲁᲈᲁᛶ;
                if (!weakHashMap.isEmpty()) {
                    ᛵᛸᛶᛳ.ᛶᛴᛵᲁ.getClass();
                    String str13 = ᛵᛸᛶᛳ.ᲁᛱᲇᛳ();
                    for (Map.Entry entry2 : weakHashMap.entrySet()) {
                        TextView textView12 = (TextView) entry2.getKey();
                        ᛲᛸᛳᛱ r33 = (ᛲᛸᛳᛱ) entry2.getValue();
                        if (r33.ᛶᛴᛵᲁ(str13)) {
                            ᲈᛴᛸᛸ r34 = ᲈᛴᛸᛸ.ᛲᛲᛸᲈ;
                            ᲁᛴᛱᛵ r35 = r33.ᛶᛴᛵᲁ;
                            r34.getClass();
                            ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                            String str14 = ᛷᛸᛵᛴ.ᲇᛵᲀᛷ();
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1084037405347840L);
                            ᲀᛱᛱᛶ r36 = ᲀᛱᛱᛶ.ᛶᛴᛵᲁ;
                            String str15 = (String) r35.ᛴᛱᛲᛵ;
                            Long l = (Long) r35.ᛲᛲᛸᲈ;
                            r36.getClass();
                            Long l2 = ᲀᛱᛱᛶ.ᲈᛵᲇᛶ(str14, str15, l);
                            String string8 = l2 != null ? l2.toString() : null;
                            r35.ᲁᲈᲁᛶ = string8;
                            if (string8 != null && !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(textView12.getText().toString(), string8)) {
                                textView12.setText(string8);
                            }
                        }
                    }
                }
                ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-83752407011328L));
                if (r29 != null) {
                    r29.ᲈᛵᲇᛶ();
                }
                r30.ᛶᛵ();
                return;
            case 17:
                ᛷᛷᛳᛸ r37 = (ᛷᛷᛳᛸ) this.ᲁᲈᲁᛶ;
                ᛴᛶᛱᛵ r38 = (ᛴᛶᛱᛵ) this.ᛸᛳᛱᛷ;
                Context context6 = (Context) this.ᛲᛲᛸᲈ;
                ᛴᲈᲁᛷ r39 = ᛴᲈᲁᛷ.ᛲᲁᛷᛶ();
                r39.ᛳᛶᲇᛵ(r37.ᛴᛱᛲᛵ);
                r39.ᛳᛵᲀᛶ(r38.ᲈᛵᲇᛶ);
                r39.ᲀᲈᛳᲁ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-100197836787712L);
                r39.ᛸᲀᲇᛲ();
                r39.ᲈᛵᛷᛶ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-100210721689600L), new ᲈᛲᲁᛳ(r37, r38, false ? 1 : 0));
                r39.ᛷᲀᛸᛶ(context6);
                return;
            case 18:
                final Context context7 = (Context) this.ᛲᛲᛸᲈ;
                final TextView textView13 = (TextView) this.ᲁᲈᲁᛶ;
                final FrameLayout frameLayout = (FrameLayout) this.ᛸᛳᛱᛷ;
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                final int i7 = ᛷᛸᛵᛴ.ᛶᛲᲈᲈ() == 4 ? 9 : 4;
                final String str16 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(i7 == 4 ? -390580575670272L : -390597755539456L);
                new AlertDialog.Builder(context7).setTitle(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-390614935408640L)).setMessage(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-390645000179712L) + str16 + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-390675064950784L)).setPositiveButton(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-390782439133184L), new DialogInterface.OnClickListener() { // from class: yyds.ᛷᲈᲈᛶ
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i8) {
                        byte b3 = i7;
                        String str17 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(b3 == 4 ? -390297107828736L : -390331467567104L);
                        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                        ᛷᛸᛵᛴ.ᲁᛵᛷᛳ(str17);
                        ᛷᛸᛵᛴ.ᛲᛸᛱᲀ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(b3 == 4 ? -390408776978432L : -390443136716800L));
                        ᛷᛸᛵᛴ.ᛶᲈᛴ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[101], Integer.valueOf(b3));
                        TextView textView14 = textView13;
                        String str18 = str16;
                        textView14.setText(str18);
                        FrameLayout frameLayout2 = frameLayout;
                        frameLayout2.animate().alpha(0.0f).setDuration(200L).withEndAction(new ᲈᲈᲁᲀ(frameLayout2, context7, (byte) 19)).start();
                        ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-390520446128128L) + str18 + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-390541920964608L));
                    }
                }).setNegativeButton(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-390795324035072L), (DialogInterface.OnClickListener) null).show();
                return;
            case 19:
                View view4 = (View) this.ᛲᛲᛸᲈ;
                List list5 = (List) this.ᲁᲈᲁᛶ;
                TextView textView14 = (TextView) this.ᛸᛳᛱᛷ;
                Context context8 = view4.getContext();
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲇᛲᛲᛳ(context8);
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                float f = ᛷᛸᛵᛴ.ᛳᛷᲀᛵ();
                if (list5.isEmpty()) {
                    list5 = ᲈᛴᛱᛵ.ᛲᛸᛱᛷ(ᲈᛴᛱᛵ.ᛶᛱᲇᛶ(list5, Float.valueOf(f)));
                } else {
                    Iterator it2 = list5.iterator();
                    do {
                        if (!it2.hasNext()) {
                            list5 = ᲈᛴᛱᛵ.ᛲᛸᛱᛷ(ᲈᛴᛱᛵ.ᛶᛱᲇᛶ(list5, Float.valueOf(f)));
                        }
                    } while (Math.abs(((Number) it2.next()).floatValue() - f) >= 1.0E-4f);
                }
                List list6 = list5;
                ᲈᲈᛵᛱ r40 = (ᲈᲈᛵᛱ) ᛸᲁᛴᛵ.ᲇᲈᛱᛵ(list6).iterator();
                if (r40.ᲁᲈᲁᛶ) {
                    next = r40.next();
                    if (r40.ᲁᲈᲁᛶ) {
                        float fAbs = Math.abs(((Number) list6.get(((Number) next).intValue())).floatValue() - f);
                        do {
                            Object next2 = r40.next();
                            float fAbs2 = Math.abs(((Number) list6.get(((Number) next2).intValue())).floatValue() - f);
                            next = next;
                            if (Float.compare(fAbs, fAbs2) > 0) {
                                next = next2;
                                fAbs = fAbs2;
                            }
                        } while (r40.ᲁᲈᲁᛶ);
                    }
                }
                Integer num = (Integer) next;
                int iIntValue = num != null ? num.intValue() : 2;
                ᛴᲈᲁᛷ r41 = ᛴᲈᲁᛷ.ᲀᛷᛲᲈ(context8);
                r41.ᛱᛸᛷᛸ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-330111731109888L);
                r41.ᛸᲀᲇᛲ();
                r41.ᲇᛵᲀᛷ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-330133205946368L);
                r41.ᛸᲀᲇᛲ();
                ArrayList arrayList6 = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(list6, 10));
                Iterator it3 = list6.iterator();
                while (it3.hasNext()) {
                    arrayList6.add(ᲁᛸᛵᛴ.ᲁᲈᛳᛸ(new Object[]{Float.valueOf(((Number) it3.next()).floatValue())}, 1, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-330206220390400L), -330227695226880L).concat("x"));
                }
                r41.ᛳᛵᲀᛶ(arrayList6);
                r41.ᛳᛶᲇᛵ(iIntValue);
                r41.ᲈᛵᛷᛶ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-330279234834432L), new ᛳᲀᛲᛳ(list6, textView14, (byte) 2));
                r41.ᲀᲈᛳᲁ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-330292119736320L);
                r41.ᛸᲀᲇᛲ();
                r41.ᛷᲀᛸᛶ(context8);
                return;
            case 20:
                ᲇᲇᛱᛱ r42 = (ᲇᲇᛱᛱ) this.ᛲᛲᛸᲈ;
                Set set = (Set) this.ᲁᲈᲁᛶ;
                ᛷᛸᛲᲁ r43 = (ᛷᛸᛲᲁ) this.ᛸᛳᛱᛷ;
                ᛶᲁᛷᲇ r44 = r43.ᛶᛴᛵᲁ;
                if (r42.ᛴᛱᛲᛵ) {
                    return;
                }
                boolean zContains = set.contains(r44.ᛶᛴᛵᲁ);
                String str17 = r44.ᛶᛴᛵᲁ;
                if (zContains) {
                    set.remove(str17);
                } else {
                    set.add(str17);
                }
                ᛷᛸᛵᛴ r45 = ᛷᛸᛵᛴ.ᛶᛴᛵᲁ;
                String str18 = ᲈᛴᛱᛵ.ᛲᛲᛱᲀ(set, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-97320208699392L), null, null, null, 62);
                r45.getClass();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-17115989413888L);
                ᛷᛸᛵᛴ.ᛲᲁᲈᛵ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[226], str18);
                ViewParent parent = r43.ᲈᛵᲇᛶ.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    TransitionManager.beginDelayedTransition(viewGroup, new AutoTransition().setDuration(200L));
                }
                ᛱᛶᲀᲁ.ᲇᲀᛴᛸ(set, r43);
                return;
            case 21:
                ᲁᲁᲁᛷ r46 = (ᲁᲁᲁᛷ) this.ᲁᲈᲁᛶ;
                AlertDialog alertDialog6 = (AlertDialog) this.ᛸᛳᛱᛷ;
                Context context9 = (Context) this.ᛲᛲᛸᲈ;
                String str19 = ᲁᛲᲀᛸ.ᲇᛸᛵᛶ((EditText) r46.ᲀᛵᛵᲁ);
                if (str19.length() == 0) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(((RadioButton) r46.ᲁᲈᛳᛸ).isChecked() ? -372765051326464L : -372795116097536L));
                    return;
                }
                if (((RadioButton) r46.ᛶᛲᲁᲀ).isChecked()) {
                    alertDialog6.dismiss();
                    ᛶᲀᲇᛶ.ᛵᲇᛴᲇ(context9, str19, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-432469391708160L));
                    return;
                }
                ᛶᛸᛵᛶ.ᛵᛸᛵᛴ(r46, true);
                ᲈᛶᛱᲈ r47 = ᲈᛶᛱᲈ.ᛶᛴᛵᲁ;
                ᛳᲈᲁᛲ r48 = new ᛳᲈᲁᛲ((Object) alertDialog6, context9, (Object) r46, (byte) 11);
                r47.getClass();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-719218588258304L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-719257242963968L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-719295897669632L);
                String string9 = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str19).toString();
                for (Object obj6 : ᛸᲁᛴᛵ.ᲈᛴᛱᲇ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-719321667473408L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-719343142309888L))) {
                    if (ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(string9, (String) obj6, false)) {
                        obj3 = obj6;
                        str = (String) obj3;
                        if (str != null) {
                            string9 = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(ᛷᛶᲈᛳ.ᲇᛴᲈᲈ(string9, str)).toString();
                        }
                        string2 = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(ᛷᛶᲈᛳ.ᲇᛴᲈᲈ(string9, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-719364617146368L))).toString();
                        if (string2.length() == 0) {
                            r48.ᲁᲈᲁᛶ(ᲇᛲᲇᛴ.ᛶᛴᛵᲁ);
                            return;
                        } else {
                            ᲈᛶᛱᲈ.ᲇᛲᛲᛳ.execute(new ᲈᲈᲁᲀ(r48, string2, (byte) 22));
                            return;
                        }
                    }
                }
                str = (String) obj3;
                if (str != null) {
                    string9 = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(ᛷᛶᲈᛳ.ᲇᛴᲈᲈ(string9, str)).toString();
                }
                string2 = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(ᛷᛶᲈᛳ.ᲇᛴᲈᲈ(string9, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-719364617146368L))).toString();
                if (string2.length() == 0) {
                    r48.ᲁᲈᲁᛶ(ᲇᛲᲇᛴ.ᛶᛴᛵᲁ);
                    return;
                } else {
                    ᲈᛶᛱᲈ.ᲇᛲᛲᛳ.execute(new ᲈᲈᲁᲀ(r48, string2, (byte) 22));
                    return;
                }
            case 22:
                ᲀᛶᲀᛶ r49 = (ᲀᛶᲀᛶ) this.ᲁᲈᲁᛶ;
                Object obj7 = this.ᛸᛳᛱᛷ;
                Context context10 = (Context) this.ᛲᛲᛸᲈ;
                int i8 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                ᛱᛱᛷᛲ r50 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(r49.ᛶᛴᛵᲁ).ᛳᲈᲁᛲ();
                r50.ᛱᛸᛷᛸ = new ᛴᲈᛶᛱ((byte) 29);
                r50.ᛴᛱᛲᛵ();
                ᛴᛳᲁᛳ r51 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r50.ᛶᛴᛵᲁ());
                PopupWindow popupWindow = r51 != null ? (PopupWindow) r51.ᲁᛱᲀᲈ(new Object[0]) : null;
                ᲈᛳᛳᛲ r52 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj7).ᛵᲇᛴᲇ();
                r52.ᲁᲈᲁᛶ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1155681754812416L);
                ᲀᛱᲀᲈ r53 = (ᲀᛱᲀᲈ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r52.ᛶᛴᛵᲁ());
                Object obj8 = r53 != null ? r53.ᛶᲈᛸ() : null;
                String str20 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1155879323308032L);
                Object[] objArr = new Object[0];
                if (obj8 != null) {
                    try {
                        ᛷᛲᛴᛵ r54 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj8);
                        ((ᛷᛵᲁᛶ) r54.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                        ᛱᛱᛷᛲ r55 = r54.ᛳᲈᲁᛲ();
                        r55.ᛸᛲᛵᲁ();
                        r55.ᲈᛵᲇᛶ = str20;
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                        ᛴᛳᲁᛳ r56 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r55.ᛶᛴᛵᲁ());
                        if (r56 != null) {
                            obj2 = r56.ᛶᲈᛸ(Arrays.copyOf(objArr, 0));
                        } else {
                            obj2 = null;
                        }
                        if (!(obj2 instanceof Emoji)) {
                            obj2 = null;
                        }
                        emoji = (Emoji) obj2;
                    } catch (Exception e) {
                        String str21 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1155943747817472L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str21, e);
                        emoji = null;
                    }
                    break;
                } else {
                    obj2 = null;
                    if (!(obj2 instanceof Emoji)) {
                        obj2 = null;
                    }
                    emoji = (Emoji) obj2;
                    break;
                }
                if (emoji != null) {
                    if (popupWindow != null) {
                        popupWindow.dismiss();
                    }
                    String str22 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1156016762261504L) + emoji;
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                    if (str22.length() != 0) {
                        int length = str22.length();
                        while (i < length) {
                            int i9 = i + 2000;
                            if (i9 > length) {
                                i9 = length;
                            }
                            String strSubstring = str22.substring(i, i9);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                            i = i9;
                        }
                    }
                    ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᲁᲇᲇᛵ.ᲈᛵᲇᛶ(), new ᛶᛴᛷᲀ(emoji, context10, next, b));
                    return;
                }
                return;
            case 23:
                ᛷᛷᛳᛸ r57 = (ᛷᛷᛳᛸ) this.ᛲᛲᛸᲈ;
                ᲀᛸᛶᛱ r58 = (ᲀᛸᛶᛱ) this.ᲁᲈᲁᛶ;
                ᛷᛷᛳᛸ r59 = (ᛷᛷᛳᛸ) this.ᛸᛳᛱᛷ;
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                b2 = ᛷᛸᛵᛴ.ᛶᛶᛴᛶ() != 5 ? (byte) 0 : (byte) 1;
                if (b2 != 0) {
                    ᛷᛸᛵᛴ.ᲁᛱᲀᲈ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[32], 0);
                    if (r57.ᛴᛱᛲᛵ == 5) {
                        r57.ᛴᛱᛲᛵ = 0;
                        ᛲᲈᲈᛱ.ᲇᛸᛵᛶ(r58, r57);
                    }
                }
                ᛲᛱᲈᲁ r60 = ᛲᛱᲈᲁ.ᛶᛴᛵᲁ;
                synchronized (ᛲᛱᲈᲁ.ᲈᛵᲇᛶ) {
                    ᛲᛱᲈᲁ.ᲇᛲᛲᛳ++;
                    z = ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(ᛷᛸᛵᛴ.ᛲᛱᛴᛸ());
                    ᛷᛸᛵᛴ.ᲁᛲᲈᛶ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-650323017863168L));
                    String string10 = UUID.randomUUID().toString();
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-650920018317312L);
                    ᛷᛸᛵᛴ.ᛶᲈᛴ(string10);
                    ᛲᛱᲈᲁ.ᛸᛲᛵᲁ = null;
                    ᛲᛱᲈᲁ.ᲇᛸᛵᛶ = null;
                }
                if (z) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-397156170600448L));
                } else {
                    ᛲᛱᲈᲁ.ᛴᛱᛲᛵ();
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-397108925960192L));
                }
                if (b2 != 0) {
                    ᲁᛷᛸᲀ.ᛸᲀᲇᛲ();
                }
                ᛲᲈᲈᛱ.ᛸᛲᛵᲁ(r58, r59);
                return;
            case 24:
                ᛷᛷᛳᛸ r61 = (ᛷᛷᛳᛸ) this.ᛲᛲᛸᲈ;
                TextView textView15 = (TextView) this.ᲁᲈᲁᛶ;
                ᛶᲈᲇᛸ r62 = (ᛶᲈᲇᛸ) this.ᛸᛳᛱᛷ;
                int i10 = (r61.ᛴᛱᛲᛵ + 1) % 3;
                r61.ᛴᛱᛲᛵ = i10;
                textView15.setText(i10 != 1 ? i10 != 2 ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1176675554955264L) : ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1176662670053376L) : ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1176641195216896L));
                r62.ᲈᛵᲇᛶ();
                return;
            default:
                ᛱᛱᛴᲇ r63 = (ᛱᛱᛴᲇ) this.ᲁᲈᲁᛶ;
                Context context11 = (Context) this.ᛲᛲᛸᲈ;
                ᛱᛷᲇᛸ r64 = (ᛱᛷᲇᛸ) this.ᛸᛳᛱᛷ;
                String str23 = ᲁᛲᲀᛸ.ᲇᛸᛵᛶ(r63.ᲀᛵᛵᲁ);
                String str24 = ᲁᛲᲀᛸ.ᲇᛸᛵᛶ(r63.ᲁᲈᛳᛸ);
                String str25 = ᲁᛲᲀᛸ.ᲇᛸᛵᛶ(r63.ᛲᛲᛸᲈ);
                if (str23.length() == 0 || str24.length() == 0 || str25.length() == 0) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-345230015991808L));
                    return;
                }
                ᛸᛶᛴᛶ.ᛶᛴᛵᲁ.getClass();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-704027288932352L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-704061648670720L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-704104598343680L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-704143253049344L);
                SharedPreferences.Editor editorEdit = ᛸᛶᛴᛶ.ᲈᛵᲇᛶ(context11).edit();
                editorEdit.putString(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-704181907755008L), str23);
                editorEdit.putString(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-704229152395264L), str24);
                editorEdit.putString(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-704267807100928L), str25);
                editorEdit.apply();
                editorEdit.commit();
                ᲈᛶᲇᛷ.ᛶᛴᛵᲁ().putString(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-704306461806592L), str23);
                ᲈᛶᲇᛷ.ᛶᛴᛵᲁ().putString(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-704353706446848L), str24);
                ᲈᛶᲇᛷ.ᛶᛴᛵᲁ().putString(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-704392361152512L), str25);
                ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-345264375730176L));
                r64.ᛶᛵ();
                return;
        }
    }

    public /* synthetic */ ᲈᛶᛱᛳ(Object obj, Context context, Object obj2, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᲁᲈᲁᛶ = obj;
        this.ᛲᛲᛸᲈ = context;
        this.ᛸᛳᛱᛷ = obj2;
    }

    public /* synthetic */ ᲈᛶᛱᛳ(Object obj, Object obj2, Context context, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᲁᲈᲁᛶ = obj;
        this.ᛸᛳᛱᛷ = obj2;
        this.ᛲᛲᛸᲈ = context;
    }

    public /* synthetic */ ᲈᛶᛱᛳ(Object obj, Object obj2, Object obj3, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
        this.ᲁᲈᲁᛶ = obj2;
        this.ᛸᛳᛱᛷ = obj3;
    }
}
