package com.snaptube.premium.dialog.custom;

import android.content.Context;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.exoplayer.impl.VideoDetailInfo;
import com.snaptube.exoplayer.impl.VideoPlayInfo;
import com.snaptube.ktx.fragment.FragmentKt;
import com.snaptube.mixed_list.fragment.MixedListFragment;
import com.snaptube.premium.R;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.dialog.custom.FeedVideoGuide;
import com.snaptube.premium.log.ReportPropertyBuilder;
import java.util.Map;
import kotlin.Metadata;
import kotlin.text.Regex;
import o.cr3;
import o.dq7;
import o.if2;
import o.nf1;
import o.q18;
/* loaded from: classes4.dex */
public final class FeedVideoGuide {
    public static final a h = new a(null);
    public final MixedListFragment a;
    public final RecyclerView b;
    public View c;
    public View d;
    public final Runnable e;
    public final b f;
    public final c g;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"Lcom/snaptube/premium/dialog/custom/FeedVideoGuide$TouchViewGroup;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "(Lcom/snaptube/premium/dialog/custom/FeedVideoGuide;Landroid/content/Context;)V", "dispatchTouchEvent", "", "ev", "Landroid/view/MotionEvent;", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes4.dex */
    public final class TouchViewGroup extends FrameLayout {
        public final /* synthetic */ FeedVideoGuide a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TouchViewGroup(FeedVideoGuide feedVideoGuide, Context context) {
            super(context);
            cr3.f(context, "context");
            this.a = feedVideoGuide;
        }

        public static final void b(FeedVideoGuide feedVideoGuide) {
            cr3.f(feedVideoGuide, "this$0");
            feedVideoGuide.e(false);
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchTouchEvent(MotionEvent motionEvent) {
            cr3.f(motionEvent, "ev");
            if (motionEvent.getAction() == 0) {
                Handler handler = q18.a;
                final FeedVideoGuide feedVideoGuide = this.a;
                handler.post(new Runnable() { // from class: com.snaptube.premium.dialog.custom.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        FeedVideoGuide.TouchViewGroup.b(FeedVideoGuide.this);
                    }
                });
            }
            return super.dispatchTouchEvent(motionEvent);
        }
    }

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public static final void e(MixedListFragment mixedListFragment, RecyclerView recyclerView) {
            FeedVideoGuide feedVideoGuide;
            cr3.f(mixedListFragment, "$fragment");
            cr3.f(recyclerView, "$recyclerView");
            if (!FragmentKt.d(mixedListFragment)) {
                return;
            }
            Object tag = recyclerView.getTag(R.id.lottie_guide);
            if (tag instanceof FeedVideoGuide) {
                feedVideoGuide = (FeedVideoGuide) tag;
            } else {
                feedVideoGuide = null;
            }
            if (feedVideoGuide != null) {
                return;
            }
            FeedVideoGuide feedVideoGuide2 = new FeedVideoGuide(mixedListFragment, recyclerView, null);
            recyclerView.setTag(R.id.lottie_guide, feedVideoGuide2);
            feedVideoGuide2.g();
        }

        public final void c(VideoPlayInfo videoPlayInfo) {
            VideoDetailInfo videoDetailInfo;
            String str;
            Map a;
            String str2;
            if (Config.x3() && !Config.I2() && videoPlayInfo != null && (videoDetailInfo = videoPlayInfo.videoDetailInfo) != null && (str = videoDetailInfo.r) != null && (a = dq7.a(str)) != null && (str2 = (String) a.get("server_tag")) != null && new Regex("(feed|tab|hashtag|column)").containsMatchIn(str2)) {
                Config.l6(true);
            }
        }

        public final void d(final MixedListFragment mixedListFragment, final RecyclerView recyclerView) {
            q18.a.post(new Runnable() { // from class: o.gf2
                @Override // java.lang.Runnable
                public final void run() {
                    FeedVideoGuide.a.e(MixedListFragment.this, recyclerView);
                }
            });
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b extends RecyclerView.i {
        public b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void a() {
            Handler handler = q18.a;
            handler.removeCallbacks(FeedVideoGuide.this.e);
            handler.postDelayed(FeedVideoGuide.this.e, 30L);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void b(int i, int i2) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void d(int i, int i2) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void e(int i, int i2, int i3) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void f(int i, int i2) {
            a();
        }
    }

    /* loaded from: classes4.dex */
    public static final class c implements View.OnAttachStateChangeListener {
        public c() {
        }

        public static final void b(FeedVideoGuide feedVideoGuide) {
            cr3.f(feedVideoGuide, "this$0");
            feedVideoGuide.e(true);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            cr3.f(view, "p0");
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            view.removeOnAttachStateChangeListener(this);
            Handler handler = q18.a;
            final FeedVideoGuide feedVideoGuide = FeedVideoGuide.this;
            handler.post(new Runnable() { // from class: o.hf2
                @Override // java.lang.Runnable
                public final void run() {
                    FeedVideoGuide.c.b(FeedVideoGuide.this);
                }
            });
        }
    }

    public /* synthetic */ FeedVideoGuide(MixedListFragment mixedListFragment, RecyclerView recyclerView, nf1 nf1Var) {
        this(mixedListFragment, recyclerView);
    }

    public static final void f(FeedVideoGuide feedVideoGuide) {
        cr3.f(feedVideoGuide, "this$0");
        if (FragmentKt.d(feedVideoGuide.a) && ViewCompat.isAttachedToWindow(feedVideoGuide.b)) {
            feedVideoGuide.g();
        }
    }

    public final void e(boolean z) {
        View view = this.c;
        if (view == null) {
            return;
        }
        if (!z) {
            view.removeOnAttachStateChangeListener(this.g);
            ViewParent parent = view.getParent();
            cr3.e(parent, "guideView.parent");
            if (!(parent instanceof ViewGroup)) {
                parent = null;
            }
            ViewGroup viewGroup = (ViewGroup) parent;
            if (viewGroup != null) {
                viewGroup.removeView(view);
            }
        }
        this.c = null;
        View view2 = this.d;
        if (view2 != null) {
            ViewParent parent2 = view2.getParent();
            cr3.e(parent2, "parent");
            if (!(parent2 instanceof ViewGroup)) {
                parent2 = null;
            }
            ViewGroup viewGroup2 = (ViewGroup) parent2;
            if (viewGroup2 != null) {
                viewGroup2.removeView(view2);
            }
        }
        this.d = null;
        RecyclerView.Adapter adapter = this.b.getAdapter();
        if (adapter != null) {
            adapter.unregisterAdapterDataObserver(this.f);
        }
    }

    public final void g() {
        View b2;
        ViewGroup viewGroup;
        ViewParent viewParent;
        ViewGroup viewGroup2;
        b2 = if2.b(this.b);
        if (b2 instanceof ViewGroup) {
            viewGroup = (ViewGroup) b2;
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            return;
        }
        View view = this.c;
        if (view != null) {
            viewParent = view.getParent();
        } else {
            viewParent = null;
        }
        if (cr3.a(viewParent, viewGroup)) {
            return;
        }
        if (this.c != null) {
            e(false);
        }
        if (!ViewCompat.isLaidOut(viewGroup)) {
            return;
        }
        View inflate = LayoutInflater.from(this.a.getContext()).inflate(R.layout.layout_feed_video_guide, (ViewGroup) null);
        inflate.addOnAttachStateChangeListener(this.g);
        this.c = inflate;
        viewGroup.addView(inflate);
        FragmentActivity activity = this.a.getActivity();
        if (activity != null && (viewGroup2 = (ViewGroup) activity.findViewById(16908290)) != null && viewGroup2.getChildCount() >= 1) {
            Context context = viewGroup2.getContext();
            cr3.e(context, "context");
            TouchViewGroup touchViewGroup = new TouchViewGroup(this, context);
            this.d = touchViewGroup;
            viewGroup2.addView(touchViewGroup, 1);
        }
        RecyclerView.Adapter adapter = this.b.getAdapter();
        if (adapter != null) {
            adapter.registerAdapterDataObserver(this.f);
        }
        Config.w5(true);
        ReportPropertyBuilder.e().setEventName("Exposure").setAction("videoplay_guide_bubble").reportEvent();
    }

    public FeedVideoGuide(MixedListFragment mixedListFragment, RecyclerView recyclerView) {
        this.a = mixedListFragment;
        this.b = recyclerView;
        this.e = new Runnable() { // from class: o.ff2
            @Override // java.lang.Runnable
            public final void run() {
                FeedVideoGuide.f(FeedVideoGuide.this);
            }
        };
        this.f = new b();
        this.g = new c();
    }
}
