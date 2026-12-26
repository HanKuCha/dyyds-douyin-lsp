package yyds;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.Space;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᲁᛳᛳ extends BaseAdapter {
    public List ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public ᛷᲁᲁᛶ ᛸᛳᛱᛷ;
    public ᛱᛴᲀᲁ ᲀᛵᛵᲁ;
    public Context ᲁᲈᲁᛶ;

    @Override // android.widget.Adapter
    public final int getCount() {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                break;
        }
        return this.ᛲᛲᛸᲈ.size();
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                break;
        }
        return (CharSequence) this.ᛲᛲᛸᲈ.get(i);
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        byte b = this.ᛴᛱᛲᛵ;
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:77:0x028d  */
    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        ᲁᲁᲁᛴ r8;
        View viewInflate;
        boolean z;
        ᛷᛵᛵᲇ r9;
        View viewInflate2;
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                Context context = this.ᲁᲈᲁᛶ;
                ᛴᲈᲁᛷ r6 = (ᛴᲈᲁᛷ) this.ᲀᛵᛵᲁ;
                if (view == null) {
                    r8 = new ᲁᲁᲁᛴ();
                    LayoutInflater layoutInflater = ᲈᛳᛷᛷ.ᲇᲈᛱᛵ(context);
                    r6.ᲇᲈᛱᛵ.getClass();
                    r6.ᲇᲈᛱᛵ.getClass();
                    r6.ᛲᲀᛳᛶ();
                    getCount();
                    viewInflate = layoutInflater.inflate(1712062588, (ViewGroup) null);
                    r8.ᛶᛴᛵᲁ = (ImageView) viewInflate.findViewById(1711866515);
                    r8.ᲈᛵᲇᛶ = (ImageView) viewInflate.findViewById(1711866516);
                    r8.ᲇᛲᛲᛳ = (TextView) viewInflate.findViewById(1711867345);
                    r8.ᛸᛲᛵᲁ = (Space) viewInflate.findViewById(1711867017);
                    viewInflate.setTag(r8);
                } else {
                    r8 = (ᲁᲁᲁᛴ) view.getTag();
                    viewInflate = view;
                }
                ArrayList arrayList = r6.ᛵᛵᛴ;
                ᲁᛳᲀᛸ r4 = r6.ᲇᲈᛱᛵ;
                int iIntValue = (arrayList == null || i < 0 || i >= arrayList.size()) ? i : ((Integer) r6.ᛵᛵᛴ.get(i)).intValue();
                Boolean bool = (Boolean) r6.ᲀᛷᛲᲈ.get(Integer.valueOf(iIntValue));
                if (bool == null ? true : bool.booleanValue()) {
                    viewInflate.setAlpha(1.0f);
                } else {
                    viewInflate.setAlpha(0.4f);
                }
                int i2 = r6.ᲈᲇᛱᲀ;
                if (i2 == 2) {
                    ImageView imageView = r8.ᲈᛵᲇᛶ;
                    if (imageView == null) {
                        z = false;
                    } else if (r6.ᛷᲇᛲᛷ == iIntValue) {
                        imageView.setVisibility(0);
                        r4.getClass();
                        r6.ᛲᲀᛳᛶ();
                        r8.ᲈᛵᲇᛶ.setImageResource(1712128006);
                        z = false;
                    } else {
                        r4.getClass();
                        r6.ᛲᲀᛳᛶ();
                        r8.ᲈᛵᲇᛶ.setVisibility(0);
                        r8.ᲈᛵᲇᛶ.setImageResource(1712128005);
                        z = false;
                    }
                } else if (i2 != 3) {
                    z = false;
                    r8.ᲈᛵᲇᛶ.setVisibility(8);
                } else if (r8.ᲈᛵᲇᛶ == null) {
                    z = false;
                } else if (r6.ᛲᲁᛷᛶ.contains(Integer.valueOf(iIntValue))) {
                    z = false;
                    r8.ᲈᛵᲇᛶ.setVisibility(0);
                    r4.getClass();
                    r6.ᛲᲀᛳᛶ();
                    r8.ᲈᛵᲇᛶ.setImageResource(1712128003);
                } else {
                    z = false;
                    r4.getClass();
                    r6.ᛲᲀᛳᛶ();
                    r8.ᲈᛵᲇᛶ.setVisibility(0);
                    r8.ᲈᛵᲇᛶ.setImageResource(1712128004);
                }
                r4.getClass();
                r4.getClass();
                r6.ᛲᲀᛳᛶ();
                CharSequence charSequence = (CharSequence) this.ᛲᛲᛸᲈ.get(i);
                r6.ᛲᲀᛳᛶ();
                r4.getClass();
                r4.getClass();
                r6.ᛲᲀᛳᛶ();
                r4.getClass();
                int i3 = r6.ᛲᲀᛳᛶ() ? 1711669303 : 1711669559;
                if (charSequence != null) {
                    if (this.ᛸᛳᛱᛷ == null) {
                        ᛷᲁᲁᛶ r10 = new ᛷᲁᲁᛶ();
                        if (r8.ᲇᛲᛲᛳ.getEllipsize() == TextUtils.TruncateAt.END) {
                            z = true;
                        }
                        r10.ᛴᛱᛲᛵ = z;
                        r10.ᲇᛲᛲᛳ = r8.ᲇᛲᛲᛳ.getTextColors().getDefaultColor();
                        r10.ᛸᛲᛵᲁ = r8.ᲇᛲᛲᛳ.getPaint().isFakeBoldText();
                        r10.ᛶᛴᛵᲁ = (int) ((r8.ᲇᛲᛲᛳ.getTextSize() / context.getResources().getDisplayMetrics().density) + 0.5f);
                        r10.ᲈᛵᲇᛶ = r8.ᲇᛲᛲᛳ.getGravity();
                        r10.ᲇᛸᛵᛶ = r8.ᲇᛲᛲᛳ.getMaxLines();
                        this.ᛸᛳᛱᛷ = r10;
                    }
                    r8.ᲇᛲᛲᛳ.setText(charSequence);
                    r8.ᲇᛲᛲᛳ.setTextColor(context.getResources().getColor(i3));
                    WeakReference weakReference = ᛱᲇᲇᲈ.ᛶᛴᛵᲁ;
                    if (r8.ᲈᛵᲇᛶ != null) {
                        r4.getClass();
                        r4.getClass();
                        r6.ᛲᲀᛳᛶ();
                        r8.ᲈᛵᲇᛶ.setImageTintList(null);
                    }
                    r8.ᛶᛴᛵᲁ.setVisibility(8);
                    Space space = r8.ᛸᛲᛵᲁ;
                    if (space != null) {
                        space.setVisibility(8);
                    }
                }
                return viewInflate;
            default:
                Context context2 = this.ᲁᲈᲁᛶ;
                ᛱᲈᲈ r11 = (ᛱᲈᲈ) this.ᲀᛵᛵᲁ;
                if (view == null) {
                    r9 = new ᛷᛵᛵᲇ();
                    LayoutInflater layoutInflater2 = ᲈᛳᛷᛷ.ᲇᲈᛱᛵ(context2);
                    r11.ᲇᲈᛱᛵ.getClass();
                    r11.ᲇᲈᛱᛵ.getClass();
                    r11.ᛲᲀᛳᛶ();
                    getCount();
                    viewInflate2 = layoutInflater2.inflate(1712062588, (ViewGroup) null);
                    r9.ᛶᛴᛵᲁ = (ImageView) viewInflate2.findViewById(1711866515);
                    r9.ᲈᛵᲇᛶ = (ImageView) viewInflate2.findViewById(1711866516);
                    r9.ᲇᛲᛲᛳ = (TextView) viewInflate2.findViewById(1711867345);
                    r9.ᛸᛲᛵᲁ = (Space) viewInflate2.findViewById(1711867017);
                    viewInflate2.setTag(r9);
                } else {
                    r9 = (ᛷᛵᛵᲇ) view.getTag();
                    viewInflate2 = view;
                }
                r11.getClass();
                ᲁᛳᲀᛸ r3 = r11.ᲇᲈᛱᛵ;
                Boolean bool2 = (Boolean) r11.ᲀᛷᛲᲈ.get(Integer.valueOf(i));
                if (bool2 == null ? true : bool2.booleanValue()) {
                    viewInflate2.setAlpha(1.0f);
                } else {
                    viewInflate2.setAlpha(0.4f);
                }
                int i4 = r11.ᲈᛵᛷᛶ;
                if (i4 == 2) {
                    ImageView imageView2 = r9.ᲈᛵᲇᛶ;
                    if (imageView2 != null) {
                        if (r11.ᛷᲇᛲᛷ == i) {
                            imageView2.setVisibility(0);
                            r3.getClass();
                            r11.ᛲᲀᛳᛶ();
                            r9.ᲈᛵᲇᛶ.setImageResource(1712128006);
                        } else {
                            r3.getClass();
                            r11.ᛲᲀᛳᛶ();
                            r9.ᲈᛵᲇᛶ.setVisibility(0);
                            r9.ᲈᛵᲇᛶ.setImageResource(1712128005);
                        }
                    }
                } else if (i4 != 3) {
                    r9.ᲈᛵᲇᛶ.setVisibility(8);
                } else if (r9.ᲈᛵᲇᛶ != null) {
                    if (r11.ᛲᲁᛷᛶ.contains(Integer.valueOf(i))) {
                        r9.ᲈᛵᲇᛶ.setVisibility(0);
                        r3.getClass();
                        r11.ᛲᲀᛳᛶ();
                        r9.ᲈᛵᲇᛶ.setImageResource(1712128003);
                    } else {
                        r3.getClass();
                        r11.ᛲᲀᛳᛶ();
                        r9.ᲈᛵᲇᛶ.setVisibility(0);
                        r9.ᲈᛵᲇᛶ.setImageResource(1712128004);
                    }
                }
                r3.getClass();
                r3.getClass();
                r11.ᛲᲀᛳᛶ();
                CharSequence charSequence2 = (CharSequence) this.ᛲᛲᛸᲈ.get(i);
                r11.ᛲᲀᛳᛶ();
                r3.getClass();
                r3.getClass();
                r11.ᛲᲀᛳᛶ();
                r3.getClass();
                int i5 = r11.ᛲᲀᛳᛶ() ? 1711669303 : 1711669559;
                if (charSequence2 != null) {
                    if (this.ᛸᛳᛱᛷ == null) {
                        ᛷᲁᲁᛶ r7 = new ᛷᲁᲁᛶ();
                        r7.ᛴᛱᛲᛵ = r9.ᲇᛲᛲᛳ.getEllipsize() == TextUtils.TruncateAt.END;
                        r7.ᲇᛲᛲᛳ = r9.ᲇᛲᛲᛳ.getTextColors().getDefaultColor();
                        r7.ᛸᛲᛵᲁ = r9.ᲇᛲᛲᛳ.getPaint().isFakeBoldText();
                        r7.ᛶᛴᛵᲁ = (int) ((r9.ᲇᛲᛲᛳ.getTextSize() / context2.getResources().getDisplayMetrics().density) + 0.5f);
                        r7.ᲈᛵᲇᛶ = r9.ᲇᛲᛲᛳ.getGravity();
                        r7.ᲇᛸᛵᛶ = r9.ᲇᛲᛲᛳ.getMaxLines();
                        this.ᛸᛳᛱᛷ = r7;
                    }
                    r9.ᲇᛲᛲᛳ.setText(charSequence2);
                    r9.ᲇᛲᛲᛳ.setTextColor(context2.getResources().getColor(i5));
                    WeakReference weakReference2 = ᛱᲇᲇᲈ.ᛶᛴᛵᲁ;
                    if (r9.ᲈᛵᲇᛶ != null) {
                        r3.getClass();
                        r3.getClass();
                        r11.ᛲᲀᛳᛶ();
                        r9.ᲈᛵᲇᛶ.setImageTintList(null);
                    }
                    r9.ᛶᛴᛵᲁ.setVisibility(8);
                    Space space2 = r9.ᛸᛲᛵᲁ;
                    if (space2 != null) {
                        space2.setVisibility(8);
                    }
                }
                return viewInflate2;
        }
    }
}
