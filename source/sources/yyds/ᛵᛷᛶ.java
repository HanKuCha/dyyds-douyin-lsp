package yyds;

import android.view.ViewGroup;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛵᛷᛶ implements Comparator {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final /* synthetic */ Object ᲈᛵᲇᛶ;

    public ᛵᛷᛶ(Comparator comparator) {
        this.ᛶᛴᛵᲁ = (byte) 10;
        this.ᲈᛵᲇᛶ = comparator;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.ᛶᛴᛵᲁ;
        Object obj3 = this.ᲈᛵᲇᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                int iCompare = ((ᛵᛷᛶ) obj3).compare(obj, obj2);
                if (iCompare != 0) {
                    return iCompare;
                }
                String str = ((ᲇᛸᛵᛶ) obj).ᛶᛴᛵᲁ;
                Locale locale = Locale.ROOT;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-932635513196544L);
                String lowerCase = str.toLowerCase(locale);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-932656988033024L);
                String str2 = ((ᲇᛸᛵᛶ) obj2).ᛶᛴᛵᲁ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-932730002477056L);
                String lowerCase2 = str2.toLowerCase(locale);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-932751477313536L);
                return ᛱᛵᲀᛸ.ᲁᲈᛳᛸ(lowerCase, lowerCase2);
            case 1:
                int iCompare2 = ((ᲁᛶᛳᲈ) obj3).compare(obj, obj2);
                if (iCompare2 == 0) {
                    return ᛱᛵᲀᛸ.ᲁᲈᛳᛸ(Boolean.valueOf(((ᲇᛸᛵᛶ) obj2).ᛴᛱᛲᛵ != null), Boolean.valueOf(((ᲇᛸᛵᛶ) obj).ᛴᛱᛲᛵ != null));
                }
                return iCompare2;
            case 2:
                int iCompare3 = ((ᛵᛷᛶ) obj3).compare(obj, obj2);
                return iCompare3 == 0 ? ᛱᛵᲀᛸ.ᲁᲈᛳᛸ(Boolean.valueOf(((ᲇᛸᛵᛶ) obj2).ᛲᛲᛸᲈ), Boolean.valueOf(((ᲇᛸᛵᛶ) obj).ᛲᛲᛸᲈ)) : iCompare3;
            case 3:
                int iCompare4 = ((ᲁᛶᛳᲈ) obj3).compare(obj, obj2);
                if (iCompare4 != 0) {
                    return iCompare4;
                }
                ᛳᛵᲁᛱ r3 = (ᛳᛵᲁᛱ) obj;
                ᛳᛵᲁᛱ r4 = (ᛳᛵᲁᛱ) obj2;
                return ᛱᛵᲀᛸ.ᲁᲈᛳᛸ(Integer.valueOf(r3.ᛶᛴᛵᲁ.getHeight() + r3.ᛶᛴᛵᲁ.getTop()), Integer.valueOf(r4.ᛶᛴᛵᲁ.getHeight() + r4.ᛶᛴᛵᲁ.getTop()));
            case 4:
                int iCompare5 = ((ᛵᛷᛶ) obj3).compare(obj, obj2);
                if (iCompare5 != 0) {
                    return iCompare5;
                }
                ᛳᛵᲁᛱ r5 = (ᛳᛵᲁᛱ) obj;
                ᛳᛵᲁᛱ r6 = (ᛳᛵᲁᛱ) obj2;
                return ᛱᛵᲀᛸ.ᲁᲈᛳᛸ(Integer.valueOf(r5.ᛶᛴᛵᲁ.getWidth() + r5.ᛶᛴᛵᲁ.getLeft()), Integer.valueOf(r6.ᛶᛴᛵᲁ.getWidth() + r6.ᛶᛴᛵᲁ.getLeft()));
            case 5:
                ((ᛵᛸᛶᛳ) obj3).getClass();
                return ᛱᛵᲀᛸ.ᲁᲈᛳᛸ(Long.valueOf(ᛵᛸᛶᛳ.ᲇᲀᛴᛸ(obj2)), Long.valueOf(ᛵᛸᛶᛳ.ᲇᲀᛴᛸ(obj)));
            case 6:
                int iCompare6 = ((ᲁᛶᛳᲈ) obj3).compare(obj, obj2);
                return iCompare6 == 0 ? ᛱᛵᲀᛸ.ᲁᲈᛳᛸ(Integer.valueOf(((ᛲᛳᲈᛴ) obj).ᛶᛴᛵᲁ), Integer.valueOf(((ᛲᛳᲈᛴ) obj2).ᛶᛴᛵᲁ)) : iCompare6;
            case 7:
                int iCompare7 = ((ᲁᛶᛳᲈ) obj3).compare(obj, obj2);
                if (iCompare7 != 0) {
                    return iCompare7;
                }
                ViewGroup viewGroup = (ViewGroup) obj;
                ViewGroup viewGroup2 = (ViewGroup) obj2;
                return ᛱᛵᲀᛸ.ᲁᲈᛳᛸ(Integer.valueOf(viewGroup.getHeight() * viewGroup.getWidth()), Integer.valueOf(viewGroup2.getHeight() * viewGroup2.getWidth()));
            case 8:
                int iCompare8 = ((ᲁᛶᛳᲈ) obj3).compare(obj, obj2);
                if (iCompare8 != 0) {
                    return iCompare8;
                }
                ViewGroup viewGroup3 = (ViewGroup) obj;
                ViewGroup viewGroup4 = (ViewGroup) obj2;
                return ᛱᛵᲀᛸ.ᲁᲈᛳᛸ(Integer.valueOf(viewGroup3.getHeight() * viewGroup3.getWidth()), Integer.valueOf(viewGroup4.getHeight() * viewGroup4.getWidth()));
            case 9:
                int iCompare9 = ((ᲁᛶᛳᲈ) obj3).compare(obj, obj2);
                if (iCompare9 != 0) {
                    return iCompare9;
                }
                String str3 = ((ᲈᛶᛴᛵ) obj).ᛶᛴᛵᲁ;
                Locale locale2 = Locale.ROOT;
                String lowerCase3 = str3.toLowerCase(locale2);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1336001661767680L);
                String lowerCase4 = ((ᲈᛶᛴᛵ) obj2).ᛶᛴᛵᲁ.toLowerCase(locale2);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1336074676211712L);
                return ᛱᛵᲀᛸ.ᲁᲈᛳᛸ(lowerCase3, lowerCase4);
            case 10:
                int iCompare10 = ((Comparator) obj3).compare(obj, obj2);
                if (iCompare10 == 0) {
                    return ᲀᛷᲈᲁ.ᲀᛱᛶ.compare(((ᛵᛲᛸ) obj).ᲇᛲᛲᛳ, ((ᛵᛲᛸ) obj2).ᲇᛲᛲᛳ);
                }
                return iCompare10;
            case 11:
                int iCompare11 = ((ᛵᛷᛶ) obj3).compare(obj, obj2);
                return iCompare11 == 0 ? ᛱᛵᲀᛸ.ᲁᲈᛳᛸ(Integer.valueOf(((ᛵᛲᛸ) obj).ᛴᛱᛲᛵ), Integer.valueOf(((ᛵᛲᛸ) obj2).ᛴᛱᛲᛵ)) : iCompare11;
            default:
                ᛷᛷᛵᛵ r2 = (ᛷᛷᛵᛵ) obj3;
                return ᛱᛵᲀᛸ.ᲁᲈᛳᛸ((Comparable) ((HashMap) r2.ᛸᛲᛵᲁ()).get((ᛷᛷᲇᛵ) obj), (Comparable) ((HashMap) r2.ᛸᛲᛵᲁ()).get((ᛷᛷᲇᛵ) obj2));
        }
    }

    public /* synthetic */ ᛵᛷᛶ(Object obj, byte b) {
        this.ᛶᛴᛵᲁ = b;
        this.ᲈᛵᲇᛶ = obj;
    }
}
