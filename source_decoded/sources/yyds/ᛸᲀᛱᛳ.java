package yyds;

import android.R;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.android.NativeUtil;
import com.android.app.CustomRecyclerView;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᲀᛱᛳ extends ᲈᲇᛱᲀ {
    public final /* synthetic */ Context ᛷᲈᛸᲀ;
    public final /* synthetic */ byte ᲀᛵᛵᲁ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛸᲀᛱᛳ(ᛷᛵᲇᛴ r1, Context context, byte b) {
        super(r1);
        this.ᲀᛵᛵᲁ = b;
        this.ᛷᲈᛸᲀ = context;
    }

    public static final void ᛲᛴᲁᛷ(ᛱᛱᛴᲇ r4, ᲇᲇᛱᛱ r5) {
        EditText editText = r4.ᛲᛲᛸᲈ;
        ImageButton imageButton = r4.ᲁᲈᲁᛶ;
        int selectionStart = editText.getSelectionStart();
        editText.setTransformationMethod(r5.ᛴᛱᛲᛵ ? HideReturnsTransformationMethod.getInstance() : PasswordTransformationMethod.getInstance());
        imageButton.setImageResource(r5.ᛴᛱᛲᛵ ? 1711800648 : 1711800647);
        imageButton.setContentDescription(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(r5.ᛴᛱᛲᛵ ? -345152706580480L : -345174181416960L));
        editText.setSelection(ᛲᛸᛸᛲ.ᛸᛲᛵᲁ(selectionStart, 0, editText.getText().length()));
    }

    public static final void ᛵᛷᛶ(Switch r2, Switch r3, LinearLayout linearLayout, View view, LinearLayout linearLayout2) {
        int i = (r2.isChecked() || r3.isChecked()) ? 0 : 8;
        linearLayout.setVisibility(i);
        view.setVisibility(i);
        linearLayout2.setVisibility(r3.isChecked() ? 0 : 8);
    }

    public static final void ᛶᛲᲁᲀ(EditText editText, int i) {
        int iIntValue;
        Integer num = ᲇᛱᛴᛱ.ᲁᛳᛵᲀ(ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(editText.getText().toString()).toString());
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
            iIntValue = ᛷᛸᛵᛴ.ᛶᛲᲁᲀ();
        }
        int i2 = ᛲᛸᛸᛲ.ᛸᛲᛵᲁ(ᛲᛸᛸᛲ.ᛸᛲᛵᲁ(iIntValue, 1, 100) + i, 1, 100);
        editText.setText(String.valueOf(i2));
        editText.setSelection(editText.length());
        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
        ᛷᛸᛵᛴ.ᛱᲇᛶᛶ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[167], Integer.valueOf(i2));
    }

    public static final void ᛷᲈᛸᲀ(Context context, View view) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(6.0f * context.getResources().getDisplayMetrics().density);
        gradientDrawable.setColor(ᲀᛵᛵᲁ(context));
        gradientDrawable.setStroke((int) (context.getResources().getDisplayMetrics().density + 0.5f), 855638016);
        view.setBackground(gradientDrawable);
    }

    public static final int ᲀᛵᛵᲁ(Context context) {
        Object objValueOf;
        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
        String str = ᛷᛸᛵᛴ.ᲁᲈᛳᛸ();
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str)) {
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
                return num.intValue();
            }
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{R.attr.textColorSecondary});
        try {
            return typedArrayObtainStyledAttributes.getColor(0, -7829368);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static final boolean ᲁᲈᛳᛸ(EditText editText, boolean z) {
        Integer num = ᲇᛱᛴᛱ.ᲁᛳᛵᲀ(ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(editText.getText().toString()).toString());
        if (num != null) {
            ᲁᛴᛲᲇ r1 = new ᲁᛴᛲᲇ(1, 100, 1);
            int iIntValue = num.intValue();
            if (1 <= iIntValue && iIntValue <= r1.ᛲᛲᛸᲈ) {
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                ᛷᛸᛵᛴ.ᛱᲇᛶᛶ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[167], num);
                return true;
            }
        }
        if (z) {
            ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("字体大小必须在 1-100 之间");
        }
        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
        editText.setText(String.valueOf(ᛷᛸᛵᛴ.ᛶᛲᲁᲀ()));
        return false;
    }

    public static final void ᲇᲈᛱᛵ(ᲇᲇᛱᛱ r0, LinearLayout linearLayout, TextView textView, ImageView imageView, LinearLayout linearLayout2, boolean z) {
        r0.ᛴᛱᛲᛵ = z;
        linearLayout.setVisibility(z ? 0 : 8);
        textView.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(z ? -86329387388928L : -86363747127296L));
        imageView.setRotation(z ? 180.0f : 0.0f);
        linearLayout2.setContentDescription(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(z ? -86398106865664L : -86432466604032L));
    }

    @Override // yyds.ᲈᲇᛱᲀ
    public final void ᛸᛳᛱᛷ(ᛱᛴᲀᲁ r28, View view, ᛷᛵᲇᛴ r30) {
        byte b = this.ᲀᛵᛵᲁ;
        ᛲᛲᛷ r2 = null;
        final Context context = this.ᛷᲈᛸᲀ;
        final byte b2 = 2;
        final byte b3 = 0;
        final byte b4 = 1;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛱᛷᲇᛸ r0 = (ᛱᛷᲇᛸ) r28;
                ᛵᲈᛸᛸ r6 = (ᛵᲈᛸᛸ) r30;
                LinearLayout linearLayout = r6.ᲁᲈᛳᛸ;
                ᛶᲀᛳᛲ r5 = new ᛶᲀᛳᛲ();
                r5.ᛴᛱᛲᛵ = new ArrayList(ᛵᛷᛳᛵ.ᲈᛵᲇᛶ());
                ᛶᲀᛳᛲ r7 = new ᛶᲀᛳᛲ();
                ᛶᲀᛳᛲ r8 = new ᛶᲀᛳᛲ();
                ᛶᲀᛳᛲ r4 = new ᛶᲀᛳᛲ();
                r4.ᛴᛱᛲᛵ = "";
                ᛶᲀᛳᛲ r9 = new ᛶᲀᛳᛲ();
                Context context2 = this.ᛷᲈᛸᲀ;
                r9.ᛴᛱᛲᛵ = new ᛳᛴᛶᛲ(new ᛷᛲᲈᛸ(context2, r5, r4, r7, r8, r9, r6));
                CustomRecyclerView customRecyclerView = r6.ᲁᛱᲇᛳ;
                customRecyclerView.setLayoutManager(new LinearLayoutManager(1));
                Object obj = r9.ᛴᛱᛲᛵ;
                customRecyclerView.setAdapter(obj == null ? null : (ᛳᛴᛶᛲ) obj);
                Object obj2 = r9.ᛴᛱᛲᛵ;
                (obj2 == null ? null : (ᛳᛴᛶᛲ) obj2).ᲈᛵᲇᛶ.ᲈᛵᲇᛶ((List) r5.ᛴᛱᛲᛵ, null);
                if (((List) r5.ᛴᛱᛲᛵ).isEmpty()) {
                    customRecyclerView.setVisibility(8);
                    linearLayout.setVisibility(0);
                } else {
                    customRecyclerView.setVisibility(0);
                    linearLayout.setVisibility(8);
                }
                r6.ᛶᛲᲁᲀ.addTextChangedListener(new ᲈᛱᲁᛶ(r4, r5, r7, r8, r9, r6));
                r6.ᲀᛵᛵᲁ.setOnClickListener(new ᲁᲈᛵᲇ(context2, r7, r6, r5, r4, r8, r9, (byte) 0));
                r6.ᛸᛳᛱᛷ.setOnClickListener(new ᲁᲈᛵᲇ(context2, r8, r6, r5, r4, r7, r9, (byte) 1));
                r6.ᛲᛲᛸᲈ.setOnClickListener(new ᲁᲈᛵᲇ(context2, r5, r4, r7, r8, r9, r6));
                r6.ᛷᲈᛸᲀ.setOnClickListener(new ᲁᲁᛴᛶ(context2, (byte) 3));
                r6.ᲁᲈᲁᛶ.setOnClickListener(new ᲀᲈᛳᲀ(r0, (byte) 0));
                break;
            case 1:
                ᛱᛷᛵᛴ r1 = (ᛱᛷᛵᛴ) r30;
                EditText editText = r1.ᲁᛱᲇᛳ;
                TextView textView = r1.ᛲᛴᲁᛷ;
                Switch r3 = r1.ᛸᛳᛱᛷ;
                EditText editText2 = r1.ᲁᲈᲁᛶ;
                Switch r10 = r1.ᛲᛲᛸᲈ;
                LinearLayout linearLayout2 = r1.ᛶᛲᲁᲀ;
                LinearLayout linearLayout3 = r1.ᲀᛵᛵᲁ;
                TextView textView2 = r1.ᲁᲈᛳᛸ;
                ImageView imageView = r1.ᛷᲈᛸᲀ;
                editText.setText(ᛴᛳᛳᛵ.ᛱᛸᛷᛸ());
                editText.setSelection(editText.getText().length());
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                String str = (String) ᛷᛸᛵᛴ.ᛳᲁᛳᲇ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[114]);
                if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str)) {
                    str = "yyyy-MM-dd_HH-mm-ss";
                }
                editText2.setText(str);
                r3.setChecked(ᛷᛸᛵᛴ.ᛵᛵᛴ());
                r10.setChecked(ᛷᛸᛵᛴ.ᲈᛴᛱᲇ());
                ᲇᲇᛱᛱ r11 = new ᲇᲇᛱᛱ();
                ᲇᲈᛱᛵ(r11, linearLayout2, textView2, imageView, linearLayout3, false);
                linearLayout3.setOnClickListener(new ᲇᲈᛷᲈ((Object) r11, (Object) linearLayout2, (Object) textView2, (Object) imageView, (Object) linearLayout3, (byte) 9));
                textView.setOnClickListener(new ᛲᛲᛸᲈ(context, editText, (byte) 22));
                for (Map.Entry entry : ᛲᲈᛴᛵ.ᲁᲈᛳᛸ(new ᲇᲀᛶᛲ(1711866787, "{aid}"), new ᲇᲀᛶᛲ(1711866789, "{cid}"), new ᲇᲀᛶᛲ(1711866790, "{createTime}"), new ᲇᲀᛶᛲ(1711866788, "{awemeType}"), new ᲇᲀᛶᛲ(1711866801, "{uid}"), new ᲇᲀᛶᛲ(1711866797, "{nickname}"), new ᲇᲀᛶᛲ(1711866791, "{currentTime}"), new ᲇᲀᛶᛲ(1711866802, "{uniqueId}"), new ᲇᲀᛶᛲ(1711866792, "{desc}"), new ᲇᲀᛶᛲ(1711866803, "{uuid}"), new ᲇᲀᛶᛲ(1711866799, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-86273552814080L))).entrySet()) {
                    int iIntValue = ((Number) entry.getKey()).intValue();
                    String str2 = (String) entry.getValue();
                    View viewFindViewById = r1.ᛴᛱᛲᛵ.findViewById(iIntValue);
                    if (viewFindViewById != null) {
                        viewFindViewById.setOnClickListener(new ᲈᛶᛱᛳ((Object) editText, (Object) str2, context, (byte) 14));
                    }
                }
                break;
            case 2:
                ᛳᲀᛳᛸ r12 = (ᛳᲀᛳᛸ) r30;
                LinearLayout linearLayout4 = r12.ᛸᛴᲈᛳ;
                Switch r13 = r12.ᲈᛴᛱᲇ;
                LinearLayout linearLayout5 = r12.ᛵᛷᛶ;
                Switch r14 = r12.ᛸᛳᛶᲁ;
                LinearLayout linearLayout6 = r12.ᛲᛲᛸᲈ;
                final Switch r15 = r12.ᲁᲈᲁᛶ;
                LinearLayout linearLayout7 = r12.ᛶᛱᛳᛸ;
                final Switch r16 = r12.ᲇᲈᛷᲈ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-93162680356864L);
                final LinearLayout linearLayout8 = r12.ᛷᲈᛸᲀ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-93274349506560L);
                TextView textView3 = r12.ᛲᛴᲁᛷ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-93390313623552L);
                final EditText editText3 = r12.ᲁᛱᲇᛳ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-93514867675136L);
                TextView textView4 = r12.ᲇᲈᛱᛵ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-93652306628608L);
                LinearLayout linearLayout9 = r12.ᲁᲈᛳᛸ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-93772565712896L);
                View view2 = r12.ᛶᛲᲁᲀ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-93905709699072L);
                LinearLayout linearLayout10 = r12.ᛸᛳᛱᛷ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-94043148652544L);
                Switch r17 = r12.ᲀᛵᛵᲁ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-94180587606016L);
                final LinearLayout linearLayout11 = r12.ᛵᲇᛴᲇ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-94318026559488L);
                final View view3 = r12.ᲁᛵᲀᛵ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-94429695709184L);
                final EditText editText4 = r12.ᲈᛶᛱᛳ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-94549954793472L);
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                ᲈᲀᲈᲀ r18 = ᛷᛸᛵᛴ.ᛸᛸᛷᛱ;
                ᛳᛲᲇᲇ[] r19 = ᛷᛸᛵᛴ.ᲈᛵᲇᛶ;
                r13.setChecked(((Boolean) r18.ᛶᛴᛵᲁ(r19[164])).booleanValue());
                r14.setChecked(ᛷᛸᛵᛴ.ᲁᛱᲇᛳ());
                r15.setChecked(ᛷᛸᛵᛴ.ᲇᛲᛲᛳ());
                r16.setChecked(ᛷᛸᛵᛴ.ᛵᛳᛲᛴ());
                r17.setChecked(((Boolean) ᛷᛸᛵᛴ.ᛸᛳᛲᛶ.ᛶᛴᛵᲁ(r19[170])).booleanValue());
                editText4.setText(ᛷᛸᛵᛴ.ᛲᛴᲁᛷ());
                int i = ᛲᛸᛸᛲ.ᛸᛲᛵᲁ(ᛷᛸᛵᛴ.ᛶᛲᲁᲀ(), 1, 100);
                editText3.setText(String.valueOf(i));
                if (ᛷᛸᛵᛴ.ᛶᛲᲁᲀ() != i) {
                    ᛷᛸᛵᛴ.ᛱᲇᛶᛶ.ᲇᛲᛲᛳ(r19[167], Integer.valueOf(i));
                }
                Context context3 = this.ᛷᲈᛸᲀ;
                ᛷᲈᛸᲀ(context3, view2);
                ᛵᛷᛶ(r15, r16, linearLayout11, view3, linearLayout8);
                r13.setOnCheckedChangeListener(new ᛵᛸᲁ((byte) 20));
                linearLayout4.setOnClickListener(new ᛳᛳᲁᲇ(r13, (byte) 5));
                r14.setOnCheckedChangeListener(new ᛵᛸᲁ((byte) 22));
                linearLayout5.setOnClickListener(new ᛳᛳᲁᲇ(r14, (byte) 1));
                final byte b5 = 0;
                r15.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: yyds.ᲀᲀᲀᛸ
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                        byte b6 = b5;
                        LinearLayout linearLayout12 = linearLayout8;
                        View view4 = view3;
                        LinearLayout linearLayout13 = linearLayout11;
                        Switch r20 = r16;
                        Switch r21 = r15;
                        switch (b6) {
                            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                                ᛷᛸᛵᛴ.ᲁᲁᛸᛳ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[165], Boolean.valueOf(z));
                                ᛸᲀᛱᛳ.ᛵᛷᛶ(r21, r20, linearLayout13, view4, linearLayout12);
                                ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("保存成功");
                                break;
                            default:
                                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                                ᛷᛸᛵᛴ.ᛷᛲᲁᛳ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[166], Boolean.valueOf(z));
                                ᛸᲀᛱᛳ.ᛵᛷᛶ(r21, r20, linearLayout13, view4, linearLayout12);
                                ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("保存成功");
                                break;
                        }
                    }
                });
                linearLayout6.setOnClickListener(new ᛳᛳᲁᲇ(r15, (byte) 2));
                final byte b6 = 1;
                r16.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: yyds.ᲀᲀᲀᛸ
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                        byte b7 = b6;
                        LinearLayout linearLayout12 = linearLayout8;
                        View view4 = view3;
                        LinearLayout linearLayout13 = linearLayout11;
                        Switch r20 = r16;
                        Switch r21 = r15;
                        switch (b7) {
                            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                                ᛷᛸᛵᛴ.ᲁᲁᛸᛳ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[165], Boolean.valueOf(z));
                                ᛸᲀᛱᛳ.ᛵᛷᛶ(r21, r20, linearLayout13, view4, linearLayout12);
                                ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("保存成功");
                                break;
                            default:
                                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                                ᛷᛸᛵᛴ.ᛷᛲᲁᛳ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[166], Boolean.valueOf(z));
                                ᛸᲀᛱᛳ.ᛵᛷᛶ(r21, r20, linearLayout13, view4, linearLayout12);
                                ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("保存成功");
                                break;
                        }
                    }
                });
                linearLayout7.setOnClickListener(new ᛳᛳᲁᲇ(r16, (byte) 3));
                final byte b7 = 0;
                editText3.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: yyds.ᛸᛱᲁᛳ
                    @Override // android.view.View.OnFocusChangeListener
                    public final void onFocusChange(View view4, boolean z) {
                        Object obj3;
                        byte b8 = b7;
                        EditText editText5 = editText3;
                        switch (b8) {
                            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                                if (!z && ᛸᲀᛱᛳ.ᲁᲈᛳᛸ(editText5, true)) {
                                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("保存成功");
                                    break;
                                }
                                break;
                            default:
                                if (!z) {
                                    String str3 = ᲁᛲᲀᛸ.ᲇᛸᛵᛶ(editText5);
                                    if (str3.length() > 0) {
                                        ᛸᛴᛸᛶ.ᛶᛴᛵᲁ.getClass();
                                        try {
                                            if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str3)) {
                                                obj3 = Boolean.TRUE;
                                            } else {
                                                new SimpleDateFormat(str3, Locale.getDefault()).format(new Date());
                                                obj3 = Boolean.TRUE;
                                            }
                                        } catch (Exception e) {
                                            obj3 = new ᛴᲇᛴᛶ(e);
                                        }
                                        if (!(obj3 instanceof ᛴᲇᛴᛶ)) {
                                            ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                                            ᛷᛸᛵᛴ.ᲈᛲᛵᛷ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[177], str3);
                                            ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("保存成功");
                                        }
                                        Throwable th = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj3);
                                        if (th != null) {
                                            ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("时间格式错误: " + th.getMessage());
                                            ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                                            editText5.setText(ᛷᛸᛵᛴ.ᛲᛴᲁᛷ());
                                        }
                                    }
                                }
                                break;
                        }
                    }
                });
                editText3.setOnEditorActionListener(new ᛶᛶᲀᲁ(editText3, (byte) 0));
                textView3.setOnClickListener(new ᛳᲇᛷᲈ(editText3, (byte) 2));
                textView4.setOnClickListener(new ᛳᲇᛷᲈ(editText3, (byte) 3));
                linearLayout9.setOnClickListener(new ᛲᲈᲁᛷ(context3, (Object) editText3, (Object) this, (Object) view2, (byte) 17));
                r17.setOnCheckedChangeListener(new ᛵᛸᲁ((byte) 21));
                linearLayout10.setOnClickListener(new ᛳᛳᲁᲇ(r17, (byte) 4));
                final byte b8 = 1;
                editText4.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: yyds.ᛸᛱᲁᛳ
                    @Override // android.view.View.OnFocusChangeListener
                    public final void onFocusChange(View view4, boolean z) {
                        Object obj3;
                        byte b9 = b8;
                        EditText editText5 = editText4;
                        switch (b9) {
                            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                                if (!z && ᛸᲀᛱᛳ.ᲁᲈᛳᛸ(editText5, true)) {
                                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("保存成功");
                                    break;
                                }
                                break;
                            default:
                                if (!z) {
                                    String str3 = ᲁᛲᲀᛸ.ᲇᛸᛵᛶ(editText5);
                                    if (str3.length() > 0) {
                                        ᛸᛴᛸᛶ.ᛶᛴᛵᲁ.getClass();
                                        try {
                                            if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str3)) {
                                                obj3 = Boolean.TRUE;
                                            } else {
                                                new SimpleDateFormat(str3, Locale.getDefault()).format(new Date());
                                                obj3 = Boolean.TRUE;
                                            }
                                        } catch (Exception e) {
                                            obj3 = new ᛴᲇᛴᛶ(e);
                                        }
                                        if (!(obj3 instanceof ᛴᲇᛴᛶ)) {
                                            ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                                            ᛷᛸᛵᛴ.ᲈᛲᛵᛷ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[177], str3);
                                            ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("保存成功");
                                        }
                                        Throwable th = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj3);
                                        if (th != null) {
                                            ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("时间格式错误: " + th.getMessage());
                                            ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                                            editText5.setText(ᛷᛸᛵᛴ.ᛲᛴᲁᛷ());
                                        }
                                    }
                                }
                                break;
                        }
                    }
                });
                break;
            case 3:
                final ᲇᲀᛲᲇ r20 = (ᲇᲀᛲᲇ) r30;
                ᛸᛶᛴᛶ r21 = ᛸᛶᛴᛶ.ᛶᛴᛵᲁ;
                r21.getClass();
                boolean z = ᛸᛶᛴᛶ.ᛴᛱᛲᛵ(context);
                TextView textView5 = r20.ᛸᛳᛱᛷ;
                if (z) {
                    textView5.setText("正在加载备份信息...");
                    ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᲁᲇᲇᛵ.ᲈᛵᲇᛶ(), new ᛱᲀᛴᲀ(context, r20, r2, b3));
                } else {
                    textView5.setText("请先配置WebDav服务器\n\n点击下方\"配置WebDav\"按钮开始配置");
                }
                r21.getClass();
                boolean z2 = ᛸᛶᛴᛶ.ᛴᛱᛲᛵ(context);
                TextView textView6 = r20.ᲁᛱᲇᛳ;
                if (z2) {
                    textView6.setText("正在加载备份信息...");
                    ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᲁᲇᲇᛵ.ᲈᛵᲇᛶ(), new ᛱᲀᛴᲀ(context, r20, r2, b4));
                } else {
                    textView6.setText("请先配置WebDav服务器");
                }
                Switch r22 = r20.ᛲᛲᛸᲈ;
                r21.getClass();
                r22.setChecked(ᛸᛶᛴᛶ.ᲇᛸᛵᛶ(context));
                r22.setOnCheckedChangeListener(new ᛲᲀᛴᛷ(context, (byte) 7));
                r20.ᲁᲈᲁᛶ.setOnClickListener(new View.OnClickListener() { // from class: yyds.ᛲᲇᛷᛴ
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view4) {
                        byte b9 = b3;
                        byte b10 = 2;
                        byte b11 = 3;
                        ᛲᛲᛷ r23 = null;
                        ᲇᲀᛲᲇ r24 = r20;
                        Context context4 = context;
                        switch (b9) {
                            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                                ᛸᛶᛴᛶ.ᛶᛴᛵᲁ.getClass();
                                if (!ᛸᛶᛴᛶ.ᛴᛱᛲᛵ(context4)) {
                                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("请先配置WebDav");
                                } else {
                                    ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᲁᲇᲇᛵ.ᲈᛵᲇᛶ(), new ᛱᲀᛴᲀ(context4, r24, r23, b10));
                                }
                                break;
                            case 1:
                                ᛸᛶᛴᛶ.ᛶᛴᛵᲁ.getClass();
                                if (!ᛸᛶᛴᛶ.ᛴᛱᛲᛵ(context4)) {
                                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("请先配置WebDav");
                                } else {
                                    ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᲁᲇᲇᛵ.ᲈᛵᲇᛶ(), new ᛱᲀᛴᲀ(context4, r24, r23, b11));
                                }
                                break;
                            default:
                                ᛸᛶᛴᛶ.ᛶᛴᛵᲁ.getClass();
                                if (!ᛸᛶᛴᛶ.ᛴᛱᛲᛵ(context4)) {
                                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("请先配置WebDav");
                                } else {
                                    new AlertDialog.Builder(context4).setTitle("恢复插眼数据").setMessage("恢复前建议先备份当前插眼数据\n\n是否先备份当前数据？").setPositiveButton("先备份", new ᲁᛳᛶᛲ(context4, r24, (byte) 1)).setNegativeButton("直接恢复", new ᲁᛳᛶᛲ(context4, r24, b10)).setNeutralButton("取消", (DialogInterface.OnClickListener) null).show();
                                }
                                break;
                        }
                    }
                });
                r20.ᲁᲈᛳᛸ.setOnClickListener(new View.OnClickListener() { // from class: yyds.ᲈᛴᛵᛸ
                    static {
                        NativeUtil.classesInit0(108);
                    }

                    @Override // android.view.View.OnClickListener
                    public final native void onClick(View view4);
                });
                r20.ᛷᲈᛸᲀ.setOnClickListener(new View.OnClickListener() { // from class: yyds.ᲈᛴᛵᛸ
                    static {
                        NativeUtil.classesInit0(108);
                    }

                    @Override // android.view.View.OnClickListener
                    public final native void onClick(View view4);
                });
                r20.ᲀᛵᛵᲁ.setOnClickListener(new View.OnClickListener() { // from class: yyds.ᛲᲇᛷᛴ
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view4) {
                        byte b9 = b4;
                        byte b10 = 2;
                        byte b11 = 3;
                        ᛲᛲᛷ r23 = null;
                        ᲇᲀᛲᲇ r24 = r20;
                        Context context4 = context;
                        switch (b9) {
                            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                                ᛸᛶᛴᛶ.ᛶᛴᛵᲁ.getClass();
                                if (!ᛸᛶᛴᛶ.ᛴᛱᛲᛵ(context4)) {
                                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("请先配置WebDav");
                                } else {
                                    ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᲁᲇᲇᛵ.ᲈᛵᲇᛶ(), new ᛱᲀᛴᲀ(context4, r24, r23, b10));
                                }
                                break;
                            case 1:
                                ᛸᛶᛴᛶ.ᛶᛴᛵᲁ.getClass();
                                if (!ᛸᛶᛴᛶ.ᛴᛱᛲᛵ(context4)) {
                                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("请先配置WebDav");
                                } else {
                                    ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᲁᲇᲇᛵ.ᲈᛵᲇᛶ(), new ᛱᲀᛴᲀ(context4, r24, r23, b11));
                                }
                                break;
                            default:
                                ᛸᛶᛴᛶ.ᛶᛴᛵᲁ.getClass();
                                if (!ᛸᛶᛴᛶ.ᛴᛱᛲᛵ(context4)) {
                                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("请先配置WebDav");
                                } else {
                                    new AlertDialog.Builder(context4).setTitle("恢复插眼数据").setMessage("恢复前建议先备份当前插眼数据\n\n是否先备份当前数据？").setPositiveButton("先备份", new ᲁᛳᛶᛲ(context4, r24, (byte) 1)).setNegativeButton("直接恢复", new ᲁᛳᛶᛲ(context4, r24, b10)).setNeutralButton("取消", (DialogInterface.OnClickListener) null).show();
                                }
                                break;
                        }
                    }
                });
                r20.ᛶᛲᲁᲀ.setOnClickListener(new View.OnClickListener() { // from class: yyds.ᛲᲇᛷᛴ
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view4) {
                        byte b9 = b2;
                        byte b10 = 2;
                        byte b11 = 3;
                        ᛲᛲᛷ r23 = null;
                        ᲇᲀᛲᲇ r24 = r20;
                        Context context4 = context;
                        switch (b9) {
                            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                                ᛸᛶᛴᛶ.ᛶᛴᛵᲁ.getClass();
                                if (!ᛸᛶᛴᛶ.ᛴᛱᛲᛵ(context4)) {
                                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("请先配置WebDav");
                                } else {
                                    ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᲁᲇᲇᛵ.ᲈᛵᲇᛶ(), new ᛱᲀᛴᲀ(context4, r24, r23, b10));
                                }
                                break;
                            case 1:
                                ᛸᛶᛴᛶ.ᛶᛴᛵᲁ.getClass();
                                if (!ᛸᛶᛴᛶ.ᛴᛱᛲᛵ(context4)) {
                                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("请先配置WebDav");
                                } else {
                                    ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᲁᲇᲇᛵ.ᲈᛵᲇᛶ(), new ᛱᲀᛴᲀ(context4, r24, r23, b11));
                                }
                                break;
                            default:
                                ᛸᛶᛴᛶ.ᛶᛴᛵᲁ.getClass();
                                if (!ᛸᛶᛴᛶ.ᛴᛱᛲᛵ(context4)) {
                                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("请先配置WebDav");
                                } else {
                                    new AlertDialog.Builder(context4).setTitle("恢复插眼数据").setMessage("恢复前建议先备份当前插眼数据\n\n是否先备份当前数据？").setPositiveButton("先备份", new ᲁᛳᛶᛲ(context4, r24, (byte) 1)).setNegativeButton("直接恢复", new ᲁᛳᛶᛲ(context4, r24, b10)).setNeutralButton("取消", (DialogInterface.OnClickListener) null).show();
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                ᛱᛱᛴᲇ r23 = (ᛱᛱᛴᲇ) r30;
                EditText editText5 = r23.ᲀᛵᛵᲁ;
                ᛸᛶᛴᛶ.ᛶᛴᛵᲁ.getClass();
                editText5.setText(ᛸᛶᛴᛶ.ᲇᛲᛲᛳ(context));
                r23.ᲁᲈᛳᛸ.setText(ᛸᛶᛴᛶ.ᛸᛲᛵᲁ(context));
                r23.ᛲᛲᛸᲈ.setText(ᛸᛶᛴᛶ.ᛶᛴᛵᲁ(context));
                ᲇᲇᛱᛱ r24 = new ᲇᲇᛱᛱ();
                ᛲᛴᲁᛷ(r23, r24);
                r23.ᲁᲈᲁᛶ.setOnClickListener(new ᛲᛲᛸᲈ(r24, r23, (byte) 29));
                r23.ᛷᲈᛸᲀ.setOnClickListener(new ᛵᲇᛴᲇ(r23, (byte) 18));
                r23.ᛸᛳᛱᛷ.setOnClickListener(new ᲈᛶᛱᛳ((Object) r23, context, r28, (byte) 25));
                break;
        }
    }
}
