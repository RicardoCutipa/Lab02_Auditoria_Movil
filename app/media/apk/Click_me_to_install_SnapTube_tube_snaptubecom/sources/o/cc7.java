package o;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.dayuwuxian.clean.util.AppUtil;
import com.snaptube.ads.selfbuild.request.model.SnaptubeAdModel;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.plugin.extension.nonlifecycle.root.ChooseFormatViewModel;
import com.snaptube.plugin.extension.nonlifecycle.viewmodel.FormatViewModel;
import com.snaptube.plugin.extension.nonlifecycle.viewmodel.SingleFormatViewModel;
import com.snaptube.premium.R;
import com.wandoujia.base.config.GlobalConfig;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.WeakHashMap;
import kotlin.text.StringsKt__StringsKt;
/* loaded from: classes3.dex */
public final class cc7 {
    public static final cc7 a = new cc7();
    public static final SharedPreferences b = GlobalConfig.getAppContext().getSharedPreferences("safe_box_content_sp", 0);
    public static final WeakHashMap c = new WeakHashMap();
    public static final WeakHashMap d = new WeakHashMap();
    public static boolean e;

    public static /* synthetic */ List g(cc7 cc7Var, String str, List list, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return cc7Var.f(str, list, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00b8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x012a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List a(java.lang.String r18) {
        /*
            Method dump skipped, instructions count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o.cc7.a(java.lang.String):java.util.List");
    }

    public final void b(String str, ChooseFormatViewModel chooseFormatViewModel) {
        String u;
        if (str != null && (u = u(str)) != null) {
            ChooseFormatViewModel chooseFormatViewModel2 = (ChooseFormatViewModel) c.put(u, chooseFormatViewModel);
        }
    }

    public final aq2 c(List list, String str, String str2) {
        Integer B;
        int i;
        Object obj = null;
        if (!ws4.i(str2) || (B = xp2.a.B(str)) == null) {
            return null;
        }
        if (B.intValue() < 720) {
            i = 3;
        } else {
            i = 4;
        }
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            aq2 aq2Var = (aq2) next;
            if ((aq2Var instanceof FormatViewModel) && xp2.C(((FormatViewModel) aq2Var).b()) == i) {
                obj = next;
                break;
            }
        }
        return (aq2) obj;
    }

    public final List e(String str, List list, String str2, String str3) {
        Object obj;
        Object obj2;
        Object obj3;
        boolean z;
        String str4;
        boolean z2;
        Iterator it2 = list.iterator();
        while (true) {
            obj = null;
            if (it2.hasNext()) {
                obj2 = it2.next();
                aq2 aq2Var = (aq2) obj2;
                if (aq2Var instanceof FormatViewModel) {
                    String alias = ((FormatViewModel) aq2Var).b().getAlias();
                    cr3.e(alias, "it.format.alias");
                    Locale locale = Locale.ROOT;
                    String lowerCase = alias.toLowerCase(locale);
                    cr3.e(lowerCase, "toLowerCase(...)");
                    String lowerCase2 = str2.toLowerCase(locale);
                    cr3.e(lowerCase2, "toLowerCase(...)");
                    z2 = wq7.M(lowerCase, lowerCase2, false, 2, null);
                    continue;
                } else {
                    z2 = false;
                    continue;
                }
                if (z2) {
                    break;
                }
            } else {
                obj2 = null;
                break;
            }
        }
        aq2 aq2Var2 = (aq2) obj2;
        if (aq2Var2 == null) {
            if (dd2.h(str)) {
                aq2Var2 = c(list, str2, str3);
            } else {
                aq2Var2 = null;
            }
            if (aq2Var2 == null) {
                Iterator it3 = list.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        obj3 = it3.next();
                        aq2 aq2Var3 = (aq2) obj3;
                        if (aq2Var3 instanceof FormatViewModel) {
                            String mime = ((FormatViewModel) aq2Var3).b().getMime();
                            cr3.e(mime, "it.format.mime");
                            Locale locale2 = Locale.ROOT;
                            String lowerCase3 = mime.toLowerCase(locale2);
                            cr3.e(lowerCase3, "toLowerCase(...)");
                            if (str3 != null) {
                                str4 = str3.toLowerCase(locale2);
                                cr3.e(str4, "toLowerCase(...)");
                            } else {
                                str4 = null;
                            }
                            z = cr3.a(lowerCase3, str4);
                            continue;
                        } else {
                            z = false;
                            continue;
                        }
                        if (z) {
                            break;
                        }
                    } else {
                        obj3 = null;
                        break;
                    }
                }
                aq2 aq2Var4 = (aq2) obj3;
                if (aq2Var4 == null) {
                    Iterator it4 = list.iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            break;
                        }
                        Object next = it4.next();
                        if (((aq2) next) instanceof FormatViewModel) {
                            obj = next;
                            break;
                        }
                    }
                    aq2Var2 = (aq2) obj;
                } else {
                    aq2Var2 = aq2Var4;
                }
            }
        }
        Iterator it5 = list.iterator();
        while (it5.hasNext()) {
            aq2 aq2Var5 = (aq2) it5.next();
            if (aq2Var5 instanceof SingleFormatViewModel) {
                ((SingleFormatViewModel) aq2Var5).A(cr3.a(aq2Var5, aq2Var2));
            }
        }
        return list;
    }

    public final List f(String str, List list, boolean z) {
        Format format;
        zp2 l;
        String str2;
        cr3.f(list, "dataList");
        if (TextUtils.isEmpty(str)) {
            return list;
        }
        SingleFormatViewModel m = m(str);
        if (m != null) {
            format = m.b();
        } else {
            format = null;
        }
        if (!o(str) && format == null) {
            return list;
        }
        if (!z && format != null) {
            xp2 xp2Var = xp2.a;
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
            l = xp2Var.y(format, str2);
        } else {
            l = l(str);
        }
        if (l != null && !TextUtils.isEmpty(l.a())) {
            cr3.c(str);
            String a2 = l.a();
            cr3.c(a2);
            return e(str, list, a2, l.e());
        }
        cr3.c(str);
        return d(list, str);
    }

    public final void h(String str) {
        String u;
        if (str != null && (u = u(str)) != null) {
            SingleFormatViewModel singleFormatViewModel = (SingleFormatViewModel) d.remove(u);
        }
    }

    public final ChooseFormatViewModel i(String str) {
        String u;
        if (str != null && (u = u(str)) != null) {
            return (ChooseFormatViewModel) c.get(u);
        }
        return null;
    }

    public final boolean j(String str) {
        if (str == null || str.length() == 0 || !dd2.i(str) || !eb6.a.f(str)) {
            return false;
        }
        return true;
    }

    public final boolean k() {
        return e;
    }

    public final zp2 l(String str) {
        String u;
        if (str == null || (u = u(str)) == null || !a.o(str)) {
            return null;
        }
        SharedPreferences sharedPreferences = b;
        String string = sharedPreferences.getString(u + "_key_remember_format", null);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        return (zp2) g03.a(string, zp2.class);
    }

    public final SingleFormatViewModel m(String str) {
        String u;
        if (str != null && (u = u(str)) != null) {
            return (SingleFormatViewModel) d.get(u);
        }
        return null;
    }

    public final boolean n(String str) {
        if (str == null) {
            return false;
        }
        if (!qd7.a(str) && !StringsKt__StringsKt.R(str, "facebook.com", false, 2, null) && !TextUtils.equals(str, "fb.watch")) {
            return false;
        }
        return true;
    }

    public final boolean o(String str) {
        String u;
        if (str != null && (u = u(str)) != null) {
            SharedPreferences sharedPreferences = b;
            return sharedPreferences.getBoolean(u + "_key_remember_my_choice", true);
        }
        return false;
    }

    public final List p(String str) {
        if (!dd2.i(str) || !eb6.a.f(str)) {
            return null;
        }
        cr3.c(str);
        return a(str);
    }

    public final String q(String str, Format format) {
        zp2 l;
        String a2;
        Integer B;
        int intValue;
        cr3.f(str, SiteExtractLog.INFO_HOST);
        cr3.f(format, SnaptubeAdModel.KEY_FORMAT);
        if (!n(str) || (l = l("facebook.com")) == null || (a2 = l.a()) == null || (B = xp2.a.B(a2)) == null || (intValue = B.intValue()) == 480 || intValue >= 720 || !TextUtils.isEmpty(format.getDownloadUrl())) {
            return null;
        }
        return AppUtil.L(R.string.music_fast_option);
    }

    public final String r(String str, Format format) {
        zp2 l;
        String a2;
        Integer B;
        cr3.f(str, SiteExtractLog.INFO_HOST);
        cr3.f(format, SnaptubeAdModel.KEY_FORMAT);
        if (!n(str) || (l = l("facebook.com")) == null || (a2 = l.a()) == null || (B = xp2.a.B(a2)) == null || B.intValue() <= 720 || !TextUtils.isEmpty(format.getDownloadUrl())) {
            return null;
        }
        return AppUtil.L(R.string.high_quality);
    }

    public final void s(boolean z) {
        e = z;
    }

    public final void t(String str, SingleFormatViewModel singleFormatViewModel) {
        String u;
        if (str != null && (u = u(str)) != null) {
            d.put(u, singleFormatViewModel);
        }
    }

    public final String u(String str) {
        if (yb8.e("instagram.com", str)) {
            return "instagram.com";
        }
        if (yb8.e("pinterest.com", str)) {
            return "pinterest.com";
        }
        if (n(str)) {
            return "facebook.com";
        }
        return str;
    }

    public final void v(String str, boolean z) {
        String u;
        if (str != null && (u = u(str)) != null) {
            SharedPreferences.Editor edit = b.edit();
            edit.putBoolean(u + "_key_remember_my_choice", z).apply();
        }
    }

    public final boolean w(String str, Format format) {
        String str2;
        String u;
        cr3.f(format, SnaptubeAdModel.KEY_FORMAT);
        xp2 xp2Var = xp2.a;
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        zp2 y = xp2Var.y(format, str2);
        if (str != null && (u = u(str)) != null) {
            SharedPreferences.Editor edit = b.edit();
            edit.putString(u + "_key_remember_format", g03.e(y)).apply();
            return true;
        }
        return false;
    }

    public final List d(List list, String str) {
        return list;
    }
}
