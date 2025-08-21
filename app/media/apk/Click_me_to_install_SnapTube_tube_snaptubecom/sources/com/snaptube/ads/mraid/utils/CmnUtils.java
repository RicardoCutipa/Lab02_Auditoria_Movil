package com.snaptube.ads.mraid.utils;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewParent;
import android.webkit.WebView;
import androidx.appcompat.app.AppCompatActivity;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.ads.mraid.ActivityManagerStrategy;
import com.snaptube.ads.mraid.CompatActivityManagerStrategy;
import com.snaptube.ads.mraid.IActivityManagerStrategy;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.player_guide.c;
import com.snaptube.util.ProductionEnv;
import com.vungle.ads.internal.Constants;
import io.intercom.android.sdk.models.carousel.ActionType;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.text.StringsKt__StringsKt;
import net.pubnative.mediation.adapter.model.SnaptubeNativeAdModel;
import net.pubnative.mediation.request.model.PubnativeAdModel;
import o.cr3;
import o.d61;
import o.dq3;
import o.go3;
import o.nn1;
import o.wq7;
import o.z51;
import o.zd0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0019\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010#\u001a\u00020\u001e¢\u0006\u0004\b%\u0010&J\u0015\u0010(\u001a\u00020\u00172\u0006\u0010'\u001a\u00020\u0017¢\u0006\u0004\b(\u0010)J\u0015\u0010*\u001a\u00020\u00172\u0006\u0010'\u001a\u00020\u0017¢\u0006\u0004\b*\u0010)J\u0015\u0010+\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\u001e¢\u0006\u0004\b+\u0010,J%\u0010/\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010-\u001a\u00020 2\u0006\u0010.\u001a\u00020\u0017¢\u0006\u0004\b/\u00100J\u001d\u00101\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010.\u001a\u00020\u0017¢\u0006\u0004\b1\u0010\u001aJ\u001f\u00103\u001a\u0004\u0018\u00010\u00122\u0006\u0010\n\u001a\u00020\t2\u0006\u00102\u001a\u00020\u0017¢\u0006\u0004\b3\u00104J'\u00107\u001a\u0004\u0018\u0001062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u00105\u001a\u00020\u0017¢\u0006\u0004\b7\u00108J!\u00109\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010.\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b9\u0010\u001aJ'\u0010:\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010.\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b:\u0010;J-\u0010>\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010=\u001a\u0004\u0018\u00010<¢\u0006\u0004\b>\u0010?J\u001f\u0010C\u001a\u00020\u00062\u0006\u0010A\u001a\u00020@2\u0006\u0010B\u001a\u00020 H\u0002¢\u0006\u0004\bC\u0010DJ\u0017\u0010E\u001a\u00020\u00062\u0006\u0010A\u001a\u00020@H\u0002¢\u0006\u0004\bE\u0010FJ\u0019\u0010H\u001a\u0004\u0018\u00010G2\u0006\u0010#\u001a\u00020\u001eH\u0002¢\u0006\u0004\bH\u0010IJ\u0019\u0010K\u001a\u0004\u0018\u00010J2\u0006\u0010#\u001a\u00020\u001eH\u0002¢\u0006\u0004\bK\u0010LR\u001c\u0010O\u001a\n M*\u0004\u0018\u00010\u00170\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010N¨\u0006P"}, d2 = {"Lcom/snaptube/ads/mraid/utils/CmnUtils;", "", "<init>", "()V", "Lnet/pubnative/mediation/request/model/PubnativeAdModel;", "pubNativeAdModel", "", "isPlayableAdModelValid", "(Lnet/pubnative/mediation/request/model/PubnativeAdModel;)Z", "Landroid/content/Context;", "context", "Landroid/webkit/WebView;", "webView", "Lo/z51;", "exceptionHandler", "Lo/dd8;", "notifyWebDeviceEnv", "(Landroid/content/Context;Landroid/webkit/WebView;Lo/z51;)V", "Landroid/content/Intent;", "intent", "Landroid/content/ComponentName;", "resolveBrowserComponent", "(Landroid/content/Context;Landroid/content/Intent;)Landroid/content/ComponentName;", "", "packageName", "isPackageInstalled", "(Landroid/content/Context;Ljava/lang/String;)Z", "Landroid/content/pm/PackageInfo;", "getPackageInfo", "(Landroid/content/Context;Ljava/lang/String;)Landroid/content/pm/PackageInfo;", "Landroid/view/View;", "currentView", "", "getVisibilityPercents", "(Landroid/view/View;)I", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lcom/snaptube/ads/mraid/IActivityManagerStrategy;", "getActivityManagerStrategy", "(Landroid/view/View;)Lcom/snaptube/ads/mraid/IActivityManagerStrategy;", "zipUrl", "zipUrlToIndex", "(Ljava/lang/String;)Ljava/lang/String;", "zipUrlToSubIndex", "setDrawDuringWindowsAnimating", "(Landroid/view/View;)V", "type", "url", "onPlayableAdClick", "(Landroid/content/Context;ILjava/lang/String;)V", "navigateToGPApp", ActionType.LINK, "getGPIntent", "(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;", "targetPackageName", "Landroid/content/pm/ActivityInfo;", "getIntentActivity", "(Landroid/content/Context;Landroid/content/Intent;Ljava/lang/String;)Landroid/content/pm/ActivityInfo;", "navigateToWebsiteByDefaultBrowser", "openDeepLink", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Z", "Landroid/os/Bundle;", "options", "safeStartActivity", "(Landroid/content/Context;Landroid/content/Intent;Landroid/os/Bundle;)Z", "Landroid/graphics/Rect;", "rect", "height", c.a, "(Landroid/graphics/Rect;I)Z", "d", "(Landroid/graphics/Rect;)Z", "Landroid/app/Activity;", "a", "(Landroid/view/View;)Landroid/app/Activity;", "Landroidx/appcompat/app/AppCompatActivity;", "b", "(Landroid/view/View;)Landroidx/appcompat/app/AppCompatActivity;", "kotlin.jvm.PlatformType", "Ljava/lang/String;", Format.Fields.TAG, "ads_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class CmnUtils {
    @NotNull
    public static final CmnUtils INSTANCE = new CmnUtils();
    public static final String a = CmnUtils.class.getCanonicalName();

    public static /* synthetic */ boolean safeStartActivity$default(CmnUtils cmnUtils, Context context, Intent intent, Bundle bundle, int i, Object obj) {
        if ((i & 4) != 0) {
            bundle = null;
        }
        return cmnUtils.safeStartActivity(context, intent, bundle);
    }

    public final Activity a(View view) {
        while (view != null) {
            try {
                String str = a;
                ProductionEnv.d(str, "getActivity..." + view);
                if (view.getContext() instanceof Activity) {
                    Context context = view.getContext();
                    cr3.d(context, "null cannot be cast to non-null type android.app.Activity");
                    return (Activity) context;
                }
                ViewParent parent = view.getParent();
                cr3.d(parent, "null cannot be cast to non-null type android.view.View");
                view = (View) parent;
            } catch (Exception e) {
                String str2 = a;
                ProductionEnv.w(str2, "getAppCompatActivityByView..." + e);
            }
        }
        ProductionEnv.d(a, "getActivity...null");
        return null;
    }

    public final AppCompatActivity b(View view) {
        while (view != null) {
            try {
                String str = a;
                ProductionEnv.d(str, "getAppCompatActivityByView..." + view);
                if (view.getContext() instanceof AppCompatActivity) {
                    Context context = view.getContext();
                    cr3.d(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
                    return (AppCompatActivity) context;
                }
                ViewParent parent = view.getParent();
                cr3.d(parent, "null cannot be cast to non-null type android.view.View");
                view = (View) parent;
            } catch (Exception e) {
                String str2 = a;
                ProductionEnv.w(str2, "getAppCompatActivityByView..." + e);
            }
        }
        ProductionEnv.d(a, "getAppCompatActivityByView...null");
        return null;
    }

    public final boolean c(Rect rect, int i) {
        int i2 = rect.bottom;
        if (1 > i2 || i2 >= i) {
            return false;
        }
        return true;
    }

    public final boolean d(Rect rect) {
        if (rect.top > 0) {
            return true;
        }
        return false;
    }

    @Nullable
    public final IActivityManagerStrategy getActivityManagerStrategy(@NotNull View view) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        try {
            String str = a;
            ProductionEnv.d(str, "getActivityManagerStrategy...");
            AppCompatActivity b = b(view);
            if (b == null) {
                Activity a2 = a(view);
                if (a2 != null) {
                    ProductionEnv.d(str, "getActivityManagerStrategy...ActivityLifecycleStrategy");
                    return new ActivityManagerStrategy(a2);
                }
                ProductionEnv.d(str, "getActivityManagerStrategy...can not find Activity and AppCompatActivity!");
                return null;
            }
            ProductionEnv.d(str, "getActivityManagerStrategy...AppCompatActivityLifecycleStrategy");
            return new CompatActivityManagerStrategy(b);
        } catch (Throwable th) {
            ProductionEnv.errorLog(a, "getActivityManagerStrategy execution...", th);
            return null;
        }
    }

    @Nullable
    public final Intent getGPIntent(@NotNull Context context, @NotNull String str) {
        cr3.f(context, "context");
        cr3.f(str, ActionType.LINK);
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
        ActivityInfo intentActivity = getIntentActivity(context, intent, "com.android.vending");
        if (intentActivity == null) {
            return null;
        }
        intent.setComponent(new ComponentName(intentActivity.applicationInfo.packageName, intentActivity.name));
        intent.setFlags(270532608);
        return intent;
    }

    @Nullable
    public final ActivityInfo getIntentActivity(@NotNull Context context, @NotNull Intent intent, @NotNull String str) {
        cr3.f(context, "context");
        cr3.f(intent, "intent");
        cr3.f(str, "targetPackageName");
        List<ResolveInfo> queryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 0);
        cr3.e(queryIntentActivities, "context.packageManager.q…tentActivities(intent, 0)");
        for (ResolveInfo resolveInfo : queryIntentActivities) {
            if (TextUtils.equals(resolveInfo.activityInfo.applicationInfo.packageName, str)) {
                return resolveInfo.activityInfo;
            }
        }
        return null;
    }

    @Nullable
    public final PackageInfo getPackageInfo(@NotNull Context context, @Nullable String str) {
        cr3.f(context, "context");
        PackageManager packageManager = context.getPackageManager();
        try {
            cr3.c(str);
            return packageManager.getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public final int getVisibilityPercents(@NotNull View view) {
        cr3.f(view, "currentView");
        Rect rect = new Rect();
        if (view.getLocalVisibleRect(rect)) {
            int height = view.getHeight();
            if (d(rect)) {
                return ((height - rect.top) * 100) / height;
            }
            if (!c(rect, height)) {
                return 100;
            }
            return (rect.bottom * 100) / height;
        }
        return 0;
    }

    public final boolean isPackageInstalled(@Nullable Context context, @Nullable String str) {
        if (context == null || TextUtils.isEmpty(str) || getPackageInfo(context, str) == null) {
            return false;
        }
        return true;
    }

    public final boolean isPlayableAdModelValid(@Nullable PubnativeAdModel pubnativeAdModel) {
        String creativeType;
        if (pubnativeAdModel != null && (pubnativeAdModel instanceof SnaptubeNativeAdModel)) {
            SnaptubeNativeAdModel snaptubeNativeAdModel = (SnaptubeNativeAdModel) pubnativeAdModel;
            ProductionEnv.debugLog(a, String.valueOf(snaptubeNativeAdModel.getCreativeType()));
            if (!TextUtils.isEmpty(snaptubeNativeAdModel.getPreloadResource()) && (creativeType = snaptubeNativeAdModel.getCreativeType()) != null && StringsKt__StringsKt.R(creativeType, "PLAYABLE", false, 2, null)) {
                return true;
            }
        }
        return false;
    }

    public final boolean navigateToGPApp(@NotNull Context context, @NotNull String str) {
        cr3.f(context, "context");
        cr3.f(str, "url");
        if (go3.d(context, "com.android.vending")) {
            Intent gPIntent = getGPIntent(context, str);
            if (gPIntent == null) {
                return false;
            }
            return safeStartActivity$default(this, context, gPIntent, null, 4, null);
        }
        return navigateToWebsiteByDefaultBrowser(context, str);
    }

    public final boolean navigateToWebsiteByDefaultBrowser(@Nullable Context context, @Nullable String str) {
        if (context == null) {
            return false;
        }
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
        intent.setFlags(268435456);
        ComponentName resolveBrowserComponent = resolveBrowserComponent(context, intent);
        if (resolveBrowserComponent != null) {
            intent.setComponent(resolveBrowserComponent);
        }
        return safeStartActivity$default(this, context, intent, null, 4, null);
    }

    public final void notifyWebDeviceEnv(@NotNull Context context, @NotNull WebView webView, @NotNull z51 z51Var) {
        cr3.f(context, "context");
        cr3.f(webView, "webView");
        cr3.f(z51Var, "exceptionHandler");
        zd0.d(d61.a(nn1.c()), z51Var, null, new CmnUtils$notifyWebDeviceEnv$1(context, webView, null), 2, null);
    }

    public final void onPlayableAdClick(@NotNull Context context, int i, @NotNull String str) {
        cr3.f(context, "context");
        cr3.f(str, "url");
        if (i == 4) {
            navigateToGPApp(context, str);
        } else {
            navigateToWebsiteByDefaultBrowser(context, str);
        }
    }

    public final boolean openDeepLink(@NotNull Context context, @Nullable String str, @NotNull String str2) {
        Intent launchIntentForPackage;
        cr3.f(context, "context");
        cr3.f(str2, "packageName");
        if (!TextUtils.isEmpty(str)) {
            launchIntentForPackage = null;
            if (str != null) {
                try {
                    if (wq7.M(str, "intent:", false, 2, null)) {
                        launchIntentForPackage = Intent.parseUri(str, 1);
                    }
                } catch (Throwable th) {
                    ProductionEnv.errorLog(a, th);
                }
            }
            if (launchIntentForPackage == null) {
                launchIntentForPackage = new Intent();
                launchIntentForPackage.setData(Uri.parse(str));
                launchIntentForPackage.setPackage(str2);
            }
        } else {
            launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(str2);
        }
        return safeStartActivity$default(this, context, launchIntentForPackage, null, 4, null);
    }

    @Nullable
    public final ComponentName resolveBrowserComponent(@NotNull Context context, @NotNull Intent intent) {
        ResolveInfo resolveInfo;
        cr3.f(context, "context");
        cr3.f(intent, "intent");
        try {
            List<ResolveInfo> queryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 0);
            cr3.e(queryIntentActivities, "context.packageManager.q…tentActivities(intent, 0)");
            Iterator<ResolveInfo> it2 = queryIntentActivities.iterator();
            while (true) {
                if (it2.hasNext()) {
                    resolveInfo = it2.next();
                    if (cr3.a(resolveInfo.activityInfo.packageName, "com.android.chrome")) {
                        break;
                    }
                } else {
                    resolveInfo = null;
                    break;
                }
            }
            if (resolveInfo == null) {
                if (queryIntentActivities.isEmpty()) {
                    resolveInfo = null;
                } else {
                    resolveInfo = queryIntentActivities.get(0);
                }
            }
            if (resolveInfo != null && !TextUtils.isEmpty(resolveInfo.activityInfo.packageName) && !TextUtils.isEmpty(resolveInfo.activityInfo.name)) {
                ActivityInfo activityInfo = resolveInfo.activityInfo;
                return new ComponentName(activityInfo.packageName, activityInfo.name);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return null;
    }

    public final boolean safeStartActivity(@Nullable Context context, @Nullable Intent intent, @Nullable Bundle bundle) {
        if (intent == null || context == null) {
            return false;
        }
        String str = a;
        String a2 = dq3.a(intent);
        ProductionEnv.debugLog(str, "safeStartActivity for intent: " + a2);
        try {
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            context.startActivity(intent, bundle);
            return true;
        } catch (Exception e) {
            ProductionEnv.logException("NavigationException", e);
            return false;
        }
    }

    public final void setDrawDuringWindowsAnimating(@NotNull View view) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        if (Build.VERSION.SDK_INT <= 23) {
            try {
                ViewParent parent = view.getRootView().getParent();
                cr3.e(parent, "view.rootView.parent");
                Method declaredMethod = parent.getClass().getDeclaredMethod("setDrawDuringWindowsAnimating", Boolean.TYPE);
                cr3.e(declaredMethod, "rootParent.javaClass\n   …:class.javaPrimitiveType)");
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(parent, Boolean.TRUE);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    @NotNull
    public final String zipUrlToIndex(@NotNull String str) {
        cr3.f(str, "zipUrl");
        return wq7.G(str, "offline.zip", Constants.AD_INDEX_FILE_NAME, false, 4, null);
    }

    @NotNull
    public final String zipUrlToSubIndex(@NotNull String str) {
        cr3.f(str, "zipUrl");
        return wq7.G(str, "offline.zip", "sub_index.html", false, 4, null);
    }
}
