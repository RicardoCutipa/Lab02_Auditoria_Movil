package com.snaptube.account;

import android.os.Build;
import android.text.TextUtils;
import android.webkit.CookieManager;
import com.wandoujia.base.config.GlobalConfig;
import java.io.File;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import kotlin.Result;
import kotlin.c;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import o.cr3;
import o.si2;
import o.vu0;
import o.vu2;
import o.wq7;
import o.wu0;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes3.dex */
public final class AccountUtil {
    public static final AccountUtil a = new AccountUtil();
    public static String b;

    public static final boolean d() {
        try {
            String cookie = CookieManager.getInstance().getCookie("https://youtube.com");
            cr3.e(cookie, "cookieManager.getCookie(YT_HOST)");
            b = cookie;
            return a.e(cookie);
        } catch (Throwable unused) {
            return false;
        }
    }

    public static final boolean f() {
        AccountUtil accountUtil = a;
        return accountUtil.e(accountUtil.c());
    }

    public static final boolean g() {
        Object m508constructorimpl;
        String str = GlobalConfig.getExternalContentDirectory(GlobalConfig.ContentDir.CONFIG) + ".ycoo";
        String str2 = null;
        try {
            Result.a aVar = Result.Companion;
            m508constructorimpl = Result.m508constructorimpl(si2.b(new File(str), null, 1, null));
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            m508constructorimpl = Result.m508constructorimpl(c.a(th));
        }
        if (!Result.m513isFailureimpl(m508constructorimpl)) {
            str2 = m508constructorimpl;
        }
        String str3 = str2;
        if (str3 != null) {
            String a2 = a.a();
            CookieManager cookieManager = CookieManager.getInstance();
            cookieManager.setAcceptCookie(true);
            List<String> i = i(str3);
            ArrayList<String> arrayList = new ArrayList(wu0.t(i, 10));
            for (String str4 : i) {
                arrayList.add(h(str4, a2));
            }
            for (String str5 : arrayList) {
                cookieManager.setCookie("https://youtube.com", str5);
            }
            cookieManager.flush();
            return true;
        }
        return false;
    }

    public static final String h(String str, String str2) {
        List C0;
        String str3 = "; domain=.youtube.com; path=/; secure; expires=" + str2;
        List C02 = StringsKt__StringsKt.C0(str, new String[]{";"}, false, 2, 2, null);
        String str4 = (String) CollectionsKt___CollectionsKt.b0(C02, 0);
        String str5 = "";
        String str6 = (str4 == null || (str6 = StringsKt__StringsKt.a1(str4).toString()) == null) ? "" : "";
        String str7 = (String) CollectionsKt___CollectionsKt.b0(C02, 1);
        if (str7 != null && (C0 = StringsKt__StringsKt.C0(str7, new String[]{";"}, false, 0, 6, null)) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : C0) {
                String obj2 = StringsKt__StringsKt.a1((String) obj).toString();
                if (!wq7.M(obj2, "domain=", false, 2, null) && !wq7.M(obj2, "path=", false, 2, null) && !wq7.M(obj2, "secure", false, 2, null) && !wq7.M(obj2, "expires=", false, 2, null)) {
                    arrayList.add(obj);
                }
            }
            String i0 = CollectionsKt___CollectionsKt.i0(arrayList, ";", null, null, 0, null, new vu2() { // from class: com.snaptube.account.AccountUtil$mockYtbCookie$appendFixedAttributes$filteredAttrs$2
                @Override // o.vu2
                @NotNull
                public final CharSequence invoke(@NotNull String str8) {
                    cr3.f(str8, "it");
                    return StringsKt__StringsKt.a1(str8).toString();
                }
            }, 30, null);
            if (i0 != null) {
                if (!(!wq7.A(i0))) {
                    i0 = null;
                }
                if (i0 != null) {
                    str5 = i0;
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str6);
        if (str5.length() > 0) {
            sb.append("; ");
            sb.append(str5);
        }
        sb.append(str3);
        String sb2 = sb.toString();
        cr3.e(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }

    public static final List i(String str) {
        return SequencesKt___SequencesKt.E(SequencesKt___SequencesKt.n(SequencesKt___SequencesKt.x(new Regex(";\\s*").splitToSequence(str, 0), new vu2() { // from class: com.snaptube.account.AccountUtil$mockYtbCookie$splitCookies$1
            @Override // o.vu2
            @NotNull
            public final String invoke(@NotNull String str2) {
                cr3.f(str2, "it");
                return StringsKt__StringsKt.a1(str2).toString();
            }
        }), new vu2() { // from class: com.snaptube.account.AccountUtil$mockYtbCookie$splitCookies$2
            @Override // o.vu2
            @NotNull
            public final Boolean invoke(@NotNull String str2) {
                cr3.f(str2, "it");
                return Boolean.valueOf(str2.length() == 0);
            }
        }));
    }

    public final String a() {
        LocalDate now;
        LocalDate withMonth;
        LocalDate withDayOfMonth;
        LocalTime of;
        ZoneId of2;
        ZonedDateTime of3;
        DateTimeFormatter dateTimeFormatter;
        String format;
        if (Build.VERSION.SDK_INT >= 26) {
            now = LocalDate.now();
            withMonth = now.withMonth(12);
            withDayOfMonth = withMonth.withDayOfMonth(31);
            of = LocalTime.of(23, 59, 59);
            of2 = ZoneId.of("GMT");
            of3 = ZonedDateTime.of(withDayOfMonth, of, of2);
            dateTimeFormatter = DateTimeFormatter.RFC_1123_DATE_TIME;
            format = of3.format(dateTimeFormatter);
            cr3.e(format, "expirationTime.format(Da…atter.RFC_1123_DATE_TIME)");
            return format;
        }
        return "Wed, 31 Dec 2025 23:59:59 GMT";
    }

    public final String b(String str) {
        List j;
        String[] strArr;
        int i;
        boolean z;
        String str2 = null;
        if (str != null && str.length() != 0) {
            List<String> split = new Regex(";").split(str, 0);
            if (!split.isEmpty()) {
                ListIterator<String> listIterator = split.listIterator(split.size());
                while (listIterator.hasPrevious()) {
                    if (listIterator.previous().length() != 0) {
                        j = CollectionsKt___CollectionsKt.C0(split, listIterator.nextIndex() + 1);
                        break;
                    }
                }
            }
            j = vu0.j();
            for (String str3 : (String[]) j.toArray(new String[0])) {
                int length = str3.length() - 1;
                int i2 = 0;
                boolean z2 = false;
                while (i2 <= length) {
                    if (!z2) {
                        i = i2;
                    } else {
                        i = length;
                    }
                    if (cr3.h(str3.charAt(i), 32) <= 0) {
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
                String[] strArr2 = (String[]) new Regex("=").split(str3.subSequence(i2, length + 1).toString(), 2).toArray(new String[0]);
                if (strArr2.length >= 2 && cr3.a("LOGIN_INFO", strArr2[0])) {
                    str2 = strArr2[1];
                }
            }
        }
        return str2;
    }

    public final String c() {
        if (TextUtils.isEmpty(b)) {
            j();
        }
        return b;
    }

    public final boolean e(String str) {
        String b2 = b(str);
        if (b2 == null || b2.length() == 0 || b2.length() <= 10) {
            return false;
        }
        return true;
    }

    public final void j() {
        b = CookieManager.getInstance().getCookie("https://youtube.com");
    }
}
