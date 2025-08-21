package com.dayuwuxian.clean.util;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ImageSpan;
import android.text.style.StyleSpan;
import com.dayuwuxian.clean.R$drawable;
import com.dayuwuxian.clean.bean.BatteryAppBean;
import com.dayuwuxian.clean.util.BatteryUtil;
import com.mbridge.msdk.c.h;
import com.wandoujia.base.R$string;
import com.wandoujia.base.config.GlobalConfig;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.text.StringsKt__StringsKt;
import o.cr3;
import o.ii7;
import o.jk1;
import o.ln;
import o.nn1;
import o.q18;
import o.u80;
import o.vc0;
import o.vu0;
import o.xd0;
import o.xp0;
/* loaded from: classes2.dex */
public final class BatteryUtil {
    public static final BatteryUtil a = new BatteryUtil();
    public static volatile List b = vu0.j();
    public static int c;

    public static final Object i(Continuation continuation) {
        return xd0.g(nn1.c(), new BatteryUtil$getBatteryAppList$2(null), continuation);
    }

    public static final u80 k(Context context) {
        boolean z;
        int i;
        int i2;
        cr3.f(context, "context");
        Intent a2 = vc0.a(context, null, new IntentFilter("android.intent.action.BATTERY_CHANGED"), 2);
        u80 u80Var = new u80();
        int i3 = -1;
        int i4 = 0;
        if (a2 != null && a2.getIntExtra("plugged", -1) != 0) {
            z = true;
        } else {
            z = false;
        }
        u80Var.h(z);
        if (a2 != null) {
            i3 = a2.getIntExtra("voltage", -1);
        }
        u80Var.l(i3);
        if (a2 != null) {
            i = a2.getIntExtra("level", 0);
        } else {
            i = 0;
        }
        u80Var.i(i);
        if (a2 != null) {
            i2 = a2.getIntExtra("temperature", 0);
        } else {
            i2 = 0;
        }
        u80Var.k(i2);
        if (a2 != null) {
            i4 = a2.getIntExtra("scale", 0);
        }
        u80Var.j(i4);
        u80Var.g(a.j(context));
        return u80Var;
    }

    public static final List n() {
        ActivityInfo activityInfo;
        ArrayList arrayList = new ArrayList();
        List<String> batteryWhiteList = GlobalConfig.getBatteryWhiteList();
        cr3.e(batteryWhiteList, "getBatteryWhiteList()");
        HashSet H0 = CollectionsKt___CollectionsKt.H0(batteryWhiteList);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (ResolveInfo resolveInfo : AppUtil.y()) {
            if (resolveInfo != null) {
                activityInfo = resolveInfo.activityInfo;
            } else {
                activityInfo = null;
            }
            if (activityInfo != null) {
                ActivityInfo activityInfo2 = resolveInfo.activityInfo;
                String str = activityInfo2.packageName;
                try {
                } catch (Exception e) {
                    e.printStackTrace();
                }
                if (!a.g(activityInfo2.applicationInfo, H0)) {
                    cr3.e(str, "packageName");
                    linkedHashSet.add(str);
                    Iterator it2 = xp0.i().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            String str2 = (String) it2.next();
                            if (!TextUtils.equals(str2, str)) {
                                cr3.c(str2);
                                if (StringsKt__StringsKt.R(str, str2, false, 2, null)) {
                                    break;
                                }
                            }
                        } else {
                            cr3.e(resolveInfo, "resolveInfo");
                            arrayList.add(resolveInfo);
                            break;
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    public static final Object o(Continuation continuation) {
        return xd0.g(nn1.c(), new BatteryUtil$getBatteryPackageListSize$2(null), continuation);
    }

    public static final void u() {
        q18.d.execute(new Runnable() { // from class: o.k90
            @Override // java.lang.Runnable
            public final void run() {
                BatteryUtil.v();
            }
        });
    }

    public static final void v() {
        b = a.m();
    }

    public final SpannableString f(Context context, int i, String str) {
        SpannableString spannableString = new SpannableString(context.getString(i, str));
        ii7.c(spannableString, jk1.e(context, 12.0f), str.length());
        ii7.a(spannableString);
        return spannableString;
    }

    public final boolean g(ApplicationInfo applicationInfo, Set set) {
        if (set != null) {
            cr3.c(applicationInfo);
            if (set.contains(applicationInfo.packageName)) {
                return true;
            }
        }
        if (applicationInfo != null) {
            int i = applicationInfo.flags;
            if ((i & 1) != 0 || (i & 2) != 0 || (2097152 & i) != 0 || (i & 8) != 0) {
                return true;
            }
        }
        return false;
    }

    public final void h(Activity activity, List list) {
        ActivityManager activityManager;
        if (activity != null && list != null && list.size() != 0) {
            Object systemService = activity.getSystemService("activity");
            if (systemService instanceof ActivityManager) {
                activityManager = (ActivityManager) systemService;
            } else {
                activityManager = null;
            }
            if (activityManager == null) {
                return;
            }
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                activityManager.killBackgroundProcesses(((BatteryAppBean) it2.next()).getPackageName());
            }
        }
    }

    public final int j(Context context) {
        if (c == 0) {
            try {
                Object newInstance = Class.forName("com.android.internal.os.PowerProfile").getConstructor(Context.class).newInstance(context);
                cr3.e(newInstance, "forName(POWER_PROFILE_CL…    .newInstance(context)");
                Object invoke = Class.forName("com.android.internal.os.PowerProfile").getMethod("getBatteryCapacity", null).invoke(newInstance, null);
                cr3.d(invoke, "null cannot be cast to non-null type kotlin.Double");
                c = (int) ((Double) invoke).doubleValue();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return c;
    }

    public final int l() {
        Intent a2 = vc0.a(GlobalConfig.getAppContext(), null, new IntentFilter("android.intent.action.BATTERY_CHANGED"), 2);
        if (a2 != null) {
            return (int) (((a2.getIntExtra("level", 0) * 1.0f) / a2.getIntExtra("scale", 0)) * 100);
        }
        return -1;
    }

    public final List m() {
        ArrayList arrayList = new ArrayList();
        PackageManager packageManager = GlobalConfig.getAppContext().getPackageManager();
        for (ResolveInfo resolveInfo : n()) {
            ApplicationInfo applicationInfo = resolveInfo.activityInfo.applicationInfo;
            BatteryAppBean batteryAppBean = new BatteryAppBean();
            if (applicationInfo != null) {
                batteryAppBean.setPackageName(applicationInfo.packageName).setTitle(AppUtil.u(packageManager, applicationInfo)).setCheck(true);
                arrayList.add(batteryAppBean);
            }
        }
        return arrayList;
    }

    public final int p(int i) {
        if (i <= 5) {
            return 15;
        }
        if (i <= 10) {
            return 30;
        }
        if (i <= 15) {
            return 45;
        }
        if (i <= 25) {
            return 90;
        }
        if (i <= 35) {
            return 140;
        }
        if (i <= 50) {
            return 320;
        }
        if (i <= 65) {
            return 450;
        }
        if (i <= 75) {
            return 550;
        }
        if (i <= 85) {
            return 855;
        }
        return i <= 100 ? 1245 : 0;
    }

    public final SpannableString q(Context context, String str) {
        cr3.f(context, "context");
        cr3.f(str, "power");
        return f(context, R$string.power_span, str);
    }

    public final CharSequence r(Context context, int i) {
        cr3.f(context, "context");
        int p = p(i);
        String string = GlobalConfig.getAppContext().getString(R$string.hour_min_span, String.valueOf(p / 60), String.valueOf(p % 60));
        cr3.e(string, "getAppContext()\n      .g…Minutes % 60).toString())");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
        int c0 = StringsKt__StringsKt.c0(string, h.a, 0, false, 6, null);
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(jk1.e(context, 12.0f)), c0, c0 + 1, 33);
        int c02 = StringsKt__StringsKt.c0(string, "min", 0, false, 6, null);
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(jk1.e(context, 12.0f)), c02, c02 + 3, 33);
        ii7.b(spannableStringBuilder);
        spannableStringBuilder.setSpan(new StyleSpan(1), 0, spannableStringBuilder.length(), 33);
        int c03 = StringsKt__StringsKt.c0(string, "[image]", 0, false, 6, null);
        Drawable b2 = ln.b(context, R$drawable.ic_battery_remain_time_span);
        if (b2 != null) {
            b2.setBounds(0, 0, b2.getIntrinsicWidth(), b2.getIntrinsicHeight());
            spannableStringBuilder.setSpan(new ImageSpan(b2, 1), c03, c03 + 7, 33);
        }
        return spannableStringBuilder;
    }

    public final SpannableString s(Context context, String str) {
        cr3.f(context, "context");
        cr3.f(str, "temperature");
        return f(context, R$string.temperature_span, str);
    }

    public final SpannableString t(Context context, String str) {
        cr3.f(context, "context");
        cr3.f(str, "voltage");
        return f(context, R$string.voltage_span, str);
    }
}
