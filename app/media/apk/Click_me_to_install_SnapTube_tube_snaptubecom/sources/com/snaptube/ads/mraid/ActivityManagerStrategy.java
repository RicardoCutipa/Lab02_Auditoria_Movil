package com.snaptube.ads.mraid;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.ComponentName;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.h;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.player_guide.c;
import com.snaptube.util.ProductionEnv;
import java.util.List;
import kotlin.Metadata;
import kotlin.b;
import o.cr3;
import o.i14;
import o.j24;
import o.tu2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001d\u0010\u0007J\u0017\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001e\u0010\u0007J\u0017\u0010\u001f\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001f\u0010\u0007J\u0017\u0010 \u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0004H\u0016¢\u0006\u0004\b \u0010\u0007J\u001f\u0010\"\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\"\u0010\u001cJ\u0017\u0010#\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0004H\u0016¢\u0006\u0004\b#\u0010\u0007R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\tR\u001c\u0010+\u001a\n (*\u0004\u0018\u00010'0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u001b\u00100\u001a\u00020,8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b$\u0010/R\u0014\u00102\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b1\u0010\u0017¨\u00063"}, d2 = {"Lcom/snaptube/ads/mraid/ActivityManagerStrategy;", "Lcom/snaptube/ads/mraid/IActivityManagerStrategy;", "Landroid/app/Application$ActivityLifecycleCallbacks;", "Lo/j24;", "Landroid/app/Activity;", "mActivity", "<init>", "(Landroid/app/Activity;)V", "getContext", "()Landroid/app/Activity;", "", SnapAdConstants.KEY_ORI, "Lo/dd8;", "setOrientation", "(I)V", "", "isForeground", "()Z", "init", "()V", "destroy", "Landroidx/lifecycle/Lifecycle;", "getMyLifecycle", "()Landroidx/lifecycle/Lifecycle;", "activity", "Landroid/os/Bundle;", "savedInstanceState", "onActivityCreated", "(Landroid/app/Activity;Landroid/os/Bundle;)V", "onActivityStarted", "onActivityResumed", "onActivityPaused", "onActivityStopped", "outState", "onActivitySaveInstanceState", "onActivityDestroyed", "a", "Landroid/app/Activity;", "getMActivity", "", "kotlin.jvm.PlatformType", "b", "Ljava/lang/String;", Format.Fields.TAG, "Landroidx/lifecycle/h;", c.a, "Lo/i14;", "()Landroidx/lifecycle/h;", "mLifecycleRegistry", "getLifecycle", "lifecycle", "ads_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class ActivityManagerStrategy implements IActivityManagerStrategy, Application.ActivityLifecycleCallbacks, j24 {
    public final Activity a;
    public final String b;
    public final i14 c;

    public ActivityManagerStrategy(@NotNull Activity activity) {
        cr3.f(activity, "mActivity");
        this.a = activity;
        this.b = ActivityManagerStrategy.class.getCanonicalName();
        this.c = b.b(new tu2() { // from class: com.snaptube.ads.mraid.ActivityManagerStrategy$mLifecycleRegistry$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final h invoke() {
                return new h(ActivityManagerStrategy.this);
            }
        });
        Application application = activity.getApplication();
        cr3.d(application, "null cannot be cast to non-null type android.app.Application");
        application.registerActivityLifecycleCallbacks(this);
    }

    public final h a() {
        return (h) this.c.getValue();
    }

    @Override // com.snaptube.ads.mraid.IActivityManagerStrategy
    public void destroy() {
        Application application = this.a.getApplication();
        cr3.d(application, "null cannot be cast to non-null type android.app.Application");
        application.unregisterActivityLifecycleCallbacks(this);
    }

    @Override // com.snaptube.ads.mraid.IActivityManagerStrategy
    @NotNull
    public Activity getContext() {
        return this.a;
    }

    @Override // o.j24
    @NotNull
    public Lifecycle getLifecycle() {
        return a();
    }

    @NotNull
    public final Activity getMActivity() {
        return this.a;
    }

    @Override // com.snaptube.ads.mraid.IActivityManagerStrategy
    @NotNull
    public Lifecycle getMyLifecycle() {
        return getLifecycle();
    }

    @Override // com.snaptube.ads.mraid.IActivityManagerStrategy
    public void init() {
        Application application = this.a.getApplication();
        cr3.d(application, "null cannot be cast to non-null type android.app.Application");
        application.registerActivityLifecycleCallbacks(this);
        if (isForeground()) {
            a().o(Lifecycle.State.RESUMED);
        } else {
            a().o(Lifecycle.State.STARTED);
        }
    }

    @Override // com.snaptube.ads.mraid.IActivityManagerStrategy
    public boolean isForeground() {
        ComponentName componentName;
        String str;
        Object systemService = this.a.getSystemService("activity");
        cr3.d(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        ActivityManager activityManager = (ActivityManager) systemService;
        String str2 = this.b;
        ProductionEnv.d(str2, "isForeground am = " + activityManager);
        List<ActivityManager.RunningTaskInfo> runningTasks = activityManager.getRunningTasks(1);
        String str3 = this.b;
        ProductionEnv.d(str3, "isForeground runningTaskInfoList = " + runningTasks);
        cr3.e(runningTasks, "runningTaskInfoList");
        if (!runningTasks.isEmpty()) {
            componentName = runningTasks.get(0).topActivity;
            String str4 = this.b;
            String localClassName = this.a.getLocalClassName();
            ProductionEnv.d(str4, "isForeground componentName = " + componentName + ", activity = " + localClassName);
            String localClassName2 = this.a.getLocalClassName();
            if (componentName != null) {
                str = componentName.getClassName();
            } else {
                str = null;
            }
            if (cr3.a(localClassName2, str)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(@NotNull Activity activity, @Nullable Bundle bundle) {
        cr3.f(activity, "activity");
        if (cr3.a(activity, this.a)) {
            ProductionEnv.d(this.b, "onActivityCreated...");
            a().o(Lifecycle.State.CREATED);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(@NotNull Activity activity) {
        cr3.f(activity, "activity");
        if (cr3.a(activity, this.a)) {
            ProductionEnv.d(this.b, "onActivityDestroyed...");
            a().o(Lifecycle.State.DESTROYED);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(@NotNull Activity activity) {
        cr3.f(activity, "activity");
        if (cr3.a(activity, this.a)) {
            ProductionEnv.d(this.b, "onActivityPaused...");
            a().o(Lifecycle.State.STARTED);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(@NotNull Activity activity) {
        cr3.f(activity, "activity");
        if (cr3.a(activity, this.a)) {
            ProductionEnv.d(this.b, "onActivityResumed...");
            a().o(Lifecycle.State.RESUMED);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(@NotNull Activity activity, @NotNull Bundle bundle) {
        cr3.f(activity, "activity");
        cr3.f(bundle, "outState");
        if (cr3.a(activity, this.a)) {
            ProductionEnv.d(this.b, "onActivitySaveInstanceState...");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(@NotNull Activity activity) {
        cr3.f(activity, "activity");
        if (cr3.a(activity, this.a)) {
            ProductionEnv.d(this.b, "onActivityStarted...");
            a().o(Lifecycle.State.STARTED);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(@NotNull Activity activity) {
        cr3.f(activity, "activity");
        if (cr3.a(activity, this.a)) {
            ProductionEnv.d(this.b, "onActivityStopped...");
            a().o(Lifecycle.State.CREATED);
        }
    }

    @Override // com.snaptube.ads.mraid.IActivityManagerStrategy
    public void setOrientation(int i) {
        this.a.setRequestedOrientation(i);
    }
}
