package com.snaptube.player_guide;

import androidx.annotation.Keep;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.ads.feedback.data.AdFbPostKey;
import com.snaptube.extractor.pluginlib.common.QuickDownloadConfigProvider;
import com.snaptube.player_guide.IPlayerGuideConfig;
import com.snaptube.player_guide.UtmSourceStorage;
import com.snaptube.player_guide.bean.UtmSourceReferrerBean;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.util.ProductionEnv;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import o.av0;
import o.cr3;
import o.m03;
import o.ma8;
import o.nf1;
import o.s26;
import o.vu2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes3.dex */
public final class UtmSourceStorage {
    public static final a d = new a(null);
    public final String a;
    public final s26 b;
    public UtmSourceReferrerData c;

    @Keep
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0014\u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u000bH\u0086\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u000f¢\u0006\u0004\b\u0016\u0010\u0003R#\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\r0\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/snaptube/player_guide/UtmSourceStorage$UtmSourceReferrerData;", "", "<init>", "()V", "", CampaignEx.JSON_KEY_TIMESTAMP, "", "effectiveTime", "", "isTimeout", "(JI)Z", "", "packageName", "Lcom/snaptube/player_guide/bean/UtmSourceReferrerBean;", "bean", "Lo/dd8;", "add", "(Ljava/lang/String;Lcom/snaptube/player_guide/bean/UtmSourceReferrerBean;)V", "remove", "(Ljava/lang/String;)V", QuickDownloadConfigProvider.METHOD_GET, "(Ljava/lang/String;)Lcom/snaptube/player_guide/bean/UtmSourceReferrerBean;", "remoteOutdatedValue", "", "map", "Ljava/util/Map;", "getMap", "()Ljava/util/Map;", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
    /* loaded from: classes3.dex */
    public static final class UtmSourceReferrerData {
        @NotNull
        private final Map<String, UtmSourceReferrerBean> map = new LinkedHashMap();

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean isTimeout(long j, int i) {
            if (j + (i * 86400000) < System.currentTimeMillis()) {
                return true;
            }
            return false;
        }

        public final void add(@NotNull String str, @NotNull UtmSourceReferrerBean utmSourceReferrerBean) {
            cr3.f(str, "packageName");
            cr3.f(utmSourceReferrerBean, "bean");
            this.map.put(str, utmSourceReferrerBean);
        }

        @Nullable
        public final UtmSourceReferrerBean get(@NotNull String str) {
            cr3.f(str, "packageName");
            return this.map.get(str);
        }

        @NotNull
        public final Map<String, UtmSourceReferrerBean> getMap() {
            return this.map;
        }

        public final void remoteOutdatedValue() {
            av0.C(this.map.entrySet(), new vu2() { // from class: com.snaptube.player_guide.UtmSourceStorage$UtmSourceReferrerData$remoteOutdatedValue$1
                {
                    super(1);
                }

                @Override // o.vu2
                @NotNull
                public final Boolean invoke(@NotNull Map.Entry<String, UtmSourceReferrerBean> entry) {
                    boolean isTimeout;
                    cr3.f(entry, "it");
                    isTimeout = UtmSourceStorage.UtmSourceReferrerData.this.isTimeout(entry.getValue().saveTimestamp, entry.getValue().referrerEffectiveTimeDays);
                    return Boolean.valueOf(isTimeout);
                }
            });
        }

        public final void remove(@Nullable String str) {
            ma8.d(this.map).remove(str);
        }
    }

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public UtmSourceStorage(String str) {
        cr3.f(str, "key");
        this.a = str;
        this.b = s26.c(PhoenixApplication.y(), "pref.referrer_guide_config");
        this.c = new UtmSourceReferrerData();
    }

    public final IPlayerGuideConfig.a a(String str) {
        cr3.f(str, "packageName");
        c();
        UtmSourceReferrerBean b = b(str);
        if (b == null) {
            return null;
        }
        return m03.b0().c().g(b.adPos);
    }

    public final UtmSourceReferrerBean b(String str) {
        cr3.f(str, "packageName");
        return this.c.get(str);
    }

    public final void c() {
        try {
            Object d2 = this.b.d(this.a, UtmSourceReferrerData.class, new UtmSourceReferrerData());
            cr3.e(d2, "preferences.getObject(ke… UtmSourceReferrerData())");
            this.c = (UtmSourceReferrerData) d2;
            d();
        } catch (Exception e) {
            ProductionEnv.logException("ShareUtmSourceParseException", e);
        }
    }

    public final void d() {
        this.c.remoteOutdatedValue();
        this.b.edit().a(this.a, this.c).apply();
    }

    public final void e(String str) {
        cr3.f(str, "packageName");
        this.c.remove(str);
        this.b.edit().a(this.a, this.c).apply();
    }

    public final void f(PlayerGuideAdPos playerGuideAdPos, String str) {
        cr3.f(playerGuideAdPos, AdFbPostKey.AD_POS);
        cr3.f(str, "packageName");
        c();
        UtmSourceReferrerBean utmSourceReferrerBean = new UtmSourceReferrerBean();
        utmSourceReferrerBean.adPos = playerGuideAdPos;
        utmSourceReferrerBean.packageName = str;
        utmSourceReferrerBean.saveTimestamp = System.currentTimeMillis();
        utmSourceReferrerBean.referrerEffectiveTimeDays = m03.E(playerGuideAdPos);
        utmSourceReferrerBean.videoInfoEffectiveTimeMins = m03.J(playerGuideAdPos);
        this.c.add(str, utmSourceReferrerBean);
        this.b.edit().a(this.a, this.c).apply();
    }
}
