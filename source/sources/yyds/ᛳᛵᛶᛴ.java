package yyds;

import android.R;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.media.MediaPlayer;
import android.net.Uri;
import android.text.Editable;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import java.io.File;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᛳᛵᛶᛴ implements View.OnClickListener {
    public final /* synthetic */ ᲁᛸᛲᛶ ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛳᛵᛶᛴ(ᲁᛸᛲᛶ r1, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = r1;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String string;
        Editable text;
        String string2;
        byte b = this.ᛴᛱᛲᛵ;
        byte b2 = 2;
        byte b3 = 3;
        int i = 0;
        ᛲᛲᛷ r4 = null;
        byte b4 = 1;
        ᲁᛸᛲᛶ r6 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛴᲁᲀᛱ r0 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
                Context context = r6.ᛶᛴᛵᲁ;
                r0.getClass();
                ᛴᲁᲀᛱ.ᲇᛲᛲᛳ(context);
                View viewInflate = ᛱᲇᲀᲈ.ᛶᛴᛵᲁ(context).inflate(1712062536, (ViewGroup) null);
                EditText editText = (EditText) viewInflate.findViewById(1711866386);
                TextView textView = (TextView) viewInflate.findViewById(1711866093);
                TextView textView2 = (TextView) viewInflate.findViewById(1711866140);
                String str = r6.ᛶᛵ;
                if (str == null) {
                    str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-104467034279936L);
                }
                editText.setText(str);
                AlertDialog alertDialogCreate = new AlertDialog.Builder(context, 1712259276).setView(viewInflate).setCancelable(true).create();
                Window window = alertDialogCreate.getWindow();
                if (window != null) {
                    window.setBackgroundDrawableResource(R.color.transparent);
                }
                textView.setOnClickListener(new ᲈᲁᲀᛶ(alertDialogCreate, b2));
                textView2.setOnClickListener(new ᲈᛶᛱᛳ(editText, r6, alertDialogCreate, b3));
                alertDialogCreate.show();
                Window window2 = alertDialogCreate.getWindow();
                if (window2 != null) {
                    window2.setBackgroundDrawableResource(R.color.transparent);
                    WindowManager.LayoutParams attributes = window2.getAttributes();
                    attributes.width = ᛴᛵᛲᲈ.ᲀᛵᛵᲁ(300);
                    attributes.height = -2;
                    attributes.gravity = 17;
                    window2.setAttributes(attributes);
                    window2.setSoftInputMode(16);
                }
                break;
            case 1:
                r6.ᲇᲈᛱᛵ(ᛶᛱᛷᛱ.ᛴᛱᛲᛵ);
                break;
            case 2:
                r6.ᲇᲈᛱᛵ(ᛶᛱᛷᛱ.ᛲᛲᛸᲈ);
                break;
            case 3:
                String str2 = r6.ᛶᛵ;
                if (str2 != null) {
                    r6.ᛷᲈᛸᲀ(str2);
                }
                break;
            case 4:
                String str3 = r6.ᛶᛵ;
                if (str3 != null) {
                    String str4 = ᲁᛸᛵᛴ.ᲇᛸᛵᛶ(-108981044908032L, str3, -940667102040064L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                    if (str4.length() != 0) {
                        int length = str4.length();
                        while (i < length) {
                            int i2 = i + 2000;
                            if (i2 > length) {
                                i2 = length;
                            }
                            String strSubstring = str4.substring(i, i2);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                            i = i2;
                        }
                    }
                    r6.ᛷᲈᛸᲀ(str3);
                }
                break;
            case 5:
                r6.ᛴᛸᲁᛷ = !r6.ᛴᛸᲁᛷ;
                String strConcat = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-109011109679104L).concat(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(r6.ᛴᛸᲁᛷ ? -109041174450176L : -109054059352064L));
                if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(-940667102040064L, strConcat, -940568317792256L) != 0) {
                    int length2 = strConcat.length();
                    while (i < length2) {
                        int i3 = i + 2000;
                        if (i3 > length2) {
                            i3 = length2;
                        }
                        String strSubstring2 = strConcat.substring(i, i3);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring2);
                        i = i3;
                    }
                }
                r6.ᲁᛵᲀᛵ();
                if (!r6.ᲁᛳᛵᲀ.isEmpty()) {
                    List list = r6.ᲁᛳᛵᲀ;
                    final ᲁᛶᛳᲈ r1 = new ᲁᛶᛳᲈ((byte) 14);
                    final ᲁᛶᛳᲈ r2 = r6.ᛴᛸᲁᛷ ? new ᲁᛶᛳᲈ((byte) 16) : new ᲁᛶᛳᲈ((byte) 15);
                    r6.ᲁᛳᛵᲀ = ᲈᛴᛱᛵ.ᛲᛶᲀᲀ(list, new Comparator() { // from class: yyds.ᛴᛳᛶᲈ
                        @Override // java.util.Comparator
                        public final int compare(Object obj, Object obj2) {
                            int iCompare = r1.compare(obj, obj2);
                            return iCompare != 0 ? iCompare : r2.compare(obj, obj2);
                        }
                    });
                    EditText editText2 = r6.ᛷᲈᛸᲀ;
                    if (editText2 == null || (text = editText2.getText()) == null || (string2 = text.toString()) == null || (string = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(string2).toString()) == null) {
                        string = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-106739071979520L);
                    }
                    r6.ᲇᛲᛲᛳ(string);
                }
                break;
            case 6:
                ᛴᲁᲀᛱ r3 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
                ᲁᛸᛲᛶ r5 = this.ᛲᛲᛸᲈ;
                Context context2 = r5.ᛶᛴᛵᲁ;
                r3.getClass();
                ᛴᲁᲀᛱ.ᲇᛲᛲᛳ(context2);
                View viewInflate2 = ᛱᲇᲀᲈ.ᛶᛴᛵᲁ(context2).inflate(1712062525, (ViewGroup) null);
                EditText editText3 = (EditText) viewInflate2.findViewById(1711866380);
                TextView textView3 = (TextView) viewInflate2.findViewById(1711866093);
                TextView textView4 = (TextView) viewInflate2.findViewById(1711866140);
                TextView textView5 = (TextView) viewInflate2.findViewById(1711866118);
                RadioGroup radioGroup = (RadioGroup) viewInflate2.findViewById(1711866865);
                RadioButton radioButton = (RadioButton) viewInflate2.findViewById(1711866848);
                RadioButton radioButton2 = (RadioButton) viewInflate2.findViewById(1711866849);
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                editText3.setText((String) ᛷᛸᛵᛴ.ᛲᛸᛱᲇ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[217]));
                int i4 = ᛷᛸᛵᛴ.ᛵᛸᲈᲀ();
                if (i4 == 1) {
                    radioButton.setChecked(true);
                } else if (i4 == 2) {
                    radioButton2.setChecked(true);
                }
                AlertDialog alertDialogCreate2 = new AlertDialog.Builder(context2, 1712259276).setView(viewInflate2).setCancelable(true).create();
                Window window3 = alertDialogCreate2.getWindow();
                if (window3 != null) {
                    window3.setBackgroundDrawableResource(R.color.transparent);
                }
                textView3.setOnClickListener(new ᲈᲁᲀᛶ(alertDialogCreate2, b4));
                textView4.setOnClickListener(new ᛲᲈᲁᛷ((Object) editText3, (Object) radioGroup, (Object) alertDialogCreate2, (Object) r5, (byte) 1));
                textView5.setOnClickListener(new ᛳᛵᛶᛴ(r5, (byte) 12));
                alertDialogCreate2.show();
                Window window4 = alertDialogCreate2.getWindow();
                if (window4 != null) {
                    window4.setBackgroundDrawableResource(R.color.transparent);
                    WindowManager.LayoutParams attributes2 = window4.getAttributes();
                    attributes2.width = ᛴᛵᛲᲈ.ᲀᛵᛵᲁ(300);
                    attributes2.height = -2;
                    attributes2.gravity = 17;
                    window4.setAttributes(attributes2);
                    window4.setSoftInputMode(16);
                }
                break;
            case 7:
                Context context3 = r6.ᛶᛴᛵᲁ;
                ᛳᛳᲁᛸ r7 = new ᛳᛳᲁᛸ(r6, (byte) 0);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-136838202789888L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-136872562528256L);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲇᛲᛲᛳ(context3);
                View viewInflate3 = ᛱᲇᲀᲈ.ᛶᛴᛵᲁ(context3).inflate(1712062561, (ViewGroup) null);
                ᛶᲇᛸᛵ r18 = (ᛶᲇᛸᛵ) viewInflate3.findViewById(1711866883);
                LinearLayout linearLayout = (LinearLayout) viewInflate3.findViewById(1711866634);
                ImageView imageView = (ImageView) viewInflate3.findViewById(1711866568);
                TextView textView6 = (TextView) viewInflate3.findViewById(1711867228);
                AlertDialog alertDialogCreate3 = new AlertDialog.Builder(context3, 1712259276).setView(viewInflate3).setCancelable(true).create();
                Window window5 = alertDialogCreate3.getWindow();
                if (window5 != null) {
                    window5.setBackgroundDrawableResource(R.color.transparent);
                }
                ᲁᛳᲇ r15 = new ᲁᛳᲇ(context3, alertDialogCreate3, r18, linearLayout, imageView, textView6);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-350757638901760L);
                r15.ᛸᛳᛱᛷ = r7;
                alertDialogCreate3.setOnDismissListener(new ᲁᲈᛶᛸ(r15, (byte) 4));
                alertDialogCreate3.show();
                Window window6 = alertDialogCreate3.getWindow();
                if (window6 != null) {
                    window6.setBackgroundDrawableResource(R.color.transparent);
                    WindowManager.LayoutParams attributes3 = window6.getAttributes();
                    attributes3.width = ᛴᛵᛲᲈ.ᲀᛵᛵᲁ(340);
                    attributes3.height = -2;
                    attributes3.gravity = 17;
                    window6.setAttributes(attributes3);
                }
                break;
            case 8:
                ᲁᛸᛲᛶ r8 = this.ᛲᛲᛸᲈ;
                if (!r8.ᛳᛱᲈᛳ && !r8.ᛷᲀᛸᛶ) {
                    ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                    ᲈᲀᲈᲀ r9 = ᛷᛸᛵᛴ.ᛲᛸᛱᲇ;
                    ᛳᛲᲇᲇ[] r10 = ᛷᛸᛵᛴ.ᲈᛵᲇᛶ;
                    String string3 = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ((String) r9.ᛶᛴᛵᲁ(r10[217])).toString();
                    String str5 = ᲁᛲᲀᛸ.ᲇᛸᛵᛶ(r8.ᲁᛵᲀᛵ);
                    if (string3.length() == 0) {
                        ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-105304552902656L));
                    } else if (str5.length() != 0) {
                        Object selectedItem = r8.ᛸᛳᛶᲁ.getSelectedItem();
                        ᲇᲈᛳᛲ r11 = selectedItem instanceof ᲇᲈᛳᛲ ? (ᲇᲈᛳᛲ) selectedItem : null;
                        if (r11 != null) {
                            String str6 = r11.ᛶᛴᛵᲁ;
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-17012910198784L);
                            ᛷᛸᛵᛴ.ᛸᛴᲈᛶ.ᲇᛲᛲᛳ(r10[218], str6);
                            ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, r8.ᛵᛸᛵᛴ, new ᛲᛱᲁᲈ(r8, str5, r11, string3, (ᛲᛲᛷ) null));
                        } else {
                            ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-105390452248576L));
                        }
                    } else {
                        ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-105347502575616L));
                    }
                    break;
                }
                break;
            case 9:
                ImageView imageView2 = r6.ᛶᛱᛳᛸ;
                MediaPlayer mediaPlayer = r6.ᛱᛸᛷᛸ;
                if (mediaPlayer != null) {
                    try {
                        if (!r6.ᛲᲁᛷᛶ) {
                            ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-106494258843648L));
                        } else if (r6.ᛷᲇᛲᛷ) {
                            mediaPlayer.pause();
                            imageView2.setImageResource(1711800700);
                            r6.ᛷᲇᛲᛷ = false;
                            r6.ᛲᛴᲁᛷ();
                        } else {
                            ᛵᛸᛶᛳ.ᛶᛴᛵᲁ.getClass();
                            ᛵᛸᛶᛳ.ᛸᛴᲈᛳ();
                            mediaPlayer.start();
                            imageView2.setImageResource(1711800699);
                            r6.ᛷᲇᛲᛷ = true;
                            r6.ᛲᛴᲁᛷ();
                            r6.ᲇᛳᛸᛱ = ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, r6.ᛵᛸᛵᛴ, new ᲈᛲᛷᛵ(r6, r4, b4));
                        }
                    } catch (Exception e) {
                        String str7 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-106524323614720L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940924800077824L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940959159816192L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str7, e);
                        ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-106545798451200L) + e.getMessage());
                        return;
                    }
                }
                break;
            case 10:
                r6.ᲁᛱᲇᛳ();
                r6.ᛲᛴᲁᛷ();
                r6.ᲈᛴᛱᲇ.setVisibility(8);
                r6.ᛵᲇᛴᲇ.setVisibility(0);
                r6.ᛶᛷᛷᛶ = null;
                r6.ᲀᛱᛶ = null;
                r6.ᛸᛳᛶᲁ();
                break;
            case 11:
                EditText editText4 = r6.ᛷᲈᛸᲀ;
                if (editText4 != null) {
                    editText4.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-108976749940736L));
                }
                if (editText4 != null) {
                    editText4.clearFocus();
                }
                break;
            case 12:
                try {
                    Intent intent = new Intent(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-108040447070208L));
                    Uri uri = Uri.parse(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-108156411187200L));
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-108229425631232L);
                    intent.setData(uri);
                    intent.addFlags(268435456);
                    r6.ᛶᛴᛵᲁ.startActivity(intent);
                } catch (Exception e2) {
                    String str8 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-108276670271488L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940924800077824L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940959159816192L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str8, e2);
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-108311030009856L) + e2.getMessage());
                    return;
                }
                break;
            case 13:
                Dialog dialog = r6.ᲈᛵᲇᛶ;
                if (!dialog.isShowing()) {
                    r6.ᲁᲈᲁᛶ();
                } else {
                    dialog.dismiss();
                }
                break;
            case 14:
                Dialog dialog2 = r6.ᲈᛵᲇᛶ;
                if (!dialog2.isShowing()) {
                    r6.ᲁᲈᲁᛶ();
                } else {
                    dialog2.dismiss();
                }
                break;
            default:
                ᲁᛸᛲᛶ r12 = this.ᛲᛲᛸᲈ;
                ᛶᛱᛷᛱ r13 = r12.ᛶᛱᛸᛲ;
                ᛲᲁᲇᛱ r14 = r12.ᛵᛸᛵᛴ;
                int iOrdinal = r13.ordinal();
                if (iOrdinal == 0) {
                    if (!r12.ᛷᲀᛸᛶ) {
                        ᲈᛱᲇᛲ r16 = r12.ᛶᲈᛸ;
                        File file = r16 != null ? r16.ᛷᲈᛸᲀ : null;
                        if (file != null && file.exists() && file.isFile()) {
                            long j = r12.ᛶᛲᲈᲈ + 1;
                            r12.ᛶᛲᲈᲈ = j;
                            ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, r14, new ᛵᛲᛷᛴ(r12, j, file, null, (byte) 1));
                        } else {
                            ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-107168568709120L));
                            r12.ᛸᛳᛶᲁ();
                        }
                    }
                } else if (iOrdinal != 1) {
                    ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                } else if (!r12.ᛷᲀᛸᛶ) {
                    File file2 = r12.ᛶᛷᛷᛶ;
                    if (file2 != null && file2.exists()) {
                        long j2 = r12.ᛶᛲᲈᲈ + 1;
                        r12.ᛶᛲᲈᲈ = j2;
                        ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, r14, new ᛵᛲᛷᛴ(r12, j2, file2, null, (byte) 0));
                    } else {
                        ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-107228698251264L));
                    }
                }
                break;
        }
    }
}
