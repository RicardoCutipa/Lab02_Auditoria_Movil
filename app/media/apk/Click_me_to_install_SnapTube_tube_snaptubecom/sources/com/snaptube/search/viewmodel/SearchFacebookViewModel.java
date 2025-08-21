package com.snaptube.search.viewmodel;

import android.content.Intent;
import android.net.Uri;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.premium.R;
import com.snaptube.search.api.facebook.FacebookRequester;
import com.snaptube.search.api.facebook.pojo.FacebookUser;
import com.snaptube.search.api.facebook.pojo.FacebookVideo;
import com.snaptube.search.api.facebook.pojo.Post;
import com.snaptube.search.api.facebook.pojo.a;
import com.snaptube.search.viewmodel.SearchFacebookViewModel;
import com.vungle.ads.internal.protos.Sdk;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.CardAnnotation;
import com.wandoujia.em.common.protomodel.ListPageResponse;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.b;
import o.b16;
import o.cr3;
import o.gt8;
import o.hb9;
import o.i14;
import o.nf1;
import o.pu2;
import o.tu2;
import o.vu2;
import o.yp3;
import org.jetbrains.annotations.NotNull;
import rx.c;
/* loaded from: classes4.dex */
public final class SearchFacebookViewModel extends gt8 {
    public static final a b = new a(null);
    public final i14 a = b.b(new tu2() { // from class: com.snaptube.search.viewmodel.SearchFacebookViewModel$facebookRequester$2
        @Override // o.tu2
        @NotNull
        public final FacebookRequester invoke() {
            return new FacebookRequester();
        }
    });

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public static final ListPageResponse W(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (ListPageResponse) vu2Var.invoke(obj);
    }

    public final Card C(FacebookUser facebookUser) {
        if (facebookUser == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new CardAnnotation.Builder().annotationId(Integer.valueOf((int) Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE)).stringValue(facebookUser.getTitle()).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20008).stringValue(facebookUser.getSubTitle()).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20026).stringValue(facebookUser.getThumbnail()).build());
        Intent intent = new Intent("android.intent.action.VIEW");
        String actionUrl = facebookUser.getActionUrl();
        if (actionUrl != null) {
            intent.setData(Uri.parse(actionUrl).buildUpon().build());
        }
        intent.putExtra(IntentUtil.POS, "search_facebook");
        return new Card.Builder().cardId(2049).annotation(arrayList).action(yp3.a(intent)).build();
    }

    public final Card N(FacebookVideo facebookVideo) {
        if (facebookVideo == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new CardAnnotation.Builder().annotationId(20002).stringValue(facebookVideo.getThumbnail()).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(Integer.valueOf((int) Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE)).stringValue(facebookVideo.getTitle()).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20003).stringValue(facebookVideo.getAuthor()).build());
        CardAnnotation.Builder annotationId = new CardAnnotation.Builder().annotationId(20008);
        String relativeString = facebookVideo.getRelativeString();
        if (relativeString == null) {
            relativeString = facebookVideo.getDurationString();
        }
        arrayList.add(annotationId.stringValue(relativeString).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20018).stringValue(facebookVideo.getDownloadUrl()).build());
        if (hb9.p(GlobalConfig.getAppContext())) {
            Intent intent = new Intent("snaptube.intent.action.DOWNLOAD");
            String downloadUrl = facebookVideo.getDownloadUrl();
            if (downloadUrl != null) {
                intent.setData(Uri.parse("https://www.snaptubeapp.com/watch?").buildUpon().appendQueryParameter("url", downloadUrl).build());
            }
            intent.putExtra(IntentUtil.POS, "search_facebook");
            arrayList.add(new CardAnnotation.Builder().annotationId(Integer.valueOf((int) Sdk.SDKError.Reason.AD_PUBLISHER_MISMATCH_VALUE)).action(yp3.a(intent)).build());
        }
        Intent intent2 = new Intent("android.intent.action.VIEW");
        String actionUrl = facebookVideo.getActionUrl();
        if (actionUrl != null) {
            intent2.setData(Uri.parse(actionUrl).buildUpon().build());
        }
        intent2.putExtra(IntentUtil.POS, "search_facebook");
        return new Card.Builder().cardId(2051).annotation(arrayList).action(yp3.a(intent2)).build();
    }

    public final FacebookRequester S() {
        return (FacebookRequester) this.a.getValue();
    }

    public final int T(String str) {
        if (cr3.a(str, "1")) {
            return 1;
        }
        return 2;
    }

    public final c V(String str, String str2) {
        boolean z;
        FacebookRequester S = S();
        if (str2 == null) {
            z = true;
        } else {
            z = false;
        }
        c f = S.f(str, str2, z);
        final vu2 vu2Var = new vu2() { // from class: com.snaptube.search.viewmodel.SearchFacebookViewModel$requestSearch$1
            {
                super(1);
            }

            @Override // o.vu2
            public final ListPageResponse invoke(a aVar) {
                ArrayList arrayList = new ArrayList();
                List<a.c> d = aVar.d();
                if (d != null) {
                    SearchFacebookViewModel searchFacebookViewModel = SearchFacebookViewModel.this;
                    for (a.c cVar : d) {
                        Card t = searchFacebookViewModel.t(cVar);
                        if (t != null) {
                            arrayList.add(t);
                        }
                    }
                }
                ListPageResponse.Builder clear = new ListPageResponse.Builder().card(arrayList).clear(Boolean.TRUE);
                HashMap hashMap = new HashMap();
                hashMap.put("has_next_page", aVar.e());
                return clear.recommendExtra(hashMap).nextOffset(aVar.c()).build();
            }
        };
        c S2 = f.S(new pu2() { // from class: o.bx6
            @Override // o.pu2
            public final Object call(Object obj) {
                ListPageResponse W;
                W = SearchFacebookViewModel.W(vu2.this, obj);
                return W;
            }
        });
        cr3.e(S2, "fun requestSearch(\n    k…r)\n        .build()\n    }");
        return S2;
    }

    public final Card t(a.c cVar) {
        cr3.f(cVar, "entity");
        int type = cVar.getType();
        if (type != 1) {
            if (type != 2) {
                if (type != 3) {
                    return null;
                }
                return N((FacebookVideo) cVar);
            }
            return y((Post) cVar);
        }
        return C((FacebookUser) cVar);
    }

    public final Card y(Post post) {
        if (post == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new CardAnnotation.Builder().annotationId(20002).stringValue(post.getThumbnail()).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(Integer.valueOf((int) Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE)).stringValue(post.getTitle()).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20003).stringValue(post.getAuthor()).build());
        CardAnnotation.Builder annotationId = new CardAnnotation.Builder().annotationId(20008);
        String likeCount = post.getLikeCount();
        if (likeCount == null) {
            likeCount = MBridgeConstans.ENDCARD_URL_TYPE_PL;
        }
        String quantityString = GlobalConfig.getAppContext().getResources().getQuantityString(R.plurals.like, T(post.getLikeCount()));
        arrayList.add(annotationId.stringValue(likeCount + " " + quantityString).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20018).stringValue(post.getDownloadUrl()).build());
        if (hb9.p(GlobalConfig.getAppContext())) {
            Intent intent = new Intent("snaptube.intent.action.DOWNLOAD");
            String downloadUrl = post.getDownloadUrl();
            if (downloadUrl != null) {
                intent.setData(Uri.parse("https://www.snaptubeapp.com/watch?").buildUpon().appendQueryParameter("url", downloadUrl).build());
            }
            intent.putExtra(IntentUtil.POS, "search_facebook");
            arrayList.add(new CardAnnotation.Builder().annotationId(Integer.valueOf((int) Sdk.SDKError.Reason.AD_PUBLISHER_MISMATCH_VALUE)).action(yp3.a(intent)).build());
        }
        Intent intent2 = new Intent("android.intent.action.VIEW");
        String actionUrl = post.getActionUrl();
        if (actionUrl != null) {
            intent2.setData(Uri.parse(actionUrl).buildUpon().build());
        }
        intent2.putExtra(IntentUtil.POS, "search_facebook");
        b16 b16Var = new b16();
        b16Var.b(post.getImageList());
        return new Card.Builder().cardId(2050).annotation(arrayList).action(yp3.a(intent2)).setCardData(b16Var).build();
    }
}
