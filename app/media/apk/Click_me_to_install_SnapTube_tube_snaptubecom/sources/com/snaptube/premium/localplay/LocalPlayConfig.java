package com.snaptube.premium.localplay;

import android.content.Context;
import android.content.SharedPreferences;
import com.snaptube.premium.localplay.background.Background;
import com.vungle.ads.internal.protos.Sdk;
import com.wandoujia.base.config.GlobalConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.b;
import kotlin.collections.CollectionsKt___CollectionsKt;
import o.b03;
import o.cr3;
import o.i14;
import o.kf1;
import o.tu2;
import o.vu0;
import o.wu0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes4.dex */
public final class LocalPlayConfig {
    public static final LocalPlayConfig b;
    public static final i14 c;
    public static final i14 d;
    public static final List e;
    public final /* synthetic */ kf1 a;

    static {
        LocalPlayConfig localPlayConfig = new LocalPlayConfig();
        b = localPlayConfig;
        c = b.b(new tu2() { // from class: com.snaptube.premium.localplay.LocalPlayConfig$onlineConfig$2
            @Override // o.tu2
            @NotNull
            public final SharedPreferences invoke() {
                return LocalPlayConfig.b.c();
            }
        });
        d = b.b(new tu2() { // from class: com.snaptube.premium.localplay.LocalPlayConfig$defaultHost$2
            @Override // o.tu2
            @Nullable
            public final String invoke() {
                SharedPreferences e2;
                e2 = LocalPlayConfig.b.e();
                return e2.getString("key.dynamic_background_host", "https://st-lyric.mb-cdn.com");
            }
        });
        e = vu0.m(new Background(116, localPlayConfig.d() + "/lyrics/background/mp4/cover/116.jpg", localPlayConfig.d() + "/lyrics/background/mp4/116.mp4"), new Background(364, localPlayConfig.d() + "/lyrics/background/mp4/cover/364.jpg", localPlayConfig.d() + "/lyrics/background/mp4/364.mp4"), new Background(348, localPlayConfig.d() + "/lyrics/background/mp4/cover/348.jpg", localPlayConfig.d() + "/lyrics/background/mp4/348.mp4"), new Background(36, localPlayConfig.d() + "/lyrics/background/mp4/cover/36.jpg", localPlayConfig.d() + "/lyrics/background/mp4/36.mp4"), new Background(119, localPlayConfig.d() + "/lyrics/background/mp4/cover/119.jpg", localPlayConfig.d() + "/lyrics/background/mp4/119.mp4"), new Background(Sdk.SDKError.Reason.AD_CLOSED_MISSING_HEARTBEAT_VALUE, localPlayConfig.d() + "/lyrics/background/mp4/cover/318.jpg", localPlayConfig.d() + "/lyrics/background/mp4/318.mp4"), new Background(345, localPlayConfig.d() + "/lyrics/background/mp4/cover/345.jpg", localPlayConfig.d() + "/lyrics/background/mp4/345.mp4"), new Background(440, localPlayConfig.d() + "/lyrics/background/mp4/cover/440.jpg", localPlayConfig.d() + "/lyrics/background/mp4/440.mp4"), new Background(488, localPlayConfig.d() + "/lyrics/background/mp4/cover/488.jpg", localPlayConfig.d() + "/lyrics/background/mp4/488.mp4"), new Background(38, localPlayConfig.d() + "/lyrics/background/mp4/cover/38.jpg", localPlayConfig.d() + "/lyrics/background/mp4/38.mp4"));
    }

    public LocalPlayConfig() {
        Context appContext = GlobalConfig.getAppContext();
        cr3.e(appContext, "getAppContext()");
        this.a = new kf1(appContext);
    }

    public final List b() {
        Collection collection;
        List M0;
        Set<String> stringSet = e().getStringSet("key.dynamic_background_list", null);
        if (stringSet != null) {
            try {
                collection = new ArrayList(wu0.t(stringSet, 10));
                for (String str : stringSet) {
                    collection.add((Background) new b03().k(str, Background.class));
                }
            } catch (Exception unused) {
                collection = e;
            }
            if (collection != null && (M0 = CollectionsKt___CollectionsKt.M0(collection)) != null) {
                return M0;
            }
        }
        return e;
    }

    public SharedPreferences c() {
        return this.a.a();
    }

    public final String d() {
        return (String) d.getValue();
    }

    public final SharedPreferences e() {
        return (SharedPreferences) c.getValue();
    }
}
