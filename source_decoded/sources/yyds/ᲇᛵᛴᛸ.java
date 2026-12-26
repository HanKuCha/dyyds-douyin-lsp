package yyds;

import android.content.Context;
import android.view.View;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛵᛴᛸ extends ᲈᲇᛱᲀ {
    public final /* synthetic */ Object ᛷᲈᛸᲀ;
    public final /* synthetic */ byte ᲀᛵᛵᲁ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᲇᛵᛴᛸ(ᛷᛵᲇᛴ r1, Object obj, byte b) {
        super(r1);
        this.ᲀᛵᛵᲁ = b;
        this.ᛷᲈᛸᲀ = obj;
    }

    @Override // yyds.ᲈᲇᛱᲀ
    public final void ᛸᛳᛱᛷ(ᛱᛴᲀᲁ r7, View view, ᛷᛵᲇᛴ r9) {
        byte b = this.ᲀᛵᛵᲁ;
        final byte b2 = 0;
        final byte b3 = 1;
        final byte b4 = 2;
        Object obj = this.ᛷᲈᛸᲀ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                final ᲈᲈᛳᲁ r10 = (ᲈᲈᛳᲁ) r9;
                final ᛶᛱᛴᛶ r6 = (ᛶᛱᛴᛶ) obj;
                r10.ᛲᛲᛸᲈ.setOnClickListener(new View.OnClickListener() { // from class: yyds.ᛶᲇᲁᛸ
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b5 = b2;
                        ᲈᲈᛳᲁ r0 = r10;
                        ᛶᛱᛴᛶ r3 = r6;
                        switch (b5) {
                            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                                ᛴᛳᲁᛱ r4 = ᛴᛳᲁᛱ.ᲁᲈᛳᛸ;
                                Context context = r0.ᛴᛱᛲᛵ.getContext();
                                ᛲᲁᛴᛸ r1 = ᛶᛱᛴᛶ.ᲇᛸᛵᛶ;
                                r3.ᛴᛱᛲᛵ(r4, context);
                                break;
                            case 1:
                                ᛴᛳᲁᛱ r5 = ᛴᛳᲁᛱ.ᛶᛲᲁᲀ;
                                Context context2 = r0.ᛴᛱᛲᛵ.getContext();
                                ᛲᲁᛴᛸ r2 = ᛶᛱᛴᛶ.ᲇᛸᛵᛶ;
                                r3.ᛴᛱᛲᛵ(r5, context2);
                                break;
                            default:
                                ᛴᛳᲁᛱ r8 = ᛴᛳᲁᛱ.ᲁᛱᲇᛳ;
                                Context context3 = r0.ᛴᛱᛲᛵ.getContext();
                                ᛲᲁᛴᛸ r11 = ᛶᛱᛴᛶ.ᲇᛸᛵᛶ;
                                r3.ᛴᛱᛲᛵ(r8, context3);
                                break;
                        }
                    }
                });
                r10.ᲀᛵᛵᲁ.setOnClickListener(new View.OnClickListener() { // from class: yyds.ᛷᛵᛵᛱ
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b5 = b2;
                        ᛶᛱᛴᛶ r1 = r6;
                        switch (b5) {
                            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                                ᛴᛳᲁᛱ r2 = ᛴᛳᲁᛱ.ᲁᲈᛳᛸ;
                                ᛲᲁᛴᛸ r0 = ᛶᛱᛴᛶ.ᲇᛸᛵᛶ;
                                r1.ᛲᛲᛸᲈ(r2);
                                break;
                            case 1:
                                ᛴᛳᲁᛱ r3 = ᛴᛳᲁᛱ.ᛶᛲᲁᲀ;
                                ᛲᲁᛴᛸ r4 = ᛶᛱᛴᛶ.ᲇᛸᛵᛶ;
                                r1.ᛲᛲᛸᲈ(r3);
                                break;
                            default:
                                ᛴᛳᲁᛱ r5 = ᛴᛳᲁᛱ.ᲁᛱᲇᛳ;
                                ᛲᲁᛴᛸ r8 = ᛶᛱᛴᛶ.ᲇᛸᛵᛶ;
                                r1.ᛲᛲᛸᲈ(r5);
                                break;
                        }
                    }
                });
                r10.ᲁᲈᲁᛶ.setOnClickListener(new View.OnClickListener() { // from class: yyds.ᛶᲇᲁᛸ
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b5 = b3;
                        ᲈᲈᛳᲁ r0 = r10;
                        ᛶᛱᛴᛶ r3 = r6;
                        switch (b5) {
                            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                                ᛴᛳᲁᛱ r4 = ᛴᛳᲁᛱ.ᲁᲈᛳᛸ;
                                Context context = r0.ᛴᛱᛲᛵ.getContext();
                                ᛲᲁᛴᛸ r1 = ᛶᛱᛴᛶ.ᲇᛸᛵᛶ;
                                r3.ᛴᛱᛲᛵ(r4, context);
                                break;
                            case 1:
                                ᛴᛳᲁᛱ r5 = ᛴᛳᲁᛱ.ᛶᛲᲁᲀ;
                                Context context2 = r0.ᛴᛱᛲᛵ.getContext();
                                ᛲᲁᛴᛸ r2 = ᛶᛱᛴᛶ.ᲇᛸᛵᛶ;
                                r3.ᛴᛱᛲᛵ(r5, context2);
                                break;
                            default:
                                ᛴᛳᲁᛱ r8 = ᛴᛳᲁᛱ.ᲁᛱᲇᛳ;
                                Context context3 = r0.ᛴᛱᛲᛵ.getContext();
                                ᛲᲁᛴᛸ r11 = ᛶᛱᛴᛶ.ᲇᛸᛵᛶ;
                                r3.ᛴᛱᛲᛵ(r8, context3);
                                break;
                        }
                    }
                });
                r10.ᛷᲈᛸᲀ.setOnClickListener(new View.OnClickListener() { // from class: yyds.ᛷᛵᛵᛱ
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b5 = b3;
                        ᛶᛱᛴᛶ r1 = r6;
                        switch (b5) {
                            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                                ᛴᛳᲁᛱ r2 = ᛴᛳᲁᛱ.ᲁᲈᛳᛸ;
                                ᛲᲁᛴᛸ r0 = ᛶᛱᛴᛶ.ᲇᛸᛵᛶ;
                                r1.ᛲᛲᛸᲈ(r2);
                                break;
                            case 1:
                                ᛴᛳᲁᛱ r3 = ᛴᛳᲁᛱ.ᛶᛲᲁᲀ;
                                ᛲᲁᛴᛸ r4 = ᛶᛱᛴᛶ.ᲇᛸᛵᛶ;
                                r1.ᛲᛲᛸᲈ(r3);
                                break;
                            default:
                                ᛴᛳᲁᛱ r5 = ᛴᛳᲁᛱ.ᲁᛱᲇᛳ;
                                ᛲᲁᛴᛸ r8 = ᛶᛱᛴᛶ.ᲇᛸᛵᛶ;
                                r1.ᛲᛲᛸᲈ(r5);
                                break;
                        }
                    }
                });
                r10.ᛸᛳᛱᛷ.setOnClickListener(new View.OnClickListener() { // from class: yyds.ᛶᲇᲁᛸ
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b5 = b4;
                        ᲈᲈᛳᲁ r0 = r10;
                        ᛶᛱᛴᛶ r3 = r6;
                        switch (b5) {
                            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                                ᛴᛳᲁᛱ r4 = ᛴᛳᲁᛱ.ᲁᲈᛳᛸ;
                                Context context = r0.ᛴᛱᛲᛵ.getContext();
                                ᛲᲁᛴᛸ r1 = ᛶᛱᛴᛶ.ᲇᛸᛵᛶ;
                                r3.ᛴᛱᛲᛵ(r4, context);
                                break;
                            case 1:
                                ᛴᛳᲁᛱ r5 = ᛴᛳᲁᛱ.ᛶᛲᲁᲀ;
                                Context context2 = r0.ᛴᛱᛲᛵ.getContext();
                                ᛲᲁᛴᛸ r2 = ᛶᛱᛴᛶ.ᲇᛸᛵᛶ;
                                r3.ᛴᛱᛲᛵ(r5, context2);
                                break;
                            default:
                                ᛴᛳᲁᛱ r8 = ᛴᛳᲁᛱ.ᲁᛱᲇᛳ;
                                Context context3 = r0.ᛴᛱᛲᛵ.getContext();
                                ᛲᲁᛴᛸ r11 = ᛶᛱᛴᛶ.ᲇᛸᛵᛶ;
                                r3.ᛴᛱᛲᛵ(r8, context3);
                                break;
                        }
                    }
                });
                r10.ᲁᲈᛳᛸ.setOnClickListener(new View.OnClickListener() { // from class: yyds.ᛷᛵᛵᛱ
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b5 = b4;
                        ᛶᛱᛴᛶ r1 = r6;
                        switch (b5) {
                            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                                ᛴᛳᲁᛱ r2 = ᛴᛳᲁᛱ.ᲁᲈᛳᛸ;
                                ᛲᲁᛴᛸ r0 = ᛶᛱᛴᛶ.ᲇᛸᛵᛶ;
                                r1.ᛲᛲᛸᲈ(r2);
                                break;
                            case 1:
                                ᛴᛳᲁᛱ r3 = ᛴᛳᲁᛱ.ᛶᛲᲁᲀ;
                                ᛲᲁᛴᛸ r4 = ᛶᛱᛴᛶ.ᲇᛸᛵᛶ;
                                r1.ᛲᛲᛸᲈ(r3);
                                break;
                            default:
                                ᛴᛳᲁᛱ r5 = ᛴᛳᲁᛱ.ᲁᛱᲇᛳ;
                                ᛲᲁᛴᛸ r8 = ᛶᛱᛴᛶ.ᲇᛸᛵᛶ;
                                r1.ᛲᛲᛸᲈ(r5);
                                break;
                        }
                    }
                });
                break;
            case 1:
                ᛳᲇᛶᛲ r11 = (ᛳᲇᛶᛲ) r9;
                final SeekBar seekBar = r11.ᛲᛲᛸᲈ;
                final TextView textView = r11.ᲁᲈᲁᛶ;
                ((ᛶᲀᛳᛲ) obj).ᛴᛱᛲᛵ = seekBar;
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                seekBar.setProgress((int) (ᛷᛸᛵᛴ.ᛶᛱᲇᛶ() * 10.0f));
                textView.setText(ᲁᛸᛵᛴ.ᲁᲈᛳᛸ(new Object[]{Float.valueOf(ᛷᛸᛵᛴ.ᛶᛱᲇᛶ())}, 1, "%.1f", -342421107380224L).concat("x"));
                seekBar.setOnSeekBarChangeListener(new ᛶᲈᲇᲀ(textView, b2));
                ((TextView) view.findViewById(1711867023)).setOnClickListener(new View.OnClickListener() { // from class: yyds.ᛲᛸᲀᛳ
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b5 = b2;
                        TextView textView2 = textView;
                        SeekBar seekBar2 = seekBar;
                        switch (b5) {
                            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                                seekBar2.setProgress(5);
                                textView2.setText("0.5x");
                                break;
                            case 1:
                                seekBar2.setProgress(10);
                                textView2.setText("1.0x");
                                break;
                            case 2:
                                seekBar2.setProgress(15);
                                textView2.setText("1.5x");
                                break;
                            case 3:
                                seekBar2.setProgress(20);
                                textView2.setText("2.0x");
                                break;
                            default:
                                seekBar2.setProgress(30);
                                textView2.setText("3.0x");
                                break;
                        }
                    }
                });
                ((TextView) view.findViewById(1711867024)).setOnClickListener(new View.OnClickListener() { // from class: yyds.ᛲᛸᲀᛳ
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b5 = b3;
                        TextView textView2 = textView;
                        SeekBar seekBar2 = seekBar;
                        switch (b5) {
                            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                                seekBar2.setProgress(5);
                                textView2.setText("0.5x");
                                break;
                            case 1:
                                seekBar2.setProgress(10);
                                textView2.setText("1.0x");
                                break;
                            case 2:
                                seekBar2.setProgress(15);
                                textView2.setText("1.5x");
                                break;
                            case 3:
                                seekBar2.setProgress(20);
                                textView2.setText("2.0x");
                                break;
                            default:
                                seekBar2.setProgress(30);
                                textView2.setText("3.0x");
                                break;
                        }
                    }
                });
                ((TextView) view.findViewById(1711867025)).setOnClickListener(new View.OnClickListener() { // from class: yyds.ᛲᛸᲀᛳ
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b5 = b4;
                        TextView textView2 = textView;
                        SeekBar seekBar2 = seekBar;
                        switch (b5) {
                            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                                seekBar2.setProgress(5);
                                textView2.setText("0.5x");
                                break;
                            case 1:
                                seekBar2.setProgress(10);
                                textView2.setText("1.0x");
                                break;
                            case 2:
                                seekBar2.setProgress(15);
                                textView2.setText("1.5x");
                                break;
                            case 3:
                                seekBar2.setProgress(20);
                                textView2.setText("2.0x");
                                break;
                            default:
                                seekBar2.setProgress(30);
                                textView2.setText("3.0x");
                                break;
                        }
                    }
                });
                final byte b5 = 3;
                ((TextView) view.findViewById(1711867026)).setOnClickListener(new View.OnClickListener() { // from class: yyds.ᛲᛸᲀᛳ
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b6 = b5;
                        TextView textView2 = textView;
                        SeekBar seekBar2 = seekBar;
                        switch (b6) {
                            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                                seekBar2.setProgress(5);
                                textView2.setText("0.5x");
                                break;
                            case 1:
                                seekBar2.setProgress(10);
                                textView2.setText("1.0x");
                                break;
                            case 2:
                                seekBar2.setProgress(15);
                                textView2.setText("1.5x");
                                break;
                            case 3:
                                seekBar2.setProgress(20);
                                textView2.setText("2.0x");
                                break;
                            default:
                                seekBar2.setProgress(30);
                                textView2.setText("3.0x");
                                break;
                        }
                    }
                });
                final byte b6 = 4;
                ((TextView) view.findViewById(1711867027)).setOnClickListener(new View.OnClickListener() { // from class: yyds.ᛲᛸᲀᛳ
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b7 = b6;
                        TextView textView2 = textView;
                        SeekBar seekBar2 = seekBar;
                        switch (b7) {
                            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                                seekBar2.setProgress(5);
                                textView2.setText("0.5x");
                                break;
                            case 1:
                                seekBar2.setProgress(10);
                                textView2.setText("1.0x");
                                break;
                            case 2:
                                seekBar2.setProgress(15);
                                textView2.setText("1.5x");
                                break;
                            case 3:
                                seekBar2.setProgress(20);
                                textView2.setText("2.0x");
                                break;
                            default:
                                seekBar2.setProgress(30);
                                textView2.setText("3.0x");
                                break;
                        }
                    }
                });
                break;
            case 2:
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᛵᲇᛴᲇ(view);
                ((TextView) obj).setOnClickListener(new ᲀᲈᛳᲀ((ᛱᛷᲇᛸ) r7, (byte) 2));
                break;
            default:
                ᛲᛱᲀᛸ r12 = (ᛲᛱᲀᛸ) r9;
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                Set set = (Set) ᛷᛸᛵᛴ.ᛲᲀᲁᲇ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[222]);
                for (ᲇᲀᛶᛲ r8 : (List) obj) {
                    ((Switch) r8.ᛲᛲᛸᲈ).setChecked(set.contains((String) r8.ᛴᛱᛲᛵ));
                }
                RadioGroup radioGroup = r12.ᛲᛲᛸᲈ;
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                radioGroup.check(((Number) ᛷᛸᛵᛴ.ᛱᲁᛲᛱ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[223])).intValue() == 0 ? 1711867385 : 1711867383);
                break;
        }
    }
}
