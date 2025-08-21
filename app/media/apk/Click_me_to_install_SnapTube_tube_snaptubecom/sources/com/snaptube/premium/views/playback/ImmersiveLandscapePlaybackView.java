package com.snaptube.premium.views.playback;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.playerv2.views.DefaultPlaybackView;
import com.snaptube.playerv2.views.PlaybackView;
import com.snaptube.premium.R;
import com.snaptube.premium.views.playback.ImmersiveLandscapePlaybackView;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/snaptube/premium/views/playback/ImmersiveLandscapePlaybackView;", "Lcom/snaptube/playerv2/views/DefaultPlaybackView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "getComponentViewRes", "()I", "Lcom/snaptube/playerv2/views/PlaybackView$a;", "callback", "Lo/dd8;", "setCallback", "(Lcom/snaptube/playerv2/views/PlaybackView$a;)V", "onFinishInflate", "()V", SnapAdConstants.KEY_X, "Lcom/snaptube/playerv2/views/PlaybackView$a;", "mCallback", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class ImmersiveLandscapePlaybackView extends DefaultPlaybackView {
    public PlaybackView.a x;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ImmersiveLandscapePlaybackView(@NotNull Context context, @NotNull AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        cr3.f(context, "context");
        cr3.f(attributeSet, "attrs");
    }

    public static final void M(ImmersiveLandscapePlaybackView immersiveLandscapePlaybackView, View view) {
        cr3.f(immersiveLandscapePlaybackView, "this$0");
        PlaybackView.a aVar = immersiveLandscapePlaybackView.x;
        if (aVar != null) {
            aVar.k();
        }
    }

    @Override // com.snaptube.playerv2.views.DefaultPlaybackView
    public int getComponentViewRes() {
        return R.layout.playback_view_components_immersive_landscape;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        View findViewById = findViewById(R.id.iv_player_back);
        if (findViewById != null) {
            findViewById.setOnClickListener(new View.OnClickListener() { // from class: o.tk3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ImmersiveLandscapePlaybackView.M(ImmersiveLandscapePlaybackView.this, view);
                }
            });
        }
    }

    @Override // com.snaptube.playerv2.views.DefaultPlaybackView, com.snaptube.playerv2.views.PlaybackView
    public void setCallback(@NotNull PlaybackView.a aVar) {
        cr3.f(aVar, "callback");
        super.setCallback(aVar);
        this.x = aVar;
    }

    public /* synthetic */ ImmersiveLandscapePlaybackView(Context context, AttributeSet attributeSet, int i, int i2, nf1 nf1Var) {
        this(context, attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ImmersiveLandscapePlaybackView(@NotNull Context context, @NotNull AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        cr3.f(context, "context");
        cr3.f(attributeSet, "attrs");
    }
}
