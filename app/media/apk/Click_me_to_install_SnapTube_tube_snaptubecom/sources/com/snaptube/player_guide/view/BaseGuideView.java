package com.snaptube.player_guide.view;

import android.app.Activity;
import com.snaptube.ads.feedback.data.AdFbPostKey;
import com.snaptube.player_guide.IPlayerGuide;
import com.snaptube.player_guide.PlayerGuideAdPos;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.wandoujia.base.config.GlobalConfig;
import kotlin.b;
import net.pubnative.mediation.adapter.network.SnaptubeNetworkAdapter;
import o.cr3;
import o.fb1;
import o.i14;
import o.j10;
import o.nf1;
import o.tu2;
import o.x6;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes3.dex */
public abstract class BaseGuideView {
    public static final a d;
    public static String e;
    public final PlayerGuideAdPos a;
    public final i14 b;
    public final i14 c;

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public final String a() {
            return BaseGuideView.e;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    static {
        a aVar = new a(null);
        d = aVar;
        String simpleName = aVar.getClass().getSimpleName();
        cr3.e(simpleName, "this::class.java.simpleName");
        e = simpleName;
    }

    public BaseGuideView(PlayerGuideAdPos playerGuideAdPos) {
        cr3.f(playerGuideAdPos, AdFbPostKey.AD_POS);
        this.a = playerGuideAdPos;
        this.b = b.b(new tu2() { // from class: com.snaptube.player_guide.view.BaseGuideView$playerGuide$2
            @Override // o.tu2
            public final IPlayerGuide invoke() {
                return ((j10) fb1.a(GlobalConfig.getAppContext().getApplicationContext())).M0();
            }
        });
        this.c = b.b(new tu2() { // from class: com.snaptube.player_guide.view.BaseGuideView$activity$2
            @Override // o.tu2
            @Nullable
            public final Activity invoke() {
                return x6.c();
            }
        });
    }

    public final Activity b() {
        return (Activity) this.c.getValue();
    }

    public final PlayerGuideAdPos c() {
        return this.a;
    }

    public final IPlayerGuide d() {
        Object value = this.b.getValue();
        cr3.e(value, "<get-playerGuide>(...)");
        return (IPlayerGuide) value;
    }

    public final void e(String str) {
        cr3.f(str, "action");
        new ReportPropertyBuilder().setEventName("Dialog").setAction(str).setProperty("type", "guide_popup").setProperty(SnaptubeNetworkAdapter.AD_POS, this.a.getName()).reportEvent();
    }

    public abstract boolean f();
}
