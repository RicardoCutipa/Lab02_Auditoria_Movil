package com.snaptube.plugin.extension.nonlifecycle.youtubemode;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.premium.activity.DownloadDialogWrapperActivity;
import java.util.List;
import o.cr3;
import o.dd8;
import o.f70;
import o.g6;
import o.ig1;
import o.j24;
import o.jg1;
import o.tu2;
import o.wm7;
import o.xm7;
/* loaded from: classes3.dex */
public final class StartDownloadEvent extends f70 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StartDownloadEvent(j24 j24Var, List list, String str, VideoInfo videoInfo, Format format, Bundle bundle, boolean z) {
        super(j24Var, list, str, videoInfo, format, bundle, z);
        cr3.f(list, "sources");
    }

    @Override // o.f70
    public void j(j24 j24Var) {
        k(j24Var, new tu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.youtubemode.StartDownloadEvent$showDownload$1
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m130invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m130invoke() {
                DownloadDialogWrapperActivity.k.a(g6.d(), StartDownloadEvent.this.h(), StartDownloadEvent.this.d(), StartDownloadEvent.this.f());
            }
        });
    }

    public final void k(j24 j24Var, final tu2 tu2Var) {
        final Lifecycle lifecycle;
        wm7 wm7Var;
        if (j24Var != null && (lifecycle = j24Var.getLifecycle()) != null) {
            if (lifecycle.b() == Lifecycle.State.RESUMED) {
                tu2Var.invoke();
                return;
            }
            final xm7 xm7Var = null;
            if (j24Var instanceof wm7) {
                wm7Var = (wm7) j24Var;
            } else {
                wm7Var = null;
            }
            if (wm7Var != null) {
                xm7Var = wm7Var.d();
            }
            jg1 jg1Var = new jg1() { // from class: com.snaptube.plugin.extension.nonlifecycle.youtubemode.StartDownloadEvent$showDownload$observer$1
                @Override // o.jg1
                public /* synthetic */ void F(j24 j24Var2) {
                    ig1.c(this, j24Var2);
                }

                @Override // o.jg1
                public void M(j24 j24Var2) {
                    cr3.f(j24Var2, "owner");
                    Lifecycle.this.d(this);
                    xm7 xm7Var2 = xm7Var;
                    if (xm7Var2 != null) {
                        xm7Var2.c(this);
                    }
                    tu2Var.invoke();
                }

                @Override // o.jg1
                public /* synthetic */ void onDestroy(j24 j24Var2) {
                    ig1.b(this, j24Var2);
                }

                @Override // o.jg1
                public /* synthetic */ void onStart(j24 j24Var2) {
                    ig1.e(this, j24Var2);
                }

                @Override // o.jg1
                public /* synthetic */ void onStop(j24 j24Var2) {
                    ig1.f(this, j24Var2);
                }

                @Override // o.jg1
                public /* synthetic */ void u(j24 j24Var2) {
                    ig1.a(this, j24Var2);
                }
            };
            if (xm7Var != null) {
                xm7Var.a(jg1Var);
            }
            lifecycle.a(jg1Var);
            return;
        }
        tu2Var.invoke();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StartDownloadEvent(j24 j24Var, List list, String str, VideoInfo videoInfo, Format format, Bundle bundle) {
        this(j24Var, list, str, videoInfo, format, bundle, true);
        cr3.f(list, "sources");
    }
}
