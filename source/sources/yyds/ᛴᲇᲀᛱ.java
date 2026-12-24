package yyds;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.TypedValue;
import android.view.ViewGroup;
import com.bytedance.im.core.model.Message;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛴᲇᲀᛱ {
    public boolean ᛲᛲᛸᲈ;
    public CharSequence ᛴᛱᛲᛵ;
    public final ViewGroup ᛶᛴᛵᲁ;
    public Message ᛸᛲᛵᲁ;
    public int ᛸᛳᛱᛷ;
    public ᛲᲇᛵᛷ ᲀᛵᛵᲁ;
    public StaticLayout ᲁᲈᲁᛶ;
    public final TextPaint ᲇᛲᛲᛳ;
    public ᛵᲁᛶᛴ ᲇᛸᛵᛶ;
    public final ᛴᛳᛸᛶ ᲈᛵᲇᛶ;

    public ᛴᲇᲀᛱ(ViewGroup viewGroup) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1230306811580416L);
        this.ᛶᛴᛵᲁ = viewGroup;
        this.ᲈᛵᲇᛶ = new ᛴᛳᛸᛶ();
        this.ᲇᛲᛲᛳ = new TextPaint(1);
        this.ᛴᛱᛲᛵ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1230328286416896L);
        this.ᛸᛳᛱᛷ = -1;
    }

    public final boolean ᛶᛴᛵᲁ() {
        Object obj;
        String str;
        Object objValueOf;
        Integer num;
        int iArgb;
        Message message = this.ᛸᛲᛵᲁ;
        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
        long createdAt = (!ᛷᛸᛵᛴ.ᛵᛳᛲᛴ() || message == null) ? 0L : message.getCreatedAt();
        String str2 = ᛷᛸᛵᛴ.ᛲᛴᲁᛷ();
        ᲇᛸᛸᛲ.ᛶᛴᛵᲁ.getClass();
        ViewGroup viewGroup = this.ᛶᛴᛵᲁ;
        ᛵᲁᛶᛴ r1 = new ᛵᲁᛶᛴ(str2, ᛷᛸᛵᛴ.ᲁᲈᛳᛸ(), ᛲᛸᛸᛲ.ᛸᛲᛵᲁ(ᛷᛸᛵᛴ.ᛶᛲᲁᲀ(), 1, 100), ᲇᛸᛸᛲ.ᛸᛲᛵᲁ(viewGroup, message), message != null && message.isSelf(), createdAt);
        if (r1.equals(this.ᲇᛸᛵᛶ)) {
            return false;
        }
        this.ᲇᛸᛵᛶ = r1;
        long j = r1.ᛶᛴᛵᲁ;
        if (j > 0) {
            try {
                ᛸᛴᛸᛶ r0 = ᛸᛴᛸᛶ.ᛶᛴᛵᲁ;
                Long lValueOf = Long.valueOf(j);
                String str3 = r1.ᲈᛵᲇᛶ;
                r0.getClass();
                obj = ᛸᛴᛸᛶ.ᲈᛵᲇᛶ(lValueOf, str3);
            } catch (Throwable th) {
                obj = new ᛴᲇᛴᛶ(th);
            }
            if (obj instanceof ᛴᲇᛴᛶ) {
                obj = null;
            }
            str = (String) obj;
            if (str == null) {
                str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1230332581384192L);
            }
        } else {
            str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1230336876351488L);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (r1.ᲇᛲᛲᛳ) {
            spannableStringBuilder.append((CharSequence) ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1230341171318784L));
            spannableStringBuilder.setSpan(new ᲈᛷᛲᛷ(viewGroup.getResources().getDisplayMetrics().density), 0, spannableStringBuilder.length(), 33);
        }
        if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str)) {
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append((CharSequence) ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1230358351187968L));
            }
            spannableStringBuilder.append((CharSequence) str);
        }
        this.ᛴᛱᛲᛵ = spannableStringBuilder;
        this.ᛲᛲᛸᲈ = r1.ᛸᛲᛵᲁ;
        float fApplyDimension = TypedValue.applyDimension(2, r1.ᲇᛸᛵᛶ, viewGroup.getResources().getDisplayMetrics());
        TextPaint textPaint = this.ᲇᛲᛲᛳ;
        textPaint.setTextSize(fApplyDimension);
        ᛲᛱᛳᛴ r2 = ᛲᛱᛳᛴ.ᛲᛲᛸᲈ;
        Context context = viewGroup.getContext();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1230371236089856L);
        r2.getClass();
        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
        String str4 = ᛷᛸᛵᛴ.ᲁᲈᛳᛸ();
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str4)) {
            str4 = null;
        }
        if (str4 != null) {
            try {
                objValueOf = Integer.valueOf(Color.parseColor(str4));
            } catch (Throwable th2) {
                objValueOf = new ᛴᲇᛴᛶ(th2);
            }
            if (objValueOf instanceof ᛴᲇᛴᛶ) {
                objValueOf = null;
            }
            num = (Integer) objValueOf;
        } else {
            num = null;
        }
        if (num != null) {
            iArgb = num.intValue();
        } else {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{R.attr.textColorSecondary});
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1024998784897024L);
            try {
                int color = typedArrayObtainStyledAttributes.getColor(0, -7829368);
                iArgb = Color.argb((Color.alpha(color) * 210) / 255, Color.red(color), Color.green(color), Color.blue(color));
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th3) {
                typedArrayObtainStyledAttributes.recycle();
                throw th3;
            }
        }
        textPaint.setColor(iArgb);
        this.ᲁᲈᲁᛶ = null;
        this.ᛸᛳᛱᛷ = -1;
        this.ᲀᛵᛵᲁ = null;
        return true;
    }
}
