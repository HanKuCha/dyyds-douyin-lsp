package yyds;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.awemes.ui.ProgressParticleView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛷᛳᛳᲀ {
    public final int ᛶᛴᛵᲁ;
    public final Dialog ᛸᛲᛵᲁ;
    public final ᛱᛸᲁᛳ ᲇᛲᛲᛳ;
    public boolean ᲇᛸᛵᛶ;
    public final ᲀᛶᛱᲀ ᲈᛵᲇᛶ;

    public ᛷᛳᛳᲀ(Context context, int i, ᲀᛶᛱᲀ r25) {
        this.ᛶᛴᛵᲁ = i;
        this.ᲈᛵᲇᛶ = r25;
        Context topActivity = ActivityStack.getTopActivity();
        topActivity = topActivity == null ? context : topActivity;
        View viewInflate = ᲁᛸᛵᛴ.ᛸᛲᛵᲁ(ᛴᲁᲀᛱ.ᛶᛴᛵᲁ, topActivity, topActivity).inflate(1712062554, (ViewGroup) null, false);
        int i2 = 1711866094;
        TextView textView = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866094);
        if (textView != null) {
            i2 = 1711866834;
            ProgressBar progressBar = (ProgressBar) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866834);
            if (progressBar != null) {
                i2 = 1711866835;
                ProgressParticleView progressParticleView = (ProgressParticleView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866835);
                if (progressParticleView != null) {
                    i2 = 1711866836;
                    ProgressBar progressBar2 = (ProgressBar) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866836);
                    if (progressBar2 != null) {
                        i2 = 1711867217;
                        TextView textView2 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867217);
                        if (textView2 != null) {
                            i2 = 1711867218;
                            TextView textView3 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867218);
                            if (textView3 != null) {
                                i2 = 1711867219;
                                TextView textView4 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867219);
                                if (textView4 != null) {
                                    i2 = 1711867220;
                                    TextView textView5 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867220);
                                    if (textView5 != null) {
                                        i2 = 1711867221;
                                        TextView textView6 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867221);
                                        if (textView6 != null) {
                                            i2 = 1711867222;
                                            TextView textView7 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867222);
                                            if (textView7 != null) {
                                                i2 = 1711867223;
                                                TextView textView8 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867223);
                                                if (textView8 != null) {
                                                    i2 = 1711867224;
                                                    TextView textView9 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867224);
                                                    if (textView9 != null) {
                                                        FrameLayout frameLayout = (FrameLayout) viewInflate;
                                                        ᛱᛸᲁᛳ r8 = new ᛱᛸᲁᛳ(frameLayout, textView, progressBar, progressParticleView, progressBar2, textView2, textView3, textView4, textView5, textView6, textView7, textView8, textView9);
                                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-86612855230464L);
                                                        this.ᲇᛲᛲᛳ = r8;
                                                        ᛴᲁᲀᛱ.ᛵᲇᛴᲇ(frameLayout);
                                                        progressBar.setIndeterminateDrawable(new ᲀᛱᛶᛷ(topActivity.getColor(1711669366), topActivity.getColor(1711669384), new ᲀᛷᛳᛲ(2, progressParticleView, ProgressParticleView.class, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-403839139713024L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-403963693764608L), 0, (byte) 5)));
                                                        progressParticleView.ᲇᛲᛲᛳ(0.0f, true);
                                                        Dialog dialog = new Dialog(topActivity, R.style.Theme.Translucent.NoTitleBar);
                                                        dialog.setContentView(frameLayout);
                                                        dialog.setCancelable(false);
                                                        dialog.setCanceledOnTouchOutside(false);
                                                        dialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: yyds.ᛸᛱᲁᛲ
                                                            @Override // android.content.DialogInterface.OnKeyListener
                                                            public final boolean onKey(DialogInterface dialogInterface, int i3, KeyEvent keyEvent) {
                                                                if (i3 != 4 || keyEvent.getAction() != 1) {
                                                                    return false;
                                                                }
                                                                this.ᛴᛱᛲᛵ.ᛶᛴᛵᲁ();
                                                                return true;
                                                            }
                                                        });
                                                        this.ᛸᛲᛵᲁ = dialog;
                                                        Window window = dialog.getWindow();
                                                        if (window != null) {
                                                            window.setBackgroundDrawableResource(R.color.transparent);
                                                            window.setGravity(17);
                                                            window.setLayout(-1, -1);
                                                            window.addFlags(2);
                                                            window.setDimAmount(0.38f);
                                                            window.setWindowAnimations(R.style.Animation.Translucent);
                                                        }
                                                        textView9.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-86668689805312L) + i + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-86707344510976L));
                                                        textView.setOnClickListener(new ᛵᲇᛴᲇ(this, (byte) 14));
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
        ᛱᛶᲁᛸ.ᛶᛲᲁᲀ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1435606248329216L).concat(viewInflate.getResources().getResourceName(i2)));
        throw null;
    }

    public final void ᛶᛴᛵᲁ() {
        if (this.ᲇᛸᛵᛶ) {
            return;
        }
        this.ᲇᛸᛵᛶ = true;
        ᛱᛸᲁᛳ r0 = this.ᲇᛲᛲᛳ;
        TextView textView = r0.ᲁᲈᲁᛶ;
        TextView textView2 = r0.ᛲᛲᛸᲈ;
        textView.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-87154021109760L));
        r0.ᛶᛲᲁᲀ.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-87171200978944L));
        textView2.setEnabled(false);
        textView2.setAlpha(0.72f);
        textView2.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-87214150651904L));
        this.ᲈᛵᲇᛶ.ᲈᛵᲇᛶ();
    }

    public final void ᲇᛲᛲᛳ(float f) {
        int i = this.ᛶᛴᛵᲁ;
        float f2 = i > 0 ? ᛲᛸᛸᛲ.ᲇᛲᛲᛳ(f / i, 0.0f, 1.0f) : 1.0f;
        ᛱᛸᲁᛳ r3 = this.ᲇᛲᛲᛳ;
        ((ProgressBar) r3.ᛸᛳᛶᲁ).setProgress(ᛶᛵᲈ.ᲇᛵᲀᛷ(1000.0f * f2), true);
        r3.ᛲᛴᲁᛷ.setText(ᛳᛲᛵᲁ.ᲀᛵᛵᲁ(f2));
    }

    public final void ᲈᛵᲇᛶ(int i, int i2) {
        int i3 = i - i2;
        if (i3 < 0) {
            i3 = 0;
        }
        ᛱᛸᲁᛳ r1 = this.ᲇᛲᛲᛳ;
        r1.ᲁᛱᲇᛳ.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-87046646927360L) + i2 + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-87063826796544L) + i3);
        TextView textView = (TextView) r1.ᲇᲈᛱᛵ;
        StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-87093891567616L));
        int i4 = this.ᛶᛴᛵᲁ;
        if (i > i4) {
            i = i4;
        }
        sb.append(i);
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-87115366404096L));
        sb.append(i4);
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-87132546273280L));
        textView.setText(sb.toString());
    }
}
