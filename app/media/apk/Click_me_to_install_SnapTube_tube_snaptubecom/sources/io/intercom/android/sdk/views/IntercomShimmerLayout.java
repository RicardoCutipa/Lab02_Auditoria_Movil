package io.intercom.android.sdk.views;

import android.annotation.TargetApi;
import android.content.Context;
import android.util.AttributeSet;
import com.facebook.shimmer.Shimmer;
import com.facebook.shimmer.ShimmerFrameLayout;
/* loaded from: classes5.dex */
public class IntercomShimmerLayout extends ShimmerFrameLayout {
    private static final Shimmer SHIMMER_CONFIG = ((Shimmer.a) ((Shimmer.a) ((Shimmer.a) ((Shimmer.a) ((Shimmer.a) new Shimmer.a().t(0.0f)).o(0.01f)).j(1500)).n(0.6f)).q(100)).a();

    public IntercomShimmerLayout(Context context) {
        super(context);
        init();
    }

    private void init() {
        setShimmer(SHIMMER_CONFIG);
    }

    public IntercomShimmerLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }

    public IntercomShimmerLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init();
    }

    @TargetApi(21)
    public IntercomShimmerLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        init();
    }
}
