package com.snaptube.premium.activity;

import android.os.Build;
import android.view.View;
import android.view.Window;
import kotlin.Metadata;
import o.p71;
import o.pl6;
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\u0003R\u0016\u0010\f\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/snaptube/premium/activity/ExternalDownloadDialogWrapperActivity;", "Lcom/snaptube/premium/activity/DownloadDialogWrapperActivity;", "<init>", "()V", "", "enableTransparentStatusBar", "()Z", "Lo/dd8;", "onResume", "P0", "l", "Z", "isSet", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class ExternalDownloadDialogWrapperActivity extends DownloadDialogWrapperActivity {
    public boolean l;

    public final void P0() {
        View view;
        if (Build.VERSION.SDK_INT == 35 && pl6.p() && !this.l) {
            Window window = getWindow();
            Window window2 = getWindow();
            if (window2 != null) {
                view = window2.peekDecorView();
            } else {
                view = null;
            }
            p71.e("DecorView", "window:" + window + ", peekDecorView:" + view);
            this.l = true;
        }
    }

    @Override // com.snaptube.premium.activity.DownloadDialogWrapperActivity, com.snaptube.base.BaseActivity
    public boolean enableTransparentStatusBar() {
        return true;
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        P0();
    }
}
