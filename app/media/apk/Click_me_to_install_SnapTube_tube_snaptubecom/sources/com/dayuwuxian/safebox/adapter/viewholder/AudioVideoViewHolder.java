package com.dayuwuxian.safebox.adapter.viewholder;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.chad.library.adapter.base.viewholder.multiselect.MultiSelector;
import com.dayuwuxian.safebox.adapter.viewholder.AudioVideoViewHolder;
import com.dayuwuxian.safebox.bean.MediaFile;
import com.google.firebase.remoteconfig.RemoteConfigConstants$ResponseFieldKey;
import com.mbridge.msdk.MBridgeConstans;
import com.phoenix.view.SelectItemWrapper;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.player_guide.c;
import com.snaptube.player_guide.f;
import com.snaptube.premium.base.ui.R$color;
import com.snaptube.premium.files.view.DownloadThumbView;
import com.snaptube.ui.BaseSwappingHolder;
import com.snaptube.ui.library.R$drawable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cr3;
import o.e08;
import o.ey4;
import o.fk8;
import o.nf1;
import o.qc3;
import o.ur3;
import o.xv5;
import o.y41;
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B+\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0016\u0010\u0014J1\u0010\u001e\u001a\u00020\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00102\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J'\u0010&\u001a\u00020\u00102\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\b\u0010%\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b&\u0010'J!\u0010)\u001a\u00020\u00102\b\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010(\u001a\u00020\u0019H\u0002¢\u0006\u0004\b)\u0010*R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u0014\u0010>\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006?"}, d2 = {"Lcom/dayuwuxian/safebox/adapter/viewholder/AudioVideoViewHolder;", "Lcom/snaptube/ui/BaseSwappingHolder;", "Lo/qc3;", "Lo/ey4;", "Lcom/phoenix/view/SelectItemWrapper;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lcom/chad/library/adapter/base/viewholder/multiselect/MultiSelector;", "ms", "Lo/fk8;", "vaultModel", "Landroid/view/View$OnLongClickListener;", "longClickListener", "<init>", "(Lcom/phoenix/view/SelectItemWrapper;Lcom/chad/library/adapter/base/viewholder/multiselect/MultiSelector;Lo/fk8;Landroid/view/View$OnLongClickListener;)V", "", RemoteConfigConstants$ResponseFieldKey.STATE, "Lo/dd8;", "Y", "(I)V", "markPlaying", "()V", "clearPlaying", "markPausing", "Lcom/dayuwuxian/safebox/bean/MediaFile;", "data", "Lo/xv5;", "playStateData", "", "", "payloads", SnapAdConstants.KEY_Y, "(Lcom/dayuwuxian/safebox/bean/MediaFile;Lo/xv5;Ljava/util/List;)V", "", "enter", "A", "(Z)V", "", "id", "X", "(Ljava/util/List;Ljava/lang/Long;)V", "payload", "Z", "(Ljava/lang/Long;Lo/xv5;)V", "b", "Lcom/phoenix/view/SelectItemWrapper;", "getView", "()Lcom/phoenix/view/SelectItemWrapper;", c.a, "Lcom/chad/library/adapter/base/viewholder/multiselect/MultiSelector;", "getMs", "()Lcom/chad/library/adapter/base/viewholder/multiselect/MultiSelector;", "d", "Lo/fk8;", "getVaultModel", "()Lo/fk8;", "e", "Landroid/view/View$OnLongClickListener;", "getLongClickListener", "()Landroid/view/View$OnLongClickListener;", "Lo/ur3;", f.c, "Lo/ur3;", "binding", "safebox_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nAudioVideoViewHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AudioVideoViewHolder.kt\ncom/dayuwuxian/safebox/adapter/viewholder/AudioVideoViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,140:1\n1#2:141\n262#3,2:142\n262#3,2:144\n262#3,2:146\n262#3,2:148\n262#3,2:150\n262#3,2:152\n*S KotlinDebug\n*F\n+ 1 AudioVideoViewHolder.kt\ncom/dayuwuxian/safebox/adapter/viewholder/AudioVideoViewHolder\n*L\n119#1:142,2\n122#1:144,2\n126#1:146,2\n129#1:148,2\n133#1:150,2\n136#1:152,2\n*E\n"})
/* loaded from: classes2.dex */
public final class AudioVideoViewHolder extends BaseSwappingHolder implements qc3, ey4 {
    public final SelectItemWrapper b;
    public final MultiSelector c;
    public final fk8 d;
    public final View.OnLongClickListener e;
    public final ur3 f;

    public /* synthetic */ AudioVideoViewHolder(SelectItemWrapper selectItemWrapper, MultiSelector multiSelector, fk8 fk8Var, View.OnLongClickListener onLongClickListener, int i, nf1 nf1Var) {
        this(selectItemWrapper, multiSelector, fk8Var, (i & 8) != 0 ? null : onLongClickListener);
    }

    public static final void U(AudioVideoViewHolder audioVideoViewHolder, MediaFile mediaFile, MediaFile mediaFile2, View view) {
        cr3.f(audioVideoViewHolder, "this$0");
        cr3.f(mediaFile, "$this_apply");
        if (audioVideoViewHolder.c.isSelectable()) {
            audioVideoViewHolder.c.tapSelection(audioVideoViewHolder);
            return;
        }
        audioVideoViewHolder.d.v(mediaFile);
        mediaFile2.M(false);
    }

    public static final boolean V(AudioVideoViewHolder audioVideoViewHolder, View view) {
        cr3.f(audioVideoViewHolder, "this$0");
        audioVideoViewHolder.c.setSelected(audioVideoViewHolder.getAdapterPosition(), audioVideoViewHolder.getItemId(), true);
        View.OnLongClickListener onLongClickListener = audioVideoViewHolder.e;
        if (onLongClickListener != null) {
            onLongClickListener.onLongClick(view);
        }
        return true;
    }

    public static final void W(AudioVideoViewHolder audioVideoViewHolder, MediaFile mediaFile, View view) {
        cr3.f(audioVideoViewHolder, "this$0");
        cr3.f(mediaFile, "$this_apply");
        audioVideoViewHolder.d.p(mediaFile);
    }

    private final void Y(int i) {
        if (i != 1 && i != 2) {
            if (i != 3 && i != 6) {
                clearPlaying();
                return;
            } else {
                markPlaying();
                return;
            }
        }
        markPausing();
    }

    private final void clearPlaying() {
        ConstraintLayout constraintLayout = this.f.c;
        cr3.e(constraintLayout, "binding.clSpectrum");
        constraintLayout.setVisibility(8);
        this.f.f665o.setSelected(false);
        this.f.n.setTextColor(ContextCompat.getColor(this.itemView.getContext(), R$color.text_primary_color));
        ConstraintLayout constraintLayout2 = this.f.b;
        cr3.e(constraintLayout2, "binding.clMetaInfos");
        constraintLayout2.setVisibility(0);
    }

    private final void markPausing() {
        ConstraintLayout constraintLayout = this.f.c;
        cr3.e(constraintLayout, "binding.clSpectrum");
        constraintLayout.setVisibility(0);
        this.f.f665o.setSelected(false);
        this.f.n.setTextColor(ContextCompat.getColor(this.itemView.getContext(), com.snaptube.ui.library.R$color.attention_main));
        ConstraintLayout constraintLayout2 = this.f.b;
        cr3.e(constraintLayout2, "binding.clMetaInfos");
        constraintLayout2.setVisibility(8);
    }

    private final void markPlaying() {
        ConstraintLayout constraintLayout = this.f.c;
        cr3.e(constraintLayout, "binding.clSpectrum");
        constraintLayout.setVisibility(0);
        this.f.f665o.setSelected(true);
        this.f.n.setTextColor(ContextCompat.getColor(this.itemView.getContext(), com.snaptube.ui.library.R$color.attention_main));
        ConstraintLayout constraintLayout2 = this.f.b;
        cr3.e(constraintLayout2, "binding.clMetaInfos");
        constraintLayout2.setVisibility(8);
    }

    @Override // o.ey4
    public void A(boolean z) {
        if (z) {
            this.b.e();
        } else {
            this.b.f();
        }
    }

    public final void X(List list, Long l) {
        for (Object obj : list) {
            if (obj instanceof xv5) {
                Z(l, (xv5) obj);
            }
        }
    }

    public final void Z(Long l, xv5 xv5Var) {
        long a = xv5Var.a();
        if (l == null || l.longValue() != a) {
            clearPlaying();
        } else {
            Y(xv5Var.b());
        }
    }

    @Override // o.qc3
    public void y(final MediaFile mediaFile, xv5 xv5Var, List list) {
        Long l;
        Long l2;
        int i;
        cr3.f(list, "payloads");
        Long l3 = null;
        if (list.size() > 0) {
            if (mediaFile != null) {
                l3 = Long.valueOf(mediaFile.e());
            }
            X(list, l3);
            return;
        }
        if (xv5Var != null) {
            l = Long.valueOf(xv5Var.a());
        } else {
            l = null;
        }
        if (mediaFile != null) {
            l2 = Long.valueOf(mediaFile.e());
        } else {
            l2 = null;
        }
        if (cr3.a(l, l2) && mediaFile != null) {
            mediaFile.M(false);
        }
        if (mediaFile != null) {
            this.f.n.setText(mediaFile.p());
            this.f.m.setText(e08.q(mediaFile.b() * 1000));
            ImageView imageView = this.f.k;
            if (mediaFile.q() == 1) {
                i = R$drawable.ic_youtube;
            } else {
                i = R$drawable.ic_music;
            }
            imageView.setImageResource(i);
            this.f.l.setText(e08.m(mediaFile.c()));
            this.f.h.setSelected(this.c.isSelected(getAdapterPosition(), getItemId()));
            fk8 fk8Var = this.d;
            DownloadThumbView downloadThumbView = this.f.f;
            cr3.e(downloadThumbView, "binding.iconLayout");
            fk8Var.u(mediaFile, downloadThumbView);
            this.b.setOnClickListener(new View.OnClickListener() { // from class: o.cx
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AudioVideoViewHolder.U(AudioVideoViewHolder.this, mediaFile, mediaFile, view);
                }
            });
            this.b.setOnLongClickListener(new View.OnLongClickListener() { // from class: o.dx
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    boolean V;
                    V = AudioVideoViewHolder.V(AudioVideoViewHolder.this, view);
                    return V;
                }
            });
            this.f.i.setOnClickListener(new View.OnClickListener() { // from class: o.ex
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AudioVideoViewHolder.W(AudioVideoViewHolder.this, mediaFile, view);
                }
            });
        }
        if (xv5Var != null) {
            if (mediaFile != null) {
                l3 = Long.valueOf(mediaFile.e());
            }
            Z(l3, xv5Var);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioVideoViewHolder(SelectItemWrapper selectItemWrapper, MultiSelector multiSelector, fk8 fk8Var, View.OnLongClickListener onLongClickListener) {
        super(selectItemWrapper, multiSelector);
        cr3.f(selectItemWrapper, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        cr3.f(multiSelector, "ms");
        cr3.f(fk8Var, "vaultModel");
        this.b = selectItemWrapper;
        this.c = multiSelector;
        this.d = fk8Var;
        this.e = onLongClickListener;
        ur3 a = ur3.a(selectItemWrapper.getOriginView());
        cr3.e(a, "bind(view.originView)");
        this.f = a;
        setSelectionModeBackgroundDrawable(null);
        Context context = selectItemWrapper.getContext();
        cr3.e(context, "view.context");
        setDefaultModeBackgroundDrawable(y41.e(context, com.dayuwuxian.safebox.R$drawable.item_selection_color));
    }
}
