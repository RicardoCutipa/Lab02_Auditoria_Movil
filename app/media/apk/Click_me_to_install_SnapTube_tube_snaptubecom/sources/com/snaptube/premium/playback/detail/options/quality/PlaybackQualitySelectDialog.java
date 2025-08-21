package com.snaptube.premium.playback.detail.options.quality;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.BaseViewHolder;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.player_guide.c;
import com.snaptube.premium.log.video.VideoTracker;
import com.snaptube.premium.playback.detail.options.quality.PlaybackQualitySelectDialog;
import com.snaptube.premium.playback.detail.options.ui.BaseOptionsDialog;
import com.wandoujia.base.config.GlobalConfig;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import net.pubnative.mediation.insights.model.PubnativeInsightCrashModel;
import o.cr3;
import o.ey;
import o.fj5;
import o.ie3;
import o.jv2;
import o.nf1;
import o.pe3;
import o.xa6;
import o.zu0;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001b2\u00020\u0001:\u0002\u001c\u0013B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001d"}, d2 = {"Lcom/snaptube/premium/playback/detail/options/quality/PlaybackQualitySelectDialog;", "Lcom/snaptube/premium/playback/detail/options/ui/BaseOptionsDialog;", "Landroid/content/Context;", "context", "", "from", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "Lo/dd8;", "onCreate", "(Landroid/os/Bundle;)V", "i", "()V", "Lo/ie3;", "item", CampaignEx.JSON_KEY_AD_R, "(Lo/ie3;)V", "b", "Ljava/lang/String;", "getFrom", "()Ljava/lang/String;", "Lo/pe3;", c.a, "Lo/pe3;", "player", "d", "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class PlaybackQualitySelectDialog extends BaseOptionsDialog {
    public static final a d = new a(null);
    public final String b;
    public pe3 c;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final Dialog a(pe3 pe3Var, Context context, String str) {
            cr3.f(pe3Var, "player");
            cr3.f(context, "context");
            cr3.f(str, "from");
            PlaybackQualitySelectDialog playbackQualitySelectDialog = new PlaybackQualitySelectDialog(context, str);
            playbackQualitySelectDialog.c = pe3Var;
            playbackQualitySelectDialog.show();
            return playbackQualitySelectDialog;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b extends fj5 {
        public List a;
        public ie3 b;
        public ie3 c;

        @Override // com.chad.library.adapter.base.BaseQuickAdapter
        /* renamed from: p */
        public void convert(BaseViewHolder baseViewHolder, ie3 ie3Var) {
            boolean z;
            boolean z2;
            ie3 ie3Var2;
            cr3.f(baseViewHolder, "holder");
            cr3.f(ie3Var, "item");
            String alias = ie3Var.getAlias();
            cr3.e(alias, "item.alias");
            Locale locale = Locale.getDefault();
            cr3.e(locale, "getDefault()");
            String upperCase = alias.toUpperCase(locale);
            cr3.e(upperCase, "toUpperCase(...)");
            if (ie3Var == ey.a) {
                z = true;
            } else {
                z = false;
            }
            if (z && (ie3Var2 = this.c) != null) {
                cr3.c(ie3Var2);
                String alias2 = ie3Var2.getAlias();
                cr3.e(alias2, "recommendedQuality!!.alias");
                Locale locale2 = Locale.getDefault();
                cr3.e(locale2, "getDefault()");
                upperCase = alias2.toUpperCase(locale2);
                cr3.e(upperCase, "toUpperCase(...)");
            }
            String str = upperCase;
            if (xa6.a()) {
                z2 = z;
            } else {
                ie3 ie3Var3 = this.b;
                if (ie3Var3 != null && ie3Var.getQualityId() == ie3Var3.getQualityId()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
            View view = baseViewHolder.itemView;
            cr3.e(view, "holder.itemView");
            m(view, RichQuality.Companion.a(ie3Var.getQualityId()).getReadableName(), str, z2, !z);
        }

        public final void q(List list, ie3 ie3Var, ie3 ie3Var2) {
            cr3.f(list, "availableQualities");
            this.a = list;
            this.b = ie3Var;
            this.c = ie3Var2;
            setNewInstance(CollectionsKt___CollectionsKt.M0(list));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlaybackQualitySelectDialog(Context context, String str) {
        super(context);
        cr3.f(context, "context");
        cr3.f(str, "from");
        this.b = str;
    }

    public static final int n(jv2 jv2Var, Object obj, Object obj2) {
        cr3.f(jv2Var, "$tmp0");
        return ((Number) jv2Var.invoke(obj, obj2)).intValue();
    }

    public static final void o(PlaybackQualitySelectDialog playbackQualitySelectDialog, b bVar, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        cr3.f(playbackQualitySelectDialog, "this$0");
        cr3.f(bVar, "$this_apply");
        cr3.f(baseQuickAdapter, PubnativeInsightCrashModel.ERROR_ADAPTER);
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        playbackQualitySelectDialog.r((ie3) bVar.getItem(i));
    }

    public static final Dialog s(pe3 pe3Var, Context context, String str) {
        return d.a(pe3Var, context, str);
    }

    public final void i() {
        pe3 pe3Var = this.c;
        if (pe3Var != null) {
            RecyclerView c = c();
            final b bVar = new b();
            ArrayList arrayList = new ArrayList(pe3Var.i());
            arrayList.add(ey.a);
            final PlaybackQualitySelectDialog$initQualities$1$1$1 playbackQualitySelectDialog$initQualities$1$1$1 = new jv2() { // from class: com.snaptube.premium.playback.detail.options.quality.PlaybackQualitySelectDialog$initQualities$1$1$1
                @Override // o.jv2
                @NotNull
                public final Integer invoke(ie3 ie3Var, ie3 ie3Var2) {
                    return Integer.valueOf(cr3.h(ie3Var2 != null ? ie3Var2.getQualityId() : -1, ie3Var != null ? ie3Var.getQualityId() : -1));
                }
            };
            zu0.w(arrayList, new Comparator() { // from class: o.kt5
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    int n;
                    n = PlaybackQualitySelectDialog.n(jv2.this, obj, obj2);
                    return n;
                }
            });
            bVar.q(arrayList, pe3Var.f(), pe3Var.G());
            bVar.setOnItemClickListener(new OnItemClickListener() { // from class: o.lt5
                @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                    PlaybackQualitySelectDialog.o(PlaybackQualitySelectDialog.this, bVar, baseQuickAdapter, view, i);
                }
            });
            c.setAdapter(bVar);
        }
    }

    @Override // com.snaptube.premium.playback.detail.options.ui.BaseOptionsDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        i();
    }

    public final void r(ie3 ie3Var) {
        ie3 ie3Var2;
        VideoTracker.PlayerStatus playerStatus;
        pe3 pe3Var;
        pe3 pe3Var2;
        GlobalConfig.setLastVideoQualityId(ie3Var.getQualityId());
        if (ie3Var == ey.a && (pe3Var2 = this.c) != null) {
            ie3Var2 = pe3Var2.G();
        } else {
            ie3Var2 = ie3Var;
        }
        if (ie3Var2 != null && (pe3Var = this.c) != null) {
            pe3Var.h(ie3Var2);
        }
        String str = this.b;
        String alias = ie3Var.getAlias();
        pe3 pe3Var3 = this.c;
        if (pe3Var3 != null) {
            playerStatus = pe3Var3.e();
        } else {
            playerStatus = null;
        }
        VideoTracker.q(str, alias, playerStatus);
        dismiss();
    }
}
