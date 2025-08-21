package com.snaptube.ads.view;

import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import o.cr3;
import o.n01;
import o.tu2;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Ljava/lang/Runnable;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AdBanner$mImpressionTimeoutRunnable$2 extends Lambda implements tu2 {
    final /* synthetic */ AdBanner this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdBanner$mImpressionTimeoutRunnable$2(AdBanner adBanner) {
        super(0);
        this.this$0 = adBanner;
    }

    public static final void b(AdBanner adBanner) {
        cr3.f(adBanner, "this$0");
        if (adBanner.h != null) {
            WeakReference weakReference = adBanner.h;
            cr3.c(weakReference);
            n01 n01Var = (n01) weakReference.get();
            if (n01Var != null) {
                n01Var.b();
            }
        }
    }

    @Override // o.tu2
    @NotNull
    public final Runnable invoke() {
        final AdBanner adBanner = this.this$0;
        return new Runnable() { // from class: com.snaptube.ads.view.a
            @Override // java.lang.Runnable
            public final void run() {
                AdBanner$mImpressionTimeoutRunnable$2.b(AdBanner.this);
            }
        };
    }
}
