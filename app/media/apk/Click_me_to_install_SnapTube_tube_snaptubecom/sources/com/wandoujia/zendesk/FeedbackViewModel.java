package com.wandoujia.zendesk;

import androidx.lifecycle.LiveData;
import com.vungle.ads.internal.protos.Sdk;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.ListPageResponse;
import com.wandoujia.feedback.model.Attachment;
import com.wandoujia.feedback.model.Comment;
import com.wandoujia.feedback.model.CustomField;
import com.wandoujia.feedback.model.FeedbackCreateUpdateRequest;
import com.wandoujia.feedback.model.FeedbackGetCommentResponse;
import com.wandoujia.feedback.model.FeedbackSearchResponse;
import com.wandoujia.feedback.model.Thumbnail;
import com.wandoujia.feedback.model.Ticket;
import com.wandoujia.zendesk.FeedbackViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import o.bp4;
import o.cr3;
import o.cz4;
import o.dd8;
import o.eb8;
import o.ei0;
import o.gt8;
import o.it8;
import o.ld2;
import o.md9;
import o.mf2;
import o.nf1;
import o.nn1;
import o.pu2;
import o.uu0;
import o.v33;
import o.vu0;
import o.vu2;
import o.wq7;
import o.zd0;
import rx.c;
/* loaded from: classes4.dex */
public final class FeedbackViewModel extends gt8 {
    public static final a e = new a(null);
    public final cz4 a;
    public final LiveData b;
    public final cz4 c;
    public final LiveData d;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public FeedbackViewModel() {
        cz4 cz4Var = new cz4();
        this.a = cz4Var;
        this.b = cz4Var;
        cz4 cz4Var2 = new cz4();
        this.c = cz4Var2;
        this.d = cz4Var2;
    }

    public static final Boolean o0(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (Boolean) vu2Var.invoke(obj);
    }

    public static final ListPageResponse p0(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (ListPageResponse) vu2Var.invoke(obj);
    }

    public static final Boolean r0(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (Boolean) vu2Var.invoke(obj);
    }

    public static final ListPageResponse s0(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (ListPageResponse) vu2Var.invoke(obj);
    }

    public final void A0(List list) {
        cr3.f(list, "cards");
        zd0.d(it8.a(this), nn1.b(), null, new FeedbackViewModel$updateUnReadCount$1(list, null), 2, null);
    }

    public final void T(ld2 ld2Var) {
        cr3.f(ld2Var, "fakeReply");
        this.a.m(vu0.m(V(ld2Var.b(), ld2Var.d(), ld2Var.a(), ld2Var.e()), ei0.x().w(4003).i(20063, k0(ld2Var.b())).z(new v33(ld2Var.d(), ld2Var.a(), null, ld2Var.c(), ld2Var.e(), 4, null)).k()));
    }

    public final Card V(Comment comment, long j, long j2, long j3) {
        ei0 j0 = j0(comment);
        ArrayList arrayList = new ArrayList();
        List<Attachment> uploadDetail = comment.getUploadDetail();
        if (uploadDetail != null) {
            for (Attachment attachment : uploadDetail) {
                String h0 = h0(attachment);
                if (h0 != null) {
                    arrayList.add(new bp4(h0, m0(attachment)));
                }
            }
        }
        dd8 dd8Var = dd8.a;
        Card k = j0.z(new v33(j, j2, arrayList, null, j3, 8, null)).k();
        cr3.e(k, "historyDetailCardBuilder… )\n      )\n      .build()");
        return k;
    }

    public final Card W(Comment comment, long j, long j2, long j3) {
        ei0 j0 = j0(comment);
        ArrayList arrayList = new ArrayList();
        List<Attachment> attachments = comment.getAttachments();
        if (attachments != null) {
            for (Attachment attachment : attachments) {
                String h0 = h0(attachment);
                if (h0 != null) {
                    arrayList.add(new bp4(h0, m0(attachment)));
                }
            }
        }
        dd8 dd8Var = dd8.a;
        Card k = j0.z(new v33(j, j2, arrayList, null, j3, 8, null)).k();
        cr3.e(k, "historyDetailCardBuilder… )\n      )\n      .build()");
        return k;
    }

    public final Card X(FeedbackSearchResponse.Result result) {
        long j;
        ei0 f = ei0.x().w(4000).f(17, result.getId());
        Long authorID = result.getAuthorID();
        long j2 = 0;
        if (authorID != null) {
            j = authorID.longValue();
        } else {
            j = 0;
        }
        ei0 f2 = f.f(20122, j);
        Long updatedAt = result.getUpdatedAt();
        if (updatedAt != null) {
            j2 = updatedAt.longValue();
        }
        ei0 f3 = f2.f(11, j2);
        String description = result.getDescription();
        if (description == null) {
            description = "";
        }
        Card k = f3.g(Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE, description).f(18, result.getZid()).i(20108, l0(result)).g(20138, d0(result)).k();
        cr3.e(k, "newBuilder()\n      .card…, email())\n      .build()");
        return k;
    }

    public final CustomField Z() {
        return new CustomField(33117810693268L, "false");
    }

    public final void b0() {
        this.a.m(null);
    }

    public final String d0(FeedbackSearchResponse.Result result) {
        Object obj;
        Object value;
        List<CustomField> customFields = result.getCustomFields();
        String str = null;
        if (customFields == null) {
            return null;
        }
        Iterator<T> it2 = customFields.iterator();
        while (true) {
            if (it2.hasNext()) {
                obj = it2.next();
                CustomField customField = (CustomField) obj;
                if (customField != null && customField.getId() == 33183040341140L) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        CustomField customField2 = (CustomField) obj;
        if (customField2 == null || (value = customField2.getValue()) == null) {
            return null;
        }
        if (value instanceof String) {
            str = value;
        }
        return str;
    }

    public final void e0() {
        FeedbackUnReadHelper.a.c();
    }

    public final LiveData f0() {
        return this.b;
    }

    public final LiveData g0() {
        return this.d;
    }

    public final String h0(Attachment attachment) {
        Thumbnail thumbnail;
        String contentUrl;
        if (m0(attachment)) {
            return attachment.getContentUrl();
        }
        List<Thumbnail> thumbnails = attachment.getThumbnails();
        if (thumbnails == null || (thumbnail = (Thumbnail) CollectionsKt___CollectionsKt.b0(thumbnails, 0)) == null || (contentUrl = thumbnail.getContentUrl()) == null) {
            return attachment.getContentUrl();
        }
        return contentUrl;
    }

    public final cz4 i0() {
        return FeedbackUnReadHelper.a.f();
    }

    public final ei0 j0(Comment comment) {
        long j;
        ei0 i = ei0.x().w(4002).i(20063, k0(comment));
        Long createdAt = comment.getCreatedAt();
        if (createdAt != null) {
            j = createdAt.longValue();
        } else {
            j = 0;
        }
        ei0 f = i.f(11, j);
        String body = comment.getBody();
        if (body == null) {
            body = "";
        }
        ei0 g = f.g(Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE, body);
        cr3.e(g, "newBuilder().cardId(Card…TATION_TITLE, body ?: \"\")");
        return g;
    }

    public final boolean k0(Comment comment) {
        return !cr3.a(comment.getRole(), "agent");
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x003a, code lost:
        if (r1 != null) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean l0(com.wandoujia.feedback.model.FeedbackSearchResponse.Result r8) {
        /*
            r7 = this;
            java.util.List r8 = r8.getCustomFields()
            if (r8 == 0) goto L3d
            java.util.Iterator r8 = r8.iterator()
        La:
            boolean r0 = r8.hasNext()
            r1 = 0
            if (r0 == 0) goto L28
            java.lang.Object r0 = r8.next()
            r2 = r0
            com.wandoujia.feedback.model.CustomField r2 = (com.wandoujia.feedback.model.CustomField) r2
            if (r2 == 0) goto La
            long r2 = r2.getId()
            r4 = 33117810693268(0x1e1ed7579494, double:1.63623725290176E-310)
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 != 0) goto La
            goto L29
        L28:
            r0 = r1
        L29:
            com.wandoujia.feedback.model.CustomField r0 = (com.wandoujia.feedback.model.CustomField) r0
            if (r0 == 0) goto L3d
            java.lang.Object r8 = r0.getValue()
            if (r8 == 0) goto L3d
            boolean r0 = r8 instanceof java.lang.String
            if (r0 == 0) goto L38
            r1 = r8
        L38:
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto L3d
            goto L3f
        L3d:
            java.lang.String r1 = ""
        L3f:
            java.lang.String r8 = "true"
            boolean r8 = o.cr3.a(r1, r8)
            r8 = r8 ^ 1
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wandoujia.zendesk.FeedbackViewModel.l0(com.wandoujia.feedback.model.FeedbackSearchResponse$Result):boolean");
    }

    public final boolean m0(Attachment attachment) {
        String contentType = attachment.getContentType();
        if (contentType == null || !wq7.M(contentType, "video/", false, 2, null)) {
            return false;
        }
        return true;
    }

    public final c n0(final long j, final long j2, final String str, final long j3, String str2) {
        if (j <= 0) {
            c A = c.A();
            cr3.e(A, "empty()");
            return A;
        }
        c<FeedbackGetCommentResponse> e2 = md9.a.c().e("SNAPTUBE", j);
        final FeedbackViewModel$loadHistoryDetail$1 feedbackViewModel$loadHistoryDetail$1 = new vu2() { // from class: com.wandoujia.zendesk.FeedbackViewModel$loadHistoryDetail$1
            @Override // o.vu2
            public final Boolean invoke(FeedbackGetCommentResponse feedbackGetCommentResponse) {
                List<Comment> comments = feedbackGetCommentResponse != null ? feedbackGetCommentResponse.getComments() : null;
                return Boolean.valueOf(!(comments == null || comments.isEmpty()));
            }
        };
        c C = e2.C(new pu2() { // from class: o.pg2
            @Override // o.pu2
            public final Object call(Object obj) {
                Boolean o0;
                o0 = FeedbackViewModel.o0(vu2.this, obj);
                return o0;
            }
        });
        final vu2 vu2Var = new vu2() { // from class: com.wandoujia.zendesk.FeedbackViewModel$loadHistoryDetail$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            public final ListPageResponse invoke(FeedbackGetCommentResponse feedbackGetCommentResponse) {
                ListPageResponse v0;
                FeedbackViewModel feedbackViewModel = FeedbackViewModel.this;
                cr3.e(feedbackGetCommentResponse, "it");
                v0 = feedbackViewModel.v0(feedbackGetCommentResponse, j, j2, str, j3);
                return v0;
            }
        };
        c p = C.S(new pu2() { // from class: o.qg2
            @Override // o.pu2
            public final Object call(Object obj) {
                ListPageResponse p0;
                p0 = FeedbackViewModel.p0(vu2.this, obj);
                return p0;
            }
        }).p(ListPageResponse.EMPTY);
        cr3.e(p, "fun loadHistoryDetail(ti…stPageResponse.EMPTY)\n  }");
        return p;
    }

    public final c q0(String str) {
        String g = eb8.g(GlobalConfig.getAppContext());
        mf2 c = md9.a.c();
        cr3.e(g, "udid");
        c<FeedbackSearchResponse> d = c.d("SNAPTUBE", g, g);
        final FeedbackViewModel$loadHistoryList$1 feedbackViewModel$loadHistoryList$1 = new vu2() { // from class: com.wandoujia.zendesk.FeedbackViewModel$loadHistoryList$1
            @Override // o.vu2
            public final Boolean invoke(FeedbackSearchResponse feedbackSearchResponse) {
                boolean z;
                Long count;
                if (((feedbackSearchResponse == null || (count = feedbackSearchResponse.getCount()) == null) ? 0L : count.longValue()) > 0) {
                    List<FeedbackSearchResponse.Result> results = feedbackSearchResponse != null ? feedbackSearchResponse.getResults() : null;
                    if (results != null && !results.isEmpty()) {
                        z = true;
                        return Boolean.valueOf(z);
                    }
                }
                z = false;
                return Boolean.valueOf(z);
            }
        };
        c C = d.C(new pu2() { // from class: o.ng2
            @Override // o.pu2
            public final Object call(Object obj) {
                Boolean r0;
                r0 = FeedbackViewModel.r0(vu2.this, obj);
                return r0;
            }
        });
        final vu2 vu2Var = new vu2() { // from class: com.wandoujia.zendesk.FeedbackViewModel$loadHistoryList$2
            {
                super(1);
            }

            @Override // o.vu2
            public final ListPageResponse invoke(FeedbackSearchResponse feedbackSearchResponse) {
                ListPageResponse w0;
                FeedbackViewModel feedbackViewModel = FeedbackViewModel.this;
                cr3.e(feedbackSearchResponse, "it");
                w0 = feedbackViewModel.w0(feedbackSearchResponse);
                return w0;
            }
        };
        c p = C.S(new pu2() { // from class: o.og2
            @Override // o.pu2
            public final Object call(Object obj) {
                ListPageResponse s0;
                s0 = FeedbackViewModel.s0(vu2.this, obj);
                return s0;
            }
        }).p(ListPageResponse.EMPTY);
        cr3.e(p, "fun loadHistoryList(next…stPageResponse.EMPTY)\n  }");
        return p;
    }

    public final void t0(int i) {
        this.c.m(Integer.valueOf(i));
    }

    public final void u0() {
        FeedbackUnReadHelper feedbackUnReadHelper = FeedbackUnReadHelper.a;
        Integer num = (Integer) feedbackUnReadHelper.f().f();
        if (num != null) {
            feedbackUnReadHelper.f().m(Integer.valueOf(num.intValue() - 1));
        }
    }

    public final ListPageResponse v0(FeedbackGetCommentResponse feedbackGetCommentResponse, long j, long j2, String str, long j3) {
        List<Comment> comments = feedbackGetCommentResponse.getComments();
        if (comments != null && !comments.isEmpty()) {
            ListPageResponse.Builder builder = new ListPageResponse.Builder();
            ArrayList arrayList = new ArrayList();
            int i = 0;
            for (Object obj : feedbackGetCommentResponse.getComments()) {
                int i2 = i + 1;
                if (i < 0) {
                    vu0.s();
                }
                Comment comment = (Comment) obj;
                if (comment != null) {
                    arrayList.add(W(comment, j, j2, j3));
                    if (i == feedbackGetCommentResponse.getComments().size() - 1) {
                        arrayList.add(ei0.x().w(4003).i(20063, k0(comment)).z(new v33(j, j2, null, str, j3, 4, null)).k());
                        i = i2;
                    }
                }
                i = i2;
            }
            ListPageResponse build = builder.card(arrayList).build();
            cr3.e(build, "{\n      ListPageResponse…\n        }).build()\n    }");
            return build;
        }
        ListPageResponse listPageResponse = ListPageResponse.EMPTY;
        cr3.e(listPageResponse, "{\n      ListPageResponse.EMPTY\n    }");
        return listPageResponse;
    }

    public final ListPageResponse w0(FeedbackSearchResponse feedbackSearchResponse) {
        List<FeedbackSearchResponse.Result> results = feedbackSearchResponse.getResults();
        if (results != null && !results.isEmpty()) {
            ListPageResponse.Builder builder = new ListPageResponse.Builder();
            ArrayList arrayList = new ArrayList();
            for (FeedbackSearchResponse.Result result : feedbackSearchResponse.getResults()) {
                if (result != null) {
                    arrayList.add(X(result));
                }
            }
            arrayList.add(ei0.x().w(4001).k());
            ListPageResponse build = builder.card(arrayList).build();
            cr3.e(build, "{\n      ListPageResponse…\n        }).build()\n    }");
            return build;
        }
        ListPageResponse listPageResponse = ListPageResponse.EMPTY;
        cr3.e(listPageResponse, "{\n      ListPageResponse.EMPTY\n    }");
        return listPageResponse;
    }

    public final void x0(List list) {
        cr3.f(list, "cards");
        zd0.d(it8.a(this), nn1.b(), null, new FeedbackViewModel$updateAuthorId$1(list, null), 2, null);
    }

    public final void y0() {
        GlobalConfig.updateFeedbackTime();
    }

    public final c z0(long j, long j2) {
        if (j <= 0) {
            c A = c.A();
            cr3.e(A, "empty()");
            return A;
        }
        return md9.a.c().a("SNAPTUBE", j, new FeedbackCreateUpdateRequest(new Ticket(new Comment(Long.valueOf(j2), null, null, null, null, null, null, 126, null), uu0.d(Z()), null, null, null, 28, null)));
    }
}
