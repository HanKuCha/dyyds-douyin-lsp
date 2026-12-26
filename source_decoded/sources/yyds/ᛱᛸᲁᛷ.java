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
/* JADX INFO: loaded from: classes_strings_decoded.dex */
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

    /* JADX WARN: Code duplicated, block: B:117:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:43:0x010a  */
    /* JADX WARN: Code duplicated, block: B:45:0x0110  */
    /* JADX WARN: Code duplicated, block: B:48:0x0118  */
    /* JADX WARN: Code duplicated, block: B:51:0x012b A[ADDED_TO_REGION] */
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
                if (aweme != null) {
                    str5 = aweme.aid;
                    str6 = "-1";
                    str7 = aweme.desc;
                    if (str7 == null) {
                        str7 = "";
                    }
                    jCurrentTimeMillis = aweme.createTime;
                    str8 = "video";
                } else if (comment == null) {
                    if (user != null) {
                        str5 = user.uid;
                        if (str5 == null) {
                            str5 = "-1";
                        }
                        str6 = "-1";
                        str7 = user.signature;
                        if (str7 == null) {
                            str7 = "";
                        }
                        jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                        str8 = "user";
                    } else {
                        str = "";
                        str2 = "";
                        str3 = "";
                        str4 = "";
                        j = 0;
                    }
                    ᲈᛶᛸᛱ.ᛶᛴᛵᲁ.getClass();
                    ᲈᛶᛸᛱ.ᲇᛸᛵᛶ(context, string);
                    ᛸᛴᲇ r0 = ᛸᛴᲇ.ᲈᛶᛱᛳ.ᲇᛸᛵᛶ(context);
                    ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, (ᛲᲁᲇᛱ) r0.ᲁᲈᲁᛶ, new ᲇᛷᛷ(str4, string, str11, str, str2, str3, j, (String) r13.ᛴᛱᛲᛵ, (String) r11.ᛴᛱᛲᛵ, (String) r10.ᛴᛱᛲᛵ, r0, new ᛶᛸᲁᛴ(context, (byte) 0), null));
                    alertDialog.dismiss();
                } else {
                    str5 = comment.awemeId;
                    str6 = comment.cid;
                    str7 = comment.text;
                    if (str7 == null) {
                        str7 = "";
                    }
                    jCurrentTimeMillis = comment.createTime;
                    str8 = "comment";
                }
                str = str5;
                str2 = str6;
                str3 = str7;
                j = jCurrentTimeMillis;
                str4 = str8;
                ᲈᛶᛸᛱ.ᛶᛴᛵᲁ.getClass();
                ᲈᛶᛸᛱ.ᲇᛸᛵᛶ(context, string);
                ᛸᛴᲇ r1 = ᛸᛴᲇ.ᲈᛶᛱᛳ.ᲇᛸᛵᛶ(context);
                ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, (ᛲᲁᲇᛱ) r1.ᲁᲈᲁᛶ, new ᲇᛷᛷ(str4, string, str11, str, str2, str3, j, (String) r13.ᛴᛱᛲᛵ, (String) r11.ᛴᛱᛲᛵ, (String) r10.ᛴᛱᛲᛵ, r1, new ᛶᛸᲁᛴ(context, (byte) 0), null));
                alertDialog.dismiss();
                break;
            default:
                ᲁᲀᛵᲇ r2 = (ᲁᲀᛵᲇ) obj5;
                ᲀᛷᛶᛳ r15 = (ᲀᛷᛶᛳ) obj4;
                ᛶᲀᛳᛲ r9 = (ᛶᲀᛳᛲ) obj3;
                Dialog dialog = (Dialog) obj2;
                ᛷᛲᲁᛶ r6 = (ᛷᛲᲁᛶ) obj;
                EditText editText = r2.ᛷᲈᛸᲀ;
                Switch r12 = r2.ᛸᛴᲈᛳ;
                String str12 = ᲁᛲᲀᛸ.ᲇᛸᛵᛶ(editText);
                String str13 = ᲁᛲᲀᛸ.ᲇᛸᛵᛶ(r2.ᲀᛵᛵᲁ);
                String str14 = ᲁᛲᲀᛸ.ᲇᛸᛵᛶ(r2.ᛸᛳᛱᛷ);
                String str15 = ᲁᛲᲀᛸ.ᲇᛸᛵᛶ(r2.ᛶᛲᲁᲀ);
                if (str12.length() == 0) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("请输入分组名称");
                } else if (str13.length() == 0 || str14.length() == 0) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("请输入延迟区间");
                } else {
                    Long l = ᲇᛱᛴᛱ.ᛶᛵ(10, str13);
                    Long l2 = ᲇᛱᛴᛱ.ᛶᛵ(10, str14);
                    if (l == null || l2 == null) {
                        ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("延迟区间必须为数字");
                    } else if (l.longValue() < 0 || l2.longValue() < 0) {
                        ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("延迟不能为负数");
                    } else if (l.longValue() >= l2.longValue()) {
                        ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("起始延迟必须小于结束延迟");
                    } else {
                        String str16 = (String) r14.ᛴᛱᛲᛵ;
                        int iHashCode = str16.hashCode();
                        if (iHashCode != 2571565) {
                            if (iHashCode != 66095142) {
                                if (iHashCode != 69775675 || !str16.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-339186997006336L))) {
                                    if (r12.isChecked() || str15.length() > 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    boolean zIsEmpty = ᛳᛷᲁᲈ.ᛸᛲᛵᲁ(r9).isEmpty();
                                    boolean zIsEmpty2 = ((Collection) r13.ᛴᛱᛲᛵ).isEmpty();
                                    if (!z && zIsEmpty && zIsEmpty2) {
                                        ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("混合模式请至少配置一种内容（文本 / 表情 / 图片）");
                                    }
                                } else if (((List) r13.ᛴᛱᛲᛵ).isEmpty()) {
                                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("请至少选择一张续火图片");
                                }
                            } else if (!str16.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-339212766810112L))) {
                                if (r12.isChecked()) {
                                    z = true;
                                } else {
                                    z = true;
                                }
                                boolean zIsEmpty3 = ᛳᛷᲁᲈ.ᛸᛲᛵᲁ(r9).isEmpty();
                                boolean zIsEmpty4 = ((Collection) r13.ᛴᛱᛲᛵ).isEmpty();
                                if (!z) {
                                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("混合模式请至少配置一种内容（文本 / 表情 / 图片）");
                                }
                            } else if (ᛳᛷᲁᲈ.ᛸᛲᛵᲁ(r9).isEmpty()) {
                                ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("请至少选择一个收藏或大图表情");
                            }
                        } else if (!str16.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-339238536613888L))) {
                            if (r12.isChecked()) {
                                z = true;
                            } else {
                                z = true;
                            }
                            boolean zIsEmpty5 = ᛳᛷᲁᲈ.ᛸᛲᛵᲁ(r9).isEmpty();
                            boolean zIsEmpty6 = ((Collection) r13.ᛴᛱᛲᛵ).isEmpty();
                            if (!z) {
                                ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("混合模式请至少配置一种内容（文本 / 表情 / 图片）");
                            }
                        } else if (str15.length() == 0) {
                            ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("请输入至少一条消息内容");
                        }
                        List list = ᛷᛶᲈᛳ.ᛵᛵᛴ(str15, new String[]{"\n"}, 6);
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
                        String str17 = ᲁᛲᲀᛸ.ᲇᛸᛵᛶ(r2.ᲁᲈᛳᛸ);
                        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str17)) {
                            str17 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-339556364193792L);
                        }
                        String str18 = str17;
                        if (zIsChecked && ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str18)) {
                            ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("请输入消息模板");
                        } else {
                            String str19 = ᲁᛲᲀᛸ.ᲇᛸᛵᛶ(r2.ᲇᲈᛱᛵ);
                            String str20 = ᲁᛲᲀᛸ.ᲇᛸᛵᛶ(r2.ᛲᛴᲁᛷ);
                            boolean zIsChecked2 = r2.ᲈᛴᛱᲇ.isChecked();
                            String str21 = ᲁᛲᲀᛸ.ᲇᛸᛵᛶ(r2.ᲁᛱᲇᛳ);
                            Pattern patternCompile = Pattern.compile(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-339637968572416L));
                            if (zIsChecked2) {
                                if (str21.length() == 0) {
                                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("请输入到点发送时间");
                                } else if (!patternCompile.matcher(str21).matches()) {
                                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("到点发送时间格式错误，正确格式：HH:mm（如 16:48）");
                                }
                            } else if (str21.length() > 0 && !patternCompile.matcher(str21).matches()) {
                                ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("到点发送时间格式错误，正确格式：HH:mm（如 16:48）");
                            }
                            if (str19.length() <= 0 && str20.length() <= 0) {
                                str9 = null;
                                str10 = null;
                            } else if (str19.length() > 0 && !patternCompile.matcher(str19).matches()) {
                                ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("开始时间格式错误，正确格式：HH:mm（如 08:00）");
                            } else if (str20.length() > 0 && !patternCompile.matcher(str20).matches()) {
                                ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("结束时间格式错误，正确格式：HH:mm（如 21:00）");
                            } else if (str19.length() > 0 && str20.length() == 0) {
                                ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("请同时填写开始和结束时间");
                            } else if (str19.length() == 0 && str20.length() > 0) {
                                ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("请同时填写开始和结束时间");
                            } else if (str19.length() <= 0 || str20.length() <= 0) {
                                str9 = null;
                                str10 = null;
                            } else {
                                List list2 = ᛷᛶᲈᛳ.ᛵᛵᛴ(str19, new String[]{ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-340428242554880L)}, 6);
                                List list3 = ᛷᛶᲈᛳ.ᛵᛵᛴ(str20, new String[]{ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-340436832489472L)}, 6);
                                if (Integer.parseInt((String) list2.get(1)) + (Integer.parseInt((String) list2.get(0)) * 60) >= Integer.parseInt((String) list3.get(1)) + (Integer.parseInt((String) list3.get(0)) * 60)) {
                                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("开始时间必须早于结束时间");
                                } else {
                                    str9 = str19;
                                    str10 = str20;
                                }
                            }
                            ᲀᛷᛶᛳ r3 = r15 != null ? ᲀᛷᛶᛳ.ᛶᛴᛵᲁ(r15, str12, l.longValue(), l2.longValue(), arrayList2, Boolean.valueOf(zIsChecked), (List) r11.ᛴᛱᛲᛵ, str18, (ᲀᛴᛶᛴ) r10.ᛴᛱᛲᛵ, Boolean.valueOf(zIsChecked2), !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str21) ? str21 : null, str9, str10, (String) r14.ᛴᛱᛲᛵ, (List) r9.ᛴᛱᛲᛵ, (List) r13.ᛴᛱᛲᛵ) : new ᲀᛷᛶᛳ(UUID.randomUUID().toString(), str12, l.longValue(), l2.longValue(), arrayList2, Boolean.valueOf(zIsChecked), (List) r11.ᛴᛱᛲᛵ, str18, (ᲀᛴᛶᛴ) r10.ᛴᛱᛲᛵ, Boolean.valueOf(zIsChecked2), !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str21) ? str21 : null, str9, str10, (String) r14.ᛴᛱᛲᛵ, (List) r9.ᛴᛱᛲᛵ, (List) r13.ᛴᛱᛲᛵ);
                            ᛷᛷᛶᛶ r4 = ᛵᛷᛳᛵ.ᛶᛴᛵᲁ;
                            ArrayList arrayList3 = new ArrayList(ᛵᛷᛳᛵ.ᲇᛲᛲᛳ());
                            Iterator it2 = arrayList3.iterator();
                            int i = 0;
                            while (true) {
                                if (!it2.hasNext()) {
                                    i = -1;
                                } else if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(((ᲀᛷᛶᛳ) it2.next()).ᲀᛵᛵᲁ(), r3.ᲀᛵᛵᲁ())) {
                                    i++;
                                }
                            }
                            int i2 = i;
                            if (i2 >= 0) {
                                arrayList3.set(i2, r3);
                            } else {
                                arrayList3.add(r3);
                            }
                            String str22 = ᛵᛷᛳᛵ.ᛶᛴᛵᲁ.ᛴᛱᛲᛵ(arrayList3);
                            ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                            ᛷᛸᛵᛴ.ᛲᲁᲇᛸ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[181], str22);
                            ᛵᛶᛴᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛵᛶᛴᛱ.ᲈᛵᲇᛶ(context);
                            ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("保存成功");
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
