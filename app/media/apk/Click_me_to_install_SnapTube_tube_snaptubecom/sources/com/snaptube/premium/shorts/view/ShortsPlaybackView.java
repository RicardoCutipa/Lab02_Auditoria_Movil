package com.snaptube.premium.shorts.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import androidx.core.content.ContextCompat;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.playerv2.views.DefaultPlaybackView;
import com.snaptube.playerv2.views.PlaybackTinyControlView;
import com.snaptube.premium.R;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cr3;
import o.nf1;
import o.v56;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u000b¢\u0006\u0004\b\u0017\u0010\u000eR\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001d\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/snaptube/premium/shorts/view/ShortsPlaybackView;", "Lcom/snaptube/playerv2/views/DefaultPlaybackView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lo/dd8;", "E", "()V", "Landroid/widget/ProgressBar;", "seekBar", "setOutsideViews", "(Landroid/widget/ProgressBar;)V", "", "position", IntentUtil.DURATION, "", "animate", "b0", "(JJZ)V", "progressBar", "setOutsideLoadingProgressBar", SnapAdConstants.KEY_X, "Landroid/widget/ProgressBar;", "outsideSeekBar", SnapAdConstants.KEY_Y, "Z", "isDragging", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nShortsPlaybackView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShortsPlaybackView.kt\ncom/snaptube/premium/shorts/view/ShortsPlaybackView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,62:1\n262#2,2:63\n*S KotlinDebug\n*F\n+ 1 ShortsPlaybackView.kt\ncom/snaptube/premium/shorts/view/ShortsPlaybackView\n*L\n27#1:63,2\n*E\n"})
/* loaded from: classes4.dex */
public final class ShortsPlaybackView extends DefaultPlaybackView {
    public ProgressBar x;
    public boolean y;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ShortsPlaybackView(@NotNull Context context) {
        this(context, null, 2, null);
        cr3.f(context, "context");
    }

    @Override // com.snaptube.playerv2.views.DefaultPlaybackView
    public void E() {
        getMPlaybackContainer$snaptube_classicNormalRelease().setResizeMode(1);
        PlaybackTinyControlView playbackTinyControlView = this.c;
        if (playbackTinyControlView != null) {
            playbackTinyControlView.setVisibility(0);
        }
        getMPlaybackErrorOverlay$snaptube_classicNormalRelease().setBackgroundColor(ContextCompat.getColor(getContext(), R.color.bg_dark));
        removeView(this.c);
        this.c = null;
    }

    @Override // com.snaptube.playerv2.views.DefaultPlaybackView, com.snaptube.playerv2.views.b
    public void b0(long j, long j2, boolean z) {
        ProgressBar progressBar;
        super.b0(j, j2, z);
        if (!this.y && (progressBar = this.x) != null) {
            progressBar.setProgress(v56.a.c(j2, j, progressBar.getMax()));
        }
    }

    public final void setOutsideLoadingProgressBar(@NotNull ProgressBar progressBar) {
        cr3.f(progressBar, "progressBar");
        if (getMLoadingProgressBar() != null) {
            getMLoadingWrapper$snaptube_classicNormalRelease().removeAllViews();
        }
        setMLoadingProgressBar(progressBar);
    }

    public final void setOutsideViews(@Nullable ProgressBar progressBar) {
        this.x = progressBar;
    }

    public /* synthetic */ ShortsPlaybackView(Context context, AttributeSet attributeSet, int i, nf1 nf1Var) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ShortsPlaybackView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        cr3.f(context, "context");
    }
}
