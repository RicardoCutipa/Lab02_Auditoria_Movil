package com.snaptube.mixed_list.util;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.sensorsdata.analytics.android.sdk.util.TimeUtils;
import com.snaptube.mixed_list.util.FilterAppNameUtils;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.b;
import net.pubnative.mediation.config.model.RequestTimeModel;
import o.cr3;
import o.ej2;
import o.g03;
import o.i14;
import o.pd1;
import o.s26;
import o.t77;
import o.tl8;
import o.tu2;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public final class FilterAppNameUtils {
    public static final FilterAppNameUtils a;
    public static HashMap b;
    public static HashMap c;
    public static final i14 d;
    public static final i14 e;
    public static final i14 f;
    public static final SharedPreferences.OnSharedPreferenceChangeListener g;

    static {
        FilterAppNameUtils filterAppNameUtils = new FilterAppNameUtils();
        a = filterAppNameUtils;
        b = filterAppNameUtils.f(GlobalConfig.KEY_FILTER_BEAN);
        c = filterAppNameUtils.f(GlobalConfig.KEY_FILTER_INSTALL_GUIDE_BEAN);
        d = b.b(new tu2() { // from class: com.snaptube.mixed_list.util.FilterAppNameUtils$mFirstDayActivateCount$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // o.tu2
            @NotNull
            public final HashMap<String, Integer> invoke() {
                HashMap hashMap;
                HashMap<String, Integer> hashMap2 = new HashMap<>();
                hashMap = FilterAppNameUtils.b;
                for (Map.Entry entry : hashMap.entrySet()) {
                    Object key = entry.getKey();
                    s26 c2 = s26.c(GlobalConfig.getAppContext(), "pref_filter_app");
                    Object key2 = entry.getKey();
                    hashMap2.put(key, Integer.valueOf(c2.getInt("activate_count_first_day_" + key2, 0)));
                }
                return hashMap2;
            }
        });
        e = b.b(new tu2() { // from class: com.snaptube.mixed_list.util.FilterAppNameUtils$mSecondDayActivateCount$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // o.tu2
            @NotNull
            public final HashMap<String, Integer> invoke() {
                HashMap hashMap;
                HashMap<String, Integer> hashMap2 = new HashMap<>();
                hashMap = FilterAppNameUtils.b;
                for (Map.Entry entry : hashMap.entrySet()) {
                    Object key = entry.getKey();
                    s26 c2 = s26.c(GlobalConfig.getAppContext(), "pref_filter_app");
                    Object key2 = entry.getKey();
                    hashMap2.put(key, Integer.valueOf(c2.getInt("activate_count_second_day_" + key2, 0)));
                }
                return hashMap2;
            }
        });
        f = b.b(new tu2() { // from class: com.snaptube.mixed_list.util.FilterAppNameUtils$mInstallAppTime$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // o.tu2
            @NotNull
            public final HashMap<String, Long> invoke() {
                HashMap hashMap;
                HashMap<String, Long> hashMap2 = new HashMap<>();
                hashMap = FilterAppNameUtils.b;
                for (Map.Entry entry : hashMap.entrySet()) {
                    Object key = entry.getKey();
                    s26 c2 = s26.c(GlobalConfig.getAppContext(), "pref_filter_app");
                    Object key2 = entry.getKey();
                    hashMap2.put(key, Long.valueOf(c2.getLong("install_app_" + key2, 0L)));
                }
                return hashMap2;
            }
        });
        SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: o.dj2
            @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
            public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
                FilterAppNameUtils.n(sharedPreferences, str);
            }
        };
        g = onSharedPreferenceChangeListener;
        GlobalConfig.getPrefContent().registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
    }

    public static final long h(String str) {
        if (str == null) {
            return 0L;
        }
        Locale locale = Locale.ENGLISH;
        cr3.e(locale, "ENGLISH");
        String lowerCase = str.toLowerCase(locale);
        cr3.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        if (lowerCase == null) {
            return 0L;
        }
        s26 c2 = s26.c(GlobalConfig.getAppContext(), "pref_filter_app");
        return c2.getLong("local_install_app_" + lowerCase, 0L);
    }

    public static final void n(SharedPreferences sharedPreferences, String str) {
        if (cr3.a(GlobalConfig.KEY_FILTER_BEAN, str) || cr3.a(GlobalConfig.KEY_FILTER_INSTALL_GUIDE_BEAN, str)) {
            FilterAppNameUtils filterAppNameUtils = a;
            b = filterAppNameUtils.f(GlobalConfig.KEY_FILTER_BEAN);
            c = filterAppNameUtils.f(GlobalConfig.KEY_FILTER_INSTALL_GUIDE_BEAN);
        }
    }

    public static final void o(String str, long j) {
        if (str != null) {
            Locale locale = Locale.ENGLISH;
            cr3.e(locale, "ENGLISH");
            String lowerCase = str.toLowerCase(locale);
            cr3.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            if (lowerCase == null || ((FilterBean) b.get(lowerCase)) == null) {
                return;
            }
            FilterAppNameUtils filterAppNameUtils = a;
            Long l = (Long) filterAppNameUtils.j().get(lowerCase);
            if (l == null || l.longValue() != 0) {
                return;
            }
            if (j <= 0) {
                j = System.currentTimeMillis();
            }
            filterAppNameUtils.j().put(lowerCase, Long.valueOf(j));
            ProductionEnv.debugLog("FilterAppNameUtils", "record Install time  " + lowerCase + " : " + j);
            s26.a edit = s26.c(GlobalConfig.getAppContext(), "pref_filter_app").edit();
            StringBuilder sb = new StringBuilder();
            sb.append("install_app_");
            sb.append(lowerCase);
            edit.putLong(sb.toString(), j).apply();
        }
    }

    public static final void p(String str, String str2) {
        long currentTimeMillis;
        if (str != null) {
            Locale locale = Locale.ENGLISH;
            cr3.e(locale, "ENGLISH");
            String lowerCase = str.toLowerCase(locale);
            cr3.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            if (lowerCase != null) {
                FilterAppNameUtils filterAppNameUtils = a;
                Context appContext = GlobalConfig.getAppContext();
                cr3.e(appContext, "getAppContext()");
                PackageInfo l = filterAppNameUtils.l(appContext, str2);
                if (l != null) {
                    currentTimeMillis = l.firstInstallTime;
                } else {
                    currentTimeMillis = System.currentTimeMillis();
                }
                ProductionEnv.debugLog("FilterAppNameUtils", "record local install time  " + lowerCase + " : " + currentTimeMillis);
                s26.a edit = s26.c(GlobalConfig.getAppContext(), "pref_filter_app").edit();
                StringBuilder sb = new StringBuilder();
                sb.append("local_install_app_");
                sb.append(lowerCase);
                edit.putLong(sb.toString(), currentTimeMillis).apply();
            }
        }
    }

    public static final boolean q(String str) {
        if (str == null) {
            return false;
        }
        Locale locale = Locale.ENGLISH;
        cr3.e(locale, "ENGLISH");
        String lowerCase = str.toLowerCase(locale);
        cr3.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        FilterBean filterBean = (FilterBean) b.get(lowerCase);
        if (filterBean == null) {
            return true;
        }
        return a.r(lowerCase, filterBean);
    }

    public final int c(String str) {
        FilterBean filterBean;
        if (str != null) {
            Locale locale = Locale.ENGLISH;
            cr3.e(locale, "ENGLISH");
            String lowerCase = str.toLowerCase(locale);
            cr3.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            if (lowerCase == null || (filterBean = (FilterBean) b.get(lowerCase)) == null) {
                return 0;
            }
            Context appContext = GlobalConfig.getAppContext();
            cr3.e(appContext, "getAppContext()");
            PackageInfo l = l(appContext, filterBean.getPackageName());
            if (l != null) {
                long h = h(lowerCase);
                long j = 0;
                if (h <= 0) {
                    h = l.firstInstallTime;
                }
                if (h <= 0) {
                    Long l2 = (Long) j().get(lowerCase);
                    if (l2 != null) {
                        j = l2.longValue();
                    }
                    h = j;
                }
                s26 c2 = s26.c(GlobalConfig.getAppContext(), "pref_filter_app");
                int e2 = pd1.e(h);
                return c2.getInt("activate_count_" + e2 + "any_day_" + lowerCase, 0);
            }
        }
        return 0;
    }

    public final String d() {
        JSONArray jSONArray = new JSONArray();
        for (Map.Entry entry : b.entrySet()) {
            String str = (String) entry.getKey();
            FilterBean filterBean = (FilterBean) entry.getValue();
            Context appContext = GlobalConfig.getAppContext();
            cr3.e(appContext, "getAppContext()");
            PackageInfo l = l(appContext, filterBean.getPackageName());
            if (l != null) {
                Long l2 = (Long) j().get(str);
                if (l2 == null) {
                    l2 = 0L;
                }
                long longValue = l2.longValue();
                if (longValue == 0) {
                    longValue = l.firstInstallTime;
                }
                s26 c2 = s26.c(GlobalConfig.getAppContext(), "pref_filter_app");
                long j = c2.getLong("local_install_app_" + str, 0L);
                int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                if (i > 0) {
                    longValue = j;
                }
                int e2 = pd1.e(longValue);
                int i2 = c2.getInt("activate_count_" + e2 + "any_day_" + str, 0);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("appName", filterBean.getAppName());
                jSONObject.put("installedDays", e2);
                jSONObject.put("activeTimes", i2);
                if (i > 0) {
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat(TimeUtils.YYYY_MM_DD, Locale.getDefault());
                    Date date = new Date();
                    date.setTime(j);
                    jSONObject.put("localInstallDate", simpleDateFormat.format(date));
                }
                jSONArray.put(jSONObject);
            }
        }
        if (jSONArray.length() > 0) {
            return jSONArray.toString();
        }
        return "";
    }

    public final String e() {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : b.entrySet()) {
            String str = (String) entry.getKey();
            Integer num = (Integer) k().get(str);
            if (num == null) {
                num = 0;
            }
            if (num.intValue() >= ((FilterBean) entry.getValue()).getMaxActivateCountForVideo()) {
                ProductionEnv.debugLog("FilterAppNameUtils", "filterApp As active " + str);
                sb.append(str);
                sb.append(RequestTimeModel.DELIMITER);
            }
        }
        if (sb.length() == 0) {
            return null;
        }
        ProductionEnv.debugLog("FilterAppNameUtils", "filter app name: " + ((Object) sb));
        return sb.deleteCharAt(sb.length() - 1).toString();
    }

    public final HashMap f(String str) {
        HashMap hashMap = new HashMap();
        Set<String> filterBeanInfo = GlobalConfig.getFilterBeanInfo(str);
        if (filterBeanInfo != null && !filterBeanInfo.isEmpty()) {
            for (String str2 : filterBeanInfo) {
                FilterBean filterBean = (FilterBean) g03.a(str2, FilterBean.class);
                String appName = filterBean.getAppName();
                cr3.e(filterBean, "bean");
                hashMap.put(appName, filterBean);
            }
        }
        return hashMap;
    }

    public final String g() {
        HashSet hashSet = new HashSet();
        for (Map.Entry entry : c.entrySet()) {
            String str = (String) entry.getKey();
            FilterBean filterBean = (FilterBean) entry.getValue();
            int maxGuideInstallTimes = filterBean.getMaxGuideInstallTimes();
            ProductionEnv.debugLog("FilterAppNameUtils", "filterApp As insall guide " + str + " and max guide times is " + maxGuideInstallTimes);
            Context appContext = GlobalConfig.getAppContext();
            cr3.e(appContext, "getAppContext()");
            if (!ej2.a(appContext, filterBean.getPackageName()) && t77.c(tl8.f.c(filterBean.getAppName()), 0, 2, null) >= filterBean.getMaxGuideInstallTimes()) {
                hashSet.add(str);
            }
        }
        for (Map.Entry entry2 : b.entrySet()) {
            String str2 = (String) entry2.getKey();
            FilterBean filterBean2 = (FilterBean) entry2.getValue();
            Object obj = i().get(str2);
            Object obj2 = k().get(str2);
            ProductionEnv.debugLog("FilterAppNameUtils", "filterApp As active " + str2 + " and firstDatCount is " + obj + " and secondDay " + obj2);
            Context appContext2 = GlobalConfig.getAppContext();
            cr3.e(appContext2, "getAppContext()");
            if (ej2.a(appContext2, filterBean2.getPackageName()) && !r(str2, filterBean2)) {
                hashSet.add(str2);
            }
        }
        if (hashSet.isEmpty()) {
            return null;
        }
        String obj3 = hashSet.toString();
        cr3.e(obj3, "set.toString()");
        ProductionEnv.debugLog("FilterAppNameUtils", "filter guide app name: " + obj3);
        String substring = obj3.substring(1, obj3.length() - 1);
        cr3.e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    public final HashMap i() {
        return (HashMap) d.getValue();
    }

    public final HashMap j() {
        return (HashMap) f.getValue();
    }

    public final HashMap k() {
        return (HashMap) e.getValue();
    }

    public final PackageInfo l(Context context, String str) {
        cr3.f(context, "context");
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return context.getPackageManager().getPackageInfo(String.valueOf(str), 0);
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public final boolean m(int i, long j) {
        if (j <= 0) {
            return false;
        }
        return pd1.h(i, j);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0067, code lost:
        if (r2 > r3.intValue()) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0069, code lost:
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0085, code lost:
        if (r2 > r3.intValue()) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean r(java.lang.String r9, com.snaptube.mixed_list.util.FilterBean r10) {
        /*
            r8 = this;
            java.lang.String r0 = r10.getAppName()
            long r0 = h(r0)
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto L23
            android.content.Context r4 = com.wandoujia.base.config.GlobalConfig.getAppContext()
            java.lang.String r5 = "getAppContext()"
            o.cr3.e(r4, r5)
            java.lang.String r5 = r10.getPackageName()
            android.content.pm.PackageInfo r4 = r8.l(r4, r5)
            if (r4 == 0) goto L23
            long r0 = r4.firstInstallTime
        L23:
            r4 = 0
            int r5 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r5 != 0) goto L29
            return r4
        L29:
            int r5 = r10.getMaxExpireDay()
            r6 = 1000(0x3e8, float:1.401E-42)
            long r6 = (long) r6
            long r6 = r0 / r6
            boolean r5 = r8.m(r5, r6)
            if (r5 == 0) goto L39
            return r4
        L39:
            int r0 = o.pd1.e(r0)
            if (r0 > 0) goto L4c
            java.lang.String r1 = r10.getAppName()
            long r5 = h(r1)
            int r1 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r1 > 0) goto L4c
            return r4
        L4c:
            r1 = 1
            if (r0 > 0) goto L6b
            int r2 = r10.getFirstDayMaxActivateCount()
            java.util.HashMap r3 = r8.i()
            java.lang.Object r3 = r3.get(r9)
            java.lang.Integer r3 = (java.lang.Integer) r3
            if (r3 != 0) goto L63
            java.lang.Integer r3 = java.lang.Integer.valueOf(r4)
        L63:
            int r3 = r3.intValue()
            if (r2 <= r3) goto L88
        L69:
            r2 = 1
            goto L89
        L6b:
            if (r0 != r1) goto L88
            int r2 = r10.getSecondDayMaxActivateCount()
            java.util.HashMap r3 = r8.k()
            java.lang.Object r3 = r3.get(r9)
            java.lang.Integer r3 = (java.lang.Integer) r3
            if (r3 != 0) goto L81
            java.lang.Integer r3 = java.lang.Integer.valueOf(r4)
        L81:
            int r3 = r3.intValue()
            if (r2 <= r3) goto L88
            goto L69
        L88:
            r2 = 0
        L89:
            if (r2 != 0) goto Ld0
            java.util.Map r3 = r10.getActivateCountByDay()
            if (r3 == 0) goto Ld0
            android.content.Context r3 = com.wandoujia.base.config.GlobalConfig.getAppContext()
            java.lang.String r5 = "pref_filter_app"
            o.s26 r3 = o.s26.c(r3, r5)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "activate_count_"
            r5.append(r6)
            r5.append(r0)
            java.lang.String r6 = "any_day_"
            r5.append(r6)
            r5.append(r9)
            java.lang.String r9 = r5.toString()
            int r9 = r3.getInt(r9, r4)
            java.util.Map r10 = r10.getActivateCountByDay()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.Object r10 = r10.get(r0)
            java.lang.Integer r10 = (java.lang.Integer) r10
            if (r10 == 0) goto Ld0
            int r10 = r10.intValue()
            if (r10 <= r9) goto Lcf
            r4 = 1
        Lcf:
            r2 = r4
        Ld0:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.mixed_list.util.FilterAppNameUtils.r(java.lang.String, com.snaptube.mixed_list.util.FilterBean):boolean");
    }

    public final void s(String str) {
        int i;
        int i2;
        String str2;
        long j;
        if (str != null && str.length() != 0) {
            Locale locale = Locale.ENGLISH;
            cr3.e(locale, "ENGLISH");
            String lowerCase = str.toLowerCase(locale);
            cr3.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            if (!b.isEmpty() && b.containsKey(lowerCase)) {
                long h = h(lowerCase);
                if (h <= 0) {
                    Context appContext = GlobalConfig.getAppContext();
                    cr3.e(appContext, "getAppContext()");
                    FilterBean filterBean = (FilterBean) b.get(lowerCase);
                    if (filterBean != null) {
                        str2 = filterBean.getPackageName();
                    } else {
                        str2 = null;
                    }
                    PackageInfo l = l(appContext, str2);
                    if (l != null) {
                        j = l.firstInstallTime;
                    } else {
                        j = 0;
                    }
                    o(lowerCase, j);
                    Long l2 = (Long) j().get(lowerCase);
                    if (l2 == null) {
                        h = 0;
                    } else {
                        h = l2.longValue();
                    }
                }
                int e2 = pd1.e(h);
                if (e2 <= 0) {
                    Integer num = (Integer) i().get(lowerCase);
                    if (num != null) {
                        i2 = num.intValue() + 1;
                    } else {
                        i2 = 1;
                    }
                    i().put(lowerCase, Integer.valueOf(i2));
                    s26.c(GlobalConfig.getAppContext(), "pref_filter_app").edit().putInt("activate_count_first_day_" + lowerCase, i2).apply();
                    ProductionEnv.debugLog("FilterAppNameUtils", "update firstDay count " + i2 + " ");
                } else if (e2 == 1) {
                    Integer num2 = (Integer) k().get(lowerCase);
                    if (num2 != null) {
                        i = num2.intValue() + 1;
                    } else {
                        i = 1;
                    }
                    k().put(lowerCase, Integer.valueOf(i));
                    ProductionEnv.debugLog("FilterAppNameUtils", "update secondDay " + i + " ");
                    s26.c(GlobalConfig.getAppContext(), "pref_filter_app").edit().putInt("activate_count_second_day_" + lowerCase, i).apply();
                }
                s26 c2 = s26.c(GlobalConfig.getAppContext(), "pref_filter_app");
                String str3 = "activate_count_" + e2 + "any_day_" + lowerCase;
                int i3 = c2.getInt(str3, 0) + 1;
                c2.edit().putInt(str3, i3).apply();
                ProductionEnv.debugLog("FilterAppNameUtils", "update " + e2 + " day " + i3 + " ");
            }
        }
    }
}
