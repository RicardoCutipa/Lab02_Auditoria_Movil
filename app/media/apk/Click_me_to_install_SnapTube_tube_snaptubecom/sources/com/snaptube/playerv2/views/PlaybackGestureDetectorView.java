package com.snaptube.playerv2.views;

import android.app.Activity;
import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.FloatRange;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.o;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.player_guide.f;
import com.snaptube.playerv2.views.PlaybackGestureDetectorView;
import com.snaptube.premium.R;
import com.snaptube.util.ProductionEnv;
import kotlin.Metadata;
import o.cr3;
import o.e08;
import o.jk1;
import o.nf1;
import o.qh3;
import o.vv7;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0002\u0089\u0001\u0018\u0000 \u0091\u00012\u00020\u0001:\u0004<C\u0092\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u000e¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u000e¢\u0006\u0004\b\u001f\u0010\u001aJ\u0017\u0010\"\u001a\u00020\f2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J!\u0010(\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b(\u0010\bJ\u0017\u0010*\u001a\u00020\f2\u0006\u0010)\u001a\u00020\tH\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020\u000e2\u0006\u0010,\u001a\u00020\tH\u0002¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\f2\u0006\u0010)\u001a\u00020\tH\u0002¢\u0006\u0004\b/\u0010+J\u0019\u00102\u001a\u00020\u000e2\b\b\u0001\u00101\u001a\u000200H\u0002¢\u0006\u0004\b2\u00103J\u0017\u00104\u001a\u00020\f2\u0006\u0010)\u001a\u00020\tH\u0002¢\u0006\u0004\b4\u0010+J\u0017\u00107\u001a\u00020\u000e2\u0006\u00106\u001a\u000205H\u0002¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u000eH\u0002¢\u0006\u0004\b9\u0010\u001aJ\u000f\u0010:\u001a\u00020\u000eH\u0002¢\u0006\u0004\b:\u0010\u001aR\"\u0010B\u001a\u00020;8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\"\u0010F\u001a\u00020;8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\bC\u0010=\u001a\u0004\bD\u0010?\"\u0004\bE\u0010AR\"\u0010J\u001a\u00020;8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\bG\u0010=\u001a\u0004\bH\u0010?\"\u0004\bI\u0010AR\"\u0010R\u001a\u00020K8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\"\u0010V\u001a\u00020K8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\bS\u0010M\u001a\u0004\bT\u0010O\"\u0004\bU\u0010QR\"\u0010^\u001a\u00020W8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\"\u0010b\u001a\u00020W8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b_\u0010Y\u001a\u0004\b`\u0010[\"\u0004\ba\u0010]R\"\u0010h\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010\u0010R\"\u0010l\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bi\u0010d\u001a\u0004\bj\u0010f\"\u0004\bk\u0010\u0010R\u0018\u0010p\u001a\u0004\u0018\u00010m8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010oR\u0018\u0010s\u001a\u0004\u0018\u00010q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010rR\u0018\u0010v\u001a\u0004\u0018\u00010t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010uR\u0018\u0010x\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010wR\u0018\u0010z\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010yR\u0016\u0010|\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010{R\u0016\u0010}\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010{R\u0016\u0010\u007f\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010~R\u0018\u0010\u0081\u0001\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\be\u0010\u0080\u0001R\u0019\u0010\u0083\u0001\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0080\u0001R\u0018\u0010\u0084\u0001\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b:\u0010\u0080\u0001R\u0018\u0010\u0086\u0001\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0019\u0010\u0085\u0001R\u0017\u0010\u0087\u0001\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010dR\u0017\u0010\u0088\u0001\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010dR\u0018\u0010\u008c\u0001\u001a\u00030\u0089\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R\u0018\u0010\u0090\u0001\u001a\u00030\u008d\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001¨\u0006\u0093\u0001"}, d2 = {"Lcom/snaptube/playerv2/views/PlaybackGestureDetectorView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "set", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "enable", "Lo/dd8;", "setGestureEnable", "(Z)V", "Lcom/snaptube/playerv2/views/PlaybackGestureDetectorView$b;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setDetectorViewListener", "(Lcom/snaptube/playerv2/views/PlaybackGestureDetectorView$b;)V", "Lo/qh3;", "presenter", "setVideoPresenter", "(Lo/qh3;)V", "u", "()V", "", "newPosition", "setProgress", "(J)V", "v", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, o.a, "(Landroid/view/View;)V", TtmlNode.TAG_P, "value", "m", "(I)Z", "newVolume", "setVolume", "(I)V", CampaignEx.JSON_KEY_AD_K, "", "newBrightness", "setBrightness", "(F)V", "l", "Lcom/snaptube/playerv2/views/PlaybackGestureDetectorView$GestureType;", "type", "w", "(Lcom/snaptube/playerv2/views/PlaybackGestureDetectorView$GestureType;)V", "n", "t", "Landroid/view/ViewGroup;", "a", "Landroid/view/ViewGroup;", "getMVolumeControl$snaptube_classicNormalRelease", "()Landroid/view/ViewGroup;", "setMVolumeControl$snaptube_classicNormalRelease", "(Landroid/view/ViewGroup;)V", "mVolumeControl", "b", "getMBrightnessControl$snaptube_classicNormalRelease", "setMBrightnessControl$snaptube_classicNormalRelease", "mBrightnessControl", com.snaptube.player_guide.c.a, "getMProgressControl$snaptube_classicNormalRelease", "setMProgressControl$snaptube_classicNormalRelease", "mProgressControl", "Landroid/widget/ProgressBar;", "d", "Landroid/widget/ProgressBar;", "getMVolumeBar$snaptube_classicNormalRelease", "()Landroid/widget/ProgressBar;", "setMVolumeBar$snaptube_classicNormalRelease", "(Landroid/widget/ProgressBar;)V", "mVolumeBar", "e", "getMBrightnessBar$snaptube_classicNormalRelease", "setMBrightnessBar$snaptube_classicNormalRelease", "mBrightnessBar", "Landroid/widget/TextView;", f.c, "Landroid/widget/TextView;", "getMTimeAdjusted$snaptube_classicNormalRelease", "()Landroid/widget/TextView;", "setMTimeAdjusted$snaptube_classicNormalRelease", "(Landroid/widget/TextView;)V", "mTimeAdjusted", "g", "getMTimeDelta$snaptube_classicNormalRelease", "setMTimeDelta$snaptube_classicNormalRelease", "mTimeDelta", h.a, "Z", CampaignEx.JSON_KEY_AD_R, "()Z", "setVerticalGestureEnabled", "isVerticalGestureEnabled", "i", "q", "setHorizontalGestureEnabled", "isHorizontalGestureEnabled", "Landroid/view/Window;", "j", "Landroid/view/Window;", "mWindow", "Landroid/media/AudioManager;", "Landroid/media/AudioManager;", "mAudioManager", "Landroid/view/GestureDetector;", "Landroid/view/GestureDetector;", "mGestureDetector", "Lcom/snaptube/playerv2/views/PlaybackGestureDetectorView$b;", "mListener", "Lo/qh3;", "mVideoPresenter", "I", "mMaxVolume", "mCurrentVolume", "F", "mCurrentBrightness", "J", "mCurrentPosition", "s", "mDuration", "mTotalProgressDelta", "Lcom/snaptube/playerv2/views/PlaybackGestureDetectorView$GestureType;", "mGestureType", "isScrolling", "gestureEnable", "com/snaptube/playerv2/views/PlaybackGestureDetectorView$d", SnapAdConstants.KEY_X, "Lcom/snaptube/playerv2/views/PlaybackGestureDetectorView$d;", "mOnGestureListener", "Ljava/lang/Runnable;", SnapAdConstants.KEY_Y, "Ljava/lang/Runnable;", "mHideControlViewRunnable", "z", "GestureType", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class PlaybackGestureDetectorView extends FrameLayout {
    public static final a z = new a(null);
    public ViewGroup a;
    public ViewGroup b;
    public ViewGroup c;
    public ProgressBar d;
    public ProgressBar e;
    public TextView f;
    public TextView g;
    public boolean h;
    public boolean i;
    public Window j;
    public AudioManager k;
    public GestureDetector l;
    public b m;
    public qh3 n;

    /* renamed from: o  reason: collision with root package name */
    public int f394o;
    public int p;
    public float q;
    public long r;
    public long s;
    public long t;
    public GestureType u;
    public boolean v;
    public boolean w;
    public final d x;
    public final Runnable y;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/snaptube/playerv2/views/PlaybackGestureDetectorView$GestureType;", "", "(Ljava/lang/String;I)V", "NONE", "PROGRESS", "VOLUME", "BRIGHTNESS", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public enum GestureType {
        NONE,
        PROGRESS,
        VOLUME,
        BRIGHTNESS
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
            public static void a(b bVar, int i) {
            }

            public static boolean b(b bVar) {
                return false;
            }

            public static void c(b bVar) {
            }

            public static void d(b bVar, long j) {
            }

            public static void e(b bVar, long j) {
            }
        }

        boolean b();

        void c(int i);

        void f(long j);

        void n(long j);

        void o();
    }

    /* loaded from: classes3.dex */
    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[GestureType.values().length];
            try {
                iArr[GestureType.VOLUME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GestureType.BRIGHTNESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[GestureType.PROGRESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    /* loaded from: classes3.dex */
    public static final class d extends GestureDetector.SimpleOnGestureListener {
        public float a;
        public float b;

        /* loaded from: classes3.dex */
        public /* synthetic */ class a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[GestureType.values().length];
                try {
                    iArr[GestureType.VOLUME.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[GestureType.BRIGHTNESS.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[GestureType.PROGRESS.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                a = iArr;
            }
        }

        public d() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            cr3.f(motionEvent, "e");
            b bVar = PlaybackGestureDetectorView.this.m;
            if (bVar != null) {
                bVar.o();
                return true;
            }
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            cr3.f(motionEvent, "e");
            PlaybackGestureDetectorView.this.u();
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            boolean z;
            GestureType gestureType;
            Float f3;
            cr3.f(motionEvent2, "e2");
            boolean z2 = true;
            if (PlaybackGestureDetectorView.this.u == GestureType.NONE) {
                if (Math.abs(f) < Math.abs(f2)) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && !PlaybackGestureDetectorView.this.r()) {
                    return false;
                }
                if (!z && !PlaybackGestureDetectorView.this.q()) {
                    return false;
                }
                PlaybackGestureDetectorView playbackGestureDetectorView = PlaybackGestureDetectorView.this;
                if (z) {
                    if (motionEvent != null) {
                        f3 = Float.valueOf(motionEvent.getX());
                    } else {
                        f3 = null;
                    }
                    cr3.c(f3);
                    if (f3.floatValue() > PlaybackGestureDetectorView.this.getWidth() / 2) {
                        gestureType = GestureType.VOLUME;
                    } else {
                        gestureType = GestureType.BRIGHTNESS;
                    }
                } else {
                    gestureType = GestureType.PROGRESS;
                }
                playbackGestureDetectorView.u = gestureType;
            }
            PlaybackGestureDetectorView.this.v = true;
            float f4 = this.b + f2;
            float f5 = this.a + f;
            int d = jk1.d(PlaybackGestureDetectorView.this.getContext(), f4);
            int d2 = jk1.d(PlaybackGestureDetectorView.this.getContext(), f5);
            int i = a.a[PlaybackGestureDetectorView.this.u.ordinal()];
            if (i == 1) {
                z2 = PlaybackGestureDetectorView.this.m(d);
            } else if (i == 2) {
                z2 = PlaybackGestureDetectorView.this.k(d);
            } else if (i == 3) {
                z2 = PlaybackGestureDetectorView.this.l(-d2);
            }
            this.b = (z2 || this.b * f2 < 0.0f) ? 0.0f : 0.0f;
            this.a = (z2 || this.a * f < 0.0f) ? 0.0f : 0.0f;
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            cr3.f(motionEvent, "e");
            PlaybackGestureDetectorView playbackGestureDetectorView = PlaybackGestureDetectorView.this;
            playbackGestureDetectorView.removeCallbacks(playbackGestureDetectorView.y);
            PlaybackGestureDetectorView.this.n();
            b bVar = PlaybackGestureDetectorView.this.m;
            if (bVar != null) {
                bVar.b();
                return true;
            }
            return true;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PlaybackGestureDetectorView(@NotNull Context context) {
        this(context, null);
        cr3.f(context, "context");
    }

    public static final void s(PlaybackGestureDetectorView playbackGestureDetectorView) {
        cr3.f(playbackGestureDetectorView, "this$0");
        playbackGestureDetectorView.n();
    }

    private final void setBrightness(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        WindowManager.LayoutParams layoutParams;
        Window window = this.j;
        if (window != null) {
            layoutParams = window.getAttributes();
        } else {
            layoutParams = null;
        }
        if (layoutParams != null) {
            layoutParams.screenBrightness = f;
        }
        Window window2 = this.j;
        if (window2 != null) {
            window2.setAttributes(layoutParams);
        }
        getMBrightnessBar$snaptube_classicNormalRelease().setProgress((int) (1000 * f));
        this.q = f;
        w(GestureType.BRIGHTNESS);
    }

    private final void setVolume(int i) {
        if (this.f394o <= 0) {
            return;
        }
        AudioManager audioManager = this.k;
        if (audioManager != null) {
            audioManager.setStreamVolume(3, i, 0);
        }
        getMVolumeBar$snaptube_classicNormalRelease().setProgress((i * 1000) / this.f394o);
        this.p = i;
        w(GestureType.VOLUME);
    }

    @NotNull
    public final ProgressBar getMBrightnessBar$snaptube_classicNormalRelease() {
        ProgressBar progressBar = this.e;
        if (progressBar != null) {
            return progressBar;
        }
        cr3.w("mBrightnessBar");
        return null;
    }

    @NotNull
    public final ViewGroup getMBrightnessControl$snaptube_classicNormalRelease() {
        ViewGroup viewGroup = this.b;
        if (viewGroup != null) {
            return viewGroup;
        }
        cr3.w("mBrightnessControl");
        return null;
    }

    @NotNull
    public final ViewGroup getMProgressControl$snaptube_classicNormalRelease() {
        ViewGroup viewGroup = this.c;
        if (viewGroup != null) {
            return viewGroup;
        }
        cr3.w("mProgressControl");
        return null;
    }

    @NotNull
    public final TextView getMTimeAdjusted$snaptube_classicNormalRelease() {
        TextView textView = this.f;
        if (textView != null) {
            return textView;
        }
        cr3.w("mTimeAdjusted");
        return null;
    }

    @NotNull
    public final TextView getMTimeDelta$snaptube_classicNormalRelease() {
        TextView textView = this.g;
        if (textView != null) {
            return textView;
        }
        cr3.w("mTimeDelta");
        return null;
    }

    @NotNull
    public final ProgressBar getMVolumeBar$snaptube_classicNormalRelease() {
        ProgressBar progressBar = this.d;
        if (progressBar != null) {
            return progressBar;
        }
        cr3.w("mVolumeBar");
        return null;
    }

    @NotNull
    public final ViewGroup getMVolumeControl$snaptube_classicNormalRelease() {
        ViewGroup viewGroup = this.a;
        if (viewGroup != null) {
            return viewGroup;
        }
        cr3.w("mVolumeControl");
        return null;
    }

    public final boolean k(int i) {
        float f = (i / 150) * 1.0f;
        if (Math.abs(f) < 0.01f) {
            return false;
        }
        setBrightness(Math.min(Math.max(this.q + f, 0.0f), 1.0f));
        return true;
    }

    public final boolean l(int i) {
        float f = i * 100.0f;
        if (Math.abs(f) < 1000.0f) {
            return false;
        }
        long max = Math.max(Math.min(this.r + f, this.s), 0L);
        setProgress(max);
        b bVar = this.m;
        if (bVar != null) {
            bVar.f(max);
            return true;
        }
        return true;
    }

    public final boolean m(int i) {
        float f = (i / 150) * this.f394o;
        if (Math.abs(f) < 1.0f) {
            return false;
        }
        setVolume((int) Math.min(Math.max(this.p + f, 0.0f), this.f394o));
        return true;
    }

    public final void n() {
        removeCallbacks(this.y);
        getMVolumeControl$snaptube_classicNormalRelease().setVisibility(8);
        getMBrightnessControl$snaptube_classicNormalRelease().setVisibility(8);
        getMProgressControl$snaptube_classicNormalRelease().setVisibility(8);
        b bVar = this.m;
        if (bVar != null) {
            bVar.c(8);
        }
    }

    public final void o(View view) {
        View findViewById = view.findViewById(R.id.volume_control);
        cr3.e(findViewById, "view.findViewById(R.id.volume_control)");
        setMVolumeControl$snaptube_classicNormalRelease((ViewGroup) findViewById);
        View findViewById2 = view.findViewById(R.id.brightness_control);
        cr3.e(findViewById2, "view.findViewById(R.id.brightness_control)");
        setMBrightnessControl$snaptube_classicNormalRelease((ViewGroup) findViewById2);
        View findViewById3 = view.findViewById(R.id.progress_control);
        cr3.e(findViewById3, "view.findViewById(R.id.progress_control)");
        setMProgressControl$snaptube_classicNormalRelease((ViewGroup) findViewById3);
        View findViewById4 = view.findViewById(R.id.volume_bar);
        cr3.e(findViewById4, "view.findViewById(R.id.volume_bar)");
        setMVolumeBar$snaptube_classicNormalRelease((ProgressBar) findViewById4);
        View findViewById5 = view.findViewById(R.id.brightness_bar);
        cr3.e(findViewById5, "view.findViewById(R.id.brightness_bar)");
        setMBrightnessBar$snaptube_classicNormalRelease((ProgressBar) findViewById5);
        View findViewById6 = view.findViewById(R.id.time_adjusted);
        cr3.e(findViewById6, "view.findViewById(R.id.time_adjusted)");
        setMTimeAdjusted$snaptube_classicNormalRelease((TextView) findViewById6);
        View findViewById7 = view.findViewById(R.id.time_delta);
        cr3.e(findViewById7, "view.findViewById(R.id.time_delta)");
        setMTimeDelta$snaptube_classicNormalRelease((TextView) findViewById7);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action;
        cr3.f(motionEvent, NotificationCompat.CATEGORY_EVENT);
        if (!this.w) {
            return false;
        }
        GestureDetector gestureDetector = this.l;
        if (gestureDetector != null && gestureDetector.onTouchEvent(motionEvent)) {
            return true;
        }
        if (!this.v || ((action = motionEvent.getAction()) != 1 && action != 3)) {
            return false;
        }
        this.v = false;
        t();
        return true;
    }

    public final void p(Context context, AttributeSet attributeSet) {
        Window window;
        int streamMaxVolume;
        float f;
        setClickable(true);
        setFocusable(true);
        LayoutInflater.from(context).inflate(R.layout.playback_gesture_detector_components, this);
        o(this);
        Activity i = vv7.i(context);
        WindowManager.LayoutParams layoutParams = null;
        if (i != null) {
            window = i.getWindow();
        } else {
            window = null;
        }
        this.j = window;
        getMVolumeBar$snaptube_classicNormalRelease().setMax(1000);
        getMBrightnessBar$snaptube_classicNormalRelease().setMax(1000);
        Object systemService = context.getApplicationContext().getSystemService(MimeTypes.BASE_TYPE_AUDIO);
        cr3.d(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        AudioManager audioManager = (AudioManager) systemService;
        this.k = audioManager;
        int i2 = 0;
        if (audioManager != null) {
            try {
                streamMaxVolume = audioManager.getStreamMaxVolume(3);
            } catch (Exception e) {
                ProductionEnv.logException("GetStreamVolumeException", e);
            }
        } else {
            streamMaxVolume = 0;
        }
        this.f394o = streamMaxVolume;
        AudioManager audioManager2 = this.k;
        if (audioManager2 != null) {
            i2 = audioManager2.getStreamVolume(3);
        }
        this.p = i2;
        Window window2 = this.j;
        if (window2 != null) {
            layoutParams = window2.getAttributes();
        }
        if (layoutParams != null) {
            f = layoutParams.screenBrightness;
        } else {
            f = 0.0f;
        }
        this.q = f;
        this.l = new GestureDetector(context, this.x, new Handler(Looper.getMainLooper()));
    }

    public final boolean q() {
        return this.i;
    }

    public final boolean r() {
        return this.h;
    }

    public final void setDetectorViewListener(@NotNull b bVar) {
        cr3.f(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.m = bVar;
    }

    public final void setGestureEnable(boolean z2) {
        this.w = z2;
    }

    public final void setHorizontalGestureEnabled(boolean z2) {
        this.i = z2;
    }

    public final void setMBrightnessBar$snaptube_classicNormalRelease(@NotNull ProgressBar progressBar) {
        cr3.f(progressBar, "<set-?>");
        this.e = progressBar;
    }

    public final void setMBrightnessControl$snaptube_classicNormalRelease(@NotNull ViewGroup viewGroup) {
        cr3.f(viewGroup, "<set-?>");
        this.b = viewGroup;
    }

    public final void setMProgressControl$snaptube_classicNormalRelease(@NotNull ViewGroup viewGroup) {
        cr3.f(viewGroup, "<set-?>");
        this.c = viewGroup;
    }

    public final void setMTimeAdjusted$snaptube_classicNormalRelease(@NotNull TextView textView) {
        cr3.f(textView, "<set-?>");
        this.f = textView;
    }

    public final void setMTimeDelta$snaptube_classicNormalRelease(@NotNull TextView textView) {
        cr3.f(textView, "<set-?>");
        this.g = textView;
    }

    public final void setMVolumeBar$snaptube_classicNormalRelease(@NotNull ProgressBar progressBar) {
        cr3.f(progressBar, "<set-?>");
        this.d = progressBar;
    }

    public final void setMVolumeControl$snaptube_classicNormalRelease(@NotNull ViewGroup viewGroup) {
        cr3.f(viewGroup, "<set-?>");
        this.a = viewGroup;
    }

    public final void setProgress(long j) {
        getMTimeAdjusted$snaptube_classicNormalRelease().setText(e08.D(j));
        this.t += j - this.r;
        getMTimeDelta$snaptube_classicNormalRelease().setText(e08.C(this.t));
        this.r = j;
        w(GestureType.PROGRESS);
    }

    public final void setVerticalGestureEnabled(boolean z2) {
        this.h = z2;
    }

    public final void setVideoPresenter(@NotNull qh3 qh3Var) {
        cr3.f(qh3Var, "presenter");
        this.n = qh3Var;
    }

    public final void t() {
        v();
        if (c.a[this.u.ordinal()] == 3) {
            this.t = 0L;
            b bVar = this.m;
            if (bVar != null) {
                bVar.n(this.r);
            }
        }
        this.u = GestureType.NONE;
    }

    public final void u() {
        long j;
        long j2;
        qh3 qh3Var = this.n;
        if (qh3Var != null) {
            j = qh3Var.getCurrentPosition();
        } else {
            j = 0;
        }
        this.r = j;
        qh3 qh3Var2 = this.n;
        if (qh3Var2 != null) {
            j2 = qh3Var2.getDuration();
        } else {
            j2 = 0;
        }
        this.s = j2;
        this.t = 0L;
    }

    public final void v() {
        if (!this.w) {
            return;
        }
        removeCallbacks(this.y);
        postDelayed(this.y, 200L);
    }

    public final void w(GestureType gestureType) {
        n();
        int i = c.a[gestureType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    n();
                    return;
                }
                getMProgressControl$snaptube_classicNormalRelease().setVisibility(0);
            } else {
                getMBrightnessControl$snaptube_classicNormalRelease().setVisibility(0);
            }
        } else {
            getMVolumeControl$snaptube_classicNormalRelease().setVisibility(0);
        }
        b bVar = this.m;
        if (bVar != null) {
            bVar.c(0);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PlaybackGestureDetectorView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        cr3.f(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlaybackGestureDetectorView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        cr3.f(context, "context");
        this.h = true;
        this.i = true;
        this.u = GestureType.NONE;
        this.w = true;
        this.x = new d();
        this.y = new Runnable() { // from class: o.bt5
            @Override // java.lang.Runnable
            public final void run() {
                PlaybackGestureDetectorView.s(PlaybackGestureDetectorView.this);
            }
        };
        p(context, attributeSet);
    }
}
