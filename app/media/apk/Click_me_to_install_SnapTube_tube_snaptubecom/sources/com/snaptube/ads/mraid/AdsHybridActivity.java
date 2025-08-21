package com.snaptube.ads.mraid;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.ActionBar;
import com.mopub.mraid.PlacementType;
import com.snaptube.ads.mraid.AdsHybridActivity;
import com.snaptube.base.BaseActivity;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.util.ProductionEnv;
import javax.annotation.Nonnull;
import kotlin.Metadata;
import net.pubnative.mediation.request.model.PubnativeAdModel;
import o.aa;
import o.cr3;
import o.nf1;
import o.z9;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 '2\u00020\u0001:\u0001'B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003J\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u0003J\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0003R\u001c\u0010\u001a\u001a\n \u0017*\u0004\u0018\u00010\u00160\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\"\u0010\u001c\u001a\u00020\u001b8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010\"\u001a\u00020\u00168\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\"\u0010\u0019\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006("}, d2 = {"Lcom/snaptube/ads/mraid/AdsHybridActivity;", "Lcom/snaptube/base/BaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lo/dd8;", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "", "hasFocus", "onWindowFocusChanged", "(Z)V", "hideBottomStatusBar", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "onBackPressed", "B0", "A0", "", "kotlin.jvm.PlatformType", "b", "Ljava/lang/String;", Format.Fields.TAG, "Lcom/snaptube/ads/mraid/PlayableAdView;", "playableAdView", "Lcom/snaptube/ads/mraid/PlayableAdView;", "getPlayableAdView", "()Lcom/snaptube/ads/mraid/PlayableAdView;", "setPlayableAdView", "(Lcom/snaptube/ads/mraid/PlayableAdView;)V", "placementId", "getPlacementId", "()Ljava/lang/String;", "setPlacementId", "(Ljava/lang/String;)V", "Companion", "ads_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class AdsHybridActivity extends BaseActivity {
    @NotNull
    public static final Companion Companion = new Companion(null);
    public final String b = AdsHybridActivity.class.getCanonicalName();
    public String placementId;
    public PlayableAdView playableAdView;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/snaptube/ads/mraid/AdsHybridActivity$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "placementId", "Lo/dd8;", "start", "(Landroid/content/Context;Ljava/lang/String;)V", "KEY_PLACEMENT_ID", "Ljava/lang/String;", "ads_release"}, k = 1, mv = {1, 8, 0})
    /* loaded from: classes3.dex */
    public static final class Companion {
        public Companion() {
        }

        public final void start(@NotNull Context context, @NotNull String str) {
            cr3.f(context, "context");
            cr3.f(str, "placementId");
            Intent intent = new Intent(context, AdsHybridActivity.class);
            intent.putExtra("placementId", str);
            if (!(context instanceof Activity)) {
                intent.setFlags(268435456);
            }
            context.startActivity(intent);
        }

        public /* synthetic */ Companion(nf1 nf1Var) {
            this();
        }
    }

    public static final void C0(View view, int i, int i2) {
        cr3.f(view, "$decorView");
        view.setSystemUiVisibility(i);
    }

    public static final void D0(View view, int i, int i2) {
        cr3.f(view, "$decorView");
        if ((i2 & 4) == 0) {
            view.setSystemUiVisibility(i);
        }
    }

    public final void A0() {
        requestWindowFeature(1);
        getWindow().setFlags(1024, 1024);
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.hide();
        }
        android.app.ActionBar actionBar = getActionBar();
        if (actionBar != null) {
            actionBar.hide();
        }
    }

    public final void B0() {
        final View decorView = getWindow().getDecorView();
        cr3.e(decorView, "window.decorView");
        decorView.setSystemUiVisibility(5894);
        decorView.setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: o.de
            @Override // android.view.View.OnSystemUiVisibilityChangeListener
            public final void onSystemUiVisibilityChange(int i) {
                AdsHybridActivity.C0(decorView, r2, i);
            }
        });
    }

    @NotNull
    public final String getPlacementId() {
        String str = this.placementId;
        if (str != null) {
            return str;
        }
        cr3.w("placementId");
        return null;
    }

    @NotNull
    public final PlayableAdView getPlayableAdView() {
        PlayableAdView playableAdView = this.playableAdView;
        if (playableAdView != null) {
            return playableAdView;
        }
        cr3.w("playableAdView");
        return null;
    }

    public final void hideBottomStatusBar() {
        getWindow().getAttributes().systemUiVisibility = 2050;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        getPlayableAdView().onBackPressed();
        super.onBackPressed();
    }

    @Override // com.snaptube.base.BaseActivity, com.dywx.dyframework.base.DyAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        Object obj;
        getWindow().setFlags(16777216, 16777216);
        super.onCreate(bundle);
        ProductionEnv.d(this.b, "onCreate...");
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            obj = extras.get("placementId");
        } else {
            obj = null;
        }
        cr3.d(obj, "null cannot be cast to non-null type kotlin.String");
        setPlacementId((String) obj);
        A0();
        hideBottomStatusBar();
        final View decorView = getWindow().getDecorView();
        cr3.e(decorView, "window.decorView");
        decorView.setSystemUiVisibility(4102);
        decorView.setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: o.ce
            @Override // android.view.View.OnSystemUiVisibilityChangeListener
            public final void onSystemUiVisibilityChange(int i) {
                AdsHybridActivity.D0(decorView, r2, i);
            }
        });
        setPlayableAdView(new PlayableAdView(this, getPlacementId(), PlacementType.INTERSTITIAL));
        setContentView(getPlayableAdView(), new FrameLayout.LayoutParams(-1, -1));
        getPlayableAdView().setAdListener(new aa() { // from class: com.snaptube.ads.mraid.AdsHybridActivity$onCreate$2
            @Override // o.aa
            public void onAdClick(@Nullable String str, @Nullable String str2, @Nullable String str3) {
                String str4;
                str4 = AdsHybridActivity.this.b;
                ProductionEnv.d(str4, "onAdClick...placementId=" + str + " realPlacementId=" + str2 + " provider=" + str3);
            }

            @Override // o.aa
            public void onAdClose(@Nullable String str) {
                String str2;
                str2 = AdsHybridActivity.this.b;
                ProductionEnv.d(str2, "onAdClose...placementId=" + str);
                AdsHybridActivity.this.getPlayableAdView().destroyAdView();
                AdsHybridActivity.this.finish();
            }

            @Override // o.aa
            public void onAdError(@Nullable String str, @Nullable Throwable th) {
                String str2;
                str2 = AdsHybridActivity.this.b;
                ProductionEnv.d(str2, "onAdError...placementId=" + str + " e=" + th);
                AdsHybridActivity.this.getPlayableAdView().destroyAdView();
                AdsHybridActivity.this.finish();
            }

            @Override // o.aa
            public void onAdFill(@Nullable String str, @Nullable String str2, @Nullable String str3) {
                String str4;
                str4 = AdsHybridActivity.this.b;
                ProductionEnv.d(str4, "onAdFill...placementId=" + str + " realPlacementId=" + str2 + " provider=" + str3);
                AdsHybridActivity.this.getPlayableAdView().showAd();
            }

            @Override // o.aa
            public /* bridge */ /* synthetic */ void onAdImpression(String str, String str2, String str3, @Nonnull PubnativeAdModel pubnativeAdModel) {
                z9.a(this, str, str2, str3, pubnativeAdModel);
            }

            @Override // o.aa
            public void onAdNetworkRequest(@Nullable String str, @Nullable String str2, @Nullable String str3) {
                String str4;
                str4 = AdsHybridActivity.this.b;
                ProductionEnv.d(str4, "onAdNetworkRequest...placementId=" + str + " realPlacementId=" + str2 + " provider=" + str3);
            }

            @Override // o.aa
            public void onAdRequest(@Nullable String str) {
                String str2;
                str2 = AdsHybridActivity.this.b;
                ProductionEnv.d(str2, "onAdRequest...placementId=" + str);
            }

            @Override // o.aa
            public /* bridge */ /* synthetic */ void onAdResourceReady(int i) {
                z9.b(this, i);
            }

            @Override // o.aa
            public void onAdRewarded(@Nullable String str) {
                String str2;
                str2 = AdsHybridActivity.this.b;
                ProductionEnv.d(str2, "onAdRewarded...placementId=" + str);
            }

            @Override // o.aa
            public void onAdSkip(@Nullable String str) {
                String str2;
                str2 = AdsHybridActivity.this.b;
                ProductionEnv.d(str2, "onAdSkip...placementId=" + str);
            }

            @Override // o.aa
            public void onAdImpression(@Nullable String str, @Nullable String str2, @Nullable String str3) {
                String str4;
                str4 = AdsHybridActivity.this.b;
                ProductionEnv.d(str4, "onAdImpression...placementId=" + str + " realPlacementId=" + str2 + " provider=" + str3);
            }
        });
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(@NotNull MenuItem menuItem) {
        cr3.f(menuItem, "item");
        if (menuItem.getItemId() == 16908332) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        getWindow().getDecorView().setSystemUiVisibility(5894);
        getWindow().getDecorView().setSystemUiVisibility(5380);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            B0();
        }
    }

    public final void setPlacementId(@NotNull String str) {
        cr3.f(str, "<set-?>");
        this.placementId = str;
    }

    public final void setPlayableAdView(@NotNull PlayableAdView playableAdView) {
        cr3.f(playableAdView, "<set-?>");
        this.playableAdView = playableAdView;
    }
}
