package com.snaptube.ads.mraid;

import android.app.Activity;
import android.webkit.WebView;
import com.dywx.hybrid.BaseHybrid;
import com.snaptube.util.ProductionEnv;
import kotlin.Metadata;
import o.cr3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001c\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¨\u0006\f"}, d2 = {"Lcom/snaptube/ads/mraid/PlayableHybrid;", "Lcom/dywx/hybrid/BaseHybrid;", "activity", "Landroid/app/Activity;", "webView", "Landroid/webkit/WebView;", "(Landroid/app/Activity;Landroid/webkit/WebView;)V", "handleUrl", "", "scheme", "", "url", "ads_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class PlayableHybrid extends BaseHybrid {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayableHybrid(@NotNull Activity activity, @NotNull WebView webView) {
        super(activity, webView);
        cr3.f(activity, "activity");
        cr3.f(webView, "webView");
    }

    @Override // com.dywx.hybrid.BaseHybrid, o.l0
    public boolean handleUrl(@Nullable String str, @Nullable String str2) {
        String name = PlayableHybrid.class.getName();
        ProductionEnv.debugLog(name, "scheme=" + str + "  url=" + str2);
        try {
            return super.handleUrl(str, str2);
        } catch (Throwable th) {
            String name2 = PlayableHybrid.class.getName();
            ProductionEnv.errorLog(name2, "t=" + th);
            return false;
        }
    }
}
