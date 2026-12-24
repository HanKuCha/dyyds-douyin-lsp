package yyds;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Switch;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲈᲀᛸᛱ extends ᲈᲇᛱᲀ {
    public final /* synthetic */ ᛷᛷᛳᛸ ᛶᛲᲁᲀ;
    public final /* synthetic */ AtomicBoolean ᛷᲈᛸᲀ;
    public final /* synthetic */ ᲀᛸᛶᛱ ᲀᛵᛵᲁ;
    public final /* synthetic */ ᛷᛷᛳᛸ ᲁᛱᲇᛳ;
    public final /* synthetic */ ᲀᛶᛱᲀ ᲁᲈᛳᛸ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᲈᲀᛸᛱ(ᲀᛸᛶᛱ r1, AtomicBoolean atomicBoolean, ᲀᛶᛱᲀ r3, ᛷᛷᛳᛸ r4, ᛷᛷᛳᛸ r5) {
        super(r1);
        this.ᲀᛵᛵᲁ = r1;
        this.ᛷᲈᛸᲀ = atomicBoolean;
        this.ᲁᲈᛳᛸ = r3;
        this.ᛶᛲᲁᲀ = r4;
        this.ᲁᛱᲇᛳ = r5;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003a  */
    public static final void ᛷᲈᛸᲀ(Context context, View view, String str) {
        Object objValueOf;
        int iIntValue;
        if (!Pattern.compile(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-396460385898496L)).matcher(str).matches()) {
            str = null;
        }
        if (str != null) {
            try {
                objValueOf = Integer.valueOf(Color.parseColor(str));
            } catch (Throwable th) {
                objValueOf = new ᛴᲇᛴᛶ(th);
            }
            Integer num = (Integer) (objValueOf instanceof ᛴᲇᛴᛶ ? null : objValueOf);
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
        } else {
            iIntValue = 0;
        }
        float f = view.getResources().getDisplayMetrics().density;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(6.0f * f);
        gradientDrawable.setColor(iIntValue);
        int i = (int) (f + 0.5f);
        if (i < 1) {
            i = 1;
        }
        gradientDrawable.setStroke(i, context.getColor(1711669436));
        view.setBackground(gradientDrawable);
    }

    public static final void ᲀᛵᛵᲁ(EditText editText, String str) {
        Editable text = editText.getText();
        if (text == null) {
            return;
        }
        int selectionStart = editText.getSelectionStart();
        if (selectionStart < 0) {
            selectionStart = 0;
        }
        int selectionEnd = editText.getSelectionEnd();
        int i = selectionEnd >= 0 ? selectionEnd : 0;
        int iMin = Math.min(selectionStart, i);
        text.replace(iMin, Math.max(selectionStart, i), str);
        editText.setSelection(str.length() + iMin);
    }

    @Override // yyds.ᲈᲇᛱᲀ
    public final void ᛸᛳᛱᛷ(ᛱᛴᲀᲁ r28, View view, ᛷᛵᲇᛴ r30) {
        ᲀᛸᛶᛱ r6 = (ᲀᛸᛶᛱ) r30;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-394076679049216L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-394106743820288L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-394115333754880L);
        View view2 = r6.ᛶᛱᛳᛸ;
        EditText editText = r6.ᛸᛴᲈᛳ;
        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
        ᛴᲁᲀᛱ.ᛵᲇᛴᲇ(view);
        final byte b = 0;
        final byte b2 = 1;
        if (this.ᛷᲈᛸᲀ.compareAndSet(false, true)) {
            ᛲᛱᲈᲁ r0 = ᛲᛱᲈᲁ.ᛶᛴᛵᲁ;
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-650039550021632L);
            ᛲᛱᲈᲁ.ᛴᛱᛲᛵ.add(this.ᲁᲈᛳᛸ);
        }
        Switch r11 = r6.ᛵᛷᛶ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-394149693493248L);
        Switch r1 = r6.ᛸᛳᛱᛷ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-394244182773760L);
        LinearLayout linearLayout = r6.ᛵᲇᛴᲇ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-394338672054272L);
        LinearLayout linearLayout2 = r6.ᛷᲈᛸᲀ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-394433161334784L);
        EditText editText2 = r6.ᲈᛶᛱᛳ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-394549125451776L);
        EditText editText3 = r6.ᲀᛵᛵᲁ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-394630729830400L);
        EditText editText4 = r6.ᲁᛵᲀᛵ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-394733809045504L);
        EditText editText5 = r6.ᛸᛳᛶᲁ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-394806823489536L);
        View view3 = r6.ᲁᲈᲁᛶ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-394884132900864L);
        Switch r15 = r6.ᛵᛸᛵᛴ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-394939967475712L);
        EditText editText6 = r6.ᲁᛱᲀᲈ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-395038751723520L);
        EditText editText7 = r6.ᛷᲀᛴᛱ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-395150420873216L);
        View view4 = r6.ᛵᛱᛲᛴ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-395266384990208L);
        EditText editText8 = r6.ᲀᲈᛳᲁ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-395378054139904L);
        View view5 = r6.ᛶᲈᛸ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-395519788060672L);
        Context context = view.getContext();
        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
        List list = ᛷᛶᲈᛳ.ᛵᛵᛴ((String) ᛷᛸᛵᛴ.ᛷᛵᲈᛱ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[69]), new String[]{ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-395657227014144L)}, 6);
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Integer num = ᲇᛱᛴᛱ.ᲁᛳᛵᲀ(ᛷᛶᲈᛳ.ᛸᛸᛶᲈ((String) it.next()).toString());
            if (num != null) {
                arrayList.add(num);
            }
        }
        Set set = ᲈᛴᛱᛵ.ᛳᛷᲀᛵ(arrayList);
        r11.setChecked(set.contains(0) || set.contains(1));
        r1.setChecked(set.contains(2));
        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
        ᲈᲀᲈᲀ r2 = ᛷᛸᛵᛴ.ᲈᲇᛱᲀ;
        ᛳᛲᲇᲇ[] r5 = ᛷᛸᛵᛴ.ᲈᛵᲇᛶ;
        editText2.setText((String) r2.ᛶᛴᛵᲁ(r5[70]));
        String str = (String) ᛷᛸᛵᛴ.ᲈᛸᲇᛴ.ᛶᛴᛵᲁ(r5[71]);
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str)) {
            str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-395665816948736L);
        }
        editText3.setText(str);
        editText4.setText(String.valueOf(((Number) ᛷᛸᛵᛴ.ᛵᲈᛲᛴ.ᛶᛴᛵᲁ(r5[72])).intValue()));
        ᲈᲀᲈᲀ r3 = ᛷᛸᛵᛴ.ᲈᛲᛵᛶ;
        editText5.setText((String) r3.ᛶᛴᛵᲁ(r5[73]));
        r15.setChecked(((Boolean) ᛷᛸᛵᛴ.ᛳᛷᲀᛵ.ᛶᛴᛵᲁ(r5[75])).booleanValue());
        editText6.setText((String) ᛷᛸᛵᛴ.ᛲᛵᛱᛲ.ᛶᛴᛵᲁ(r5[74]));
        ᲈᲀᲈᲀ r4 = ᛷᛸᛵᛴ.ᲈᛷᛵᛱ;
        editText7.setText((String) r4.ᛶᛴᛵᲁ(r5[76]));
        ᲈᲀᲈᲀ r13 = ᛷᛸᛵᛴ.ᛱᛸᛷᲁ;
        editText8.setText((String) r13.ᛶᛴᛵᲁ(r5[77]));
        ᲈᲀᲈᲀ r7 = ᛷᛸᛵᛴ.ᛷᲀᛴᛱ;
        String str2 = (String) r7.ᛶᛴᛵᲁ(r5[33]);
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str2)) {
            str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-395764601196544L);
        }
        editText.setText(str2);
        ᛷᲈᛸᲀ(context, view3, (String) r3.ᛶᛴᛵᲁ(r5[73]));
        ᛷᲈᛸᲀ(context, view4, (String) r4.ᛶᛴᛵᲁ(r5[76]));
        ᛷᲈᛸᲀ(context, view5, (String) r13.ᛶᛴᛵᲁ(r5[77]));
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-395807550869504L);
        String str3 = (String) r7.ᛶᛴᛵᲁ(r5[33]);
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str3)) {
            str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-395927809953792L);
        }
        ᛷᲈᛸᲀ(context, view2, str3);
        editText5.addTextChangedListener(new ᲁᛵᛵᛶ(view3, this, context));
        editText7.addTextChangedListener(new ᲁᛵᛵᛶ(view4, this, context));
        editText8.addTextChangedListener(new ᲁᛵᛵᛶ(view5, this, context));
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-395970759626752L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-396095313678336L);
        editText.addTextChangedListener(new ᲁᛵᛵᛶ(view2, this, context));
        view3.setOnClickListener(new ᛱᲁᛲᛵ(editText5, -1, context, view3, this));
        view4.setOnClickListener(new ᛱᲁᛲᛵ(editText7, -1, context, view4, this));
        view5.setOnClickListener(new ᛱᲁᛲᛵ(editText8, 872415231, context, view5, this));
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-396215572762624L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-396340126814208L);
        view2.setOnClickListener(new ᛱᲁᛲᛵ(editText, -16777216, context, view2, this));
        final ᲀᛸᛶᛱ r8 = this.ᲀᛵᛵᲁ;
        final ᛷᛷᛳᛸ r9 = this.ᛶᛲᲁᲀ;
        ᛲᲈᲈᛱ.ᲇᛸᛵᛶ(r8, r9);
        final ᛷᛷᛳᛸ r10 = this.ᲁᛱᲇᛳ;
        ᛲᲈᲈᛱ.ᛸᛲᛵᲁ(r8, r10);
        r8.ᲁᛵᛵᛶ.setText((CharSequence) ᛲᲈᲈᛱ.ᲇᛲᛲᛳ.get(r10.ᛴᛱᛲᛵ));
        ᛲᲈᲈᛱ.ᲈᛵᲇᛶ(r8, r10, r8.ᛳᲈᲁᛲ.getDrawable());
        r6.ᛱᛸᛷᛸ.setOnClickListener(new View.OnClickListener() { // from class: yyds.ᲇᛸᲀᛷ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view6) {
                byte b3 = b;
                final ᲀᛸᛶᛱ r12 = r8;
                final ᛷᛷᛳᛸ r14 = r9;
                switch (b3) {
                    case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                        Context context2 = view6.getContext();
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲇᛲᛲᛳ(context2);
                        ᛴᲈᲁᛷ r16 = ᛴᲈᲁᛷ.ᲀᛷᛲᲈ(context2);
                        r16.ᛱᛸᛷᛸ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-396838343020544L);
                        r16.ᛸᲀᲇᛲ();
                        r16.ᲇᛵᲀᛷ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-396872702758912L);
                        r16.ᛸᲀᲇᛲ();
                        r16.ᛳᛵᲀᛶ(ᛲᲈᲈᛱ.ᲈᛵᲇᛶ);
                        r16.ᛲᛸᛱᛷ();
                        r16.ᛳᛶᲇᛵ(r14.ᛴᛱᛲᛵ);
                        final byte b4 = 1;
                        r16.ᛸᲁᲈᲀ = new ᛶᛱᛷᛲ() { // from class: yyds.ᛶᛷᲈᛲ
                            @Override // yyds.ᛶᛱᛷᛲ
                            public final void ᲈᛵᲇᛶ(int i, Object obj) {
                                byte b5 = b4;
                                ᲀᛸᛶᛱ r17 = r12;
                                ᛷᛷᛳᛸ r18 = r14;
                                switch (b5) {
                                    case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                                        ᛲᲈᲈᛱ r19 = ᛲᲈᲈᛱ.ᛶᛴᛵᲁ;
                                        List list2 = ᛲᲈᲈᛱ.ᲇᛲᛲᛳ;
                                        int i2 = ᛲᛸᛸᛲ.ᛸᛲᛵᲁ(i, 0, ᛸᲁᛴᛵ.ᛵᛷᛶ(list2));
                                        r18.ᛴᛱᛲᛵ = i2;
                                        r17.ᲁᛵᛵᛶ.setText((CharSequence) list2.get(i2));
                                        ᛲᲈᲈᛱ.ᲈᛵᲇᛶ(r17, r18, r17.ᛳᲈᲁᛲ.getDrawable());
                                        break;
                                    default:
                                        ᛲᲈᲈᛱ r20 = ᛲᲈᲈᛱ.ᛶᛴᛵᲁ;
                                        Integer numValueOf = Integer.valueOf(i);
                                        if (i < 0 || i >= 6) {
                                            numValueOf = null;
                                        }
                                        r18.ᛴᛱᛲᛵ = numValueOf != null ? numValueOf.intValue() : 0;
                                        ᛲᲈᲈᛱ.ᲇᛸᛵᛶ(r17, r18);
                                        break;
                                }
                            }
                        };
                        r16.ᲀᲈᛳᲁ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-396954307137536L);
                        r16.ᛸᲀᲇᛲ();
                        r16.ᛷᲀᛸᛶ(context2);
                        break;
                    default:
                        Context context3 = view6.getContext();
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲇᛲᛲᛳ(context3);
                        ᛴᲈᲁᛷ r17 = ᛴᲈᲁᛷ.ᲀᛷᛲᲈ(context3);
                        r17.ᛱᛸᛷᛸ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-396967192039424L);
                        r17.ᛸᲀᲇᛲ();
                        r17.ᲇᛵᲀᛷ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-397010141712384L);
                        r17.ᛸᲀᲇᛲ();
                        r17.ᛳᛵᲀᛶ(ᛲᲈᲈᛱ.ᲇᛲᛲᛳ);
                        r17.ᛲᛸᛱᛷ();
                        r17.ᛳᛶᲇᛵ(r14.ᛴᛱᛲᛵ);
                        final byte b5 = 0;
                        r17.ᛸᲁᲈᲀ = new ᛶᛱᛷᛲ() { // from class: yyds.ᛶᛷᲈᛲ
                            @Override // yyds.ᛶᛱᛷᛲ
                            public final void ᲈᛵᲇᛶ(int i, Object obj) {
                                byte b6 = b5;
                                ᲀᛸᛶᛱ r18 = r12;
                                ᛷᛷᛳᛸ r19 = r14;
                                switch (b6) {
                                    case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                                        ᛲᲈᲈᛱ r110 = ᛲᲈᲈᛱ.ᛶᛴᛵᲁ;
                                        List list2 = ᛲᲈᲈᛱ.ᲇᛲᛲᛳ;
                                        int i2 = ᛲᛸᛸᛲ.ᛸᛲᛵᲁ(i, 0, ᛸᲁᛴᛵ.ᛵᛷᛶ(list2));
                                        r19.ᛴᛱᛲᛵ = i2;
                                        r18.ᲁᛵᛵᛶ.setText((CharSequence) list2.get(i2));
                                        ᛲᲈᲈᛱ.ᲈᛵᲇᛶ(r18, r19, r18.ᛳᲈᲁᛲ.getDrawable());
                                        break;
                                    default:
                                        ᛲᲈᲈᛱ r20 = ᛲᲈᲈᛱ.ᛶᛴᛵᲁ;
                                        Integer numValueOf = Integer.valueOf(i);
                                        if (i < 0 || i >= 6) {
                                            numValueOf = null;
                                        }
                                        r19.ᛴᛱᛲᛵ = numValueOf != null ? numValueOf.intValue() : 0;
                                        ᛲᲈᲈᛱ.ᲇᛸᛵᛶ(r18, r19);
                                        break;
                                }
                            }
                        };
                        r17.ᲀᲈᛳᲁ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-397096041058304L);
                        r17.ᛸᲀᲇᛲ();
                        r17.ᛷᲀᛸᛶ(context3);
                        break;
                }
            }
        });
        r6.ᛲᲀᛳᛶ.setOnClickListener(new View.OnClickListener() { // from class: yyds.ᲇᛸᲀᛷ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view6) {
                byte b3 = b2;
                final ᲀᛸᛶᛱ r12 = r8;
                final ᛷᛷᛳᛸ r14 = r10;
                switch (b3) {
                    case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                        Context context2 = view6.getContext();
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲇᛲᛲᛳ(context2);
                        ᛴᲈᲁᛷ r16 = ᛴᲈᲁᛷ.ᲀᛷᛲᲈ(context2);
                        r16.ᛱᛸᛷᛸ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-396838343020544L);
                        r16.ᛸᲀᲇᛲ();
                        r16.ᲇᛵᲀᛷ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-396872702758912L);
                        r16.ᛸᲀᲇᛲ();
                        r16.ᛳᛵᲀᛶ(ᛲᲈᲈᛱ.ᲈᛵᲇᛶ);
                        r16.ᛲᛸᛱᛷ();
                        r16.ᛳᛶᲇᛵ(r14.ᛴᛱᛲᛵ);
                        final byte b4 = 1;
                        r16.ᛸᲁᲈᲀ = new ᛶᛱᛷᛲ() { // from class: yyds.ᛶᛷᲈᛲ
                            @Override // yyds.ᛶᛱᛷᛲ
                            public final void ᲈᛵᲇᛶ(int i, Object obj) {
                                byte b6 = b4;
                                ᲀᛸᛶᛱ r18 = r12;
                                ᛷᛷᛳᛸ r19 = r14;
                                switch (b6) {
                                    case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                                        ᛲᲈᲈᛱ r110 = ᛲᲈᲈᛱ.ᛶᛴᛵᲁ;
                                        List list2 = ᛲᲈᲈᛱ.ᲇᛲᛲᛳ;
                                        int i2 = ᛲᛸᛸᛲ.ᛸᛲᛵᲁ(i, 0, ᛸᲁᛴᛵ.ᛵᛷᛶ(list2));
                                        r19.ᛴᛱᛲᛵ = i2;
                                        r18.ᲁᛵᛵᛶ.setText((CharSequence) list2.get(i2));
                                        ᛲᲈᲈᛱ.ᲈᛵᲇᛶ(r18, r19, r18.ᛳᲈᲁᛲ.getDrawable());
                                        break;
                                    default:
                                        ᛲᲈᲈᛱ r20 = ᛲᲈᲈᛱ.ᛶᛴᛵᲁ;
                                        Integer numValueOf = Integer.valueOf(i);
                                        if (i < 0 || i >= 6) {
                                            numValueOf = null;
                                        }
                                        r19.ᛴᛱᛲᛵ = numValueOf != null ? numValueOf.intValue() : 0;
                                        ᛲᲈᲈᛱ.ᲇᛸᛵᛶ(r18, r19);
                                        break;
                                }
                            }
                        };
                        r16.ᲀᲈᛳᲁ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-396954307137536L);
                        r16.ᛸᲀᲇᛲ();
                        r16.ᛷᲀᛸᛶ(context2);
                        break;
                    default:
                        Context context3 = view6.getContext();
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲇᛲᛲᛳ(context3);
                        ᛴᲈᲁᛷ r17 = ᛴᲈᲁᛷ.ᲀᛷᛲᲈ(context3);
                        r17.ᛱᛸᛷᛸ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-396967192039424L);
                        r17.ᛸᲀᲇᛲ();
                        r17.ᲇᛵᲀᛷ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-397010141712384L);
                        r17.ᛸᲀᲇᛲ();
                        r17.ᛳᛵᲀᛶ(ᛲᲈᲈᛱ.ᲇᛲᛲᛳ);
                        r17.ᛲᛸᛱᛷ();
                        r17.ᛳᛶᲇᛵ(r14.ᛴᛱᛲᛵ);
                        final byte b5 = 0;
                        r17.ᛸᲁᲈᲀ = new ᛶᛱᛷᛲ() { // from class: yyds.ᛶᛷᲈᛲ
                            @Override // yyds.ᛶᛱᛷᛲ
                            public final void ᲈᛵᲇᛶ(int i, Object obj) {
                                byte b6 = b5;
                                ᲀᛸᛶᛱ r18 = r12;
                                ᛷᛷᛳᛸ r19 = r14;
                                switch (b6) {
                                    case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                                        ᛲᲈᲈᛱ r110 = ᛲᲈᲈᛱ.ᛶᛴᛵᲁ;
                                        List list2 = ᛲᲈᲈᛱ.ᲇᛲᛲᛳ;
                                        int i2 = ᛲᛸᛸᛲ.ᛸᛲᛵᲁ(i, 0, ᛸᲁᛴᛵ.ᛵᛷᛶ(list2));
                                        r19.ᛴᛱᛲᛵ = i2;
                                        r18.ᲁᛵᛵᛶ.setText((CharSequence) list2.get(i2));
                                        ᛲᲈᲈᛱ.ᲈᛵᲇᛶ(r18, r19, r18.ᛳᲈᲁᛲ.getDrawable());
                                        break;
                                    default:
                                        ᛲᲈᲈᛱ r20 = ᛲᲈᲈᛱ.ᛶᛴᛵᲁ;
                                        Integer numValueOf = Integer.valueOf(i);
                                        if (i < 0 || i >= 6) {
                                            numValueOf = null;
                                        }
                                        r19.ᛴᛱᛲᛵ = numValueOf != null ? numValueOf.intValue() : 0;
                                        ᛲᲈᲈᛱ.ᲇᛸᛵᛶ(r18, r19);
                                        break;
                                }
                            }
                        };
                        r17.ᲀᲈᛳᲁ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-397096041058304L);
                        r17.ᛸᲀᲇᛲ();
                        r17.ᛷᲀᛸᛶ(context3);
                        break;
                }
            }
        });
        r6.ᲇᲈᛱᛵ.setOnClickListener(new ᲀᲇᲈᛷ((byte) 6));
        r6.ᛳᲈᲁᛲ.setOnClickListener(new ᲀᲇᲈᛷ((byte) 7));
        r6.ᛲᛲᛸᲈ.setOnClickListener(new ᲈᛶᛱᛳ((Object) r9, (Object) r8, (Object) r10, (byte) 23));
        r6.ᛶᛲᲁᲀ.setOnClickListener(new ᛳᲇᛷᲈ(editText3, (byte) 7));
        r6.ᲁᲈᛳᛸ.setOnClickListener(new ᛳᲇᛷᲈ(editText3, (byte) 8));
        r6.ᲁᛱᲇᛳ.setOnClickListener(new ᛳᲇᛷᲈ(editText6, (byte) 9));
        r6.ᛲᛴᲁᛷ.setOnClickListener(new ᛳᲇᛷᲈ(editText6, (byte) 10));
        int i = r11.isChecked() ? 0 : 8;
        linearLayout.setVisibility(i);
        linearLayout2.setVisibility(i);
        r11.setOnCheckedChangeListener(new ᛴᛱᛲᛵ(linearLayout, linearLayout2, (byte) 3));
    }
}
