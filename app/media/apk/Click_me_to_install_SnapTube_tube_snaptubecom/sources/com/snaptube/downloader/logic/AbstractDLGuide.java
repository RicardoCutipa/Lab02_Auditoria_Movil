package com.snaptube.downloader.logic;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Build;
import com.snaptube.downloader.data.DLGuideData;
import com.snaptube.downloader.data.LanguageString;
import com.snaptube.downloader.data.VisibleRule;
import com.snaptube.downloader.data.WindowConfig;
import com.snaptube.util.ProductionEnv;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.text.StringsKt__StringsKt;
import o.cr3;
import o.dd8;
import o.ew2;
import o.ho3;
import o.ja1;
import o.ka1;
import o.la1;
import o.pd1;
import o.q45;
import o.tu2;
import o.x56;
import o.zy2;
/* loaded from: classes3.dex */
public abstract class AbstractDLGuide {
    public abstract void a();

    public boolean b(Context context, VisibleRule visibleRule) {
        int i;
        List<Integer> showFrequency;
        cr3.f(context, "context");
        if (visibleRule != null) {
            i = visibleRule.getMaxShowPerProcess();
        } else {
            i = Integer.MAX_VALUE;
        }
        if (i > d() && visibleRule != null && (showFrequency = visibleRule.getShowFrequency()) != null) {
            ka1 ka1Var = ka1.a;
            long b = ka1Var.b(context, e());
            int c = ka1Var.c(context, e());
            int c2 = x56.c(0, showFrequency.size() - 1, 2);
            if (c2 >= 0) {
                int i2 = 0;
                int i3 = 0;
                while (true) {
                    i2 += showFrequency.get(i3).intValue();
                    if (i2 > c) {
                        return true;
                    }
                    if (i2 == c) {
                        int i4 = i3 + 1;
                        if (i4 >= showFrequency.size()) {
                            return false;
                        }
                        if (System.currentTimeMillis() - b < showFrequency.get(i4).intValue() * pd1.c) {
                            return false;
                        }
                    }
                    if (i3 == c2) {
                        break;
                    }
                    i3 += 2;
                }
            }
        }
        return false;
    }

    public abstract Intent c(Context context, Uri uri, String str, String str2);

    public abstract int d();

    public abstract String e();

    public final boolean f(Uri uri, String str) {
        if (str == null) {
            return false;
        }
        return Pattern.matches(str, uri.toString());
    }

    public final void g(Context context, Uri uri, long j, int i) {
        cr3.f(context, "context");
        cr3.f(uri, "gpReferrerUri");
        la1.a("install", e(), i, j);
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setPackage("com.android.vending");
        intent.setData(uri);
        j(context, intent);
    }

    public final Object h(Context context, Uri uri, DLGuideData dLGuideData, WindowConfig windowConfig, q45 q45Var) {
        String str;
        cr3.f(context, "context");
        cr3.f(uri, "uri");
        cr3.f(dLGuideData, "guideData");
        cr3.f(windowConfig, "windowConfig");
        VisibleRule visibleRule = windowConfig.getVisibleRule();
        if (visibleRule != null) {
            str = visibleRule.getExcludeRule();
        } else {
            str = null;
        }
        if (f(uri, str)) {
            if (q45Var == null) {
                return null;
            }
            return q45Var.run();
        } else if (k(context, uri, dLGuideData.getBootablePackages())) {
            return null;
        } else {
            if (Build.VERSION.SDK_INT < dLGuideData.getMinSdkVersion()) {
                if (q45Var == null) {
                    return null;
                }
                return q45Var.run();
            } else if (zy2.a(context) && zy2.b(context)) {
                if (!b(context, windowConfig.getVisibleRule())) {
                    if (q45Var == null) {
                        return null;
                    }
                    return q45Var.run();
                }
                return i(context, dLGuideData, windowConfig, uri, q45Var);
            } else if (q45Var == null) {
                return null;
            } else {
                return q45Var.run();
            }
        }
    }

    public final Object i(final Context context, DLGuideData dLGuideData, WindowConfig windowConfig, Uri uri, final q45 q45Var) {
        boolean z;
        String str;
        String str2;
        ja1 j;
        ja1 d;
        String str3;
        final int type = windowConfig.getType();
        if (type != 1 && type != 2) {
            if (q45Var == null) {
                return null;
            }
            return q45Var.run();
        }
        final long currentTimeMillis = System.currentTimeMillis();
        la1.a("show", e(), type, currentTimeMillis);
        ka1 ka1Var = ka1.a;
        ka1Var.a(context, e());
        ka1Var.e(context, e());
        a();
        int countDownSecond = windowConfig.getCountDownSecond();
        if (type == 2) {
            z = true;
        } else {
            z = false;
        }
        final Uri a = new ew2(dLGuideData, e(), Long.valueOf(currentTimeMillis), type, c(context, uri, dLGuideData.getPackageName(), "gp_install")).a();
        tu2 tu2Var = new tu2() { // from class: com.snaptube.downloader.logic.AbstractDLGuide$showDialog$launchGP$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m61invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m61invoke() {
                AbstractDLGuide.this.g(context, a, currentTimeMillis, type);
            }
        };
        tu2 tu2Var2 = new tu2() { // from class: com.snaptube.downloader.logic.AbstractDLGuide$showDialog$nextAction$1
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m62invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m62invoke() {
                q45 q45Var2 = q45.this;
                if (q45Var2 != null) {
                    q45Var2.run();
                }
            }
        };
        ja1 ja1Var = new ja1(context);
        ja1Var.show();
        LanguageString title = windowConfig.getTitle();
        if (title != null) {
            str = title.get();
        } else {
            str = null;
        }
        ja1 g = ja1Var.g(str);
        if (g != null) {
            LanguageString message = windowConfig.getMessage();
            if (message != null) {
                str2 = message.get();
            } else {
                str2 = null;
            }
            ja1 k = g.k(str2);
            if (k != null && (j = k.j(dLGuideData.getIconUrl())) != null && (d = j.d(windowConfig.getBackgroundUrl())) != null) {
                LanguageString button = windowConfig.getButton();
                if (button != null) {
                    str3 = button.get();
                } else {
                    str3 = null;
                }
                ja1 e = d.e(str3, tu2Var);
                if (e != null) {
                    e.h(z, countDownSecond, tu2Var, tu2Var2);
                }
            }
        }
        return null;
    }

    public final boolean j(Context context, Intent intent) {
        cr3.f(context, "context");
        if (intent == null) {
            return false;
        }
        try {
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            context.startActivity(intent);
            return true;
        } catch (Exception e) {
            ProductionEnv.logException("DownloaderGuide", e);
            return false;
        }
    }

    public final boolean k(Context context, Uri uri, List list) {
        cr3.f(context, "context");
        if (list == null) {
            return false;
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            List C0 = StringsKt__StringsKt.C0((String) it2.next(), new String[]{":"}, false, 0, 6, null);
            try {
                String str = (String) C0.get(0);
                int parseInt = Integer.parseInt((String) C0.get(1));
                PackageInfo f = ho3.f(context, str);
                if (f != null && f.versionCode >= parseInt && j(context, c(context, uri, str, e()))) {
                    la1.a("entrance", e(), 0, 0L);
                    return true;
                }
            } catch (Exception e) {
                ProductionEnv.logException("DownloaderGuide", e);
            }
        }
        return false;
    }
}
