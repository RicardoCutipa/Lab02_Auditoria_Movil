package com.snaptube.playerv2.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.snaptube.exoplayer.impl.VideoDetailInfo;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.playerv2.views.PlaybackControlView;
import com.snaptube.playerv2.views.PlaybackErrorOverlayView;
import com.snaptube.playerv2.views.PlaybackGestureDetectorView;
import com.snaptube.playerv2.views.PlaybackTinyControlView;
import com.snaptube.playerv2.views.b;
import kotlin.Metadata;
import o.cr3;
import o.ie3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u00012\u00020\u0002:\u0001!B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0005\u0010\tB#\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0005\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H&¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0016H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u000fH&¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u000fH&¢\u0006\u0004\b\u001d\u0010\u001cJ\u0011\u0010\u001f\u001a\u0004\u0018\u00010\u001eH&¢\u0006\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lcom/snaptube/playerv2/views/PlaybackView;", "Landroid/widget/FrameLayout;", "Lcom/snaptube/playerv2/views/b;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "set", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/snaptube/playerv2/views/PlaybackView$a;", "callback", "Lo/dd8;", "setCallback", "(Lcom/snaptube/playerv2/views/PlaybackView$a;)V", "Lcom/snaptube/exoplayer/impl/VideoDetailInfo;", "video", "i", "(Lcom/snaptube/exoplayer/impl/VideoDetailInfo;)V", "", "verticalEnabled", "horizontalEnabled", "setGestureDetectorEnabled", "(ZZ)V", "b", "()V", "e", "Lcom/snaptube/playerv2/views/c;", "getControlView", "()Lcom/snaptube/playerv2/views/c;", "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public abstract class PlaybackView extends FrameLayout implements b {

    /* loaded from: classes3.dex */
    public interface a extends PlaybackErrorOverlayView.a, PlaybackControlView.b, PlaybackGestureDetectorView.b, PlaybackTinyControlView.a {

        /* renamed from: com.snaptube.playerv2.views.PlaybackView$a$a  reason: collision with other inner class name */
        /* loaded from: classes3.dex */
        public static final class C0387a {
            public static boolean a(a aVar) {
                return PlaybackErrorOverlayView.a.C0385a.a(aVar);
            }

            public static boolean b(a aVar) {
                return PlaybackErrorOverlayView.a.C0385a.b(aVar);
            }

            public static void c(a aVar, int i) {
                PlaybackGestureDetectorView.b.a.a(aVar, i);
            }

            public static boolean d(a aVar) {
                return PlaybackGestureDetectorView.b.a.b(aVar);
            }

            public static void e(a aVar) {
                PlaybackControlView.b.a.a(aVar);
            }

            public static void f(a aVar) {
                PlaybackControlView.b.a.b(aVar);
            }

            public static void g(a aVar) {
                PlaybackControlView.b.a.c(aVar);
            }

            public static void h(a aVar) {
                PlaybackControlView.b.a.d(aVar);
            }

            public static void i(a aVar) {
                PlaybackControlView.b.a.e(aVar);
            }

            public static void j(a aVar) {
                PlaybackControlView.b.a.f(aVar);
            }

            public static void k(a aVar) {
                PlaybackTinyControlView.a.C0386a.a(aVar);
            }

            public static void l(a aVar) {
                PlaybackControlView.b.a.g(aVar);
            }

            public static void m(a aVar, PlaybackControlView.ComponentType componentType) {
                cr3.f(componentType, "type");
                PlaybackControlView.b.a.h(aVar, componentType);
            }

            public static void n(a aVar, int i) {
                PlaybackControlView.b.a.i(aVar, i);
            }

            public static void o(a aVar) {
                PlaybackGestureDetectorView.b.a.c(aVar);
            }

            public static void p(a aVar, long j) {
                PlaybackGestureDetectorView.b.a.d(aVar, j);
            }

            public static void q(a aVar, long j) {
                PlaybackControlView.b.a.j(aVar, j);
            }

            public static void r(a aVar) {
                PlaybackControlView.b.a.k(aVar);
            }

            public static void s(a aVar, long j) {
                PlaybackGestureDetectorView.b.a.e(aVar, j);
            }

            public static void t(a aVar, long j) {
                PlaybackControlView.b.a.l(aVar, j);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlaybackView(@NotNull Context context) {
        super(context);
        cr3.f(context, "context");
    }

    public abstract void b();

    @Override // o.me3
    public void d(VideoInfo videoInfo) {
        b.a.b(this, videoInfo);
    }

    public abstract void e();

    public void f(ie3 ie3Var, ie3 ie3Var2) {
        b.a.a(this, ie3Var, ie3Var2);
    }

    @NotNull
    public abstract /* synthetic */ ViewGroup getContainerView();

    @Nullable
    public abstract c getControlView();

    public abstract void i(VideoDetailInfo videoDetailInfo);

    public abstract void setCallback(@NotNull a aVar);

    public abstract void setGestureDetectorEnabled(boolean z, boolean z2);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlaybackView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        cr3.f(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlaybackView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        cr3.f(context, "context");
    }
}
