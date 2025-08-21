package com.snaptube.premium.whatsapp;

import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import com.snaptube.premium.configs.Config;
import com.vungle.ads.internal.protos.Sdk;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.em.common.protomodel.Card;
import java.io.File;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Metadata;
import kotlin.b;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringsKt;
import o.ap7;
import o.cr3;
import o.d37;
import o.ei0;
import o.fx0;
import o.h57;
import o.i14;
import o.lp4;
import o.q99;
import o.tu2;
import o.vu0;
import o.vu2;
import o.wq7;
import o.wu0;
import o.z19;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class WhatsAppStatusHelper {
    public static final WhatsAppStatusHelper a = new WhatsAppStatusHelper();
    public static final i14 b = b.b(new tu2() { // from class: com.snaptube.premium.whatsapp.WhatsAppStatusHelper$waStatusPaths$2
        @Override // o.tu2
        @NotNull
        public final CopyOnWriteArraySet<String> invoke() {
            return new CopyOnWriteArraySet<>();
        }
    });

    /* loaded from: classes4.dex */
    public static final class a implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return fx0.a(Long.valueOf(((File) obj2).lastModified()), Long.valueOf(((File) obj).lastModified()));
        }
    }

    public static final String b(String str) {
        try {
            return q99.M(str);
        } catch (NoSuchAlgorithmException unused) {
            return str;
        }
    }

    public static final List d(List list, boolean z) {
        cr3.f(list, DbParams.KEY_CHANNEL_RESULT);
        ArrayList<ei0> arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        int i = 0;
        while (it2.hasNext()) {
            ei0 c = a.c((File) it2.next(), i, z);
            if (c != null) {
                arrayList.add(c);
                i++;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (ei0 ei0Var : arrayList) {
            ei0Var.e(Sdk.SDKError.Reason.AD_NO_FILL_VALUE, arrayList.size());
            Card k = ei0Var.k();
            cr3.e(k, "builder.build()");
            arrayList2.add(k);
        }
        return arrayList2;
    }

    public static final List o() {
        try {
            return SequencesKt___SequencesKt.E(SequencesKt___SequencesKt.B(SequencesKt___SequencesKt.m(SequencesKt___SequencesKt.s(SequencesKt___SequencesKt.m(SequencesKt___SequencesKt.x(CollectionsKt___CollectionsKt.N(a.m()), new vu2() { // from class: com.snaptube.premium.whatsapp.WhatsAppStatusHelper$scanWaStatus$1
                @Override // o.vu2
                @NotNull
                public final File invoke(@NotNull String str) {
                    cr3.f(str, "it");
                    return new File(str);
                }
            }), new vu2() { // from class: com.snaptube.premium.whatsapp.WhatsAppStatusHelper$scanWaStatus$2
                @Override // o.vu2
                @NotNull
                public final Boolean invoke(@NotNull File file) {
                    cr3.f(file, "it");
                    return Boolean.valueOf(file.exists() && file.isDirectory());
                }
            }), new vu2() { // from class: com.snaptube.premium.whatsapp.WhatsAppStatusHelper$scanWaStatus$3
                @Override // o.vu2
                @NotNull
                public final List<File> invoke(@NotNull File file) {
                    List<File> T;
                    cr3.f(file, "it");
                    File[] listFiles = file.listFiles();
                    return (listFiles == null || (T = ArraysKt___ArraysKt.T(listFiles)) == null) ? vu0.j() : T;
                }
            }), new vu2() { // from class: com.snaptube.premium.whatsapp.WhatsAppStatusHelper$scanWaStatus$4
                @Override // o.vu2
                @NotNull
                public final Boolean invoke(File file) {
                    return Boolean.valueOf(lp4.g(file) || lp4.f(file));
                }
            }), new a()));
        } catch (Exception unused) {
            return vu0.j();
        }
    }

    public final void a(Set set, String str, String str2) {
        String str3;
        String str4 = null;
        if (str != null) {
            str3 = str + "/WhatsApp/accounts";
        } else {
            str3 = null;
        }
        if (str2 != null) {
            str4 = str2 + "/WhatsApp Business/accounts";
        }
        List<String> n = vu0.n(str3, str4);
        ArrayList arrayList = new ArrayList(wu0.t(n, 10));
        for (String str5 : n) {
            arrayList.add(new File(str5));
        }
        SequencesKt___SequencesKt.D(SequencesKt___SequencesKt.x(SequencesKt___SequencesKt.r(SequencesKt___SequencesKt.m(CollectionsKt___CollectionsKt.N(arrayList), WhatsAppStatusHelper$appendWhatsAppMultiAccountPaths$4.INSTANCE), new vu2() { // from class: com.snaptube.premium.whatsapp.WhatsAppStatusHelper$appendWhatsAppMultiAccountPaths$5

            @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
            /* renamed from: com.snaptube.premium.whatsapp.WhatsAppStatusHelper$appendWhatsAppMultiAccountPaths$5$1  reason: invalid class name */
            /* loaded from: classes4.dex */
            public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements vu2 {
                public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

                public AnonymousClass1() {
                    super(1, File.class, "isDirectory", "isDirectory()Z", 0);
                }

                @Override // o.vu2
                @NotNull
                public final Boolean invoke(@NotNull File file) {
                    cr3.f(file, "p0");
                    return Boolean.valueOf(file.isDirectory());
                }
            }

            @Override // o.vu2
            @NotNull
            public final d37 invoke(@NotNull File file) {
                d37 o2;
                cr3.f(file, "dir");
                File[] listFiles = file.listFiles();
                d37 m = (listFiles == null || (o2 = ArraysKt___ArraysKt.o(listFiles)) == null) ? null : SequencesKt___SequencesKt.m(o2, AnonymousClass1.INSTANCE);
                return m == null ? SequencesKt__SequencesKt.e() : m;
            }
        }), new vu2() { // from class: com.snaptube.premium.whatsapp.WhatsAppStatusHelper$appendWhatsAppMultiAccountPaths$6
            @Override // o.vu2
            @NotNull
            public final String invoke(File file) {
                String absolutePath = file.getAbsolutePath();
                return absolutePath + "/Media/.Statuses";
            }
        }), set);
    }

    public final ei0 c(File file, int i, boolean z) {
        String str;
        String str2;
        int i2;
        int i3;
        int i4;
        int i5;
        if (file == null) {
            return null;
        }
        String P = q99.P(lp4.a(file.getName()));
        int i6 = 0;
        if (lp4.f(file)) {
            str = Uri.fromFile(file).toString();
            i5 = 1;
            str2 = MBridgeConstans.ENDCARD_URL_TYPE_PL;
            i6 = 1201;
            i2 = 0;
            i3 = -1;
            i4 = -2;
        } else if (lp4.g(file)) {
            lp4.a c = lp4.c(file);
            String str3 = c.a;
            cr3.e(str3, "mediaMeta.duration");
            int i7 = c.b;
            int i8 = c.c;
            int i9 = c.d;
            str = file.getAbsolutePath();
            i5 = 2;
            i4 = i8;
            i3 = i7;
            str2 = str3;
            i2 = i9;
            i6 = 1200;
        } else {
            str = "";
            str2 = MBridgeConstans.ENDCARD_URL_TYPE_PL;
            i2 = 0;
            i3 = -1;
            i4 = -2;
            i5 = 0;
        }
        if (i6 <= 0) {
            return null;
        }
        return ei0.x().w(Integer.valueOf(i6)).a(new Intent().toString()).g(Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE, P).g(20004, str2).e(20076, i5).g(20018, file.getAbsolutePath()).g(20002, str).e(20077, z19.o(file.getAbsolutePath()) ? 1 : 0).e(10006, i3).e(10007, i4).e(10008, i2).e(20034, i).f(11, file.lastModified()).e(20137, z ? 1 : 0);
    }

    public final String e(String str) {
        boolean z;
        File file;
        String absolutePath;
        File[] k = ap7.k();
        if (k == null) {
            return null;
        }
        if (k.length == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!(!z)) {
            k = null;
        }
        if (k == null || (file = (File) ArraysKt___ArraysKt.x(k)) == null || (absolutePath = file.getAbsolutePath()) == null) {
            return null;
        }
        if (str.length() == 0) {
            return absolutePath;
        }
        String packageName = GlobalConfig.getAppContext().getPackageName();
        cr3.e(packageName, "getAppContext().packageName");
        return wq7.G(absolutePath, packageName, str, false, 4, null);
    }

    public final Set f() {
        Set<String> stringSet = Config.c0().getStringSet("local_key.third_party_wa_status_path", new LinkedHashSet());
        if (stringSet == null) {
            return new LinkedHashSet();
        }
        return stringSet;
    }

    public final Set g() {
        return (Set) b.getValue();
    }

    public final String h() {
        String string = GlobalConfig.getAppContext().getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0).getString("key.whatsapp_business_status_path", "/WhatsApp Business/Media/.Statuses");
        if (string == null) {
            return "/WhatsApp Business/Media/.Statuses";
        }
        return string;
    }

    public final Set i() {
        if (!g().isEmpty()) {
            return g();
        }
        return m();
    }

    public final Set j() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Set<String> g = h57.g(k(), h());
        ArrayList arrayList = new ArrayList();
        String y1 = Config.y1();
        cr3.e(y1, "getRecommendDownloadPath()");
        if (!TextUtils.isEmpty(y1)) {
            arrayList.add(y1);
        }
        String w2 = Config.w2();
        cr3.e(w2, "getWhatsAppPackageName()");
        String e = e(w2);
        if (e != null && e.length() != 0) {
            arrayList.add(e);
        }
        String v2 = Config.v2();
        cr3.e(v2, "getWhatsAppBusinessPackageName()");
        String e2 = e(v2);
        if (e2 != null && e2.length() != 0) {
            arrayList.add(e2);
        }
        for (String str : g) {
            if (str != null) {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    linkedHashSet.add(((String) it2.next()) + str);
                }
            }
        }
        a(linkedHashSet, e, e2);
        Set f = f();
        if (!f.isEmpty()) {
            linkedHashSet.addAll(f);
        }
        return linkedHashSet;
    }

    public final String k() {
        String string = GlobalConfig.getAppContext().getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0).getString("key.whatsapp_status_path", "/WhatsApp/Media/.Statuses");
        if (string == null) {
            return "/WhatsApp/Media/.Statuses";
        }
        return string;
    }

    public final boolean l(String str) {
        if (str == null || !StringsKt__StringsKt.R(str, "/Media/.Statuses", false, 2, null) || !StringsKt__StringsKt.P(str, "whatsapp", true)) {
            return false;
        }
        return true;
    }

    public final Set m() {
        Set j = j();
        if (!j.isEmpty()) {
            g().clear();
            g().addAll(j);
            return g();
        } else if (!g().isEmpty()) {
            return g();
        } else {
            return j;
        }
    }

    public final void n(Set set) {
        if (set != null && !set.isEmpty()) {
            Config.c0().edit().putStringSet("local_key.third_party_wa_status_path", set).apply();
        }
    }
}
