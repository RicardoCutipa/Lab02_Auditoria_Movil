package com.google.android.exoplayer2.source.ads;

import android.view.View;
import android.view.ViewGroup;
import com.google.android.exoplayer2.source.ads.AdsMediaSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import java.io.IOException;
/* loaded from: classes2.dex */
public interface a {

    /* renamed from: com.google.android.exoplayer2.source.ads.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public interface InterfaceC0215a {
        View[] getAdOverlayViews();

        ViewGroup getAdViewGroup();
    }

    /* loaded from: classes2.dex */
    public interface b {
        void a(AdPlaybackState adPlaybackState);

        void b(AdsMediaSource.AdLoadException adLoadException, DataSpec dataSpec);

        void onAdClicked();

        void onAdTapped();
    }

    void b(b bVar, InterfaceC0215a interfaceC0215a);

    void handlePrepareError(int i, int i2, IOException iOException);

    void setSupportedContentTypes(int... iArr);

    void stop();
}
