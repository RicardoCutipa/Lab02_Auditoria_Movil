package com.snaptube.ads.mraid;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.util.ProductionEnv;
import kotlin.Metadata;
import o.cr3;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0007R\u001c\u0010\u001d\u001a\n \u001a*\u0004\u0018\u00010\u00190\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/snaptube/ads/mraid/CompatActivityManagerStrategy;", "Lcom/snaptube/ads/mraid/IActivityManagerStrategy;", "Landroidx/appcompat/app/AppCompatActivity;", "appCompatActivity", "<init>", "(Landroidx/appcompat/app/AppCompatActivity;)V", "getContext", "()Landroidx/appcompat/app/AppCompatActivity;", "", SnapAdConstants.KEY_ORI, "Lo/dd8;", "setOrientation", "(I)V", "", "isForeground", "()Z", "init", "()V", "destroy", "Landroidx/lifecycle/Lifecycle;", "getMyLifecycle", "()Landroidx/lifecycle/Lifecycle;", "a", "Landroidx/appcompat/app/AppCompatActivity;", "getAppCompatActivity", "", "kotlin.jvm.PlatformType", "b", "Ljava/lang/String;", Format.Fields.TAG, "ads_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class CompatActivityManagerStrategy implements IActivityManagerStrategy {
    public final AppCompatActivity a;
    public final String b;

    public CompatActivityManagerStrategy(@NotNull AppCompatActivity appCompatActivity) {
        cr3.f(appCompatActivity, "appCompatActivity");
        this.a = appCompatActivity;
        this.b = CompatActivityManagerStrategy.class.getCanonicalName();
    }

    @Override // com.snaptube.ads.mraid.IActivityManagerStrategy
    public void destroy() {
        ProductionEnv.d(this.b, "destroy...");
    }

    @NotNull
    public final AppCompatActivity getAppCompatActivity() {
        return this.a;
    }

    @Override // com.snaptube.ads.mraid.IActivityManagerStrategy
    @NotNull
    public Lifecycle getMyLifecycle() {
        Lifecycle lifecycle = this.a.getLifecycle();
        cr3.e(lifecycle, "appCompatActivity.lifecycle");
        return lifecycle;
    }

    @Override // com.snaptube.ads.mraid.IActivityManagerStrategy
    public void init() {
        ProductionEnv.d(this.b, "init...");
    }

    @Override // com.snaptube.ads.mraid.IActivityManagerStrategy
    public boolean isForeground() {
        String str = this.b;
        Lifecycle.State b = this.a.getLifecycle().b();
        ProductionEnv.d(str, "currentState = " + b);
        if (this.a.getLifecycle().b() == Lifecycle.State.RESUMED) {
            return true;
        }
        return false;
    }

    @Override // com.snaptube.ads.mraid.IActivityManagerStrategy
    public void setOrientation(int i) {
        this.a.setRequestedOrientation(i);
    }

    @Override // com.snaptube.ads.mraid.IActivityManagerStrategy
    @NotNull
    public AppCompatActivity getContext() {
        return this.a;
    }
}
