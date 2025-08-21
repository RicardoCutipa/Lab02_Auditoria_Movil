package com.snaptube.premium.files.binder.viewholder;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.BaseViewHolder;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.phoenix.card.models.CardViewModel;
import com.snaptube.ad.guardian.GuardianManager;
import com.snaptube.ads.base.AdsPos;
import com.snaptube.ads_log_v2.AdLogAttributionCache;
import com.snaptube.ads_log_v2.AdLogV2Event;
import com.snaptube.ktx.view.ViewKt;
import com.snaptube.player_guide.c;
import com.snaptube.player_guide.f;
import com.snaptube.premium.R;
import com.snaptube.premium.ads.b;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.files.binder.viewholder.ApkAdViewHolder;
import com.snaptube.premium.files.binder.viewholder.ApkAdViewHolder$impressionCallback$2;
import com.snaptube.premium.model.LocalVideoAlbumInfo;
import com.snaptube.premium.model.VideoMyThingsCardModel;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.datasets.a;
import com.snaptube.taskManager.provider.TaskInfoDBUtils;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.base.utils.RxBus;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import o.cr3;
import o.d88;
import o.dd8;
import o.dk1;
import o.e74;
import o.eb8;
import o.f8;
import o.gk3;
import o.gl3;
import o.hi6;
import o.ho3;
import o.i14;
import o.kb0;
import o.po0;
import o.qr7;
import o.rb7;
import o.rj0;
import o.st1;
import o.tu2;
import o.vu2;
import o.y91;
import o.zr7;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000s\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001A\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u000b¢\u0006\u0004\b\u0014\u0010\u0013J\u0019\u0010\u0017\u001a\u00020\u000b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0019\u0010\u0013J\u000f\u0010\u001a\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001a\u0010\u0013J\u0017\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001c\u0010\u0018J\u0017\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001d\u0010\u0018J%\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u001e2\u0006\u0010\u001b\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0018\u0010'\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u001d\u0010-\u001a\u0004\u0018\u00010(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u001b\u00102\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u0010*\u001a\u0004\b0\u00101R\u001b\u00105\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u0010*\u001a\u0004\b4\u00101R\u001b\u0010:\u001a\u0002068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u0010*\u001a\u0004\b8\u00109R#\u0010@\u001a\n <*\u0004\u0018\u00010;0;8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b=\u0010*\u001a\u0004\b>\u0010?R\u001b\u0010E\u001a\u00020A8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bB\u0010*\u001a\u0004\bC\u0010DR\u001b\u0010J\u001a\u00020F8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bG\u0010*\u001a\u0004\bH\u0010IR\u0018\u0010N\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010\u001b\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010P¨\u0006Q"}, d2 = {"Lcom/snaptube/premium/files/binder/viewholder/ApkAdViewHolder;", "Landroidx/recyclerview/widget/BaseViewHolder;", "Lo/st1$a;", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "<init>", "(Landroid/view/View;)V", "", "L", "()Ljava/lang/Object;", "any", "Lo/dd8;", "t", "(Ljava/lang/Object;)V", "Lcom/snaptube/premium/model/VideoMyThingsCardModel;", GuardianManager.MODEL, "Y", "(Lcom/snaptube/premium/model/VideoMyThingsCardModel;)V", "k0", "()V", "l0", "", "fileCover", "j0", "(Ljava/lang/String;)V", "o0", "p0", "packageName", "n0", "m0", "", "i0", "(Ljava/lang/String;)Ljava/util/Map;", "a", "Landroid/view/View;", "getView", "()Landroid/view/View;", "b", "Ljava/lang/Object;", "animateTag", "Landroid/graphics/drawable/LayerDrawable;", c.a, "Lo/i14;", "b0", "()Landroid/graphics/drawable/LayerDrawable;", "defaultOtherDrawable", "Landroid/widget/ImageView;", "d", "h0", "()Landroid/widget/ImageView;", "ivCover", "e", "g0", "ivApkIcon", "", f.c, "a0", "()I", "coverSize", "", "kotlin.jvm.PlatformType", "g", "c0", "()Ljava/lang/Boolean;", "enableReplenishImpression", "com/snaptube/premium/files/binder/viewholder/ApkAdViewHolder$impressionCallback$2$a", h.a, "d0", "()Lcom/snaptube/premium/files/binder/viewholder/ApkAdViewHolder$impressionCallback$2$a;", "impressionCallback", "Lo/gl3;", "i", "f0", "()Lo/gl3;", "impressionTracker", "Lo/qr7;", "j", "Lo/qr7;", "fragmentVisibleSubscription", CampaignEx.JSON_KEY_AD_K, "Ljava/lang/String;", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class ApkAdViewHolder extends BaseViewHolder implements st1.a {
    public final View a;
    public Object b;
    public final i14 c;
    public final i14 d;
    public final i14 e;
    public final i14 f;
    public final i14 g;
    public final i14 h;
    public final i14 i;
    public qr7 j;
    public String k;

    /* loaded from: classes4.dex */
    public static final class a extends y91 {
        public a() {
        }

        @Override // o.ax7
        /* renamed from: a */
        public void i(Drawable drawable, d88 d88Var) {
            cr3.f(drawable, "resource");
            ((hi6) ((hi6) ((hi6) ((hi6) com.bumptech.glide.a.w(ApkAdViewHolder.this.h0()).t(drawable).f0(ApkAdViewHolder.this.b0())).n(ApkAdViewHolder.this.b0())).o0(true)).r0(new kb0(1, 240))).H0(ApkAdViewHolder.this.h0());
            ((hi6) ((hi6) com.bumptech.glide.a.w(ApkAdViewHolder.this.g0()).t(drawable).o0(true)).t0(new rj0(), new po0())).H0(ApkAdViewHolder.this.g0());
        }

        @Override // o.ax7
        public void p(Drawable drawable) {
        }

        @Override // o.y91, o.ax7
        public void s(Drawable drawable) {
            ApkAdViewHolder.this.h0().setImageDrawable(drawable);
        }
    }

    /* loaded from: classes4.dex */
    public static final class b extends rb7 {
        public b() {
        }

        @Override // o.rb7
        /* renamed from: d */
        public void c(RxBus.d dVar) {
            if (dVar != null && dVar.a == 1268) {
                ApkAdViewHolder.this.o0();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApkAdViewHolder(View view) {
        super(view);
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        this.a = view;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.c = kotlin.b.a(lazyThreadSafetyMode, new tu2() { // from class: com.snaptube.premium.files.binder.viewholder.ApkAdViewHolder$defaultOtherDrawable$2
            {
                super(0);
            }

            @Override // o.tu2
            @Nullable
            public final LayerDrawable invoke() {
                return gk3.i(ApkAdViewHolder.this.getView().getContext(), R.drawable.bg_files_default_other_cover, R.drawable.ic_more_horizontal);
            }
        });
        this.d = kotlin.b.a(lazyThreadSafetyMode, new tu2() { // from class: com.snaptube.premium.files.binder.viewholder.ApkAdViewHolder$ivCover$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final ImageView invoke() {
                return (ImageView) ApkAdViewHolder.this.getView(R.id.iv_cover);
            }
        });
        this.e = kotlin.b.a(lazyThreadSafetyMode, new tu2() { // from class: com.snaptube.premium.files.binder.viewholder.ApkAdViewHolder$ivApkIcon$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final ImageView invoke() {
                return (ImageView) ApkAdViewHolder.this.getView(R.id.iv_apk_icon);
            }
        });
        this.f = kotlin.b.a(lazyThreadSafetyMode, new tu2() { // from class: com.snaptube.premium.files.binder.viewholder.ApkAdViewHolder$coverSize$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final Integer invoke() {
                return Integer.valueOf(ApkAdViewHolder.this.getView().getContext().getResources().getDimensionPixelSize(R.dimen.media_cover_size_middle));
            }
        });
        this.g = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.files.binder.viewholder.ApkAdViewHolder$enableReplenishImpression$2
            @Override // o.tu2
            public final Boolean invoke() {
                b x = PhoenixApplication.B().x();
                String pos = AdsPos.NATIVE_MYFILE_ALL_PLAY_LIST.pos();
                return x.X("/" + pos + "/enable_replenish_impression", true);
            }
        });
        this.h = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.files.binder.viewholder.ApkAdViewHolder$impressionCallback$2

            /* loaded from: classes4.dex */
            public static final class a implements gl3.f {
                public final /* synthetic */ ApkAdViewHolder a;

                public a(ApkAdViewHolder apkAdViewHolder) {
                    this.a = apkAdViewHolder;
                }

                @Override // o.gl3.f
                public void onImpressionTimeout() {
                }

                @Override // o.gl3.f
                public void onValidImpression() {
                    String str;
                    ApkAdViewHolder apkAdViewHolder = this.a;
                    str = apkAdViewHolder.k;
                    apkAdViewHolder.n0(str);
                }
            }

            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final a invoke() {
                return new a(ApkAdViewHolder.this);
            }
        });
        this.i = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.files.binder.viewholder.ApkAdViewHolder$impressionTracker$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final gl3 invoke() {
                ApkAdViewHolder$impressionCallback$2.a d0;
                ApkAdViewHolder apkAdViewHolder = ApkAdViewHolder.this;
                View view2 = apkAdViewHolder.itemView;
                d0 = apkAdViewHolder.d0();
                return new gl3(view2, d0);
            }
        });
        this.k = "";
    }

    public static final void Z(ApkAdViewHolder apkAdViewHolder, VideoMyThingsCardModel videoMyThingsCardModel, View view) {
        cr3.f(apkAdViewHolder, "this$0");
        cr3.f(videoMyThingsCardModel, "$model");
        new dk1(apkAdViewHolder.a.getContext(), videoMyThingsCardModel.q().n().getFilePath()).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ImageView h0() {
        return (ImageView) this.d.getValue();
    }

    @Override // o.st1.a
    public Object L() {
        return this.b;
    }

    public final void Y(final VideoMyThingsCardModel videoMyThingsCardModel) {
        String str;
        CardViewModel.MediaType mediaType;
        TaskInfo taskInfo;
        com.snaptube.taskManager.datasets.a aVar;
        LocalVideoAlbumInfo n;
        CharSequence a2;
        cr3.f(videoMyThingsCardModel, GuardianManager.MODEL);
        CardViewModel B = videoMyThingsCardModel.B();
        String str2 = null;
        if (B != null && (a2 = B.a(null)) != null) {
            str = a2.toString();
        } else {
            str = null;
        }
        setText(R.id.title, str);
        CardViewModel B2 = videoMyThingsCardModel.B();
        if (B2 != null) {
            mediaType = B2.getMediaType();
        } else {
            mediaType = null;
        }
        j0(com.snaptube.premium.model.a.d(mediaType, videoMyThingsCardModel.q().n()));
        e74 q = videoMyThingsCardModel.q();
        if (q != null && (n = q.n()) != null) {
            taskInfo = n.getTaskInfo();
        } else {
            taskInfo = null;
        }
        if (taskInfo instanceof com.snaptube.taskManager.datasets.a) {
            aVar = (com.snaptube.taskManager.datasets.a) taskInfo;
        } else {
            aVar = null;
        }
        if (aVar != null) {
            str2 = aVar.r0;
        }
        if (str2 == null) {
            str2 = "";
        }
        this.k = str2;
        ViewKt.n(this.a, new vu2() { // from class: com.snaptube.premium.files.binder.viewholder.ApkAdViewHolder$bind$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((View) obj);
                return dd8.a;
            }

            public final void invoke(@NotNull View view) {
                String str3;
                cr3.f(view, "it");
                ApkAdViewHolder apkAdViewHolder = ApkAdViewHolder.this;
                str3 = apkAdViewHolder.k;
                apkAdViewHolder.m0(str3);
                List<TaskInfo> C0 = TaskInfoDBUtils.C0();
                cr3.e(C0, "syncQueryFinishedApkTasks()");
                for (TaskInfo taskInfo2 : C0) {
                    if (taskInfo2 instanceof a) {
                        a aVar2 = (a) taskInfo2;
                        if (TextUtils.equals(aVar2.i(), videoMyThingsCardModel.q().n().getFilePath())) {
                            ho3.i(aVar2.i(), aVar2.U(), aVar2, "manually_install");
                            return;
                        }
                    }
                }
                ho3.g(videoMyThingsCardModel.q().n().getFilePath());
            }
        });
        ((ImageView) getView(R.id.close)).setOnClickListener(new View.OnClickListener() { // from class: o.fl
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ApkAdViewHolder.Z(ApkAdViewHolder.this, videoMyThingsCardModel, view);
            }
        });
        o0();
    }

    public final int a0() {
        return ((Number) this.f.getValue()).intValue();
    }

    public final LayerDrawable b0() {
        return (LayerDrawable) this.c.getValue();
    }

    public final Boolean c0() {
        return (Boolean) this.g.getValue();
    }

    public final ApkAdViewHolder$impressionCallback$2.a d0() {
        return (ApkAdViewHolder$impressionCallback$2.a) this.h.getValue();
    }

    public final gl3 f0() {
        return (gl3) this.i.getValue();
    }

    public final ImageView g0() {
        return (ImageView) this.e.getValue();
    }

    public final View getView() {
        return this.a;
    }

    public final Map i0(String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        AdLogV2Event l = AdLogAttributionCache.j().l(str);
        if (l != null) {
            linkedHashMap.put("global_id", l.getGlobalId());
            linkedHashMap.put("group_id", l.getGroupId());
            linkedHashMap.put("ad_placement_id", l.getAdPlacementId());
            linkedHashMap.put("impression_callback_urls", l.getImpressionCallbacks());
            linkedHashMap.put("click_callback_urls", l.getClickCallbacks());
        }
        linkedHashMap.put("gaid", GlobalConfig.getGAID());
        linkedHashMap.put("udid", eb8.g(GlobalConfig.getAppContext()));
        linkedHashMap.put(CampaignEx.JSON_KEY_PACKAGE_NAME, str);
        return linkedHashMap;
    }

    public final void j0(String str) {
        ((hi6) ((hi6) ((hi6) com.bumptech.glide.a.w(h0()).y(str).f0(b0())).n(b0())).c0(a0())).E0(new a());
    }

    public final void k0() {
        Boolean c0 = c0();
        cr3.e(c0, "enableReplenishImpression");
        if (c0.booleanValue()) {
            this.j = RxBus.d().c(1268).g(RxBus.f).v0(new b());
        }
    }

    public final void l0() {
        p0();
        qr7 qr7Var = this.j;
        if (qr7Var != null) {
            zr7.a(qr7Var);
        }
    }

    public final void m0(String str) {
        f8.y().K("https://api-event.falconnet.app/v1/playList/click", i0(str));
    }

    public final void n0(String str) {
        f8.y().K("https://api-event.falconnet.app/v1/playList/impression", i0(str));
    }

    public final void o0() {
        Boolean c0 = c0();
        cr3.e(c0, "enableReplenishImpression");
        if (c0.booleanValue()) {
            f0().C();
        }
    }

    public final void p0() {
        Boolean c0 = c0();
        cr3.e(c0, "enableReplenishImpression");
        if (c0.booleanValue()) {
            f0().D();
        }
    }

    @Override // o.st1.a
    public void t(Object obj) {
        this.b = obj;
    }
}
