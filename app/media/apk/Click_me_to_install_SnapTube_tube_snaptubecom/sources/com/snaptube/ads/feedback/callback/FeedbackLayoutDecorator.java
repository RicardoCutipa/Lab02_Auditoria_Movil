package com.snaptube.ads.feedback.callback;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.snaptube.ads.R$id;
import com.snaptube.ads.R$layout;
import com.snaptube.ads.feedback.callback.FeedbackLayoutDecorator;
import com.snaptube.ads.feedback.newui.AdFeedbackActivity;
import com.snaptube.ads_log_v2.AdForm;
import com.snaptube.base.view.AdxBannerContainer;
import com.snaptube.ktx.view.ViewKt;
import com.wandoujia.base.utils.RxBus;
import net.pubnative.mediation.adapter.model.SnaptubeNativeAdModel;
import net.pubnative.mediation.request.model.PubnativeAdModel;
import o.cr3;
import o.dd8;
import o.h9;
import o.jk1;
import o.nf1;
import o.q8;
import o.vu2;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes3.dex */
public final class FeedbackLayoutDecorator {
    public static final a a = new a(null);

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public static final void d(PubnativeAdModel pubnativeAdModel, View view) {
        AdFeedbackActivity.a aVar = AdFeedbackActivity.c;
        Context context = view.getContext();
        cr3.e(context, "it.context");
        aVar.b(context, pubnativeAdModel);
        h9.d(pubnativeAdModel);
    }

    public final void b(Context context, ViewGroup viewGroup, String str, PubnativeAdModel pubnativeAdModel) {
        boolean z;
        View findViewById;
        ViewGroup.LayoutParams layoutParams;
        if (pubnativeAdModel instanceof SnaptubeNativeAdModel) {
            z = q8.d(context);
        } else {
            z = false;
            if (pubnativeAdModel != null && pubnativeAdModel.showFeedbackClose(context)) {
                z = true;
            }
        }
        boolean e = q8.e(context, str);
        if (z && e) {
            AdForm adForm = null;
            View inflate = View.inflate(context, R$layout.ad_label_and_v2_remove_btn, null);
            if (pubnativeAdModel != null) {
                adForm = pubnativeAdModel.getAdForm();
            }
            if (adForm == AdForm.MREC && (findViewById = inflate.findViewById(R$id.ad_text_label)) != null && (layoutParams = findViewById.getLayoutParams()) != null) {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                layoutParams2.topMargin = jk1.b(context, 4);
                layoutParams2.leftMargin = jk1.b(context, 8);
            }
            cr3.e(inflate, "closeView");
            f(context, viewGroup, inflate, str, pubnativeAdModel, true);
        }
    }

    public final void c(View view, String str, final PubnativeAdModel pubnativeAdModel) {
        cr3.f(view, "removeBtn");
        view.setVisibility(0);
        view.setOnClickListener(new View.OnClickListener() { // from class: o.zf2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                FeedbackLayoutDecorator.d(PubnativeAdModel.this, view2);
            }
        });
    }

    public final void e(ViewGroup viewGroup) {
        View view;
        if (viewGroup != null) {
            view = viewGroup.findViewWithTag("remove_btn_view_tag");
        } else {
            view = null;
        }
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view);
            }
        }
    }

    public final void f(final Context context, final ViewGroup viewGroup, View view, final String str, final PubnativeAdModel pubnativeAdModel, final boolean z) {
        AdxBannerContainer prepareAdxContainer;
        ViewGroup view2;
        View findViewById = view.findViewById(R$id.btn_remove_ad);
        if (findViewById != null) {
            ViewKt.o(findViewById, 800L, new vu2() { // from class: com.snaptube.ads.feedback.callback.FeedbackLayoutDecorator$setAdxRemoveListener$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // o.vu2
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((View) obj);
                    return dd8.a;
                }

                public final void invoke(@NotNull View view3) {
                    ViewGroup viewGroup2;
                    cr3.f(view3, "it");
                    if (z && context != null && (viewGroup2 = viewGroup) != null) {
                        AdFeedbackActivity.a aVar = AdFeedbackActivity.c;
                        Context context2 = viewGroup2.getContext();
                        cr3.e(context2, "viewGroup.context");
                        aVar.b(context2, pubnativeAdModel);
                        h9.d(pubnativeAdModel);
                        return;
                    }
                    RxBus.d().i(new RxBus.d(1052, str, pubnativeAdModel));
                }
            });
        }
        if (pubnativeAdModel != null && (prepareAdxContainer = pubnativeAdModel.prepareAdxContainer(viewGroup)) != null && (view2 = prepareAdxContainer.getView()) != null) {
            if (view2.indexOfChild(view) != -1) {
                view2 = null;
            }
            if (view2 != null) {
                view2.addView(view, new FrameLayout.LayoutParams(-1, -2));
                view2.bringToFront();
                view2.invalidate();
            }
        }
    }
}
