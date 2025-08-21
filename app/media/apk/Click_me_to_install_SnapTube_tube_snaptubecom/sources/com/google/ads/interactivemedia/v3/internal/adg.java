package com.google.ads.interactivemedia.v3.internal;

import android.util.Log;
import com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class adg extends ce {
    private final /* synthetic */ ade a;

    public adg(ade adeVar) {
        this.a = adeVar;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ce, com.google.ads.interactivemedia.v3.internal.cf
    public final void a(aw awVar) {
        this.a.d();
        String valueOf = String.valueOf(awVar);
        StringBuilder sb = new StringBuilder(valueOf.length() + 13);
        sb.append("Player Error:");
        sb.append(valueOf);
        Log.e("IMA SDK", sb.toString());
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ce, com.google.ads.interactivemedia.v3.internal.cf
    public final void a(boolean z, int i) {
        List<VideoAdPlayer.VideoAdPlayerCallback> list;
        List<VideoAdPlayer.VideoAdPlayerCallback> list2;
        List<VideoAdPlayer.VideoAdPlayerCallback> list3;
        if (i == 2) {
            list = this.a.g;
            for (VideoAdPlayer.VideoAdPlayerCallback videoAdPlayerCallback : list) {
                videoAdPlayerCallback.onBuffering();
            }
        } else if (i == 3) {
            list2 = this.a.g;
            for (VideoAdPlayer.VideoAdPlayerCallback videoAdPlayerCallback2 : list2) {
                videoAdPlayerCallback2.onLoaded();
            }
        } else if (i == 4) {
            list3 = this.a.g;
            for (VideoAdPlayer.VideoAdPlayerCallback videoAdPlayerCallback3 : list3) {
                videoAdPlayerCallback3.onEnded();
            }
        }
    }
}
