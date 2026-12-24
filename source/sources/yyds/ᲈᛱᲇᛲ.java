package yyds;

import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.io.File;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲈᛱᲇᛲ extends ᛱᛶᛴᛷ {
    public final ᛳᛳᲁᛸ ᛲᛲᛸᲈ;
    public final ᛶᛲᲈᲈ ᛴᛱᛲᛵ;
    public File ᛷᲈᛸᲀ;
    public final ConcurrentHashMap ᛸᛲᛵᲁ;
    public int ᛸᛳᛱᛷ;
    public int ᲀᛵᛵᲁ;
    public final ᛲᲁᲇᛱ ᲁᲈᛳᛸ;
    public final ᛳᛳᲁᛸ ᲁᲈᲁᛶ;
    public final String ᲇᛲᛲᛳ;
    public final Long ᲇᛸᛵᛶ;
    public final ArrayList ᲈᛵᲇᛶ;

    public ᲈᛱᲇᛲ(ArrayList arrayList, String str, ConcurrentHashMap concurrentHashMap, Long l, ᛶᛲᲈᲈ r7, ᛳᛳᲁᛸ r8, ᛳᛳᲁᛸ r9) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-351530733015040L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-351556502818816L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-351629517262848L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-351715416608768L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-351784136085504L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-351835675693056L);
        this.ᲈᛵᲇᛶ = arrayList;
        this.ᲇᛲᛲᛳ = str;
        this.ᛸᛲᛵᲁ = concurrentHashMap;
        this.ᲇᛸᛵᛶ = l;
        this.ᛴᛱᛲᛵ = r7;
        this.ᛲᛲᛸᲈ = r8;
        this.ᲁᲈᲁᛶ = r9;
        this.ᛸᛳᛱᛷ = -1;
        this.ᲀᛵᛵᲁ = -1;
        ᛸᛶᲇᲇ r3 = ᲈᛳᛷᛷ.ᛸᛲᛵᲁ();
        ᛳᛶᲈᲇ r4 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
        this.ᲁᲈᛳᛸ = ᲀᛷᛷᛱ.ᛶᛴᛵᲁ(ᛸᲁᛴᛵ.ᲇᛵᲀᛷ(r3, ᛲᲀᛷᛲ.ᛶᛴᛵᲁ.ᲀᛵᛵᲁ));
    }

    @Override // yyds.ᛱᛶᛴᛷ
    public final int ᛶᛴᛵᲁ() {
        return this.ᲈᛵᲇᛶ.size();
    }

    public final void ᛸᛳᛱᛷ(int i) {
        int i2 = this.ᛸᛳᛱᛷ;
        this.ᛸᛳᛱᛷ = i;
        ArrayList arrayList = this.ᲈᛵᲇᛶ;
        if (i2 >= 0 && i2 < arrayList.size()) {
            ᛸᛲᛵᲁ(i2);
        }
        if (i < 0 || i >= arrayList.size()) {
            return;
        }
        ᛸᛲᛵᲁ(i);
    }

    public final void ᲀᛵᛵᲁ(int i) {
        int i2 = this.ᲀᛵᛵᲁ;
        this.ᲀᛵᛵᲁ = i;
        ArrayList arrayList = this.ᲈᛵᲇᛶ;
        this.ᛷᲈᛸᲀ = (i < 0 || i >= arrayList.size() || ((ᛵᛶᛷᲁ) arrayList.get(i)).ᲈᛵᲇᛶ) ? null : ((ᛵᛶᛷᲁ) arrayList.get(i)).ᛶᛴᛵᲁ;
        if (i2 >= 0 && i2 < arrayList.size()) {
            ᛸᛲᛵᲁ(i2);
        }
        if (i < 0 || i >= arrayList.size()) {
            return;
        }
        ᛸᛲᛵᲁ(i);
    }

    public final int ᲁᲈᲁᛶ(File file) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-351960229744640L);
        int i = 0;
        for (ᛵᛶᛷᲁ r1 : this.ᲈᛵᲇᛶ) {
            if (!r1.ᲈᛵᲇᛶ && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r1.ᛶᛴᛵᲁ.getAbsolutePath(), file.getAbsolutePath())) {
                return i;
            }
            i++;
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x01af  */
    /* JADX WARN: Code duplicated, block: B:35:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:38:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:39:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:42:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:43:0x01db  */
    /* JADX WARN: Code duplicated, block: B:49:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:51:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:52:0x01ee  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r12v0, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v20 */
    @Override // yyds.ᛱᛶᛴᛷ
    public final void ᲇᛸᛵᛶ(ᛳᛵᲁᲈ r23, int i) {
        String str;
        boolean z;
        int i2;
        int i3;
        float f;
        ?? r0;
        int i4;
        ?? r5;
        int i5;
        ᛳᛵᲁᲇ r1 = (ᛳᛵᲁᲇ) r23;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-352011769352192L);
        ImageView imageView = r1.ᛳᲈᲁᛲ;
        TextView textView = r1.ᛶᛱᛳᛸ;
        TextView textView2 = r1.ᲇᲈᛷᲈ;
        TextView textView3 = r1.ᲈᛴᛱᲇ;
        FrameLayout frameLayout = r1.ᛵᲇᛴᲇ;
        ?? r12 = r1.ᛶᛴᛵᲁ;
        ᛵᛶᛷᲁ r2 = (ᛵᛶᛷᲁ) this.ᲈᛵᲇᛶ.get(i);
        File file = r2.ᛶᛴᛵᲁ;
        byte b = 2;
        if (r2.ᲈᛵᲇᛶ) {
            File file2 = new File(this.ᲇᛲᛲᛳ);
            String absolutePath = file.getAbsolutePath();
            File parentFile = file2.getParentFile();
            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(absolutePath, parentFile != null ? parentFile.getAbsolutePath() : null)) {
                textView3.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-352041834123264L));
            } else {
                textView3.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-352080488828928L) + file.getName());
            }
            textView2.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-352097668698112L));
            textView.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-352114848567296L));
            frameLayout.setVisibility(8);
            imageView.setVisibility(4);
            r12.setActivated(false);
            r12.setEnabled(true);
            r12.setAlpha(1.0f);
            textView3.setAlpha(1.0f);
            textView.setAlpha(1.0f);
            textView2.setAlpha(1.0f);
            frameLayout.setAlpha(1.0f);
        } else {
            textView3.setText(file.getName());
            long length = file.length();
            DecimalFormat decimalFormat = new DecimalFormat(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-352144913338368L));
            if (length < 1024) {
                StringBuilder sb = new StringBuilder();
                sb.append(length);
                str = ᲁᛴᛸᛱ.ᛶᛲᲁᲀ(-352166388174848L, sb);
            } else if (length < 1048576) {
                str = ᲁᛴᛸᛱ.ᲇᲈᛱᛵ(new StringBuilder(), decimalFormat.format(length / 1024.0d), -352179273076736L);
            } else {
                str = length < 1073741824 ? ᲁᛴᛸᛱ.ᲇᲈᛱᛵ(new StringBuilder(), decimalFormat.format(length / 1048576.0d), -352196452945920L) : ᲁᛴᛸᛱ.ᲇᲈᛱᛵ(new StringBuilder(), decimalFormat.format(length / 1.073741824E9d), -352213632815104L);
            }
            textView2.setText(str);
            r1.ᲈᛶᛱᛳ = file.getAbsolutePath();
            Long l = (Long) this.ᛸᛲᛵᲁ.get(file.getAbsolutePath());
            if (l != null) {
                long jLongValue = l.longValue() / 1000;
                textView.setText(ᲁᛸᛵᛴ.ᲁᲈᛳᛸ(new Object[]{Long.valueOf(jLongValue / 60), Long.valueOf(jLongValue % 60)}, 2, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-352230812684288L), -352273762357248L));
                Long l2 = this.ᲇᛸᛵᛶ;
                if (l2 == null || l.longValue() <= l2.longValue()) {
                    z = true;
                    i2 = 0;
                } else {
                    i3 = 1;
                    z = true;
                    i2 = 0;
                }
                if (i3 != 0) {
                    f = 0.42f;
                } else {
                    f = 1.0f;
                }
                r12.setEnabled(z);
                r12.setAlpha(1.0f);
                textView3.setAlpha(f);
                textView.setAlpha(f);
                textView2.setAlpha(f);
                imageView.setAlpha(f);
                frameLayout.setAlpha(1.0f);
                if (i == this.ᛸᛳᛱᛷ) {
                    r0 = z;
                } else {
                    r0 = i2;
                }
                ImageView imageView2 = r1.ᛸᛴᲈᛳ;
                if (r0 != 0) {
                    i4 = 1711800699;
                } else {
                    i4 = 1711800700;
                }
                imageView2.setImageResource(i4);
                if (i3 == 0 || i != this.ᲀᛵᛵᲁ) {
                    r5 = i2;
                } else {
                    r5 = z;
                }
                if (r5 != 0) {
                    i5 = i2;
                } else {
                    i5 = 4;
                }
                imageView.setVisibility(i5);
                r12.setActivated(r5);
                frameLayout.setVisibility(i2);
                frameLayout.setEnabled(z);
                frameLayout.setOnClickListener(new ᛷᛶᛲᛲ(i, r1, this));
            } else {
                textView.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-352119143534592L));
                z = true;
                i2 = 0;
                ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, this.ᲁᲈᛳᛸ, new ᛳᛳᛵ(r1, i, file, this, null, (byte) 0));
            }
            i3 = i2;
            if (i3 != 0) {
                f = 0.42f;
            } else {
                f = 1.0f;
            }
            r12.setEnabled(z);
            r12.setAlpha(1.0f);
            textView3.setAlpha(f);
            textView.setAlpha(f);
            textView2.setAlpha(f);
            imageView.setAlpha(f);
            frameLayout.setAlpha(1.0f);
            if (i == this.ᛸᛳᛱᛷ) {
                r0 = z;
            } else {
                r0 = i2;
            }
            ImageView imageView3 = r1.ᛸᛴᲈᛳ;
            if (r0 != 0) {
                i4 = 1711800699;
            } else {
                i4 = 1711800700;
            }
            imageView3.setImageResource(i4);
            if (i3 == 0) {
                r5 = i2;
            } else {
                r5 = i2;
            }
            if (r5 != 0) {
                i5 = i2;
            } else {
                i5 = 4;
            }
            imageView.setVisibility(i5);
            r12.setActivated(r5);
            frameLayout.setVisibility(i2);
            frameLayout.setEnabled(z);
            frameLayout.setOnClickListener(new ᛷᛶᛲᛲ(i, r1, this));
        }
        r12.setOnClickListener(new ᛲᛲᛸᲈ(r1, this, b));
    }
}
