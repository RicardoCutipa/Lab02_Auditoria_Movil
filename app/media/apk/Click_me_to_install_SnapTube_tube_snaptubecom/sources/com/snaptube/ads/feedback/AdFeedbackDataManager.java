package com.snaptube.ads.feedback;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.snaptube.ads.feedback.AdFeedbackDataManager;
import com.snaptube.ads.feedback.data.AdFbPostKey;
import com.snaptube.ads.feedback.data.AdFeedbackMediaPostData;
import com.snaptube.ads.feedback.data.FeedbackData;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.R$string;
import com.wandoujia.base.config.GlobalConfig;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;
import net.pubnative.mediation.request.model.AdLogDataFromAdModel;
import net.pubnative.mediation.request.model.PubnativeAdModel;
import o.ae;
import o.d03;
import o.dd8;
import o.eb8;
import o.ee5;
import o.el6;
import o.fb1;
import o.fi6;
import o.fp4;
import o.h9;
import o.he5;
import o.hk6;
import o.jy4;
import o.lf2;
import o.nr7;
import o.o8;
import o.pu2;
import o.pu6;
import o.q8;
import o.qa;
import o.se2;
import o.te2;
import o.ue2;
import o.vu2;
import o.w3;
import o.x21;
import o.yh;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava.RxJavaCallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;
import rx.c;
/* loaded from: classes3.dex */
public class AdFeedbackDataManager {
    @Inject
    ae a;
    @Inject
    qa b;
    public Context c;
    public ee5 d;
    public lf2 e;
    public List f;
    public WeakReference g;
    public WeakReference h;

    /* loaded from: classes3.dex */
    public enum FeedbackReason {
        TOO_MANY_ADS(R$string.too_many_ads),
        REPEATED(R$string.repeated),
        SEXUAL_OR_VIOLENT(R$string.sexual_or_violent),
        MISLEADING_OR_SCAM(R$string.misleading_or_scam),
        DISPLAY_ERROR(R$string.display_error),
        SOUND_PROBLEM(R$string.sound_problem);
        
        final int resId;

        FeedbackReason(int i) {
            this.resId = i;
        }
    }

    /* loaded from: classes3.dex */
    public static final class a {
        public static final AdFeedbackDataManager a = new AdFeedbackDataManager();
    }

    /* loaded from: classes3.dex */
    public interface b {
        void s0(AdFeedbackDataManager adFeedbackDataManager);
    }

    public static AdFeedbackDataManager p() {
        return a.a;
    }

    public static /* synthetic */ dd8 u(nr7 nr7Var, Bitmap bitmap) {
        nr7Var.onNext(bitmap);
        nr7Var.onCompleted();
        return dd8.a;
    }

    public static /* synthetic */ void v(Activity activity, final nr7 nr7Var) {
        new o8().a(activity, new Handler(Looper.getMainLooper()), new vu2() { // from class: o.x8
            @Override // o.vu2
            public final Object invoke(Object obj) {
                dd8 u;
                u = AdFeedbackDataManager.u(nr7.this, (Bitmap) obj);
                return u;
            }
        });
    }

    public final void A(final PubnativeAdModel pubnativeAdModel, final String str, List list, final Throwable th) {
        String str2;
        l();
        Map<String, Object> extras = pubnativeAdModel.getExtras();
        HashMap hashMap = new HashMap();
        hashMap.put("placement", pubnativeAdModel.getPlacementId());
        hashMap.put(AdFbPostKey.AD_POS, pubnativeAdModel.getAdPos());
        hashMap.put("udid", eb8.g(GlobalConfig.getAppContext()));
        hashMap.put(AdFbPostKey.AD_PLACEMENT_ID, pubnativeAdModel.getPlacementId());
        hashMap.put(AdFbPostKey.AD_POS_PARENT, AdLogDataFromAdModel.adPosToParent(pubnativeAdModel.getAdPos()));
        hashMap.put(AdFbPostKey.AD_FORM, pubnativeAdModel.getAdForm());
        hashMap.put(AdFbPostKey.AD_TITLE, pubnativeAdModel.getTitle());
        hashMap.put(AdFbPostKey.AD_SUB_TITLE, pubnativeAdModel.getDescription());
        hashMap.put(AdFbPostKey.AD_PROVIDER, pubnativeAdModel.getProvider());
        hashMap.put(AdFbPostKey.AD_CTA, pubnativeAdModel.getCallToAction());
        hashMap.put(AdFbPostKey.AD_IMAGE_URL, pubnativeAdModel.getBannerUrl());
        hashMap.put(AdFbPostKey.AD_VIDEO_URL, pubnativeAdModel.getVideoUrl());
        hashMap.put(AdFbPostKey.AD_ICON_URL, pubnativeAdModel.getIconUrl());
        hashMap.put(AdFbPostKey.AD_PACKAGE_NAME, pubnativeAdModel.getPackageName());
        hashMap.put("adAssetType", pubnativeAdModel.getAdMediaType());
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("Description", str);
        }
        hashMap.putAll(extras);
        if (list != null && list.size() > 0) {
            hashMap.put(AdFbPostKey.ATTACHMENTS, list.toArray());
        }
        final FeedbackData r = r(q());
        if (r != null) {
            hashMap.put(AdFbPostKey.REASONS, new String[]{r.getTitle()});
            hashMap.put("adReasonTranslation", r.getName());
        }
        c<hk6> a2 = n().a(fi6.create(x21.a, d03.h(hashMap)));
        if (list != null && !list.isEmpty()) {
            str2 = ((AdFeedbackMediaPostData) list.get(0)).getUrl();
        } else {
            str2 = null;
        }
        final String str3 = str2;
        a2.x0(pu6.d()).W(yh.c()).s0(new w3() { // from class: o.u8
            @Override // o.w3
            public final void call(Object obj) {
                AdFeedbackDataManager.this.w(pubnativeAdModel, th, r, str, str3, (hk6) obj);
            }
        }, new w3() { // from class: o.v8
            @Override // o.w3
            public final void call(Object obj) {
                AdFeedbackDataManager.this.x(pubnativeAdModel, th, r, str, str3, (Throwable) obj);
            }
        });
    }

    public void B() {
        for (FeedbackData feedbackData : q()) {
            feedbackData.setSelected(false);
            feedbackData.setLast(false);
        }
    }

    public void C(Activity activity) {
        if (q8.a(activity)) {
            this.g = new WeakReference(activity);
        }
    }

    public void D(PubnativeAdModel pubnativeAdModel) {
        this.h = new WeakReference(pubnativeAdModel);
    }

    public void E(final PubnativeAdModel pubnativeAdModel, final String str) {
        G(pubnativeAdModel, str);
        if (this.g != null) {
            j().F(new pu2() { // from class: o.r8
                @Override // o.pu2
                public final Object call(Object obj) {
                    rx.c H;
                    H = AdFeedbackDataManager.this.H((Bitmap) obj);
                    return H;
                }
            }).x0(pu6.d()).W(yh.c()).s0(new w3() { // from class: o.s8
                @Override // o.w3
                public final void call(Object obj) {
                    AdFeedbackDataManager.this.y(pubnativeAdModel, str, (List) obj);
                }
            }, new w3() { // from class: o.t8
                @Override // o.w3
                public final void call(Object obj) {
                    AdFeedbackDataManager.this.z(pubnativeAdModel, str, (Throwable) obj);
                }
            });
        } else {
            A(pubnativeAdModel, str, null, null);
        }
    }

    public final void F(PubnativeAdModel pubnativeAdModel, boolean z, Throwable th, String str, FeedbackData feedbackData, String str2, String str3) {
        String str4;
        if (th != null) {
            str4 = th.toString();
        } else {
            str4 = "";
        }
        String str5 = str4;
        if (z) {
            h9.i(pubnativeAdModel, str5, TextUtils.isEmpty(str5), feedbackData, str2, str3);
        } else {
            h9.h(pubnativeAdModel, str, feedbackData, str2, str3);
        }
    }

    public final void G(PubnativeAdModel pubnativeAdModel, String str) {
        h9.e(pubnativeAdModel, r(q()), str, 0);
    }

    public final c H(Bitmap bitmap) {
        jy4.a aVar = new jy4.a();
        StringBuilder sb = new StringBuilder();
        if (this.g != null && bitmap != null) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.PNG, 1, byteArrayOutputStream);
            aVar.b("files", "screen_shot", fi6.create(fp4.h("image/png"), byteArrayOutputStream.toByteArray()));
            bitmap.recycle();
            sb.append("png");
            return n().b(sb.toString(), aVar.f(jy4.k).e().b());
        }
        return null;
    }

    public final void h(Context context) {
        FeedbackReason[] values;
        for (FeedbackReason feedbackReason : FeedbackReason.values()) {
            String string = context.getString(feedbackReason.resId);
            FeedbackData feedbackData = new FeedbackData();
            feedbackData.setTitle(string);
            feedbackData.setName(feedbackReason.name().toLowerCase(Locale.ENGLISH).replace("_", " "));
            this.f.add(feedbackData);
        }
    }

    public String i(String str) {
        return this.a.b(str, null);
    }

    public final c j() {
        final Activity activity = (Activity) this.g.get();
        if (activity == null) {
            return c.O(null);
        }
        return c.m(new c.a() { // from class: o.w8
            @Override // o.w3
            public final void call(Object obj) {
                AdFeedbackDataManager.v(activity, (nr7) obj);
            }
        }).x0(pu6.d()).W(pu6.d());
    }

    public void k() {
        l();
        m();
    }

    public void l() {
        WeakReference weakReference = this.g;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.g = null;
    }

    public void m() {
        WeakReference weakReference = this.h;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.h = null;
    }

    public final lf2 n() {
        ee5.a h;
        if (this.e == null) {
            if (this.d == null) {
                qa qaVar = this.b;
                if (qaVar != null && qaVar.b()) {
                    h = this.b.a().y();
                } else {
                    h = new ee5.a().h(com.snaptube.base.http.a.a());
                }
                this.d = h.a(new ue2()).a(new se2()).a(new te2()).a(new el6()).j(new he5()).c();
            }
            this.e = (lf2) new Retrofit.Builder().client(this.d).baseUrl(GlobalConfig.getSelfbuildAdUrl("/v1/feedback/")).addCallAdapterFactory(RxJavaCallAdapterFactory.create()).addConverterFactory(GsonConverterFactory.create()).build().create(lf2.class);
        }
        return this.e;
    }

    public PubnativeAdModel o() {
        WeakReference weakReference = this.h;
        if (weakReference == null) {
            return null;
        }
        return (PubnativeAdModel) weakReference.get();
    }

    public List q() {
        if (this.f.isEmpty()) {
            h(this.c);
        }
        return this.f;
    }

    public FeedbackData r(List list) {
        if (list != null && !list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                FeedbackData feedbackData = (FeedbackData) it2.next();
                if (feedbackData.isSelected()) {
                    return feedbackData;
                }
            }
        }
        return null;
    }

    public boolean s() {
        if (r(q()) != null) {
            return true;
        }
        return false;
    }

    public void t(Context context) {
        ((b) fb1.a(context.getApplicationContext())).s0(this);
        this.c = context.getApplicationContext();
    }

    public final /* synthetic */ void w(PubnativeAdModel pubnativeAdModel, Throwable th, FeedbackData feedbackData, String str, String str2, hk6 hk6Var) {
        try {
            String string = hk6Var.string();
            String simpleName = AdFeedbackDataManager.class.getSimpleName();
            ProductionEnv.d(simpleName, "responseBody:" + string);
            F(pubnativeAdModel, true, th, "", feedbackData, str, str2);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public final /* synthetic */ void x(PubnativeAdModel pubnativeAdModel, Throwable th, FeedbackData feedbackData, String str, String str2, Throwable th2) {
        F(pubnativeAdModel, false, th, th2.toString(), feedbackData, str, str2);
    }

    public final /* synthetic */ void y(PubnativeAdModel pubnativeAdModel, String str, List list) {
        A(pubnativeAdModel, str, list, null);
    }

    public final /* synthetic */ void z(PubnativeAdModel pubnativeAdModel, String str, Throwable th) {
        A(pubnativeAdModel, str, null, th);
    }

    public AdFeedbackDataManager() {
        this.f = new ArrayList();
    }
}
