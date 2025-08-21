package com.snaptube.premium.sites;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.snaptube.dataadapter.youtube.Constants;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.sites.SpeedDialUtil;
import com.snaptube.premium.sites.SpeeddialInfo;
import com.vungle.ads.internal.protos.Sdk;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.CardAnnotation;
import com.wandoujia.em.common.protomodel.ListPageResponse;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import o.bl5;
import o.gj7;
import o.jk1;
import o.q18;
import o.w3;
import rx.Emitter;
import rx.c;
/* loaded from: classes4.dex */
public class SpeedDialUtil {
    public static String a;

    /* loaded from: classes4.dex */
    public enum SpeedDial {
        YOUTUBE(1, R.string.youtube, Constants.MOBILE_BASE_URL, R.drawable.icon_youtube, Collections.singletonList("com.google.android.youtube")),
        INSTAGRAM(2, R.string.instagram, "https://www.instagram.com/", R.drawable.ic_instagram_colored, Collections.singletonList("com.instagram.android")),
        INSTAGRAM_REELS(2, R.string.instagram, "https://www.instagram.com/reels/", R.drawable.ic_instagram_colored, Collections.singletonList("com.instagram.android")),
        FACEBOOK(3, R.string.facebook, "https://m.facebook.com/", R.drawable.ic_facebook, Arrays.asList("com.facebook.katana", "com.facebook.lite")),
        TIKTOK(4, R.string.tiktok, "https://www.tiktok.com/", R.drawable.ic_tiktok_colored, Arrays.asList("com.zhiliaoapp.musically", "com.ss.android.ugc.trill")),
        STATUS_SAVER(5, R.string.wa_status_title, "intent://snaptubeapp.com/whatsapp#Intent;action=android.intent.action.VIEW;component=com.snaptube.premium/.whatsapp.WhatsAppStatusActivity;end;", R.drawable.ic_myfiles_whatsapp, Collections.singletonList("com.whatsapp")),
        TWITTER(6, R.string.twitter, "http://mobile.twitter.com", R.drawable.ic_twiiter_colored, Collections.singletonList("com.twitter.android")),
        TWITTER_X(6, R.string.twitter, "https://x.com", R.drawable.ic_twiiter_colored, Collections.singletonList("com.twitter.android"));
        
        public final int icon;
        public final int id;
        public final List<String> packageNameList;
        public final int title;
        public final String url;

        SpeedDial(int i, int i2, String str, int i3, List list) {
            this.id = i;
            this.title = i2;
            this.url = str;
            this.icon = i3;
            this.packageNameList = list;
        }

        public boolean isDeprecated() {
            if (this != INSTAGRAM && this != TWITTER) {
                return false;
            }
            return true;
        }
    }

    public static List c() {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = EnumSet.allOf(SpeedDial.class).iterator();
        while (it2.hasNext()) {
            SpeedDial speedDial = (SpeedDial) it2.next();
            if (!speedDial.isDeprecated()) {
                SpeeddialInfo speeddialInfo = new SpeeddialInfo();
                speeddialInfo.type = 1;
                speeddialInfo.position = speedDial.ordinal();
                speeddialInfo.url = speedDial.url;
                speeddialInfo.title = PhoenixApplication.y().getString(speedDial.title);
                speeddialInfo.createTime = System.currentTimeMillis();
                speeddialInfo.siteId = speedDial.id;
                speeddialInfo.setPackageNameList(speedDial.packageNameList);
                arrayList.add(speeddialInfo);
            }
        }
        return arrayList;
    }

    public static ListPageResponse d(String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(h(str));
        return new ListPageResponse.Builder().card(arrayList).clear(Boolean.FALSE).build();
    }

    public static int e(String str) {
        Iterator it2 = EnumSet.allOf(SpeedDial.class).iterator();
        while (it2.hasNext()) {
            SpeedDial speedDial = (SpeedDial) it2.next();
            if (speedDial.url.equalsIgnoreCase(str)) {
                return speedDial.id;
            }
        }
        return -1;
    }

    public static String f() {
        if (a == null) {
            int b = jk1.b(PhoenixApplication.y(), 15);
            a = "https://img-click.thejeu.com/image/em-video/87383944815f5fc5091ab9454a058e2f_" + b + "_" + b + ".jpeg";
        }
        return a;
    }

    public static int g(String str) {
        int e = e(str);
        Iterator it2 = EnumSet.allOf(SpeedDial.class).iterator();
        while (it2.hasNext()) {
            SpeedDial speedDial = (SpeedDial) it2.next();
            if (!speedDial.isDeprecated() && speedDial.id == e) {
                return speedDial.icon;
            }
        }
        return -1;
    }

    public static Card h(String str) {
        Context y = PhoenixApplication.y();
        SharedPreferences sharedPreferences = y.getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0);
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(new CardAnnotation(20005, sharedPreferences.getString("key.speeddial_title", y.getString(R.string.title_speeddial))));
        arrayList.add(new CardAnnotation(20006, sharedPreferences.getString("key.speeddial_icon", f())));
        arrayList.add(new CardAnnotation.Builder().annotationId(20090).intValue(1).build());
        arrayList.add(new CardAnnotation(20103, str));
        return new Card.Builder().cardId(Integer.valueOf((int) Sdk.SDKMetric.SDKMetricType.AD_WILL_CLOSE_VALUE)).annotation(arrayList).build();
    }

    public static int i(String str) {
        int e = e(str);
        Iterator it2 = EnumSet.allOf(SpeedDial.class).iterator();
        while (it2.hasNext()) {
            SpeedDial speedDial = (SpeedDial) it2.next();
            if (!speedDial.isDeprecated() && speedDial.id == e) {
                return speedDial.title;
            }
        }
        return -1;
    }

    public static boolean j(List list) {
        if (list != null && !list.isEmpty()) {
            for (int i = 0; i < list.size(); i++) {
                if (bl5.e(PhoenixApplication.y(), (String) list.get(i))) {
                    return true;
                }
            }
        }
        return false;
    }

    public static /* synthetic */ int k(SpeeddialInfo speeddialInfo, SpeeddialInfo speeddialInfo2) {
        return Boolean.compare(j(speeddialInfo2.packageNameList), j(speeddialInfo.packageNameList));
    }

    public static /* synthetic */ void l(String str, Emitter emitter) {
        if (b.h(PhoenixApplication.y()).i() == 0) {
            if (TextUtils.isEmpty(Config.V1()) && !Config.H2()) {
                List c = c();
                b.h(PhoenixApplication.y()).e(c);
                m(c);
                Config.F5();
                gj7.b();
                emitter.onNext(d(str));
                return;
            }
            emitter.onNext(ListPageResponse.EMPTY);
            return;
        }
        gj7.a();
        emitter.onNext(d(str));
    }

    public static void m(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            SpeeddialInfo speeddialInfo = (SpeeddialInfo) it2.next();
            arrayList.add(new SiteInfo(speeddialInfo.url, speeddialInfo.title, speeddialInfo.smallIconUrl, speeddialInfo.largeIconUrl, speeddialInfo.backgroundColor, speeddialInfo.foregroundColor, speeddialInfo.type, speeddialInfo.timestamp, speeddialInfo.hot));
        }
        if (TextUtils.isEmpty(Config.r())) {
            b.h(PhoenixApplication.y()).B(arrayList, "local_version");
        }
    }

    public static void n(List list) {
        Collections.sort(list, new Comparator() { // from class: o.nj7
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int k;
                k = SpeedDialUtil.k((SpeeddialInfo) obj, (SpeeddialInfo) obj2);
                return k;
            }
        });
    }

    public static c o(final String str) {
        return c.l(new w3() { // from class: o.oj7
            @Override // o.w3
            public final void call(Object obj) {
                SpeedDialUtil.l(str, (Emitter) obj);
            }
        }, Emitter.BackpressureMode.BUFFER).x0(q18.b);
    }
}
