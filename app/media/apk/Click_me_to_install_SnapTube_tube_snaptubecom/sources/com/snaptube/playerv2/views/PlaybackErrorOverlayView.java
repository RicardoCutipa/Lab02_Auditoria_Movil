package com.snaptube.playerv2.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.c.h;
import com.snaptube.playerv2.exception.NetworkDisconnectedException;
import com.snaptube.playerv2.views.PlaybackErrorOverlayView;
import com.snaptube.premium.R;
import kotlin.Metadata;
import o.cr3;
import o.ve7;
import o.z35;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u001fB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0012\u001a\u00020\f2\n\u0010\u0011\u001a\u00060\u000fj\u0002`\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u0018\u0010\u000eJ\r\u0010\u0019\u001a\u00020\f¢\u0006\u0004\b\u0019\u0010\u000eJ!\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u001a\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\bJ\u000f\u0010\u001c\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001c\u0010\u000eJ\u000f\u0010\u001d\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001d\u0010\u000eR\"\u0010%\u001a\u00020\u001e8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0018\u0010'\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010&R\u0016\u0010*\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010)¨\u0006+"}, d2 = {"Lcom/snaptube/playerv2/views/PlaybackErrorOverlayView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lo/dd8;", "g", "()V", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", h.a, "(Ljava/lang/Exception;)V", "Lcom/snaptube/playerv2/views/PlaybackErrorOverlayView$a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setErrorOverlayListener", "(Lcom/snaptube/playerv2/views/PlaybackErrorOverlayView$a;)V", "i", "d", "set", "e", "b", com.snaptube.player_guide.c.a, "Landroid/widget/TextView;", "a", "Landroid/widget/TextView;", "getMViewErrorTips$snaptube_classicNormalRelease", "()Landroid/widget/TextView;", "setMViewErrorTips$snaptube_classicNormalRelease", "(Landroid/widget/TextView;)V", "mViewErrorTips", "Lcom/snaptube/playerv2/views/PlaybackErrorOverlayView$a;", "mListener", "", "Z", "isNetError", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class PlaybackErrorOverlayView extends FrameLayout {
    public TextView a;
    public a b;
    public boolean c;

    /* loaded from: classes3.dex */
    public interface a {

        /* renamed from: com.snaptube.playerv2.views.PlaybackErrorOverlayView$a$a  reason: collision with other inner class name */
        /* loaded from: classes3.dex */
        public static final class C0385a {
            public static boolean a(a aVar) {
                return true;
            }

            public static boolean b(a aVar) {
                return true;
            }
        }

        boolean e();

        boolean h();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlaybackErrorOverlayView(@NotNull Context context) {
        super(context, null);
        cr3.f(context, "context");
        e(context, null);
    }

    public static final void f(PlaybackErrorOverlayView playbackErrorOverlayView, View view) {
        cr3.f(playbackErrorOverlayView, "this$0");
        playbackErrorOverlayView.g();
    }

    public final void b() {
        if (!z35.B(getContext())) {
            ve7.f(this, R.string.no_connection, -1).f();
            return;
        }
        a aVar = this.b;
        if (aVar != null && aVar.e()) {
            d();
        }
    }

    public final void c() {
        a aVar = this.b;
        if (aVar != null && aVar.h()) {
            d();
        }
    }

    public final void d() {
        setVisibility(8);
    }

    public final void e(Context context, AttributeSet attributeSet) {
        setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        LayoutInflater.from(context).inflate(R.layout.playback_error_overlay_components, this);
        View findViewById = findViewById(R.id.error_tip);
        cr3.e(findViewById, "findViewById(R.id.error_tip)");
        setMViewErrorTips$snaptube_classicNormalRelease((TextView) findViewById);
        findViewById(R.id.tv_retry).setOnClickListener(new View.OnClickListener() { // from class: o.rs5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PlaybackErrorOverlayView.f(PlaybackErrorOverlayView.this, view);
            }
        });
    }

    public final void g() {
        if (this.c) {
            b();
        } else {
            c();
        }
    }

    @NotNull
    public final TextView getMViewErrorTips$snaptube_classicNormalRelease() {
        TextView textView = this.a;
        if (textView != null) {
            return textView;
        }
        cr3.w("mViewErrorTips");
        return null;
    }

    public final void h(Exception exc) {
        boolean z;
        cr3.f(exc, "exception");
        if (exc instanceof NetworkDisconnectedException) {
            getMViewErrorTips$snaptube_classicNormalRelease().setText(R.string.no_connection);
            z = true;
        } else {
            getMViewErrorTips$snaptube_classicNormalRelease().setText(R.string.exoplayer_error_load_show_message);
            z = false;
        }
        this.c = z;
    }

    public final void i() {
        setVisibility(0);
    }

    public final void setErrorOverlayListener(@NotNull a aVar) {
        cr3.f(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.b = aVar;
    }

    public final void setMViewErrorTips$snaptube_classicNormalRelease(@NotNull TextView textView) {
        cr3.f(textView, "<set-?>");
        this.a = textView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlaybackErrorOverlayView(@NotNull Context context, @NotNull AttributeSet attributeSet) {
        super(context, attributeSet);
        cr3.f(context, "context");
        cr3.f(attributeSet, "attrs");
        e(context, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlaybackErrorOverlayView(@NotNull Context context, @NotNull AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        cr3.f(context, "context");
        cr3.f(attributeSet, "attrs");
        e(context, attributeSet);
    }
}
