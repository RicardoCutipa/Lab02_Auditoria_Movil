package com.snaptube.exoplayer.fastseek;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar;
import com.snaptube.exoplayer.R$id;
import com.snaptube.exoplayer.R$layout;
import com.snaptube.exoplayer.impl.BasePlayerView;
import com.snaptube.player_guide.f;
import kotlin.Metadata;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 )2\u00020\u00012\u00020\u0002:\u0002\u0012*B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0011J\u0017\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001b\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001d\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u0018\u0010 \u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010$\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010(\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006+"}, d2 = {"Lcom/snaptube/exoplayer/fastseek/PlayFastSeekOverlay;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/snaptube/exoplayer/impl/BasePlayerView$f;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lcom/snaptube/exoplayer/fastseek/PlayFastSeekOverlay$b;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lo/dd8;", "setPerformListener", "(Lcom/snaptube/exoplayer/fastseek/PlayFastSeekOverlay$b;)V", "Lcom/snaptube/exoplayer/fastseek/DisplayPortion;", "portion", f.c, "(Lcom/snaptube/exoplayer/fastseek/DisplayPortion;)V", "a", "()V", "d", "", ToolBar.FORWARD, "m0", "(Z)V", "z", "Z", "wasForwarding", "A", "initTap", "B", "Lcom/snaptube/exoplayer/fastseek/PlayFastSeekOverlay$b;", "performListener", "Lcom/snaptube/exoplayer/fastseek/FastSeekAnimationView;", "C", "Lcom/snaptube/exoplayer/fastseek/FastSeekAnimationView;", "secondsView", "Lcom/snaptube/exoplayer/fastseek/CircleClipTapView;", "D", "Lcom/snaptube/exoplayer/fastseek/CircleClipTapView;", "circleClipTapView", "E", "b", "exoplayer_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class PlayFastSeekOverlay extends ConstraintLayout implements BasePlayerView.f {
    public static final a E = new a(null);
    public boolean A;
    public b B;
    public final FastSeekAnimationView C;
    public final CircleClipTapView D;
    public boolean z;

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
        void a();

        void b(boolean z);

        void c();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayFastSeekOverlay(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        cr3.f(context, "context");
        LayoutInflater.from(context).inflate(R$layout.fast_seek_layout, this);
        View findViewById = findViewById(R$id.layout_clip_view);
        cr3.e(findViewById, "findViewById(R.id.layout_clip_view)");
        this.D = (CircleClipTapView) findViewById;
        View findViewById2 = findViewById(R$id.seconds_view);
        cr3.e(findViewById2, "findViewById(R.id.seconds_view)");
        this.C = (FastSeekAnimationView) findViewById2;
    }

    @Override // com.snaptube.exoplayer.impl.BasePlayerView.f
    public void a() {
        b bVar;
        if (this.A && (bVar = this.B) != null) {
            bVar.c();
        }
        this.A = false;
        this.C.k();
    }

    @Override // com.snaptube.exoplayer.impl.BasePlayerView.f
    public void d(DisplayPortion displayPortion) {
        boolean z;
        if (displayPortion == DisplayPortion.RIGHT) {
            z = true;
        } else {
            z = false;
        }
        if (!this.A || this.z != z) {
            this.C.setSeekTime(0);
            m0(z);
            CircleClipTapView circleClipTapView = this.D;
            if (circleClipTapView != null) {
                circleClipTapView.b(!z);
            }
            FastSeekAnimationView fastSeekAnimationView = this.C;
            if (fastSeekAnimationView != null) {
                fastSeekAnimationView.setForwarding(z);
            }
            this.z = z;
            if (!this.A) {
                this.A = true;
            }
        }
        b bVar = this.B;
        if (bVar != null) {
            bVar.a();
        }
        FastSeekAnimationView fastSeekAnimationView2 = this.C;
        fastSeekAnimationView2.setSeekTime(fastSeekAnimationView2.getSeekTime() + 10);
        b bVar2 = this.B;
        if (bVar2 != null) {
            bVar2.b(z);
        }
    }

    @Override // com.snaptube.exoplayer.impl.BasePlayerView.f
    public void f(DisplayPortion displayPortion) {
        this.C.k();
    }

    public final void m0(boolean z) {
        int i;
        int i2;
        androidx.constraintlayout.widget.a aVar = new androidx.constraintlayout.widget.a();
        aVar.p(this);
        int id = this.C.getId();
        int i3 = 7;
        if (z) {
            i = 6;
        } else {
            i = 7;
        }
        aVar.n(id, i);
        int id2 = this.C.getId();
        if (z) {
            i2 = 7;
        } else {
            i2 = 6;
        }
        if (!z) {
            i3 = 6;
        }
        aVar.s(id2, i2, 0, i3);
        this.C.j();
        aVar.i(this);
    }

    public final void setPerformListener(@NotNull b bVar) {
        cr3.f(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.B = bVar;
    }
}
