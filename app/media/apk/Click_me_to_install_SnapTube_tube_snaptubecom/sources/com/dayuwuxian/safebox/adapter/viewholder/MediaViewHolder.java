package com.dayuwuxian.safebox.adapter.viewholder;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.chad.library.adapter.base.viewholder.multiselect.MultiSelector;
import com.dayuwuxian.safebox.R$drawable;
import com.dayuwuxian.safebox.R$id;
import com.dayuwuxian.safebox.adapter.viewholder.MediaViewHolder;
import com.dayuwuxian.safebox.bean.MediaFile;
import com.google.firebase.messaging.Constants$ScionAnalytics$MessageType;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.phoenix.view.BadgeTextView;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.player_guide.c;
import com.snaptube.player_guide.f;
import com.snaptube.ui.BaseSwappingHolder;
import com.wandoujia.base.R$string;
import com.wandoujia.base.config.GlobalConfig;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cr3;
import o.di2;
import o.e08;
import o.fk8;
import o.nf1;
import o.qc3;
import o.wq7;
import o.xv5;
import o.y41;
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u00012\u00020\u0002B+\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ1\u0010\u0015\u001a\u00020\u00142\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u0017¢\u0006\u0004\b\u001c\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u001c\u00102\u001a\n 0*\u0004\u0018\u00010\u00030\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010!R\u001c\u00106\u001a\n 0*\u0004\u0018\u000103038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u001c\u0010:\u001a\n 0*\u0004\u0018\u000107078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u001c\u0010<\u001a\n 0*\u0004\u0018\u000107078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u00109R\u001c\u0010>\u001a\n 0*\u0004\u0018\u000107078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u00109R\u001c\u0010@\u001a\n 0*\u0004\u0018\u000107078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u00109¨\u0006A"}, d2 = {"Lcom/dayuwuxian/safebox/adapter/viewholder/MediaViewHolder;", "Lcom/snaptube/ui/BaseSwappingHolder;", "Lo/qc3;", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lcom/chad/library/adapter/base/viewholder/multiselect/MultiSelector;", "ms", "Lo/fk8;", "vaultModel", "Landroid/view/View$OnLongClickListener;", "longClickListener", "<init>", "(Landroid/view/View;Lcom/chad/library/adapter/base/viewholder/multiselect/MultiSelector;Lo/fk8;Landroid/view/View$OnLongClickListener;)V", "Lcom/dayuwuxian/safebox/bean/MediaFile;", "data", "Lo/xv5;", "playStateData", "", "", "payloads", "Lo/dd8;", SnapAdConstants.KEY_Y, "(Lcom/dayuwuxian/safebox/bean/MediaFile;Lo/xv5;Ljava/util/List;)V", "", "isActivated", "setActivated", "(Z)V", "isEnterSelectStatus", "Y", "", "X", "(Lcom/dayuwuxian/safebox/bean/MediaFile;)Ljava/lang/String;", "b", "Landroid/view/View;", "getView", "()Landroid/view/View;", c.a, "Lcom/chad/library/adapter/base/viewholder/multiselect/MultiSelector;", "getMs", "()Lcom/chad/library/adapter/base/viewholder/multiselect/MultiSelector;", "d", "Lo/fk8;", "getVaultModel", "()Lo/fk8;", "e", "Landroid/view/View$OnLongClickListener;", "getLongClickListener", "()Landroid/view/View$OnLongClickListener;", "kotlin.jvm.PlatformType", f.c, "ivCheck", "Lcom/phoenix/view/BadgeTextView;", "g", "Lcom/phoenix/view/BadgeTextView;", "tvTitle", "Landroid/widget/ImageView;", h.a, "Landroid/widget/ImageView;", "ivCover", "i", "ivMore", "j", "check", CampaignEx.JSON_KEY_AD_K, Constants$ScionAnalytics$MessageType.DISPLAY_NOTIFICATION, "safebox_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nMediaViewHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaViewHolder.kt\ncom/dayuwuxian/safebox/adapter/viewholder/MediaViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,123:1\n1#2:124\n*E\n"})
/* loaded from: classes2.dex */
public final class MediaViewHolder extends BaseSwappingHolder implements qc3 {
    public final View b;
    public final MultiSelector c;
    public final fk8 d;
    public final View.OnLongClickListener e;
    public final View f;
    public final BadgeTextView g;
    public final ImageView h;
    public final ImageView i;
    public final ImageView j;
    public final ImageView k;

    public /* synthetic */ MediaViewHolder(View view, MultiSelector multiSelector, fk8 fk8Var, View.OnLongClickListener onLongClickListener, int i, nf1 nf1Var) {
        this(view, multiSelector, fk8Var, (i & 8) != 0 ? null : onLongClickListener);
    }

    public static final void U(MediaViewHolder mediaViewHolder, MediaFile mediaFile, MediaFile mediaFile2, View view) {
        fk8 fk8Var;
        cr3.f(mediaViewHolder, "this$0");
        cr3.f(mediaFile, "$this_apply");
        mediaViewHolder.c.tapSelection(mediaViewHolder);
        if (!mediaViewHolder.c.isSelectable() && (fk8Var = mediaViewHolder.d) != null) {
            fk8Var.v(mediaFile);
        }
        mediaFile2.M(false);
        BadgeTextView badgeTextView = mediaViewHolder.g;
        if (badgeTextView != null) {
            badgeTextView.setShowBadge(mediaFile2.s(), mediaFile.p());
        }
    }

    public static final boolean V(MediaViewHolder mediaViewHolder, View view) {
        cr3.f(mediaViewHolder, "this$0");
        mediaViewHolder.c.setSelected(mediaViewHolder.getAdapterPosition(), mediaViewHolder.getItemId(), true);
        View.OnLongClickListener onLongClickListener = mediaViewHolder.e;
        if (onLongClickListener != null) {
            onLongClickListener.onLongClick(view);
        }
        return true;
    }

    public static final void W(MediaViewHolder mediaViewHolder, MediaFile mediaFile, View view) {
        cr3.f(mediaViewHolder, "this$0");
        cr3.f(mediaFile, "$this_apply");
        fk8 fk8Var = mediaViewHolder.d;
        if (fk8Var != null) {
            fk8Var.p(mediaFile);
        }
    }

    public final String X(MediaFile mediaFile) {
        String f = mediaFile.f();
        if (f != null && f.length() != 0) {
            String C = di2.C(mediaFile.f());
            cr3.e(C, "getFileExtension(data.originPath)");
            return C;
        }
        String h = mediaFile.h();
        if (h != null && h.length() != 0) {
            String C2 = di2.C(mediaFile.h());
            cr3.e(C2, "getFileExtension(data.path)");
            return C2;
        }
        return "";
    }

    public final void Y(boolean z) {
        int i;
        ImageView imageView = this.j;
        if (imageView != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            imageView.setVisibility(i);
        }
    }

    @Override // com.chad.library.adapter.base.viewholder.multiselect.SwappingHolder, com.chad.library.adapter.base.viewholder.multiselect.SelectableHolder
    public void setActivated(boolean z) {
        this.itemView.setSelected(z);
    }

    @Override // o.qc3
    public void y(final MediaFile mediaFile, xv5 xv5Var, List list) {
        Long l;
        Long l2;
        cr3.f(list, "payloads");
        if (list.size() > 0) {
            Y(this.c.isSelectable());
            return;
        }
        String str = null;
        if (mediaFile != null) {
            l = Long.valueOf(mediaFile.e());
        } else {
            l = null;
        }
        if (xv5Var != null) {
            l2 = Long.valueOf(xv5Var.a());
        } else {
            l2 = null;
        }
        if (cr3.a(l, l2) && mediaFile != null) {
            mediaFile.M(false);
        }
        if (mediaFile != null) {
            BadgeTextView badgeTextView = this.g;
            if (badgeTextView != null) {
                cr3.e(badgeTextView, "tvTitle");
                badgeTextView.setShowBadge(mediaFile.s(), mediaFile.p());
            }
            e08.m(mediaFile.c());
            if (mediaFile.q() == 1) {
                String d = mediaFile.d();
                if (d != null && d.length() != 0) {
                    fk8 fk8Var = this.d;
                    if (fk8Var != null) {
                        String d2 = mediaFile.d();
                        cr3.c(d2);
                        str = fk8Var.n(d2);
                    }
                    String str2 = str;
                    if (str2 != null && str2.length() != 0) {
                        wq7.G(str2, " ", "  |  ", false, 4, null);
                    } else {
                        X(mediaFile);
                    }
                } else {
                    X(mediaFile);
                }
            } else {
                String i = mediaFile.i();
                if (i != null && i.length() != 0) {
                    mediaFile.i();
                } else {
                    String string = GlobalConfig.getAppContext().getString(R$string.unknown);
                    StringBuilder sb = new StringBuilder();
                    sb.append("<");
                    sb.append(string);
                    sb.append(">");
                }
            }
            View view = this.f;
            if (view != null) {
                view.setSelected(this.c.isSelected(getAdapterPosition(), getItemId()));
            }
            ImageView imageView = this.h;
            if (imageView != null) {
                cr3.e(imageView, "ivCover");
                fk8 fk8Var2 = this.d;
                if (fk8Var2 != null) {
                    ImageView imageView2 = this.h;
                    cr3.e(imageView2, "ivCover");
                    fk8Var2.f(mediaFile, imageView2);
                }
            }
            ImageView imageView3 = this.k;
            if (imageView3 != null) {
                cr3.e(imageView3, Constants$ScionAnalytics$MessageType.DISPLAY_NOTIFICATION);
                fk8 fk8Var3 = this.d;
                if (fk8Var3 != null) {
                    ImageView imageView4 = this.k;
                    cr3.e(imageView4, Constants$ScionAnalytics$MessageType.DISPLAY_NOTIFICATION);
                    fk8Var3.f(mediaFile, imageView4);
                }
            }
            ImageView imageView5 = this.j;
            if (imageView5 != null) {
                imageView5.setSelected(this.c.isSelected(getAdapterPosition(), getItemId()));
            }
            Y(this.c.isSelectable());
            this.b.setOnClickListener(new View.OnClickListener() { // from class: o.pp4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    MediaViewHolder.U(MediaViewHolder.this, mediaFile, mediaFile, view2);
                }
            });
            this.b.setOnLongClickListener(new View.OnLongClickListener() { // from class: o.qp4
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view2) {
                    boolean V;
                    V = MediaViewHolder.V(MediaViewHolder.this, view2);
                    return V;
                }
            });
            ImageView imageView6 = this.i;
            if (imageView6 != null) {
                imageView6.setOnClickListener(new View.OnClickListener() { // from class: o.rp4
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        MediaViewHolder.W(MediaViewHolder.this, mediaFile, view2);
                    }
                });
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaViewHolder(View view, MultiSelector multiSelector, fk8 fk8Var, View.OnLongClickListener onLongClickListener) {
        super(view, multiSelector);
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        cr3.f(multiSelector, "ms");
        cr3.f(fk8Var, "vaultModel");
        this.b = view;
        this.c = multiSelector;
        this.d = fk8Var;
        this.e = onLongClickListener;
        this.f = view.findViewById(R$id.iv_media_check);
        this.g = (BadgeTextView) view.findViewById(R$id.tv_title);
        this.h = (ImageView) view.findViewById(com.wandoujia.base.R$id.iv_cover);
        this.i = (ImageView) view.findViewById(R$id.iv_more);
        this.j = (ImageView) this.itemView.findViewById(R$id.iv_item_media_file_image_check);
        this.k = (ImageView) this.itemView.findViewById(R$id.iv_item_media_file_image_display);
        Context context = view.getContext();
        cr3.e(context, "view.context");
        int i = R$drawable.item_selection_color;
        setSelectionModeBackgroundDrawable(y41.e(context, i));
        Context context2 = view.getContext();
        cr3.e(context2, "view.context");
        setDefaultModeBackgroundDrawable(y41.e(context2, i));
    }
}
