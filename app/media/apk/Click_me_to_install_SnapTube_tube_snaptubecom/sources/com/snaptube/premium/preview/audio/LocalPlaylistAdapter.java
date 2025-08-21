package com.snaptube.premium.preview.audio;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.support.v4.media.MediaDescriptionCompat;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.BaseViewHolder;
import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.google.firebase.remoteconfig.RemoteConfigConstants$ResponseFieldKey;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.base.BaseFragment;
import com.snaptube.ktx.fragment.FragmentKt;
import com.snaptube.player_guide.c;
import com.snaptube.premium.R;
import com.snaptube.premium.preview.audio.LocalPlaylistAdapter;
import com.snaptube.premium.view.SpectrumView;
import com.snaptube.util.ProductionEnv;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import net.pubnative.library.request.PubnativeAsset;
import o.cr3;
import o.d88;
import o.hi6;
import o.ip4;
import o.pn2;
import o.rj0;
import o.sl4;
import o.ti6;
import o.tr3;
import o.tu2;
import o.vr3;
import o.vu0;
import o.y91;
import o.yl4;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002@AB\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0010\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00022\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u0014¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\u00142\u0006\u0010%\u001a\u00020\u0018H\u0002¢\u0006\u0004\b&\u0010'J%\u0010(\u001a\u00020\n2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010.\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u0010\u001c\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00104\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R*\u0010=\u001a\n\u0012\u0004\u0012\u000206\u0018\u0001058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u0011\u0010?\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b>\u0010$¨\u0006B"}, d2 = {"Lcom/snaptube/premium/preview/audio/LocalPlaylistAdapter;", "Lcom/chad/library/adapter/base/BaseMultiItemQuickAdapter;", "Lo/ip4;", "Landroidx/recyclerview/widget/BaseViewHolder;", "Lcom/snaptube/base/BaseFragment;", "fragment", "<init>", "(Lcom/snaptube/base/BaseFragment;)V", "holder", "item", "Lo/dd8;", "q", "(Landroidx/recyclerview/widget/BaseViewHolder;Lo/ip4;)V", "", "", "payloads", CampaignEx.JSON_KEY_AD_R, "(Landroidx/recyclerview/widget/BaseViewHolder;Lo/ip4;Ljava/util/List;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateDefViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/BaseViewHolder;", "", "id", "z", "(Ljava/lang/String;)V", RemoteConfigConstants$ResponseFieldKey.STATE, "B", "(I)V", "onViewDetachedFromWindow", "(Landroidx/recyclerview/widget/BaseViewHolder;)V", "s", "()Ljava/lang/String;", "u", "()I", "mediaId", "v", "(Ljava/lang/String;)I", "w", "(Ljava/lang/String;Ljava/lang/Integer;)V", "a", "Lcom/snaptube/base/BaseFragment;", "b", "Ljava/lang/String;", "playingMediaId", c.a, "I", "Landroid/os/Handler;", "d", "Landroid/os/Handler;", "uiHandler", "Lkotlin/Function0;", "", "e", "Lo/tu2;", "getLayoutCallback", "()Lo/tu2;", SnapAdConstants.KEY_Y, "(Lo/tu2;)V", "layoutCallback", "t", "curPlayPosition", "LocalMediaViewHolder", "PlaceHolderViewHolder", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nLocalPlaylistAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocalPlaylistAdapter.kt\ncom/snaptube/premium/preview/audio/LocalPlaylistAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,198:1\n1#2:199\n350#3,7:200\n*S KotlinDebug\n*F\n+ 1 LocalPlaylistAdapter.kt\ncom/snaptube/premium/preview/audio/LocalPlaylistAdapter\n*L\n96#1:200,7\n*E\n"})
/* loaded from: classes4.dex */
public final class LocalPlaylistAdapter extends BaseMultiItemQuickAdapter<ip4, BaseViewHolder> {
    public final BaseFragment a;
    public String b;
    public int c;
    public final Handler d;
    public tu2 e;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/snaptube/premium/preview/audio/LocalPlaylistAdapter$LocalMediaViewHolder;", "Landroidx/recyclerview/widget/BaseViewHolder;", "Lo/tr3;", "binding", "<init>", "(Lcom/snaptube/premium/preview/audio/LocalPlaylistAdapter;Lo/tr3;)V", "Landroid/support/v4/media/MediaDescriptionCompat;", "item", "Lo/dd8;", "O", "(Landroid/support/v4/media/MediaDescriptionCompat;)V", "", "", "payloads", "P", "(Landroid/support/v4/media/MediaDescriptionCompat;Ljava/util/List;)V", "", RemoteConfigConstants$ResponseFieldKey.STATE, "S", "(Landroid/support/v4/media/MediaDescriptionCompat;I)V", PubnativeAsset.DESCRIPTION, "R", "a", "Lo/tr3;", "Q", "()Lo/tr3;", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
    @SourceDebugExtension({"SMAP\nLocalPlaylistAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocalPlaylistAdapter.kt\ncom/snaptube/premium/preview/audio/LocalPlaylistAdapter$LocalMediaViewHolder\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,198:1\n262#2,2:199\n262#2,2:201\n262#2,2:203\n260#2,4:205\n800#3,11:209\n1855#3,2:220\n*S KotlinDebug\n*F\n+ 1 LocalPlaylistAdapter.kt\ncom/snaptube/premium/preview/audio/LocalPlaylistAdapter$LocalMediaViewHolder\n*L\n138#1:199,2\n142#1:201,2\n148#1:203,2\n151#1:205,4\n189#1:209,11\n190#1:220,2\n*E\n"})
    /* loaded from: classes4.dex */
    public final class LocalMediaViewHolder extends BaseViewHolder {
        public final tr3 a;
        public final /* synthetic */ LocalPlaylistAdapter b;

        /* loaded from: classes4.dex */
        public static final class a extends y91 {
            public final /* synthetic */ String e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, int i, int i2) {
                super(i, i2);
                this.e = str;
            }

            @Override // o.ax7
            /* renamed from: a */
            public void i(Drawable drawable, d88 d88Var) {
                String str;
                cr3.f(drawable, "resource");
                Object tag = LocalMediaViewHolder.this.itemView.getTag(R.id.tag_image_uri);
                if (tag instanceof String) {
                    str = (String) tag;
                } else {
                    str = null;
                }
                if (!TextUtils.equals(str, this.e)) {
                    return;
                }
                LocalMediaViewHolder.this.Q().b.setImageDrawable(drawable);
            }

            @Override // o.y91, o.ax7
            public void n(Drawable drawable) {
                LocalMediaViewHolder.this.Q().b.setImageDrawable(drawable);
            }

            @Override // o.ax7
            public void p(Drawable drawable) {
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public LocalMediaViewHolder(@org.jetbrains.annotations.NotNull com.snaptube.premium.preview.audio.LocalPlaylistAdapter r2, o.tr3 r3) {
            /*
                r1 = this;
                java.lang.String r0 = "binding"
                o.cr3.f(r3, r0)
                r1.b = r2
                androidx.constraintlayout.widget.ConstraintLayout r2 = r3.b()
                java.lang.String r0 = "binding.root"
                o.cr3.e(r2, r0)
                r1.<init>(r2)
                r1.a = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.snaptube.premium.preview.audio.LocalPlaylistAdapter.LocalMediaViewHolder.<init>(com.snaptube.premium.preview.audio.LocalPlaylistAdapter, o.tr3):void");
        }

        public final void O(MediaDescriptionCompat mediaDescriptionCompat) {
            cr3.f(mediaDescriptionCompat, "item");
            this.a.e.setText(mediaDescriptionCompat.getTitle());
            R(mediaDescriptionCompat);
            S(mediaDescriptionCompat, this.b.c);
        }

        public final void P(MediaDescriptionCompat mediaDescriptionCompat, List list) {
            cr3.f(mediaDescriptionCompat, "item");
            cr3.f(list, "payloads");
            ArrayList<Number> arrayList = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof Integer) {
                    arrayList.add(obj);
                }
            }
            for (Number number : arrayList) {
                S(mediaDescriptionCompat, number.intValue());
            }
        }

        public final tr3 Q() {
            return this.a;
        }

        public final void R(MediaDescriptionCompat mediaDescriptionCompat) {
            if (!FragmentKt.d(this.b.a)) {
                return;
            }
            int l = yl4.l(mediaDescriptionCompat);
            String g = yl4.g(mediaDescriptionCompat);
            String r = yl4.r(mediaDescriptionCompat);
            this.itemView.setTag(R.id.tag_image_uri, g);
            ti6 w = com.bumptech.glide.a.w(this.itemView);
            cr3.e(w, "with(itemView)");
            Context context = this.itemView.getContext();
            cr3.e(context, "itemView.context");
            hi6 hi6Var = (hi6) sl4.p(w, context, l, g, r, false, false, 48, null).r0(new rj0());
            ti6 w2 = com.bumptech.glide.a.w(this.itemView);
            cr3.e(w2, "with(itemView)");
            Context context2 = this.itemView.getContext();
            cr3.e(context2, "itemView.context");
            hi6Var.B0((hi6) ((hi6) sl4.p(w2, context2, l, g, r, false, true, 16, null).r0(new rj0())).c0(sl4.g())).E0(new a(g, sl4.g(), sl4.g()));
        }

        public final void S(MediaDescriptionCompat mediaDescriptionCompat, int i) {
            int i2 = 8;
            boolean z = true;
            if (cr3.a(this.b.b, yl4.c(mediaDescriptionCompat))) {
                if (i != 3 && i != 6) {
                    SpectrumView spectrumView = this.a.d;
                    cr3.e(spectrumView, "binding.spectrumView");
                    spectrumView.setVisibility(0);
                    this.a.d.setSelected(false);
                } else {
                    SpectrumView spectrumView2 = this.a.d;
                    cr3.e(spectrumView2, "binding.spectrumView");
                    spectrumView2.setVisibility(0);
                    this.a.d.setSelected(true);
                }
                this.a.e.setSelected(true);
            } else {
                SpectrumView spectrumView3 = this.a.d;
                cr3.e(spectrumView3, "binding.spectrumView");
                spectrumView3.setVisibility(8);
                this.a.e.setSelected(false);
            }
            View view = this.a.c;
            cr3.e(view, "binding.mask");
            SpectrumView spectrumView4 = this.a.d;
            cr3.e(spectrumView4, "binding.spectrumView");
            if (spectrumView4.getVisibility() != 0) {
                z = false;
            }
            if (z) {
                i2 = 0;
            }
            view.setVisibility(i2);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/snaptube/premium/preview/audio/LocalPlaylistAdapter$PlaceHolderViewHolder;", "Landroidx/recyclerview/widget/BaseViewHolder;", "Landroid/view/View;", "v", "<init>", "(Landroid/view/View;)V", "a", "Landroid/view/View;", "getV", "()Landroid/view/View;", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
    /* loaded from: classes4.dex */
    public static final class PlaceHolderViewHolder extends BaseViewHolder {
        public final View a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PlaceHolderViewHolder(@NotNull View view) {
            super(view);
            cr3.f(view, "v");
            this.a = view;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalPlaylistAdapter(BaseFragment baseFragment) {
        super(null, 1, null);
        cr3.f(baseFragment, "fragment");
        this.a = baseFragment;
        this.d = new Handler(Looper.getMainLooper());
    }

    public static final void A(LocalPlaylistAdapter localPlaylistAdapter, String str) {
        cr3.f(localPlaylistAdapter, "this$0");
        cr3.f(str, "$id");
        x(localPlaylistAdapter, str, null, 2, null);
    }

    public static /* synthetic */ void x(LocalPlaylistAdapter localPlaylistAdapter, String str, Integer num, int i, Object obj) {
        if ((i & 2) != 0) {
            num = null;
        }
        localPlaylistAdapter.w(str, num);
    }

    public final void B(int i) {
        String str = this.b;
        ProductionEnv.d("Localplaylis", "updatePlayState x: " + i + " ==> mediaId: " + str);
        this.c = i;
        w(this.b, Integer.valueOf(i));
    }

    @Override // com.chad.library.adapter.base.BaseMultiItemQuickAdapter, com.chad.library.adapter.base.BaseQuickAdapter
    public BaseViewHolder onCreateDefViewHolder(ViewGroup viewGroup, int i) {
        cr3.f(viewGroup, "parent");
        if (i == 10) {
            tr3 c = tr3.c(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
            cr3.e(c, "inflate(LayoutInflater.f….context), parent, false)");
            return new LocalMediaViewHolder(this, c);
        }
        ConstraintLayout b = vr3.c(LayoutInflater.from(viewGroup.getContext()), viewGroup, false).b();
        cr3.e(b, "inflate(LayoutInflater.f…ext), parent, false).root");
        return new PlaceHolderViewHolder(b);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: q */
    public void convert(BaseViewHolder baseViewHolder, ip4 ip4Var) {
        cr3.f(baseViewHolder, "holder");
        cr3.f(ip4Var, "item");
        convert(baseViewHolder, ip4Var, vu0.j());
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: r */
    public void convert(BaseViewHolder baseViewHolder, ip4 ip4Var, List list) {
        cr3.f(baseViewHolder, "holder");
        cr3.f(ip4Var, "item");
        cr3.f(list, "payloads");
        if (!(baseViewHolder instanceof LocalMediaViewHolder)) {
            return;
        }
        if (!list.isEmpty()) {
            ((LocalMediaViewHolder) baseViewHolder).P(ip4Var.b(), list);
        } else {
            ((LocalMediaViewHolder) baseViewHolder).O(ip4Var.b());
        }
    }

    public final String s() {
        MediaDescriptionCompat b;
        ip4 ip4Var = (ip4) CollectionsKt___CollectionsKt.a0(getData());
        if (ip4Var != null && (b = ip4Var.b()) != null) {
            return b.getMediaId();
        }
        return null;
    }

    public final int t() {
        String str = this.b;
        if (str != null) {
            return v(str);
        }
        return -1;
    }

    public final int u() {
        return getItemCount() * pn2.a(64.0f);
    }

    public final int v(String str) {
        int i = 0;
        for (T t : getData()) {
            if (!cr3.a(yl4.c(t.b()), str)) {
                i++;
            } else {
                return i;
            }
        }
        return -1;
    }

    public final void w(String str, Integer num) {
        tu2 tu2Var = this.e;
        if ((tu2Var == null || !((Boolean) tu2Var.invoke()).booleanValue()) && str != null) {
            int v = v(str);
            if (num != null) {
                notifyItemChanged(v, num);
            } else {
                notifyItemChanged(v);
            }
        }
    }

    public final void y(tu2 tu2Var) {
        this.e = tu2Var;
    }

    public final void z(final String str) {
        cr3.f(str, "id");
        String str2 = this.b;
        this.b = str;
        x(this, str2, null, 2, null);
        this.d.post(new Runnable() { // from class: o.m64
            @Override // java.lang.Runnable
            public final void run() {
                LocalPlaylistAdapter.A(LocalPlaylistAdapter.this, str);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewDetachedFromWindow(BaseViewHolder baseViewHolder) {
        cr3.f(baseViewHolder, "holder");
        if (baseViewHolder instanceof LocalMediaViewHolder) {
            ((LocalMediaViewHolder) baseViewHolder).Q().d.i();
        }
    }
}
