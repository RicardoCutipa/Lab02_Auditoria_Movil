package com.mbridge.msdk.b.a;

import com.mbridge.msdk.out.PreloadListener;
import java.lang.ref.WeakReference;
/* loaded from: classes.dex */
public final class a implements PreloadListener {
    WeakReference<PreloadListener> a;
    private int b = 0;
    private boolean c = false;

    public a(PreloadListener preloadListener) {
        if (preloadListener != null) {
            this.a = new WeakReference<>(preloadListener);
        }
    }

    public final boolean a() {
        return this.c;
    }

    @Override // com.mbridge.msdk.out.PreloadListener
    public final void onPreloadFaild(String str) {
        WeakReference<PreloadListener> weakReference = this.a;
        if (weakReference != null && weakReference.get() != null) {
            this.a.get().onPreloadFaild(str);
        }
    }

    @Override // com.mbridge.msdk.out.PreloadListener
    public final void onPreloadSucceed() {
        WeakReference<PreloadListener> weakReference = this.a;
        if (weakReference != null && weakReference.get() != null) {
            this.a.get().onPreloadSucceed();
        }
    }

    public final void a(boolean z) {
        this.c = z;
    }
}
