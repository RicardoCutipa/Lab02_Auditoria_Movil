package com.snaptube.premium.playback.detail.options.speed;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.BaseViewHolder;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.mbridge.msdk.c.h;
import com.snaptube.player.speed.PlaySpeed;
import com.snaptube.player_guide.c;
import com.snaptube.premium.log.video.VideoTracker;
import com.snaptube.premium.playback.detail.options.speed.PlaySpeedSelectDialog;
import com.snaptube.premium.playback.detail.options.ui.BaseOptionsDialog;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import o.cr3;
import o.fj5;
import o.nf1;
import o.pe3;
import o.q48;
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001b2\u00020\u0001:\u0002\u001c\u0013B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001d"}, d2 = {"Lcom/snaptube/premium/playback/detail/options/speed/PlaySpeedSelectDialog;", "Lcom/snaptube/premium/playback/detail/options/ui/BaseOptionsDialog;", "Landroid/content/Context;", "context", "", "from", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "Lo/dd8;", "onCreate", "(Landroid/os/Bundle;)V", h.a, "()V", "Lcom/snaptube/player/speed/PlaySpeed;", "item", "n", "(Lcom/snaptube/player/speed/PlaySpeed;)V", "b", "Ljava/lang/String;", "getFrom", "()Ljava/lang/String;", "Lo/pe3;", c.a, "Lo/pe3;", "player", "d", "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class PlaySpeedSelectDialog extends BaseOptionsDialog {
    public static final a d = new a(null);
    public final String b;
    public pe3 c;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final Dialog a(Context context, pe3 pe3Var, String str) {
            cr3.f(context, "context");
            cr3.f(pe3Var, "player");
            cr3.f(str, "from");
            PlaySpeedSelectDialog playSpeedSelectDialog = new PlaySpeedSelectDialog(context, str);
            playSpeedSelectDialog.c = pe3Var;
            playSpeedSelectDialog.show();
            return playSpeedSelectDialog;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b extends fj5 {
        public final PlaySpeed a;

        public b(PlaySpeed playSpeed) {
            cr3.f(playSpeed, "currentPlaySpeed");
            this.a = playSpeed;
            setNewInstance(ArraysKt___ArraysKt.V(PlaySpeed.values()));
        }

        @Override // com.chad.library.adapter.base.BaseQuickAdapter
        /* renamed from: p */
        public void convert(BaseViewHolder baseViewHolder, PlaySpeed playSpeed) {
            boolean z;
            cr3.f(baseViewHolder, "holder");
            cr3.f(playSpeed, "item");
            View view = baseViewHolder.itemView;
            cr3.e(view, "holder.itemView");
            Context context = baseViewHolder.itemView.getContext();
            cr3.e(context, "holder.itemView.context");
            String label = playSpeed.getLabel(context, true);
            if (this.a == playSpeed) {
                z = true;
            } else {
                z = false;
            }
            fj5.o(this, view, label, null, z, false, 16, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlaySpeedSelectDialog(Context context, String str) {
        super(context);
        cr3.f(context, "context");
        cr3.f(str, "from");
        this.b = str;
    }

    public static final void i(PlaySpeedSelectDialog playSpeedSelectDialog, b bVar, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        cr3.f(playSpeedSelectDialog, "this$0");
        cr3.f(bVar, "$this_apply");
        cr3.f(baseQuickAdapter, "<anonymous parameter 0>");
        cr3.f(view, "<anonymous parameter 1>");
        playSpeedSelectDialog.n((PlaySpeed) bVar.getItem(i));
    }

    public static final Dialog o(Context context, pe3 pe3Var, String str) {
        return d.a(context, pe3Var, str);
    }

    public final void h() {
        pe3 pe3Var = this.c;
        if (pe3Var != null) {
            RecyclerView c = c();
            final b bVar = new b(PlaySpeed.Companion.a(pe3Var.c()));
            bVar.setOnItemClickListener(new OnItemClickListener() { // from class: o.xr5
                @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                    PlaySpeedSelectDialog.i(PlaySpeedSelectDialog.this, bVar, baseQuickAdapter, view, i);
                }
            });
            c.setAdapter(bVar);
        }
    }

    public final void n(PlaySpeed playSpeed) {
        VideoTracker.PlayerStatus playerStatus;
        pe3 pe3Var = this.c;
        if (pe3Var != null) {
            pe3Var.B(playSpeed.getSpeed());
        }
        Context context = getContext();
        Context context2 = getContext();
        cr3.e(context2, "context");
        q48.m(context, playSpeed.getLabel(context2, false));
        dismiss();
        String str = this.b;
        float speed = playSpeed.getSpeed();
        pe3 pe3Var2 = this.c;
        if (pe3Var2 != null) {
            playerStatus = pe3Var2.e();
        } else {
            playerStatus = null;
        }
        VideoTracker.r(str, speed, playerStatus);
    }

    @Override // com.snaptube.premium.playback.detail.options.ui.BaseOptionsDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        h();
    }
}
