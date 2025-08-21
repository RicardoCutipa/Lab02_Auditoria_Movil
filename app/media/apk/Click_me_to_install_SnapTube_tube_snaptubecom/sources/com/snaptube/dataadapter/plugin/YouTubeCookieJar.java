package com.snaptube.dataadapter.plugin;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import com.snaptube.dataadapter.utils.YtbUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import javax.annotation.Nullable;
import o.fb9;
import o.gy5;
import o.m73;
import o.nx5;
import o.p51;
import o.q51;
/* loaded from: classes3.dex */
public class YouTubeCookieJar implements q51 {
    private static final String[] DEFAULT_REMOVE_YOUTUBE_PREF_PARAM_LIST = {"app=m"};
    private static final String KEY_REMOVE_YOUTUBE_PREF_PARAM = "key.remove_youtube_pref_param";
    private static final String KEY_REMOVE_YOUTUBE_PREF_PARAM_LIST = "key.remove_youtube_pref_param_list";
    public static final String PREF_SWITCHES = "pref.switches";
    private static final String YOUTUBE_BASE_URL = "https://youtube.com";
    private static final String YOUTUBE_COOKIE_PREF = "PREF";
    q51 originCookieJar;

    public YouTubeCookieJar(q51 q51Var) {
        this.originCookieJar = q51Var;
    }

    public static void clearYoutubeCountrySetting() {
        CookieManager cookieManager = CookieManager.getInstance();
        m73 m = m73.m(YOUTUBE_BASE_URL);
        for (String str : cookieManager.getCookie(m.toString()).split(";")) {
            String trim = str.trim();
            if (!TextUtils.isEmpty(trim)) {
                String[] split = trim.split("=", 2);
                if (split.length >= 2 && "PREF".equals(split[0]) && split[1] != null) {
                    m73 m2 = m73.m("http://setting/?" + split[1]);
                    if (m2 != null) {
                        int t = m2.t();
                        StringBuilder sb = null;
                        for (int i = 0; i < t; i++) {
                            String r = m2.r(i);
                            if (!"gl".equals(r)) {
                                String s = m2.s(i);
                                if (sb == null) {
                                    sb = new StringBuilder();
                                } else {
                                    sb.append("&");
                                }
                                sb.append(r);
                                sb.append("=");
                                sb.append(s);
                            }
                        }
                        if (sb != null) {
                            cookieManager.setCookie(m.toString(), split[0] + "=" + sb.toString());
                            cookieManager.flush();
                        }
                    }
                }
            }
        }
    }

    @Nullable
    private static SharedPreferences getPrefSwitch() {
        Context a = nx5.a();
        if (a == null) {
            return null;
        }
        return a.getSharedPreferences("pref.switches", 0);
    }

    public static <T> boolean isCollectionEmpty(Collection<T> collection) {
        if (collection != null && !collection.isEmpty()) {
            return false;
        }
        return true;
    }

    private boolean isYoutubeHost(m73 m73Var) {
        if (m73Var != null && m73Var.i() != null && fb9.d(m73Var.i())) {
            return true;
        }
        return false;
    }

    private List<p51> mockYoutubeCookie() {
        String str;
        ArrayList arrayList = new ArrayList();
        try {
            CookieManager cookieManager = CookieManager.getInstance();
            m73 m = m73.m(YOUTUBE_BASE_URL);
            try {
                CookieSyncManager.createInstance(nx5.a()).startSync();
            } catch (Throwable th) {
                gy5.b(th);
            }
            try {
                str = cookieManager.getCookie(m.toString());
            } catch (Throwable th2) {
                gy5.b(th2);
                str = null;
            }
            if (TextUtils.isEmpty(str)) {
                return arrayList;
            }
            String[] split = str.split(";");
            HashMap hashMap = new HashMap();
            for (String str2 : split) {
                String trim = str2.trim();
                if (!TextUtils.isEmpty(trim)) {
                    String[] split2 = trim.split("=", 2);
                    if (split2.length >= 2) {
                        hashMap.put(split2[0], new p51.a().g(split2[0]).j(split2[1]).h("/").b(YtbUtil.YOUTUBE_COM).a());
                    }
                }
            }
            arrayList.addAll(hashMap.values());
            removeYoutubePrefParam(arrayList);
            return arrayList;
        } catch (Throwable th3) {
            gy5.b(th3);
            return arrayList;
        }
    }

    private void removeYoutubePrefParam(List<p51> list) {
        String[] removeYoutubePrefParamList;
        p51 p51Var;
        String o2;
        String replace;
        if (shouldRemoveYoutubePrefParam() && (removeYoutubePrefParamList = removeYoutubePrefParamList()) != null && removeYoutubePrefParamList.length != 0 && list != null && list.size() != 0) {
            int i = 0;
            while (true) {
                if (i < list.size()) {
                    if ("PREF".equals(list.get(i).i())) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i >= 0 && (o2 = (p51Var = list.get(i)).o()) != null && o2.length() > 0) {
                String str = o2;
                boolean z = false;
                for (String str2 : removeYoutubePrefParamList) {
                    if (str.startsWith(str2)) {
                        replace = str.replace(str2 + "&", "").replace(str2, "");
                    } else if (str.contains(str2)) {
                        replace = str.replace("&" + str2, "");
                    }
                    str = replace;
                    z = true;
                }
                if (z) {
                    list.set(i, new p51.a().b(p51Var.e()).d(p51Var.f()).g(p51Var.i()).h(p51Var.k()).j(str).a());
                }
            }
        }
    }

    public static String[] removeYoutubePrefParamList() {
        SharedPreferences prefSwitch = getPrefSwitch();
        if (prefSwitch == null) {
            return DEFAULT_REMOVE_YOUTUBE_PREF_PARAM_LIST;
        }
        String string = prefSwitch.getString(KEY_REMOVE_YOUTUBE_PREF_PARAM_LIST, null);
        if (TextUtils.isEmpty(string)) {
            return DEFAULT_REMOVE_YOUTUBE_PREF_PARAM_LIST;
        }
        return string.split("\\|");
    }

    private void saveYoutubeCookie(List<p51> list) {
        if (isCollectionEmpty(list)) {
            return;
        }
        ArrayList arrayList = new ArrayList(list);
        removeYoutubePrefParam(arrayList);
        m73 m = m73.m(YOUTUBE_BASE_URL);
        try {
            CookieManager cookieManager = CookieManager.getInstance();
            for (p51 p51Var : arrayList) {
                if (p51Var != null) {
                    cookieManager.setCookie(m.toString(), p51Var.toString());
                }
            }
            cookieManager.flush();
        } catch (Throwable unused) {
        }
    }

    public static boolean shouldRemoveYoutubePrefParam() {
        SharedPreferences prefSwitch = getPrefSwitch();
        if (prefSwitch == null) {
            return true;
        }
        return prefSwitch.getBoolean(KEY_REMOVE_YOUTUBE_PREF_PARAM, true);
    }

    @Override // o.q51
    public List<p51> loadForRequest(m73 m73Var) {
        if (isYoutubeHost(m73Var)) {
            return mockYoutubeCookie();
        }
        return this.originCookieJar.loadForRequest(m73Var);
    }

    @Override // o.q51
    public void saveFromResponse(m73 m73Var, List<p51> list) {
        if (isYoutubeHost(m73Var)) {
            saveYoutubeCookie(list);
        } else {
            this.originCookieJar.saveFromResponse(m73Var, list);
        }
    }
}
