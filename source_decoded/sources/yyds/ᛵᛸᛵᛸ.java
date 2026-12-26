package yyds;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;
import com.ss.android.ugc.aweme.utils.ActivityStack;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛵᛸᛵᛸ implements View.OnClickListener {
    public final /* synthetic */ ᛱᛷᲇᛸ ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ Context ᲁᲈᲁᛶ;

    public /* synthetic */ ᛵᛸᛵᛸ(Context context, ᛱᛷᲇᛸ r3) {
        this.ᛴᛱᛲᛵ = (byte) 2;
        this.ᲁᲈᲁᛶ = context;
        this.ᛲᛲᛸᲈ = r3;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00d2 A[PHI: r1
  0x00d2: PHI (r1v30 int) = (r1v29 int), (r1v32 int), (r1v33 int) binds: [B:7:0x003a, B:9:0x0046, B:11:0x0052] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:68:0x01fe A[PHI: r2
  0x01fe: PHI (r2v26 int) = 
  (r2v25 int)
  (r2v27 int)
  (r2v28 int)
  (r2v29 int)
  (r2v30 int)
  (r2v31 int)
  (r2v32 int)
  (r2v33 int)
  (r2v34 int)
  (r2v35 int)
  (r2v36 int)
  (r2v37 int)
 binds: [B:34:0x010a, B:36:0x0116, B:38:0x0122, B:40:0x012e, B:42:0x013a, B:44:0x0146, B:46:0x0152, B:48:0x015f, B:50:0x016c, B:52:0x0179, B:54:0x0186, B:56:0x0193] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.ᛴᛱᛲᛵ;
        int i = 1711866587;
        int i2 = 1711866464;
        Context context = this.ᲁᲈᲁᛶ;
        ᛱᛷᲇᛸ r0 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                r0.ᛶᛵ();
                ᲀᛴᛷ.ᛶᛴᛵᲁ.getClass();
                if (!ᛵᛱᛶᲀ.ᛶᛴᛵᲁ("homeOpacityDialog")) {
                    View viewInflate = ᛱᲇᲀᲈ.ᛶᛴᛵᲁ(context).inflate(1712062546, (ViewGroup) null, false);
                    TextView textView = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866030);
                    if (textView != null) {
                        FrameLayout frameLayout = (FrameLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866464);
                        if (frameLayout != null) {
                            ImageView imageView = (ImageView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866587);
                            if (imageView != null) {
                                i = 1711866648;
                                LinearLayout linearLayout = (LinearLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866648);
                                if (linearLayout != null) {
                                    i = 1711866780;
                                    TextView textView2 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866780);
                                    if (textView2 != null) {
                                        i = 1711866781;
                                        TextView textView3 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866781);
                                        if (textView3 != null) {
                                            i = 1711866782;
                                            TextView textView4 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866782);
                                            if (textView4 != null) {
                                                i = 1711866783;
                                                TextView textView5 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866783);
                                                if (textView5 != null) {
                                                    i = 1711866940;
                                                    SeekBar seekBar = (SeekBar) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866940);
                                                    if (seekBar != null) {
                                                        i = 1711866941;
                                                        SeekBar seekBar2 = (SeekBar) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866941);
                                                        if (seekBar2 != null) {
                                                            i = 1711866942;
                                                            SeekBar seekBar3 = (SeekBar) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866942);
                                                            if (seekBar3 != null) {
                                                                i = 1711866943;
                                                                SeekBar seekBar4 = (SeekBar) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866943);
                                                                if (seekBar4 != null) {
                                                                    i = 1711866944;
                                                                    SeekBar seekBar5 = (SeekBar) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866944);
                                                                    if (seekBar5 != null) {
                                                                        i = 1711866946;
                                                                        SeekBar seekBar6 = (SeekBar) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866946);
                                                                        if (seekBar6 != null) {
                                                                            i = 1711866949;
                                                                            SeekBar seekBar7 = (SeekBar) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866949);
                                                                            if (seekBar7 != null) {
                                                                                i = 1711867061;
                                                                                Switch r24 = (Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867061);
                                                                                if (r24 != null) {
                                                                                    i = 1711867062;
                                                                                    LinearLayout linearLayout2 = (LinearLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867062);
                                                                                    if (linearLayout2 != null) {
                                                                                        i = 1711867146;
                                                                                        TextView textView6 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867146);
                                                                                        if (textView6 != null) {
                                                                                            i = 1711867420;
                                                                                            TextView textView7 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867420);
                                                                                            if (textView7 != null) {
                                                                                                i = 1711867421;
                                                                                                SeekBar seekBar8 = (SeekBar) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867421);
                                                                                                if (seekBar8 != null) {
                                                                                                    i = 1711867422;
                                                                                                    TextView textView8 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867422);
                                                                                                    if (textView8 != null) {
                                                                                                        LinearLayout linearLayout3 = (LinearLayout) viewInflate;
                                                                                                        ᛸᲇᛴᲁ r7 = new ᛸᲇᛴᲁ(linearLayout3, textView, frameLayout, imageView, linearLayout, textView2, textView3, textView4, textView5, seekBar, seekBar2, seekBar3, seekBar4, seekBar5, seekBar6, seekBar7, r24, linearLayout2, textView6, textView7, seekBar8, textView8);
                                                                                                        ᛷᛷᲈᛸ r1 = new ᛷᛷᲈᛸ(ActivityStack.getTopActivity());
                                                                                                        r1.ᛲᛲᛸᲈ = "homeOpacityDialog";
                                                                                                        r1.ᛴᛱᛲᛵ(linearLayout3);
                                                                                                        r1.ᲁᲈᲁᛶ();
                                                                                                        r1.ᛲᛲᛸᲈ();
                                                                                                        r1.ᲀᛵᛵᲁ = new ᲇᛷᛱᛷ(context, r7);
                                                                                                        r1.ᛷᲈᛸᲀ();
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
                                }
                            }
                        } else {
                            i = 1711866464;
                        }
                    } else {
                        i = 1711866030;
                    }
                    ᛱᛶᲁᛸ.ᛶᛲᲁᲀ("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
                }
                break;
            case 1:
                r0.ᛶᛵ();
                try {
                    ᛶᲀᲇᛶ.ᲈᛶᛱᛳ(context, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-432508046413824L));
                } catch (Exception e) {
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("打开我的评论失败", e);
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("我的评论页面暂不可用");
                    return;
                }
                break;
            case 2:
                ᲈᲇᲀᛶ r2 = new ᲈᲇᲀᛶ((byte) 1);
                r0.ᛶᛵ();
                View viewInflate2 = ᛱᲇᲀᲈ.ᛶᛴᛵᲁ(context).inflate(1712062567, (ViewGroup) null, false);
                int i3 = 1711866096;
                ImageView imageView2 = (ImageView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate2, 1711866096);
                if (imageView2 != null) {
                    i3 = 1711866129;
                    Button button = (Button) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate2, 1711866129);
                    if (button != null) {
                        i3 = 1711866140;
                        Button button2 = (Button) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate2, 1711866140);
                        if (button2 != null) {
                            i3 = 1711866144;
                            Button button3 = (Button) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate2, 1711866144);
                            if (button3 != null) {
                                i3 = 1711866145;
                                Button button4 = (Button) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate2, 1711866145);
                                if (button4 != null) {
                                    i3 = 1711866155;
                                    Button button5 = (Button) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate2, 1711866155);
                                    if (button5 != null) {
                                        i3 = 1711866156;
                                        Button button6 = (Button) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate2, 1711866156);
                                        if (button6 != null) {
                                            i3 = 1711866157;
                                            Button button7 = (Button) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate2, 1711866157);
                                            if (button7 != null) {
                                                i3 = 1711866158;
                                                Button button8 = (Button) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate2, 1711866158);
                                                if (button8 != null) {
                                                    i3 = 1711866405;
                                                    EditText editText = (EditText) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate2, 1711866405);
                                                    if (editText != null) {
                                                        i3 = 1711866410;
                                                        EditText editText2 = (EditText) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate2, 1711866410);
                                                        if (editText2 != null) {
                                                            i3 = 1711866411;
                                                            EditText editText3 = (EditText) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate2, 1711866411);
                                                            if (editText3 == null) {
                                                                i2 = i3;
                                                            } else if (((FrameLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate2, 1711866464)) != null) {
                                                                i2 = 1711866945;
                                                                SeekBar seekBar9 = (SeekBar) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate2, 1711866945);
                                                                if (seekBar9 != null) {
                                                                    i2 = 1711866947;
                                                                    SeekBar seekBar10 = (SeekBar) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate2, 1711866947);
                                                                    if (seekBar10 != null) {
                                                                        i2 = 1711866948;
                                                                        SeekBar seekBar11 = (SeekBar) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate2, 1711866948);
                                                                        if (seekBar11 != null) {
                                                                            i2 = 1711867059;
                                                                            Switch r25 = (Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate2, 1711867059);
                                                                            if (r25 != null) {
                                                                                LinearLayout linearLayout4 = (LinearLayout) viewInflate2;
                                                                                ᛱᛵᛳᛷ r8 = new ᛱᛵᛳᛷ(linearLayout4, imageView2, button, button2, button3, button4, button5, button6, button7, button8, editText, editText2, editText3, seekBar9, seekBar10, seekBar11, r25);
                                                                                ᛷᛷᲈᛸ r3 = new ᛷᛷᲈᛸ(ActivityStack.getTopActivity());
                                                                                r3.ᛴᛱᛲᛵ(linearLayout4);
                                                                                r3.ᛸᛳᛱᛷ(new ᛴᲀᲁᛴ());
                                                                                r3.ᲁᲈᲁᛶ();
                                                                                r3.ᛲᛲᛸᲈ();
                                                                                r3.ᲀᛵᛵᲁ = new ᛶᛴᛲᲀ(r8, context, r2);
                                                                                r3.ᛷᲈᛸᲀ();
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            i2 = i3;
                                                        }
                                                    } else {
                                                        i2 = i3;
                                                    }
                                                } else {
                                                    i2 = i3;
                                                }
                                            } else {
                                                i2 = i3;
                                            }
                                        } else {
                                            i2 = i3;
                                        }
                                    } else {
                                        i2 = i3;
                                    }
                                } else {
                                    i2 = i3;
                                }
                            } else {
                                i2 = i3;
                            }
                        } else {
                            i2 = i3;
                        }
                    } else {
                        i2 = i3;
                    }
                } else {
                    i2 = i3;
                }
                ᛱᛶᲁᛸ.ᛶᛲᲁᲀ("Missing required view with ID: ".concat(viewInflate2.getResources().getResourceName(i2)));
                break;
            case 3:
                r0.ᛶᛵ();
                ᛴᛳᛳᛵ.ᲀᛱᛶ(context);
                break;
            default:
                r0.ᛶᛵ();
                ᲀᛷᛳᛷ.ᛶᛴᛵᲁ.getClass();
                if (!ᛵᛱᛶᲀ.ᛶᛴᛵᲁ("videoMenuPreviewDialog")) {
                    View viewInflate3 = ᲁᛸᛵᛴ.ᛸᛲᛵᲁ(ᛴᲁᲀᛱ.ᛶᛴᛵᲁ, context, context).inflate(1712062568, (ViewGroup) null, false);
                    int i4 = 1711866127;
                    TextView textView9 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate3, 1711866127);
                    if (textView9 != null) {
                        i4 = 1711866130;
                        TextView textView10 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate3, 1711866130);
                        if (textView10 != null) {
                            i4 = 1711866136;
                            TextView textView11 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate3, 1711866136);
                            if (textView11 != null) {
                                FrameLayout frameLayout2 = (FrameLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate3, 1711866464);
                                if (frameLayout2 != null) {
                                    ImageView imageView3 = (ImageView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate3, 1711866587);
                                    if (imageView3 != null) {
                                        i = 1711866634;
                                        LinearLayout linearLayout5 = (LinearLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate3, 1711866634);
                                        if (linearLayout5 != null) {
                                            i = 1711866681;
                                            LinearLayout linearLayout6 = (LinearLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate3, 1711866681);
                                            if (linearLayout6 != null) {
                                                i = 1711867053;
                                                ScrollView scrollView = (ScrollView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate3, 1711867053);
                                                if (scrollView != null) {
                                                    i = 1711867305;
                                                    TextView textView12 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate3, 1711867305);
                                                    if (textView12 != null) {
                                                        i = 1711867306;
                                                        TextView textView13 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate3, 1711867306);
                                                        if (textView13 != null) {
                                                            LinearLayout linearLayout7 = (LinearLayout) viewInflate3;
                                                            ᲈᲁᛴᛳ r9 = new ᲈᲁᛴᛳ(linearLayout7, textView9, textView10, textView11, frameLayout2, imageView3, linearLayout5, linearLayout6, scrollView, textView12, textView13);
                                                            ᛷᛷᲈᛸ r4 = new ᛷᛷᲈᛸ(ActivityStack.getTopActivity());
                                                            r4.ᛲᛲᛸᲈ = "videoMenuPreviewDialog";
                                                            r4.ᛴᛱᛲᛵ(linearLayout7);
                                                            r4.ᲁᲈᲁᛶ();
                                                            r4.ᛲᛲᛸᲈ();
                                                            r4.ᲀᛵᛵᲁ = new ᲇᛱᛳᛶ(context, r9, (byte) 25);
                                                            r4.ᛷᲈᛸᲀ();
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    i = 1711866464;
                                }
                            } else {
                                i = i4;
                            }
                        } else {
                            i = i4;
                        }
                    } else {
                        i = i4;
                    }
                    ᛱᛶᲁᛸ.ᛶᛲᲁᲀ("Missing required view with ID: ".concat(viewInflate3.getResources().getResourceName(i)));
                }
                break;
        }
    }

    public /* synthetic */ ᛵᛸᛵᛸ(ᛱᛷᲇᛸ r1, Context context, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = r1;
        this.ᲁᲈᲁᛶ = context;
    }
}
