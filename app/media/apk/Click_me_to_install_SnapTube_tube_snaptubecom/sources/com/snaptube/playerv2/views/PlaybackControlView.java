package com.snaptube.playerv2.views;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.annotation.LayoutRes;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.remoteconfig.RemoteConfigConstants$ResponseFieldKey;
import com.mbridge.msdk.c.h;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.exoplayer.impl.VideoDetailInfo;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.player_guide.f;
import com.snaptube.premium.base.ui.R$layout;
import kotlin.Metadata;
import o.cr3;
import o.ie3;
import o.nf1;
import o.qh3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000 \u00122\u00020\u0001:\u0003\u00127\u0013B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH&¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH&¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u000fH&¢\u0006\u0004\b\u0013\u0010\u0011J\u000f\u0010\u0014\u001a\u00020\u000fH&¢\u0006\u0004\b\u0014\u0010\u0011J\u000f\u0010\u0016\u001a\u00020\u0015H&¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001a\u001a\u00020\u000f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H&¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001cH&¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010\"\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u00152\u0006\u0010!\u001a\u00020\u0015H&¢\u0006\u0004\b\"\u0010#J\u001f\u0010&\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020\f2\u0006\u0010%\u001a\u00020\tH&¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020\u000f2\u0006\u0010)\u001a\u00020(H&¢\u0006\u0004\b*\u0010+J\u001f\u0010.\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020\t2\u0006\u0010-\u001a\u00020\tH&¢\u0006\u0004\b.\u0010/J\u0017\u00102\u001a\u00020\u000f2\u0006\u00101\u001a\u000200H&¢\u0006\u0004\b2\u00103J\u000f\u00105\u001a\u000204H&¢\u0006\u0004\b5\u00106¨\u00068"}, d2 = {"Lcom/snaptube/playerv2/views/PlaybackControlView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "set", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", com.snaptube.player_guide.c.a, "()Z", "Lo/dd8;", h.a, "()V", "a", "b", "i", "", "getTimeoutMills", "()J", "Lo/qh3;", "presenter", "setVideoPresenter", "(Lo/qh3;)V", "Lcom/snaptube/playerv2/views/PlaybackControlView$b;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setControlViewListener", "(Lcom/snaptube/playerv2/views/PlaybackControlView$b;)V", "position", IntentUtil.DURATION, "d", "(JJ)V", "playWhenReady", RemoteConfigConstants$ResponseFieldKey.STATE, f.c, "(ZI)V", "Lo/ie3;", Format.Fields.QUALITY, "e", "(Lo/ie3;)V", "width", "height", "g", "(II)V", "Lcom/snaptube/exoplayer/impl/VideoDetailInfo;", "video", "j", "(Lcom/snaptube/exoplayer/impl/VideoDetailInfo;)V", "Lcom/snaptube/playerv2/views/a;", "getSettings", "()Lcom/snaptube/playerv2/views/a;", "ComponentType", "exoplayer-v2_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public abstract class PlaybackControlView extends FrameLayout {
    public static final a a = new a(null);

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/snaptube/playerv2/views/PlaybackControlView$ComponentType;", "", "layoutRes", "", "(Ljava/lang/String;II)V", "getLayoutRes", "()I", "FEED", "FEED_V2", "FEED_AD", "LANDSCAPE", "DETAIL", "IMMERSE", "WINDOW", "IMMERSE_FULLSCREEN", "exoplayer-v2_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public enum ComponentType {
        FEED(R$layout.playback_control_view_feed_components),
        FEED_V2(R$layout.playback_control_view_feed_components_v2),
        FEED_AD(R$layout.playback_control_view_feed_ad_components),
        LANDSCAPE(R$layout.playback_control_view_landscape_components_v2),
        DETAIL(R$layout.playback_control_view_detail_components),
        IMMERSE(R$layout.playback_control_view_immerse_components),
        WINDOW(R$layout.playback_control_view_window_components),
        IMMERSE_FULLSCREEN(R$layout.playback_control_view_immerse_fullscreen_components);
        
        private final int layoutRes;

        ComponentType(@LayoutRes int i) {
            this.layoutRes = i;
        }

        public final int getLayoutRes() {
            return this.layoutRes;
        }
    }

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes3.dex */
    public interface b {

        /* loaded from: classes3.dex */
        public static final class a {
            public static void a(b bVar) {
            }

            public static void b(b bVar) {
            }

            public static void c(b bVar) {
            }

            public static void d(b bVar) {
            }

            public static void e(b bVar) {
            }

            public static void f(b bVar) {
            }

            public static void g(b bVar) {
            }

            public static void h(b bVar, ComponentType componentType) {
                cr3.f(componentType, "type");
            }

            public static void i(b bVar, int i) {
            }

            public static void j(b bVar, long j) {
            }

            public static void k(b bVar) {
            }

            public static void l(b bVar, long j) {
            }
        }

        void a();

        void d(long j);

        void g();

        void j();

        void k();

        void l(long j);

        void m(ComponentType componentType);

        void p();

        void q();

        void r();

        void s();

        void t(int i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlaybackControlView(@NotNull Context context) {
        super(context);
        cr3.f(context, "context");
    }

    public abstract void a();

    public abstract void b();

    public abstract boolean c();

    public abstract void d(long j, long j2);

    public abstract void e(ie3 ie3Var);

    public abstract void f(boolean z, int i);

    public abstract void g(int i, int i2);

    @NotNull
    public abstract com.snaptube.playerv2.views.a getSettings();

    public abstract long getTimeoutMills();

    public abstract void h();

    public abstract void i();

    public abstract void j(VideoDetailInfo videoDetailInfo);

    public abstract void setControlViewListener(@NotNull b bVar);

    public abstract void setVideoPresenter(@Nullable qh3 qh3Var);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlaybackControlView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        cr3.f(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlaybackControlView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        cr3.f(context, "context");
    }
}
