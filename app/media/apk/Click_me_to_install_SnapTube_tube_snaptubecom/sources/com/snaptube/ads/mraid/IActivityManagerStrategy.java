package com.snaptube.ads.mraid;

import android.app.Activity;
import androidx.lifecycle.Lifecycle;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\u0007J\u000f\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/snaptube/ads/mraid/IActivityManagerStrategy;", "", "Landroid/app/Activity;", "getContext", "()Landroid/app/Activity;", "Lo/dd8;", "init", "()V", "destroy", "Landroidx/lifecycle/Lifecycle;", "getMyLifecycle", "()Landroidx/lifecycle/Lifecycle;", "", SnapAdConstants.KEY_ORI, "setOrientation", "(I)V", "", "isForeground", "()Z", "ads_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public interface IActivityManagerStrategy {
    void destroy();

    @NotNull
    Activity getContext();

    @NotNull
    Lifecycle getMyLifecycle();

    void init();

    boolean isForeground();

    void setOrientation(int i);
}
