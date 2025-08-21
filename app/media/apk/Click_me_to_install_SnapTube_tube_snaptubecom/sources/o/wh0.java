package o;

import android.content.Context;
import android.text.TextUtils;
import com.snaptube.extractor.pluginlib.youtube.subtitle.Subtitle;
import com.snaptube.premium.Caption;
import com.wandoujia.base.R$string;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.text.StringsKt__StringsKt;
/* loaded from: classes3.dex */
public abstract class wh0 {
    public static final Caption a(List list, String str) {
        Object obj = null;
        if (list == null || list.isEmpty() || str == null || wq7.A(str)) {
            return null;
        }
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            if (TextUtils.equals(ni8.u0(((Caption) next).c()), str)) {
                obj = next;
                break;
            }
        }
        return (Caption) obj;
    }

    public static final Caption b(List list, String str, boolean z) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        if (wq7.A(str)) {
            return null;
        }
        if (z) {
            Iterator it2 = list.iterator();
            while (true) {
                if (it2.hasNext()) {
                    obj4 = it2.next();
                    Caption caption = (Caption) obj4;
                    if (cr3.a(caption.b(), str) && caption.e()) {
                        break;
                    }
                } else {
                    obj4 = null;
                    break;
                }
            }
            Caption caption2 = (Caption) obj4;
            if (caption2 != null) {
                return caption2;
            }
        }
        Iterator it3 = list.iterator();
        while (true) {
            if (it3.hasNext()) {
                obj = it3.next();
                if (cr3.a(((Caption) obj).b(), str)) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        Caption caption3 = (Caption) obj;
        if (caption3 != null) {
            return caption3;
        }
        String f = f(str);
        if (!TextUtils.equals(f, str)) {
            Iterator it4 = list.iterator();
            while (true) {
                if (it4.hasNext()) {
                    obj3 = it4.next();
                    if (cr3.a(((Caption) obj3).b(), f)) {
                        break;
                    }
                } else {
                    obj3 = null;
                    break;
                }
            }
            Caption caption4 = (Caption) obj3;
            if (caption4 != null) {
                return caption4;
            }
        }
        Iterator it5 = list.iterator();
        while (true) {
            if (it5.hasNext()) {
                obj2 = it5.next();
                String b = ((Caption) obj2).b();
                cr3.e(b, "it.languageCode");
                if (cr3.a(f(b), f)) {
                    break;
                }
            } else {
                obj2 = null;
                break;
            }
        }
        Caption caption5 = (Caption) obj2;
        if (caption5 == null) {
            return null;
        }
        return caption5;
    }

    public static /* synthetic */ Caption c(List list, String str, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return b(list, str, z);
    }

    public static final Caption d(Subtitle subtitle) {
        if (subtitle == null) {
            return null;
        }
        return new Caption.b().j(subtitle.i()).i(subtitle.d()).h(subtitle.e()).g(subtitle.c()).f();
    }

    public static final List e(List list) {
        cr3.f(list, "subtitles");
        if (ru0.c(list)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Caption d = d((Subtitle) it2.next());
            if (d != null) {
                arrayList.add(d);
            }
        }
        return arrayList;
    }

    public static final String f(String str) {
        int i;
        boolean z;
        if (StringsKt__StringsKt.c0(str, "-", 0, false, 6, null) > 0) {
            String str2 = (String) StringsKt__StringsKt.C0(str, new String[]{"-"}, false, 0, 6, null).get(0);
            int length = str2.length() - 1;
            int i2 = 0;
            boolean z2 = false;
            while (i2 <= length) {
                if (!z2) {
                    i = i2;
                } else {
                    i = length;
                }
                if (cr3.h(str2.charAt(i), 32) <= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z2) {
                    if (!z) {
                        z2 = true;
                    } else {
                        i2++;
                    }
                } else if (!z) {
                    break;
                } else {
                    length--;
                }
            }
            return str2.subSequence(i2, length + 1).toString();
        }
        return str;
    }

    public static final String g(String str) {
        if (str == null) {
            return str;
        }
        int c0 = StringsKt__StringsKt.c0(str, "(", 0, false, 6, null);
        if (c0 <= 0) {
            return str;
        }
        String substring = str.substring(0, c0);
        cr3.e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    public static final Caption h(List list, String str, boolean z, String str2) {
        cr3.f(list, "captions");
        cr3.f(str, "lastLanguage");
        cr3.f(str2, "appLanguage");
        if (ru0.c(list)) {
            return null;
        }
        if (list.size() == 1) {
            return (Caption) list.get(0);
        }
        Caption b = b(list, str, z);
        if (b != null) {
            return b;
        }
        Caption c = c(list, str2, false, 4, null);
        if (c != null) {
            return c;
        }
        return (Caption) list.get(0);
    }

    public static final void i(Context context, boolean z, Caption caption) {
        String c;
        cr3.f(context, "context");
        if (z) {
            if (caption != null) {
                if (caption.e()) {
                    c = g(caption.c()) + " - " + context.getString(R$string.auto_generate);
                } else {
                    c = caption.c();
                }
                q48.m(context, context.getString(R$string.caption_turn_on_toast, c));
                return;
            }
            return;
        }
        q48.l(context, R$string.caption_turn_off);
    }

    public static /* synthetic */ void j(Context context, boolean z, Caption caption, int i, Object obj) {
        if ((i & 4) != 0) {
            caption = null;
        }
        i(context, z, caption);
    }
}
