package com.snaptube.playerv2.views;

import android.view.ViewGroup;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import o.cr3;
import o.ie3;
import o.me3;
import o.qh3;
/* loaded from: classes3.dex */
public interface b extends me3 {

    /* loaded from: classes3.dex */
    public static final class a {
        public static void a(b bVar, ie3 ie3Var, ie3 ie3Var2) {
            cr3.f(ie3Var2, "newQuality");
            me3.a.a(bVar, ie3Var, ie3Var2);
        }

        public static void b(b bVar, VideoInfo videoInfo) {
            me3.a.b(bVar, videoInfo);
        }
    }

    void W(boolean z);

    void b0(long j, long j2, boolean z);

    ViewGroup getContainerView();

    void t(qh3 qh3Var);
}
