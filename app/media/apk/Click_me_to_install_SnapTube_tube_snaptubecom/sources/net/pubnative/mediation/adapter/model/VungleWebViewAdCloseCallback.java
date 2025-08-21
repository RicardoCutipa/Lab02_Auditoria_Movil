package net.pubnative.mediation.adapter.model;

import android.webkit.JavascriptInterface;
import kotlin.Metadata;
import net.pubnative.mediation.utils.CloseAdListener;
import o.cr3;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\tR\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lnet/pubnative/mediation/adapter/model/VungleWebViewAdCloseCallback;", "", "Lnet/pubnative/mediation/utils/CloseAdListener;", "closeListener", "<init>", "(Lnet/pubnative/mediation/utils/CloseAdListener;)V", "Lo/dd8;", "onCloseClick", "()V", "Lnet/pubnative/mediation/utils/CloseAdListener;", "", "lastClickTime", "J", "ads_vungle_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes5.dex */
public final class VungleWebViewAdCloseCallback {
    @NotNull
    private final CloseAdListener closeListener;
    private long lastClickTime;

    public VungleWebViewAdCloseCallback(@NotNull CloseAdListener closeAdListener) {
        cr3.f(closeAdListener, "closeListener");
        this.closeListener = closeAdListener;
    }

    @JavascriptInterface
    public final void onCloseClick() {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.lastClickTime > 500) {
            this.lastClickTime = currentTimeMillis;
            this.closeListener.onClickAdClose();
        }
    }
}
