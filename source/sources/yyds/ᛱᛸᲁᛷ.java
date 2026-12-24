package yyds;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.widget.EditText;
import android.widget.Switch;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᛱᛸᲁᛷ implements View.OnClickListener {
    public final /* synthetic */ ᛶᲀᛳᛲ ᛲᛲᛸᲈ;
    public final /* synthetic */ Object ᛲᛴᲁᛷ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ = 0;
    public final /* synthetic */ Object ᛶᛲᲁᲀ;
    public final /* synthetic */ Context ᛷᲈᛸᲀ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᛸᛳᛱᛷ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᲀᛵᛵᲁ;
    public final /* synthetic */ Object ᲁᛱᲇᛳ;
    public final /* synthetic */ Object ᲁᲈᛳᛸ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᲁᲈᲁᛶ;
    public final /* synthetic */ Object ᲇᲈᛱᛵ;

    public /* synthetic */ ᛱᛸᲁᛷ(ᲁᲀᛵᲇ r2, ᛶᲀᛳᛲ r3, ᛶᲀᛳᛲ r4, ᲀᛷᛶᛳ r5, ᛶᲀᛳᛲ r6, ᛶᲀᛳᛲ r7, ᛶᲀᛳᛲ r8, Context context, Dialog dialog, ᛷᛲᲁᛶ r11) {
        this.ᲁᲈᛳᛸ = r2;
        this.ᛲᛲᛸᲈ = r3;
        this.ᲁᲈᲁᛶ = r4;
        this.ᛶᛲᲁᲀ = r5;
        this.ᛸᛳᛱᛷ = r6;
        this.ᲀᛵᛵᲁ = r7;
        this.ᲁᛱᲇᛳ = r8;
        this.ᛷᲈᛸᲀ = context;
        this.ᛲᛴᲁᛷ = dialog;
        this.ᲇᲈᛱᛵ = r11;
    }

    /* JADX WARN: Code duplicated, block: B:117:0x035d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0134  */
    /* JADX WARN: Code duplicated, block: B:45:0x013a  */
    /* JADX WARN: Code duplicated, block: B:48:0x0142  */
    /* JADX WARN: Code duplicated, block: B:51:0x0155 A[ADDED_TO_REGION] */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        String str2;
        String str3;
        String str4;
        long j;
        String str5;
        String str6;
        String str7;
        long jCurrentTimeMillis;
        String str8;
        boolean z;
        String str9;
        String str10;
        ᲀᛷᛶᛳ r0;
        byte b = this.ᛴᛱᛲᛵ;
        Object obj = this.ᲇᲈᛱᛵ;
        Object obj2 = this.ᛲᛴᲁᛷ;
        Context context = this.ᛷᲈᛸᲀ;
        Object obj3 = this.ᲁᛱᲇᛳ;
        ᛶᲀᛳᛲ r10 = this.ᲀᛵᛵᲁ;
        ᛶᲀᛳᛲ r11 = this.ᛸᛳᛱᛷ;
        Object obj4 = this.ᛶᛲᲁᲀ;
        ᛶᲀᛳᛲ r13 = this.ᲁᲈᲁᛶ;
        ᛶᲀᛳᛲ r14 = this.ᛲᛲᛸᲈ;
        Object obj5 = this.ᲁᲈᛳᛸ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                Aweme aweme = (Aweme) obj4;
                Comment comment = (Comment) obj3;
                User user = (User) obj2;
                AlertDialog alertDialog = (AlertDialog) obj;
                String string = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ((String) r14.ᛴᛱᛲᛵ).toString();
                String str11 = ᲁᛲᲀᛸ.ᲇᛸᛵᛶ((EditText) obj5);
                String str12 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-625983438196736L);
                String str13 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-625987733164032L);
                String str14 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-625992028131328L);
                String str15 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-625996323098624L);
                if (aweme != null) {
                    str5 = aweme.aid;
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-626000618065920L);
                    str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-626017797935104L);
                    str7 = aweme.desc;
                    if (str7 == null) {
                        str7 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-626030682836992L);
                    }
                    jCurrentTimeMillis = aweme.createTime;
                    str8 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-626034977804288L);
                } else if (comment == null) {
                    if (user != null) {
                        str5 = user.uid;
                        if (str5 == null) {
                            str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-626150941921280L);
                        }
                        str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-626163826823168L);
                        str7 = user.signature;
                        if (str7 == null) {
                            str7 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-626176711725056L);
                        }
                        jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                        str8 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-626181006692352L);
                    } else {
                        str = str12;
                        str2 = str13;
                        str3 = str14;
                        str4 = str15;
                        j = 0;
                    }
                    ᲈᛶᛸᛱ.ᛶᛴᛵᲁ.getClass();
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-418369014075392L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-418403373813760L);
                    ᲈᛶᛸᛱ.ᲇᛸᛵᛶ(context, string);
                    ᛸᛴᲇ r1 = ᛸᛴᲇ.ᲈᛶᛱᛳ.ᲇᛸᛵᛶ(context);
                    String str16 = (String) r13.ᛴᛱᛲᛵ;
                    String str17 = (String) r11.ᛴᛱᛲᛵ;
                    String str18 = (String) r10.ᛴᛱᛲᛵ;
                    ᛶᛸᲁᛴ r2 = new ᛶᛸᲁᛴ(context, (byte) 0);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1331260017872896L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1331298672578560L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1331328737349632L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1331363097088000L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1331380276957184L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1331401751793664L);
                    ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, (ᛲᲁᲇᛱ) r1.ᲁᲈᲁᛶ, new ᲇᛷᛷ(str4, string, str11, str, str2, str3, j, str16, str17, str18, r1, r2, null));
                    alertDialog.dismiss();
                } else {
                    str5 = comment.awemeId;
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-626060747608064L);
                    str6 = comment.cid;
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-626095107346432L);
                    str7 = comment.text;
                    if (str7 == null) {
                        str7 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-626112287215616L);
                    }
                    jCurrentTimeMillis = comment.createTime;
                    str8 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-626116582182912L);
                }
                str = str5;
                str2 = str6;
                str3 = str7;
                j = jCurrentTimeMillis;
                str4 = str8;
                ᲈᛶᛸᛱ.ᛶᛴᛵᲁ.getClass();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-418369014075392L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-418403373813760L);
                ᲈᛶᛸᛱ.ᲇᛸᛵᛶ(context, string);
                ᛸᛴᲇ r3 = ᛸᛴᲇ.ᲈᛶᛱᛳ.ᲇᛸᛵᛶ(context);
                String str19 = (String) r13.ᛴᛱᛲᛵ;
                String str110 = (String) r11.ᛴᛱᛲᛵ;
                String str111 = (String) r10.ᛴᛱᛲᛵ;
                ᛶᛸᲁᛴ r4 = new ᛶᛸᲁᛴ(context, (byte) 0);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1331260017872896L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1331298672578560L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1331328737349632L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1331363097088000L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1331380276957184L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1331401751793664L);
                ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, (ᛲᲁᲇᛱ) r3.ᲁᲈᲁᛶ, new ᲇᛷᛷ(str4, string, str11, str, str2, str3, j, str19, str110, str111, r3, r4, null));
                alertDialog.dismiss();
                break;
            default:
                ᲁᲀᛵᲇ r5 = (ᲁᲀᛵᲇ) obj5;
                ᲀᛷᛶᛳ r15 = (ᲀᛷᛶᛳ) obj4;
                ᛶᲀᛳᛲ r9 = (ᛶᲀᛳᛲ) obj3;
                Dialog dialog = (Dialog) obj2;
                ᛷᛲᲁᛶ r6 = (ᛷᛲᲁᛶ) obj;
                EditText editText = r5.ᛷᲈᛸᲀ;
                Switch r12 = r5.ᛸᛴᲈᛳ;
                String str20 = ᲁᛲᲀᛸ.ᲇᛸᛵᛶ(editText);
                String str21 = ᲁᛲᲀᛸ.ᲇᛸᛵᛶ(r5.ᲀᛵᛵᲁ);
                String str22 = ᲁᛲᲀᛸ.ᲇᛸᛵᛶ(r5.ᛸᛳᛱᛷ);
                String str23 = ᲁᛲᲀᛸ.ᲇᛸᛵᛶ(r5.ᛶᛲᲁᲀ);
                if (str20.length() == 0) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-338985133543424L));
                } else if (str21.length() == 0 || str22.length() == 0) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-339019493281792L));
                } else {
                    Long l = ᲇᛱᛴᛱ.ᛶᛵ(10, str21);
                    Long l2 = ᲇᛱᛴᛱ.ᛶᛵ(10, str22);
                    if (l == null || l2 == null) {
                        ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-339053853020160L));
                    } else if (l.longValue() < 0 || l2.longValue() < 0) {
                        ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-339096802693120L));
                    } else if (l.longValue() >= l2.longValue()) {
                        ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-339131162431488L));
                    } else {
                        String str24 = (String) r14.ᛴᛱᛲᛵ;
                        int iHashCode = str24.hashCode();
                        if (iHashCode != 2571565) {
                            if (iHashCode != 66095142) {
                                if (iHashCode != 69775675 || !str24.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-339186997006336L))) {
                                    if (r12.isChecked() || str23.length() > 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    boolean zIsEmpty = ᛳᛷᲁᲈ.ᛸᛲᛵᲁ(r9).isEmpty();
                                    boolean zIsEmpty2 = ((Collection) r13.ᛴᛱᛲᛵ).isEmpty();
                                    if (!z && zIsEmpty && zIsEmpty2) {
                                        ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-339427515174912L));
                                    }
                                } else if (((List) r13.ᛴᛱᛲᛵ).isEmpty()) {
                                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-339375975567360L));
                                }
                            } else if (!str24.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-339212766810112L))) {
                                if (r12.isChecked()) {
                                    z = true;
                                } else {
                                    z = true;
                                }
                                boolean zIsEmpty3 = ᛳᛷᲁᲈ.ᛸᛲᛵᲁ(r9).isEmpty();
                                boolean zIsEmpty4 = ((Collection) r13.ᛴᛱᛲᛵ).isEmpty();
                                if (!z) {
                                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-339427515174912L));
                                }
                            } else if (ᛳᛷᲁᲈ.ᛸᛲᛵᲁ(r9).isEmpty()) {
                                ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-339311551057920L));
                            }
                        } else if (!str24.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-339238536613888L))) {
                            if (r12.isChecked()) {
                                z = true;
                            } else {
                                z = true;
                            }
                            boolean zIsEmpty5 = ᛳᛷᲁᲈ.ᛸᛲᛵᲁ(r9).isEmpty();
                            boolean zIsEmpty6 = ((Collection) r13.ᛴᛱᛲᛵ).isEmpty();
                            if (!z) {
                                ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-339427515174912L));
                            }
                        } else if (str23.length() == 0) {
                            ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-339260011450368L));
                        }
                        List list = ᛷᛶᲈᛳ.ᛵᛵᛴ(str23, new String[]{ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-339547774259200L)}, 6);
                        ArrayList arrayList = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(list, 10));
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(ᛷᛶᲈᛳ.ᛸᛸᛶᲈ((String) it.next()).toString());
                        }
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj6 : arrayList) {
                            if (((String) obj6).length() > 0) {
                                arrayList2.add(obj6);
                            }
                        }
                        boolean zIsChecked = r12.isChecked();
                        String str25 = ᲁᛲᲀᛸ.ᲇᛸᛵᛶ(r5.ᲁᲈᛳᛸ);
                        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str25)) {
                            str25 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-339556364193792L);
                        }
                        String str26 = str25;
                        if (zIsChecked && ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str26)) {
                            ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-339603608834048L));
                        } else {
                            String str27 = ᲁᛲᲀᛸ.ᲇᛸᛵᛶ(r5.ᲇᲈᛱᛵ);
                            String str28 = ᲁᛲᲀᛸ.ᲇᛸᛵᛶ(r5.ᛲᛴᲁᛷ);
                            boolean zIsChecked2 = r5.ᲈᛴᛱᲇ.isChecked();
                            String str29 = ᲁᛲᲀᛸ.ᲇᛸᛵᛶ(r5.ᲁᛱᲇᛳ);
                            Pattern patternCompile = Pattern.compile(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-339637968572416L));
                            if (zIsChecked2) {
                                if (str29.length() == 0) {
                                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-339758227656704L));
                                } else if (!patternCompile.matcher(str29).matches()) {
                                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-339801177329664L));
                                }
                            } else if (str29.length() > 0 && !patternCompile.matcher(str29).matches()) {
                                ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-339934321315840L));
                            }
                            if (str27.length() <= 0 && str28.length() <= 0) {
                                str9 = null;
                                str10 = null;
                            } else if (str27.length() > 0 && !patternCompile.matcher(str27).matches()) {
                                ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-340067465302016L));
                            } else if (str28.length() > 0 && !patternCompile.matcher(str28).matches()) {
                                ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-340192019353600L));
                            } else if (str27.length() > 0 && str28.length() == 0) {
                                ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-340316573405184L));
                            } else if (str27.length() == 0 && str28.length() > 0) {
                                ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-340372407980032L));
                            } else if (str27.length() <= 0 || str28.length() <= 0) {
                                str9 = null;
                                str10 = null;
                            } else {
                                List list2 = ᛷᛶᲈᛳ.ᛵᛵᛴ(str27, new String[]{ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-340428242554880L)}, 6);
                                List list3 = ᛷᛶᲈᛳ.ᛵᛵᛴ(str28, new String[]{ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-340436832489472L)}, 6);
                                if (Integer.parseInt((String) list2.get(1)) + (Integer.parseInt((String) list2.get(0)) * 60) >= Integer.parseInt((String) list3.get(1)) + (Integer.parseInt((String) list3.get(0)) * 60)) {
                                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-340445422424064L));
                                } else {
                                    str9 = str27;
                                    str10 = str28;
                                }
                            }
                            if (r15 != null) {
                                r0 = ᲀᛷᛶᛳ.ᛶᛴᛵᲁ(r15, str20, l.longValue(), l2.longValue(), arrayList2, Boolean.valueOf(zIsChecked), (List) r11.ᛴᛱᛲᛵ, str26, (ᲀᛴᛶᛴ) r10.ᛴᛱᛲᛵ, Boolean.valueOf(zIsChecked2), !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str29) ? str29 : null, str9, str10, (String) r14.ᛴᛱᛲᛵ, (List) r9.ᛴᛱᛲᛵ, (List) r13.ᛴᛱᛲᛵ);
                            } else {
                                String string2 = UUID.randomUUID().toString();
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-340501256998912L);
                                r0 = new ᲀᛷᛶᛳ(string2, str20, l.longValue(), l2.longValue(), arrayList2, Boolean.valueOf(zIsChecked), (List) r11.ᛴᛱᛲᛵ, str26, (ᲀᛴᛶᛴ) r10.ᛴᛱᛲᛵ, Boolean.valueOf(zIsChecked2), !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str29) ? str29 : null, str9, str10, (String) r14.ᛴᛱᛲᛵ, (List) r9.ᛴᛱᛲᛵ, (List) r13.ᛴᛱᛲᛵ);
                            }
                            ᛷᛷᛶᛶ r7 = ᛵᛷᛳᛵ.ᛶᛴᛵᲁ;
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-858740600868864L);
                            ArrayList arrayList3 = new ArrayList(ᛵᛷᛳᛵ.ᲇᛲᛲᛳ());
                            Iterator it2 = arrayList3.iterator();
                            int i = 0;
                            while (true) {
                                if (!it2.hasNext()) {
                                    i = -1;
                                } else if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(((ᲀᛷᛶᛳ) it2.next()).ᲀᛵᛵᲁ(), r0.ᲀᛵᛵᲁ())) {
                                    i++;
                                }
                            }
                            int i2 = i;
                            if (i2 >= 0) {
                                arrayList3.set(i2, r0);
                            } else {
                                arrayList3.add(r0);
                            }
                            String str30 = ᛵᛷᛳᛵ.ᛶᛴᛵᲁ.ᛴᛱᛲᛵ(arrayList3);
                            ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-15900513669120L);
                            ᛷᛸᛵᛴ.ᛲᲁᲇᛸ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[181], str30);
                            ᛵᛶᛴᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛵᛶᛴᛱ.ᲈᛵᲇᛶ(context);
                            ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-340561386541056L));
                            dialog.dismiss();
                            r6.ᲈᛵᲇᛶ();
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ ᛱᛸᲁᛷ(ᛶᲀᛳᛲ r2, EditText editText, Aweme aweme, Comment comment, User user, Context context, ᛶᲀᛳᛲ r8, ᛶᲀᛳᛲ r9, ᛶᲀᛳᛲ r10, AlertDialog alertDialog) {
        this.ᛲᛲᛸᲈ = r2;
        this.ᲁᲈᛳᛸ = editText;
        this.ᛶᛲᲁᲀ = aweme;
        this.ᲁᛱᲇᛳ = comment;
        this.ᛲᛴᲁᛷ = user;
        this.ᛷᲈᛸᲀ = context;
        this.ᲁᲈᲁᛶ = r8;
        this.ᛸᛳᛱᛷ = r9;
        this.ᲀᛵᛵᲁ = r10;
        this.ᲇᲈᛱᛵ = alertDialog;
    }
}
