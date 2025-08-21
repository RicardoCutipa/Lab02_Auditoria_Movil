package com.snaptube.playerv2.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.playerv2.views.PlaybackTinyControlView;
import com.snaptube.premium.R;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cr3;
import o.v56;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0001\u001eB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\bR\"\u0010$\u001a\u00020\u001d8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010+\u001a\u00020%8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b\u001c\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u0018\u0010.\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006/"}, d2 = {"Lcom/snaptube/playerv2/views/PlaybackTinyControlView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "set", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lo/dd8;", "d", "()V", "Lcom/snaptube/playerv2/views/PlaybackTinyControlView$a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setListener", "(Lcom/snaptube/playerv2/views/PlaybackTinyControlView$a;)V", "", "position", IntentUtil.DURATION, "e", "(JJ)V", "", "enabled", "setPortraitZoomEnabled", "(Z)V", "b", "Landroid/widget/ProgressBar;", "a", "Landroid/widget/ProgressBar;", "getMProgressBar$snaptube_classicNormalRelease", "()Landroid/widget/ProgressBar;", "setMProgressBar$snaptube_classicNormalRelease", "(Landroid/widget/ProgressBar;)V", "mProgressBar", "Landroid/widget/ImageView;", "Landroid/widget/ImageView;", "getMZoomBtn$snaptube_classicNormalRelease", "()Landroid/widget/ImageView;", "setMZoomBtn$snaptube_classicNormalRelease", "(Landroid/widget/ImageView;)V", "mZoomBtn", com.snaptube.player_guide.c.a, "Lcom/snaptube/playerv2/views/PlaybackTinyControlView$a;", "mListener", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nPlaybackTinyControlView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlaybackTinyControlView.kt\ncom/snaptube/playerv2/views/PlaybackTinyControlView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,71:1\n262#2,2:72\n*S KotlinDebug\n*F\n+ 1 PlaybackTinyControlView.kt\ncom/snaptube/playerv2/views/PlaybackTinyControlView\n*L\n68#1:72,2\n*E\n"})
/* loaded from: classes3.dex */
public final class PlaybackTinyControlView extends FrameLayout {
    public ProgressBar a;
    public ImageView b;
    public a c;

    /* loaded from: classes3.dex */
    public interface a {

        /* renamed from: com.snaptube.playerv2.views.PlaybackTinyControlView$a$a  reason: collision with other inner class name */
        /* loaded from: classes3.dex */
        public static final class C0386a {
            public static void a(a aVar) {
            }
        }

        void i();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PlaybackTinyControlView(@NotNull Context context) {
        this(context, null);
        cr3.f(context, "context");
    }

    public static final void c(PlaybackTinyControlView playbackTinyControlView, View view) {
        cr3.f(playbackTinyControlView, "this$0");
        playbackTinyControlView.d();
    }

    public final void b(Context context, AttributeSet attributeSet) {
        LayoutInflater.from(context).inflate(R.layout.playback_tiny_control_component, (ViewGroup) this, true);
        View findViewById = findViewById(R.id.progress_bar);
        cr3.e(findViewById, "findViewById(R.id.progress_bar)");
        setMProgressBar$snaptube_classicNormalRelease((ProgressBar) findViewById);
        View findViewById2 = findViewById(R.id.iv_portrait_zoom);
        cr3.e(findViewById2, "findViewById(R.id.iv_portrait_zoom)");
        setMZoomBtn$snaptube_classicNormalRelease((ImageView) findViewById2);
        getMZoomBtn$snaptube_classicNormalRelease().setOnClickListener(new View.OnClickListener() { // from class: o.rt5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PlaybackTinyControlView.c(PlaybackTinyControlView.this, view);
            }
        });
        getMProgressBar$snaptube_classicNormalRelease().setMax(1000);
    }

    public final void d() {
        a aVar = this.c;
        if (aVar != null) {
            aVar.i();
        }
    }

    public final void e(long j, long j2) {
        getMProgressBar$snaptube_classicNormalRelease().setProgress(v56.d(v56.a, j2, j, 0, 4, null));
    }

    @NotNull
    public final ProgressBar getMProgressBar$snaptube_classicNormalRelease() {
        ProgressBar progressBar = this.a;
        if (progressBar != null) {
            return progressBar;
        }
        cr3.w("mProgressBar");
        return null;
    }

    @NotNull
    public final ImageView getMZoomBtn$snaptube_classicNormalRelease() {
        ImageView imageView = this.b;
        if (imageView != null) {
            return imageView;
        }
        cr3.w("mZoomBtn");
        return null;
    }

    public final void setListener(@Nullable a aVar) {
        this.c = aVar;
    }

    public final void setMProgressBar$snaptube_classicNormalRelease(@NotNull ProgressBar progressBar) {
        cr3.f(progressBar, "<set-?>");
        this.a = progressBar;
    }

    public final void setMZoomBtn$snaptube_classicNormalRelease(@NotNull ImageView imageView) {
        cr3.f(imageView, "<set-?>");
        this.b = imageView;
    }

    public final void setPortraitZoomEnabled(boolean z) {
        int i;
        ImageView mZoomBtn$snaptube_classicNormalRelease = getMZoomBtn$snaptube_classicNormalRelease();
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        mZoomBtn$snaptube_classicNormalRelease.setVisibility(i);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PlaybackTinyControlView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        cr3.f(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlaybackTinyControlView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        cr3.f(context, "context");
        b(context, attributeSet);
    }
}
