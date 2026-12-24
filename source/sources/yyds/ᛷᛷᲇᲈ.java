package yyds;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Insets;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowMetrics;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.awemes.ui.ProgressParticleView;
import java.io.File;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛷᛷᲇᲈ {
    public static final ᛱᲇᛵ ᛵᛷᛶ;
    public ᛷᛷᲈᛸ ᛲᛲᛸᲈ;
    public long ᛲᛴᲁᛷ;
    public final FrameLayout ᛴᛱᛲᛵ;
    public ValueAnimator ᛶᛲᲁᲀ;
    public final Context ᛶᛴᛵᲁ;
    public float ᛷᲈᛸᲀ;
    public final ᲇᲈᲀᛴ ᛸᛲᛵᲁ;
    public boolean ᛸᛳᛱᛷ;
    public boolean ᲀᛵᛵᲁ;
    public long ᲁᛱᲇᛳ;
    public float ᲁᲈᛳᛸ;
    public boolean ᲁᲈᲁᛶ;
    public final ᲇᛴᲀᲈ ᲇᛲᛲᛳ;
    public final ProgressParticleView ᲇᛸᛵᛶ;
    public double ᲇᲈᛱᛵ;
    public final ᛷᲀᛴᛱ ᲈᛵᲇᛶ;

    static {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-379559689588736L);
        ᛵᛷᛶ = new ᛱᲇᛵ((byte) 26);
    }

    public ᛷᛷᲇᲈ(Context context, String str, ᛷᲀᛴᛱ r25) {
        this.ᛶᛴᛵᲁ = context;
        this.ᲈᛵᲇᛶ = r25;
        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
        this.ᛸᛳᛱᛷ = ((Boolean) ᛷᛸᛵᛴ.ᛵᲁᲈᲁ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[117])).booleanValue();
        this.ᛲᛴᲁᛷ = -1L;
        final byte b = 0;
        View viewInflate = ᲁᛸᛵᛴ.ᛸᛲᛵᲁ(ᛴᲁᲀᛱ.ᛶᛴᛵᲁ, context, context).inflate(1712062538, (ViewGroup) null, false);
        int i = 1711866095;
        TextView textView = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866095);
        if (textView != null) {
            i = 1711866097;
            TextView textView2 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866097);
            if (textView2 != null) {
                i = 1711866126;
                ImageView imageView = (ImageView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866126);
                if (imageView != null) {
                    LinearLayout linearLayout = (LinearLayout) viewInflate;
                    i = 1711866629;
                    if (((LinearLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866629)) != null) {
                        i = 1711866838;
                        ProgressBar progressBar = (ProgressBar) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866838);
                        if (progressBar != null) {
                            i = 1711866842;
                            ProgressParticleView progressParticleView = (ProgressParticleView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866842);
                            if (progressParticleView != null) {
                                i = 1711867241;
                                TextView textView3 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867241);
                                if (textView3 != null) {
                                    i = 1711867242;
                                    if (((TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867242)) != null) {
                                        i = 1711867243;
                                        TextView textView4 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867243);
                                        if (textView4 != null) {
                                            i = 1711867244;
                                            TextView textView5 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867244);
                                            if (textView5 != null) {
                                                i = 1711867245;
                                                TextView textView6 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867245);
                                                if (textView6 != null) {
                                                    i = 1711867246;
                                                    TextView textView7 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867246);
                                                    if (textView7 != null) {
                                                        i = 1711867247;
                                                        if (((TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867247)) != null) {
                                                            i = 1711867248;
                                                            TextView textView8 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867248);
                                                            if (textView8 != null) {
                                                                i = 1711867249;
                                                                if (((TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867249)) != null) {
                                                                    ᲇᛴᲀᲈ r8 = new ᲇᛴᲀᲈ(linearLayout, textView, textView2, imageView, progressBar, progressParticleView, textView3, textView4, textView5, textView6, textView7, textView8);
                                                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-378181005086720L);
                                                                    this.ᲇᛲᛲᛳ = r8;
                                                                    ᛴᲁᲀᛱ.ᛵᲇᛴᲇ(linearLayout);
                                                                    ᲇᲈᲀᛴ r4 = new ᲇᲈᲀᛴ(context);
                                                                    r4.setVisibility(this.ᛸᛳᛱᛷ ? 0 : 8);
                                                                    r4.setOnClickListener(new View.OnClickListener(this) { // from class: yyds.ᛳᛳᲀᛳ
                                                                        public final /* synthetic */ ᛷᛷᲇᲈ ᛲᛲᛸᲈ;

                                                                        {
                                                                            this.ᛲᛲᛸᲈ = this;
                                                                        }

                                                                        @Override // android.view.View.OnClickListener
                                                                        public final void onClick(View view) throws Throwable {
                                                                            byte b2 = b;
                                                                            ᛷᛷᲇᲈ r3 = this.ᛲᛲᛸᲈ;
                                                                            switch (b2) {
                                                                                case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                                                                                    if (r3.ᛸᛳᛱᛷ) {
                                                                                        r3.ᛸᛳᛱᛷ = false;
                                                                                        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                                                                                        ᛷᛸᛵᛴ.ᛵᲁᲈᲁ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[117], Boolean.FALSE);
                                                                                        r3.ᛴᛱᛲᛵ(false);
                                                                                    }
                                                                                    break;
                                                                                case 1:
                                                                                    r3.ᛸᛲᛵᲁ();
                                                                                    break;
                                                                                case 2:
                                                                                    r3.ᛸᛲᛵᲁ();
                                                                                    break;
                                                                                default:
                                                                                    if (!r3.ᛸᛳᛱᛷ) {
                                                                                        r3.ᛸᛳᛱᛷ = true;
                                                                                        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                                                                                        ᛷᛸᛵᛴ.ᛵᲁᲈᲁ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[117], Boolean.TRUE);
                                                                                        r3.ᛴᛱᛲᛵ(true);
                                                                                    }
                                                                                    break;
                                                                            }
                                                                        }
                                                                    });
                                                                    this.ᛸᛲᛵᲁ = r4;
                                                                    FrameLayout frameLayout = new FrameLayout(context);
                                                                    frameLayout.addView(linearLayout, new FrameLayout.LayoutParams(-2, -2, 17));
                                                                    frameLayout.addView(r4, new FrameLayout.LayoutParams(-2, -2, 17));
                                                                    this.ᛴᛱᛲᛵ = frameLayout;
                                                                    String name = new File(str).getName();
                                                                    textView4.setText(ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(name) ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-378236839661568L) : name);
                                                                    textView6.setText(str);
                                                                    if (this.ᛸᛳᛱᛷ) {
                                                                        linearLayout.setVisibility(8);
                                                                    }
                                                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-378258314498048L);
                                                                    this.ᲇᛸᛵᛶ = progressParticleView;
                                                                    progressBar.setIndeterminateDrawable(new ᲀᛱᛶᛷ(context.getColor(1711669366), context.getColor(1711669384), new ᲀᛷᛳᛲ(2, progressParticleView, ProgressParticleView.class, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-376651996729344L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-376776550780928L), 0, (byte) 2)));
                                                                    final byte b2 = 1;
                                                                    progressBar.setIndeterminate(true);
                                                                    r4.ᲇᛲᛲᛳ(0.0f, true);
                                                                    progressParticleView.ᲇᛲᛲᛳ(0.0f, true);
                                                                    textView.setOnClickListener(new View.OnClickListener(this) { // from class: yyds.ᛳᛳᲀᛳ
                                                                        public final /* synthetic */ ᛷᛷᲇᲈ ᛲᛲᛸᲈ;

                                                                        {
                                                                            this.ᛲᛲᛸᲈ = this;
                                                                        }

                                                                        @Override // android.view.View.OnClickListener
                                                                        public final void onClick(View view) throws Throwable {
                                                                            byte b3 = b2;
                                                                            ᛷᛷᲇᲈ r3 = this.ᛲᛲᛸᲈ;
                                                                            switch (b3) {
                                                                                case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                                                                                    if (r3.ᛸᛳᛱᛷ) {
                                                                                        r3.ᛸᛳᛱᛷ = false;
                                                                                        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                                                                                        ᛷᛸᛵᛴ.ᛵᲁᲈᲁ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[117], Boolean.FALSE);
                                                                                        r3.ᛴᛱᛲᛵ(false);
                                                                                    }
                                                                                    break;
                                                                                case 1:
                                                                                    r3.ᛸᛲᛵᲁ();
                                                                                    break;
                                                                                case 2:
                                                                                    r3.ᛸᛲᛵᲁ();
                                                                                    break;
                                                                                default:
                                                                                    if (!r3.ᛸᛳᛱᛷ) {
                                                                                        r3.ᛸᛳᛱᛷ = true;
                                                                                        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                                                                                        ᛷᛸᛵᛴ.ᛵᲁᲈᲁ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[117], Boolean.TRUE);
                                                                                        r3.ᛴᛱᛲᛵ(true);
                                                                                    }
                                                                                    break;
                                                                            }
                                                                        }
                                                                    });
                                                                    final byte b3 = 2;
                                                                    textView2.setOnClickListener(new View.OnClickListener(this) { // from class: yyds.ᛳᛳᲀᛳ
                                                                        public final /* synthetic */ ᛷᛷᲇᲈ ᛲᛲᛸᲈ;

                                                                        {
                                                                            this.ᛲᛲᛸᲈ = this;
                                                                        }

                                                                        @Override // android.view.View.OnClickListener
                                                                        public final void onClick(View view) throws Throwable {
                                                                            byte b4 = b3;
                                                                            ᛷᛷᲇᲈ r3 = this.ᛲᛲᛸᲈ;
                                                                            switch (b4) {
                                                                                case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                                                                                    if (r3.ᛸᛳᛱᛷ) {
                                                                                        r3.ᛸᛳᛱᛷ = false;
                                                                                        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                                                                                        ᛷᛸᛵᛴ.ᛵᲁᲈᲁ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[117], Boolean.FALSE);
                                                                                        r3.ᛴᛱᛲᛵ(false);
                                                                                    }
                                                                                    break;
                                                                                case 1:
                                                                                    r3.ᛸᛲᛵᲁ();
                                                                                    break;
                                                                                case 2:
                                                                                    r3.ᛸᛲᛵᲁ();
                                                                                    break;
                                                                                default:
                                                                                    if (!r3.ᛸᛳᛱᛷ) {
                                                                                        r3.ᛸᛳᛱᛷ = true;
                                                                                        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                                                                                        ᛷᛸᛵᛴ.ᛵᲁᲈᲁ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[117], Boolean.TRUE);
                                                                                        r3.ᛴᛱᛲᛵ(true);
                                                                                    }
                                                                                    break;
                                                                            }
                                                                        }
                                                                    });
                                                                    final byte b4 = 3;
                                                                    imageView.setOnClickListener(new View.OnClickListener(this) { // from class: yyds.ᛳᛳᲀᛳ
                                                                        public final /* synthetic */ ᛷᛷᲇᲈ ᛲᛲᛸᲈ;

                                                                        {
                                                                            this.ᛲᛲᛸᲈ = this;
                                                                        }

                                                                        @Override // android.view.View.OnClickListener
                                                                        public final void onClick(View view) throws Throwable {
                                                                            byte b5 = b4;
                                                                            ᛷᛷᲇᲈ r3 = this.ᛲᛲᛸᲈ;
                                                                            switch (b5) {
                                                                                case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                                                                                    if (r3.ᛸᛳᛱᛷ) {
                                                                                        r3.ᛸᛳᛱᛷ = false;
                                                                                        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                                                                                        ᛷᛸᛵᛴ.ᛵᲁᲈᲁ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[117], Boolean.FALSE);
                                                                                        r3.ᛴᛱᛲᛵ(false);
                                                                                    }
                                                                                    break;
                                                                                case 1:
                                                                                    r3.ᛸᛲᛵᲁ();
                                                                                    break;
                                                                                case 2:
                                                                                    r3.ᛸᛲᛵᲁ();
                                                                                    break;
                                                                                default:
                                                                                    if (!r3.ᛸᛳᛱᛷ) {
                                                                                        r3.ᛸᛳᛱᛷ = true;
                                                                                        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                                                                                        ᛷᛸᛵᛴ.ᛵᲁᲈᲁ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[117], Boolean.TRUE);
                                                                                        r3.ᛴᛱᛲᛵ(true);
                                                                                    }
                                                                                    break;
                                                                            }
                                                                        }
                                                                    });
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
        ᛱᛶᲁᛸ.ᛶᛲᲁᲀ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1435743687282688L).concat(viewInflate.getResources().getResourceName(i)));
        throw null;
    }

    public final void ᛴᛱᛲᛵ(boolean z) {
        Object obj;
        ᛷᛷᲈᛸ r0 = this.ᛲᛲᛸᲈ;
        FrameLayout frameLayout = this.ᛴᛱᛲᛵ;
        int width = frameLayout.getWidth();
        int height = frameLayout.getHeight();
        byte b = 1;
        ᲇᲀᛶᛲ r5 = null;
        r5 = null;
        r5 = null;
        r5 = null;
        if (r0 != null && r0.ᛴᛱᛲᛵ && width > 0 && height > 0) {
            try {
                WindowManager.LayoutParams layoutParams = r0.ᲇᛸᛵᛶ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-378949804232704L);
                obj = new ᲇᲀᛶᛲ(Integer.valueOf(layoutParams.x + (width / 2)), Integer.valueOf(layoutParams.y + (height / 2)));
            } catch (Throwable th) {
                obj = new ᛴᲇᛴᛶ(th);
            }
            r5 = (ᲇᲀᛶᛲ) (obj instanceof ᛴᲇᛴᛶ ? null : obj);
        }
        ((LinearLayout) this.ᲇᛲᛲᛳ.ᛲᛲᛸᲈ).setVisibility(z ? 8 : 0);
        this.ᛸᛲᛵᲁ.setVisibility(z ? 0 : 8);
        if (r0 != null) {
            r0.ᲁᲈᛳᛸ();
            if (r5 != null) {
                frameLayout.post(new ᲇᛲᛷᛸ(this, r0, r5, b));
            }
        }
    }

    public final void ᛶᛴᛵᲁ(float f) {
        String str;
        float f2 = ᛲᛸᛸᛲ.ᲇᛲᛲᛳ(f, 0.0f, 1.0f);
        this.ᲁᲈᛳᛸ = f2;
        ᲇᛴᲀᲈ r0 = this.ᲇᛲᛲᛳ;
        ((ProgressBar) r0.ᲁᛱᲇᛳ).setProgress(ᛶᛵᲈ.ᲇᛵᲀᛷ(f2 * 1000.0f));
        TextView textView = (TextView) r0.ᲁᲈᛳᛸ;
        double d = ((double) this.ᲁᲈᛳᛸ) * 100.0d;
        ᛵᛷᛶ.getClass();
        double d2 = ᛲᛸᛸᛲ.ᲈᛵᲇᛶ(d, 0.0d, 100.0d);
        if (d2 >= 99.95d) {
            str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-386891198763008L);
        } else {
            str = String.format(Locale.getDefault(), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-386912673599488L), Arrays.copyOf(new Object[]{Double.valueOf(d2)}, 1));
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-386942738370560L);
        }
        textView.setText(str);
        this.ᛸᛲᛵᲁ.ᲇᛲᛲᛳ(this.ᲁᲈᛳᛸ, false);
        this.ᲇᛸᛵᛶ.ᲇᛲᛲᛳ(this.ᲁᲈᛳᛸ, false);
    }

    public final void ᛸᛲᛵᲁ() throws Throwable {
        if (this.ᲁᲈᲁᛶ) {
            return;
        }
        this.ᲁᲈᲁᛶ = true;
        ᲇᛴᲀᲈ r0 = this.ᲇᛲᛲᛳ;
        TextView textView = (TextView) r0.ᲀᛵᛵᲁ;
        TextView textView2 = (TextView) r0.ᲁᲈᲁᛶ;
        textView.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-378786595475456L));
        ((TextView) r0.ᛷᲈᛸᲀ).setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-378803775344640L));
        ((TextView) r0.ᛸᛳᛱᛷ).setEnabled(false);
        textView2.setEnabled(false);
        textView2.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-378833840115712L));
        textView2.setAlpha(0.72f);
        this.ᲈᛵᲇᛶ.ᲈᛵᲇᛶ();
    }

    public final Rect ᲇᛲᛲᛳ() {
        DisplayMetrics displayMetrics = this.ᛶᛴᛵᲁ.getResources().getDisplayMetrics();
        Rect rect = new Rect(0, 0, displayMetrics.widthPixels, displayMetrics.heightPixels);
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity != null) {
            try {
                WindowMetrics currentWindowMetrics = topActivity.getWindowManager().getCurrentWindowMetrics();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-379039998545920L);
                Insets insetsIgnoringVisibility = currentWindowMetrics.getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout());
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-379164552597504L);
                int iWidth = currentWindowMetrics.getBounds().width();
                int iHeight = currentWindowMetrics.getBounds().height();
                int i = insetsIgnoringVisibility.left;
                int i2 = insetsIgnoringVisibility.top;
                int i3 = iWidth - insetsIgnoringVisibility.right;
                if (i3 < i) {
                    i3 = i;
                }
                int i4 = iHeight - insetsIgnoringVisibility.bottom;
                if (i4 < i2) {
                    i4 = i2;
                }
                return new Rect(i, i2, i3, i4);
            } catch (Exception unused) {
            }
        }
        return rect;
    }

    public final void ᲇᛸᛵᛶ() {
        ᛷᛷᲈᛸ r3 = this.ᛲᛲᛸᲈ;
        if (r3 == null || !r3.ᛴᛱᛲᛵ) {
            return;
        }
        try {
            WindowManager.LayoutParams layoutParams = r3.ᲇᛸᛵᛶ;
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-378851019984896L);
            ᛷᛸᛵᛴ r0 = ᛷᛸᛵᛴ.ᛶᛴᛵᲁ;
            StringBuilder sb = new StringBuilder();
            sb.append(layoutParams.x);
            sb.append(',');
            sb.append(layoutParams.y);
            String string = sb.toString();
            r0.getClass();
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-15522556547072L);
            ᛷᛸᛵᛴ.ᛴᛳᛶᲇ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[118], string);
        } catch (Exception unused) {
        }
    }

    public final ᲇᲀᛶᛲ ᲈᛵᲇᛶ(int i, int i2, int i3, int i4) {
        Rect rect = ᲇᛲᛲᛳ();
        int i5 = rect.right - i3;
        int i6 = rect.left;
        if (i5 < i6) {
            i5 = i6;
        }
        int i7 = rect.bottom - i4;
        int i8 = rect.top;
        if (i7 < i8) {
            i7 = i8;
        }
        return new ᲇᲀᛶᛲ(Integer.valueOf(ᛲᛸᛸᛲ.ᛸᛲᛵᲁ(i, i6, i5)), Integer.valueOf(ᛲᛸᛸᛲ.ᛸᛲᛵᲁ(i2, rect.top, i7)));
    }
}
