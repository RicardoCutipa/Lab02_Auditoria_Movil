package com.snaptube.ads_log_v2;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Environment;
import android.os.Looper;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import com.snaptube.base.BaseApplication;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.base.utils.ThreadPool;
import java.io.File;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import net.pubnative.mediation.adapter.network.SnaptubeNetworkAdapter;
import o.di2;
import o.fb1;
import o.j10;
import o.nc;
import o.nf3;
import o.o18;
import o.vc0;
import o.vv7;
import o.zy2;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public class b {
    public static volatile b f;
    public static final long g = TimeUnit.MINUTES.toMillis(5);
    public Context b;
    public final Map a = Collections.synchronizedMap(new HashMap());
    public final List c = Collections.synchronizedList(new LinkedList());
    public volatile long d = 0;
    public volatile JSONObject e = null;

    /* loaded from: classes3.dex */
    public class a implements Runnable {
        public final /* synthetic */ Context a;

        public a(Context context) {
            this.a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
            intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
            intentFilter.addAction("android.intent.action.PACKAGE_CHANGED");
            intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
            intentFilter.addDataScheme("package");
            try {
                vc0.a(this.a, new AdLogReceiver(), intentFilter, 2);
            } catch (IllegalArgumentException e) {
                ProductionEnv.logException("register receiver error", e);
            }
        }
    }

    /* renamed from: com.snaptube.ads_log_v2.b$b  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public class RunnableC0374b implements Runnable {
        public final /* synthetic */ AdLogV2Event a;

        public RunnableC0374b(AdLogV2Event adLogV2Event) {
            this.a = adLogV2Event;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.k(this.a);
        }
    }

    /* loaded from: classes3.dex */
    public static /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[AdLogV2Action.values().length];
            a = iArr;
            try {
                iArr[AdLogV2Action.AD_REQUEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[AdLogV2Action.AD_FILL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[AdLogV2Action.AD_CLICK_INTERNAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[AdLogV2Action.AD_CLICK_NETWORK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* loaded from: classes3.dex */
    public interface d {
        void a(AdLogV2Event adLogV2Event);
    }

    public b(Context context) {
        this.b = context.getApplicationContext();
    }

    public static long e(long j) {
        return (j / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
    }

    public static b g() {
        if (f == null) {
            synchronized (b.class) {
                try {
                    if (f == null) {
                        i(BaseApplication.f);
                    }
                } finally {
                }
            }
        }
        return f;
    }

    public static boolean h() {
        if (Environment.getExternalStorageState().equals("mounted") && vv7.G().size() > 1 && Environment.isExternalStorageRemovable()) {
            return true;
        }
        return false;
    }

    public static void i(Context context) {
        Context applicationContext = context.getApplicationContext();
        f = new b(applicationContext);
        f.c.add(nc.a.c());
        f.c.add(AdEventLocalRecorder.a.c());
        AdLogAttributionCache.j();
        o18.i(new a(applicationContext));
    }

    public synchronized void b(d dVar) {
        if (dVar != null) {
            if (!this.c.contains(dVar)) {
                this.c.add(dVar);
            }
        }
    }

    public final void c(AdLogV2Event adLogV2Event, nf3 nf3Var) {
        String str;
        if (adLogV2Event.getAppRes() != null && adLogV2Event.getAppRes().getGuideTask() != null && !TextUtils.isEmpty(adLogV2Event.getAppRes().getGuideTask().k) && adLogV2Event.getAction() == AdLogV2Action.AD_CLICK_INTERNAL) {
            if (zy2.a(GlobalConfig.getAppContext()) && zy2.b(GlobalConfig.getAppContext())) {
                str = adLogV2Event.getAppRes().getGuideTask().a;
            } else {
                str = adLogV2Event.getAppRes().getGuideTask().k;
            }
            nf3Var.setProperty("preview_type", str);
        }
    }

    public final synchronized void d(nf3 nf3Var) {
        try {
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - this.d <= g) {
                if (this.e == null) {
                }
                nf3Var.addAllProperties(this.e);
            }
            this.d = currentTimeMillis;
            this.e = new JSONObject();
            File externalStorageDirectory = Environment.getExternalStorageDirectory();
            if (externalStorageDirectory != null && externalStorageDirectory.exists()) {
                long x = di2.x(externalStorageDirectory.getAbsolutePath());
                long y = di2.y(externalStorageDirectory.getAbsolutePath());
                this.e.put("internal_total_storage_size", e(x));
                this.e.put("used_internal_storage_size", e(x - y));
                boolean h = h();
                this.e.put("is_have_external_storage", h);
                if (h) {
                    long K = vv7.K(false);
                    long q = vv7.q(false);
                    this.e.put("total_storage_size", e(K));
                    this.e.put("used_storage_size", e(K - q));
                    this.e.put("remaining_external_storage_size", e(q));
                }
            }
            nf3Var.addAllProperties(this.e);
        } catch (Throwable th) {
            throw th;
        }
    }

    public void f(nf3 nf3Var) {
        ((j10) fb1.a(this.b)).K0().g(nf3Var);
    }

    public void j(AdLogV2Event adLogV2Event) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            k(adLogV2Event);
        } else {
            ThreadPool.a(new RunnableC0374b(adLogV2Event));
        }
    }

    public final void k(AdLogV2Event adLogV2Event) {
        String str;
        String reportAdPos;
        String str2;
        long currentTimeMillis;
        synchronized (this.c) {
            try {
                for (d dVar : this.c) {
                    dVar.a(adLogV2Event);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!TextUtils.isEmpty(adLogV2Event.getPackageName())) {
            adLogV2Event.setGuideAppInstalled(Boolean.valueOf(com.snaptube.ads_log_v2.a.b(this.b, adLogV2Event.getPackageName())));
        }
        int i = c.a[adLogV2Event.getAction().ordinal()];
        String str3 = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3 && i != 4) {
                    adLogV2Event.setClickAdTriggerAction(null);
                }
            } else {
                Long l = (Long) this.a.get(adLogV2Event.getAdPos());
                if (l == null) {
                    currentTimeMillis = -1;
                } else {
                    currentTimeMillis = System.currentTimeMillis() - l.longValue();
                }
                adLogV2Event.setIntervalTime(Long.valueOf(currentTimeMillis));
            }
        } else if (adLogV2Event.getFirstRequestInMediation().booleanValue()) {
            this.a.put(adLogV2Event.getAdPos(), Long.valueOf(System.currentTimeMillis()));
        }
        nf3 property = new ReportPropertyBuilder().setEventName("Ad").setAction(adLogV2Event.getAction().name).setProperty("ad_provider", adLogV2Event.getAdProvider());
        if (adLogV2Event.getAdForm() == null) {
            str = null;
        } else {
            str = adLogV2Event.getAdForm().name;
        }
        nf3 property2 = property.setProperty("ad_form", str).setProperty("ad_placement_id", adLogV2Event.getAdPlacementId());
        if (adLogV2Event.getReportAdPos() == null) {
            reportAdPos = adLogV2Event.getAdPos();
        } else {
            reportAdPos = adLogV2Event.getReportAdPos();
        }
        nf3 property3 = property2.setProperty(SnaptubeNetworkAdapter.AD_POS, reportAdPos).setProperty("real_ad_pos", adLogV2Event.getRealAdPos()).setProperty("ad_pos_parent", adLogV2Event.getAdPosParent());
        if (adLogV2Event.getResourcesType() == null) {
            str2 = null;
        } else {
            str2 = adLogV2Event.getResourcesType().name;
        }
        nf3 property4 = property3.setProperty("resources_type", str2).setProperty("ad_title", adLogV2Event.getAdTitle()).setProperty("ad_subtitle", adLogV2Event.getAdSubtitle()).setProperty("title", adLogV2Event.getTitle()).setProperty("subtitle", adLogV2Event.getDesc()).setProperty("ad_cta", adLogV2Event.getAdCTA()).setProperty("ad_banner_url", adLogV2Event.getAdBannerUrl()).setProperty("ad_icon_url", adLogV2Event.getAdIconUrl()).setProperty("guide_app_installed", adLogV2Event.getGuideAppInstalled()).setProperty("arg3", adLogV2Event.getPackageName()).setProperty("ad_elapse", adLogV2Event.getAdElapse()).setProperty("ad_impression_to_click_elapsed", adLogV2Event.getClickElapse()).setProperty("interval_time", adLogV2Event.getIntervalTime()).setProperty("is_first_request_in_mediation", adLogV2Event.getFirstRequestInMediation()).setProperty("ad_video_play_count", adLogV2Event.getAdVideoPlayCount()).setProperty("play_duration", adLogV2Event.getPlayDuration()).setProperty("ad_video_duration", adLogV2Event.getAdVideoDuration()).setProperty("type", adLogV2Event.getGuideType()).setProperty("is_virtual_request_direct", adLogV2Event.isVirtualRequest());
        if (adLogV2Event.getAdRequestType() != null) {
            str3 = adLogV2Event.getAdRequestType().name;
        }
        nf3 a2 = property4.setProperty("request_type", str3).setProperty("layer_index", adLogV2Event.getLayerIndex()).setProperty("number_fill_in_mediation", adLogV2Event.getFilledOrder()).setProperty("server_waterfall_config", adLogV2Event.getWaterfallConfig()).setProperty("exposure_percentage", adLogV2Event.getExposurePercentage()).setProperty("is_rendering_complete", adLogV2Event.isRenderingComplete()).setProperty("rendering_duration", adLogV2Event.getRenderingDuration()).setProperty("click_ad_trigger_action", adLogV2Event.getClickAdTriggerAction()).setProperty("bid_price", Float.valueOf(adLogV2Event.getBidPrice())).a(adLogV2Event.getEventTime());
        c(adLogV2Event, a2);
        d(a2);
        if (adLogV2Event.getExtras() != null) {
            for (Map.Entry<String, Object> entry : adLogV2Event.getExtras().entrySet()) {
                if (entry.getValue() != null && !TextUtils.isEmpty(entry.getKey())) {
                    a2.setProperty(entry.getKey(), entry.getValue());
                }
            }
        }
        ((j10) fb1.a(this.b)).K0().g(a2);
    }
}
