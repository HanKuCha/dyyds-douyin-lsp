package yyds;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;
import com.android.NativeUtil;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Collection;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛵᛵᛶ extends ᲈᲇᛱᲀ {
    public final /* synthetic */ Object ᛷᲈᛸᲀ;
    public final /* synthetic */ byte ᲀᛵᛵᲁ;
    public final /* synthetic */ Object ᲁᲈᛳᛸ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛴᛵᛵᛶ(ᛷᛵᲇᛴ r1, Object obj, Object obj2, byte b) {
        super(r1);
        this.ᲀᛵᛵᲁ = b;
        this.ᛷᲈᛸᲀ = obj;
        this.ᲁᲈᛳᛸ = obj2;
    }

    public static final void ᛶᛲᲁᲀ(TextView textView) {
        String str;
        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
        int size = ((Set) ᛷᛸᛵᛴ.ᛶᛴᛵᛷ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[85])).size();
        if (size > 0) {
            str = "已设置 " + size + " 个";
        } else {
            str = "未设置";
        }
        textView.setText(str);
    }

    public static final void ᛷᲈᛸᲀ(ᛷᲇᛷᛴ r7, ᲇᲀᛶᛲ[] r8) {
        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
        Set<String> set = ᛷᛸᛵᛴ.ᛵᲇᛴᲇ();
        int i = 0;
        if (!(set instanceof Collection) || !set.isEmpty()) {
            int i2 = 0;
            for (String str : set) {
                for (ᲇᲀᛶᛲ r0 : r8) {
                    if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r0.ᛴᛱᛲᛵ, str)) {
                        i2++;
                        if (i2 >= 0) {
                            break;
                        }
                        ᛸᲁᛴᛵ.ᛷᲀᛴᛱ();
                        throw null;
                    }
                }
            }
            i = i2;
        }
        r7.ᲁᲈᛳᛸ.setText("已显示 " + i + " 项");
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0029  */
    public static final void ᲀᛵᛵᲁ(View view, View view2, String str) {
        Object objValueOf;
        int iIntValue;
        if (str.length() <= 0) {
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
        gradientDrawable.setStroke((int) (f + 0.5f), 855638016);
        view2.setBackground(gradientDrawable);
    }

    public static final void ᲁᲈᛳᛸ(ᛷᲇᛷᛴ r4) {
        String str;
        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
        int size = ((Set) ᛷᛸᛵᛴ.ᛱᛳᲀᲀ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[142])).size();
        TextView textView = r4.ᲇᲈᛱᛵ;
        if (size > 0) {
            str = "已隐藏 " + size + " 项";
        } else {
            str = "未设置";
        }
        textView.setText(str);
    }

    @Override // yyds.ᲈᲇᛱᲀ
    public final void ᛸᛳᛱᛷ(ᛱᛴᲀᲁ r43, View view, ᛷᛵᲇᛴ r45) {
        String string;
        byte b = this.ᲀᛵᛵᲁ;
        Object obj = this.ᛷᲈᛸᲀ;
        Object obj2 = this.ᲁᲈᛳᛸ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛲᲈᛴᛵ.ᲇᛲᛲᛳ((Context) obj, (Aweme) obj2, (ᲇᛵᲁᛵ) r45);
                break;
            case 1:
                ᛲᲈᛴᛵ.ᲇᛲᛲᛳ((Context) obj, (Aweme) obj2, (ᲇᛵᲁᛵ) r45);
                break;
            default:
                final ᛷᲇᛷᛴ r6 = (ᛷᲇᛷᛴ) r45;
                View view2 = (View) obj2;
                ᛱᛷᲇᛸ r8 = (ᛱᛷᲇᛸ) obj;
                Switch r9 = r6.ᲈᛴᛱᲇ;
                Switch r10 = r6.ᲇᛵᲀᛷ;
                Switch r11 = r6.ᲀᲈᛳᲁ;
                Switch r12 = r6.ᛶᛱᛳᛸ;
                Switch r13 = r6.ᲈᛶᛱᛳ;
                Switch r14 = r6.ᲁᛵᛵᛶ;
                Switch r15 = r6.ᛵᛱᛲᛴ;
                Switch r0 = r6.ᲇᲈᛷᲈ;
                Switch r1 = r6.ᲁᲈᲁᛶ;
                Switch r2 = r6.ᛸᛴᲈᛳ;
                Switch r5 = r6.ᛶᲈᛸ;
                ᛷᛸᛵᛴ r16 = ᛷᛸᛵᛴ.ᛶᛴᛵᲁ;
                r16.getClass();
                r5.setChecked(ᛷᛸᛵᛴ.ᛴᛸᲁᛷ());
                Switch r3 = r6.ᛶᛲᲈᲈ;
                r3.setChecked(ᛷᛸᛵᛴ.ᛴᲀᛵᲈ());
                Switch r4 = r6.ᛵᛸᛵᛴ;
                ᲈᲀᲈᲀ r7 = ᛷᛸᛵᛴ.ᛵᛸᛸᲀ;
                ᛳᛲᲇᲇ[] r18 = ᛷᛸᛵᛴ.ᲈᛵᲇᛶ;
                r4.setChecked(((Boolean) r7.ᛶᛴᛵᲁ(r18[122])).booleanValue());
                Switch r17 = r6.ᛱᛸᛷᛸ;
                r17.setChecked(((Boolean) ᛷᛸᛵᛴ.ᛴᛲᲈᲇ.ᛶᛴᛵᲁ(r18[88])).booleanValue());
                Switch r19 = r6.ᲇᛱᲈᛵ;
                r19.setChecked(ᛷᛸᛵᛴ.ᛴᛴᛷᛸ());
                Switch r20 = r6.ᛳᲈᲁᛲ;
                r20.setChecked(((Boolean) ᛷᛸᛵᛴ.ᲀᛵᲈᛱ.ᛶᛴᛵᲁ(r18[124])).booleanValue());
                Switch r21 = r6.ᲇᲀᛴᛸ;
                r21.setChecked(((Boolean) ᛷᛸᛵᛴ.ᛱᲇᲇᲀ.ᛶᛴᛵᲁ(r18[123])).booleanValue());
                Switch r22 = r6.ᛲᛲᛸᲈ;
                r22.setChecked(ᛷᛸᛵᛴ.ᛸᛲᛵᲁ());
                Switch r23 = r6.ᛲᲀᛳᛶ;
                r23.setChecked(((Boolean) ᛷᛸᛵᛴ.ᛸᲁᲈᲀ.ᛶᛴᛵᲁ(r18[51])).booleanValue());
                final EditText editText = r6.ᲁᛳᛵᲀ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1324564163858432L);
                editText.setText((String) ᛷᛸᛵᛴ.ᲁᛵᛷᛳ.ᛶᛴᛵᲁ(r18[96]));
                final EditText editText2 = r6.ᛴᛸᲁᛷ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1324632883335168L);
                editText2.setText((String) ᛷᛸᛵᛴ.ᲈᲇᛳᛴ.ᛶᛴᛵᲁ(r18[97]));
                if (!r19.isChecked()) {
                    r6.ᛶᛵ.setVisibility(8);
                }
                r6.ᲁᛱᲀᲈ.setOnClickListener(new ᛳᲇᛷᲈ(editText2, (byte) 1));
                r6.ᛷᲀᛴᛱ.setOnClickListener(new ᛳᲇᛷᲈ(editText2, (byte) 0));
                EditText editText3 = r6.ᛵᲇᛴᲇ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1324705897779200L);
                View view3 = r6.ᛷᲈᛸᲀ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1324813271961600L);
                editText3.setText(ᛷᛸᛵᛴ.ᛸᛴᲈᛳ());
                ᲀᛵᛵᲁ(view, view3, ᛷᛸᛵᛴ.ᛸᛴᲈᛳ());
                editText3.addTextChangedListener(new ᲁᛵᛵᛶ(view, view3, this));
                view3.setOnClickListener(new ᛲᲈᲁᛷ((Object) view, (Object) editText3, (Object) view3, (Object) this, (byte) 3));
                LinearLayout linearLayout = r6.ᛲᛴᲁᛷ;
                TextView textView = r6.ᲁᛱᲇᛳ;
                ᛶᛲᲁᲀ(textView);
                linearLayout.setOnClickListener(new ᛲᛲᛸᲈ(view, textView, (byte) 9));
                TextView textView2 = r6.ᲀᛵᛵᲁ;
                r16.getClass();
                textView2.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(ᛷᛸᛵᛴ.ᲈᛶᛱᛳ() ? -1325985798033408L : -1326002977902592L));
                r6.ᛸᛳᛱᛷ.setOnClickListener(new ᲈᛶᛱᛳ((Object) r8, (Object) view, (Object) textView2, (byte) 7));
                r2.setChecked(((Boolean) ᛷᛸᛵᛴ.ᛱᛴᛸ.ᛶᛴᛵᲁ(r18[89])).booleanValue());
                r1.setChecked(((Boolean) ᛷᛸᛵᛴ.ᲇᲇᛸᲁ.ᛶᛴᛵᲁ(r18[90])).booleanValue());
                r0.setChecked(((Boolean) ᛷᛸᛵᛴ.ᲇᛷᛸᛴ.ᛶᛴᛵᲁ(r18[91])).booleanValue());
                r5.setOnCheckedChangeListener(new ᛵᛸᲁ((byte) 8));
                r3.setOnCheckedChangeListener(new ᛵᛸᲁ((byte) 9));
                r0.setOnCheckedChangeListener(new ᛵᛸᲁ((byte) 10));
                r15.setChecked(((Boolean) ᛷᛸᛵᛴ.ᛵᲇᛳᛸ.ᛶᛴᛵᲁ(r18[145])).booleanValue());
                r15.setOnCheckedChangeListener(new ᛵᛸᲁ((byte) 11));
                r14.setChecked(ᛷᛸᛵᛴ.ᲁᛵᛵᛶ());
                r14.setOnCheckedChangeListener(new ᛵᛸᲁ((byte) 12));
                r13.setChecked(((Boolean) ᛷᛸᛵᛴ.ᲀᛶᲀᛶ.ᛶᛴᛵᲁ(r18[137])).booleanValue());
                r13.setOnCheckedChangeListener(new ᛵᛸᲁ((byte) 13));
                SeekBar seekBar = r6.ᛸᛳᛶᲁ;
                seekBar.setMax(66);
                ᛳᛵᛵᛵ r24 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                r24.getClass();
                int i = ᛳᛵᛵᛵ.ᲁᛱᲀᲈ();
                seekBar.setProgress(i == 0 ? 0 : i - 34);
                TextView textView3 = r6.ᲁᛵᲀᛵ;
                r24.getClass();
                int i2 = ᛳᛵᛵᛵ.ᲁᛱᲀᲈ();
                if (i2 == 0) {
                    string = "跟随抖音";
                } else {
                    StringBuilder sb = new StringBuilder();
                    sb.append(i2);
                    sb.append('%');
                    string = sb.toString();
                }
                textView3.setText(string);
                seekBar.setOnSeekBarChangeListener(new ᛲᛱᲀᛱ(r6, (byte) 2));
                r12.setChecked(((Boolean) ᛷᛸᛵᛴ.ᲀᛴᛶᛶ.ᛶᛴᛵᲁ(r18[139])).booleanValue());
                r12.setOnCheckedChangeListener(new ᛵᛸᲁ((byte) 14));
                r11.setChecked(((Boolean) ᛷᛸᛵᛴ.ᲀᛷᲇᛷ.ᛶᛴᛵᲁ(r18[140])).booleanValue());
                r11.setOnCheckedChangeListener(new ᛵᛸᲁ((byte) 15));
                r10.setChecked(ᛷᛸᛵᛴ.ᲁᛳᛵᲀ());
                r10.setOnCheckedChangeListener(new ᛵᛸᲁ((byte) 16));
                List list = ᛳᛵᛵᛵ.ᲀᛵᛵᲁ;
                ᲁᲈᛳᛸ(r6);
                r6.ᛵᛷᛶ.setOnClickListener(new ᛲᲈᲁᛷ((Object) list, (Object) view2, (Object) view, (Object) r6, (byte) 4));
                ᲇᲀᛶᛲ[] r25 = (ᲇᲀᛶᛲ[]) ᛷᛸᛵᛴ.ᲈᲁᲀᛶ.toArray(new ᲇᲀᛶᛲ[0]);
                ᛷᲈᛸᲀ(r6, r25);
                r6.ᛶᛲᲁᲀ.setOnClickListener(new ᛲᲈᲁᛷ((Object) r25, (Object) view2, (Object) view, (Object) r6, (byte) 5));
                r9.setChecked(((Boolean) ᛷᛸᛵᛴ.ᛳᲇᲈᛲ.ᛶᛴᛵᲁ(r18[143])).booleanValue());
                r9.setOnCheckedChangeListener(new ᛵᛸᲁ((byte) 17));
                r17.setOnCheckedChangeListener(new ᛵᛸᲁ((byte) 18));
                final byte b2 = 1;
                r2.setOnCheckedChangeListener(new ᛵᛸᲁ((byte) 1));
                r1.setOnCheckedChangeListener(new ᛵᛸᲁ((byte) 2));
                r4.setOnCheckedChangeListener(new ᛵᛸᲁ((byte) 3));
                r21.setOnCheckedChangeListener(new ᛵᛸᲁ((byte) 4));
                r22.setOnCheckedChangeListener(new ᛵᛸᲁ((byte) 5));
                r23.setOnCheckedChangeListener(new ᛵᛸᲁ((byte) 6));
                r20.setOnCheckedChangeListener(new ᛵᛸᲁ((byte) 7));
                r19.setOnCheckedChangeListener(new ᛲᲀᛴᛷ(r6, b2));
                final byte b3 = 0;
                editText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: yyds.ᛶᛴᛸᲁ
                    static {
                        NativeUtil.classesInit0(227);
                    }

                    @Override // android.widget.TextView.OnEditorActionListener
                    public final native boolean onEditorAction(TextView textView4, int i3, KeyEvent keyEvent);
                });
                editText2.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: yyds.ᛶᛴᛸᲁ
                    static {
                        NativeUtil.classesInit0(227);
                    }

                    @Override // android.widget.TextView.OnEditorActionListener
                    public final native boolean onEditorAction(TextView textView4, int i3, KeyEvent keyEvent);
                });
                r8.ᛳᛱᲈᛳ("关闭", new ᲀᲀᛳᛴ() { // from class: yyds.ᛶᛸᲁᛵ
                    static {
                        NativeUtil.classesInit0(63);
                    }

                    @Override // yyds.ᲀᲀᛳᛴ
                    public final native boolean ᛶᛴᛵᲁ(ᛱᛴᲀᲁ r26);
                });
                break;
        }
    }
}
