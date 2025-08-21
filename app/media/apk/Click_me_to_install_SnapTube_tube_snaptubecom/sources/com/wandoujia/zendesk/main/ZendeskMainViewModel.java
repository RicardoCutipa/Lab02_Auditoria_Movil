package com.wandoujia.zendesk.main;

import androidx.lifecycle.LiveData;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.feedback.model.Comment;
import com.wandoujia.feedback.model.FeedbackCreateUpdateRequest;
import com.wandoujia.feedback.model.Ticket;
import com.wandoujia.feedback.model.UploadData;
import com.wandoujia.feedback.model.UploadResult;
import com.wandoujia.zendesk.main.ChoiceFileAdapter;
import com.wandoujia.zendesk.main.ZendeskMainViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.coroutines.Continuation;
import o.cr3;
import o.cz4;
import o.dd8;
import o.di2;
import o.gg2;
import o.gt8;
import o.ld2;
import o.md9;
import o.nf1;
import o.nn1;
import o.pu6;
import o.tu2;
import o.vu2;
import o.w3;
import o.xd0;
import o.xz0;
import o.yh;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class ZendeskMainViewModel extends gt8 {
    public static final a f = new a(null);
    public final cz4 a;
    public final LiveData b;
    public String c;
    public final LinkedHashMap d;
    public ld2 e;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static abstract class b {

        /* loaded from: classes4.dex */
        public static final class a extends b {
            public final String a;

            public a() {
                this(null, 1, null);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof a) && cr3.a(this.a, ((a) obj).a);
            }

            public int hashCode() {
                String str = this.a;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            public String toString() {
                String str = this.a;
                return "COMPLETE(message=" + str + ")";
            }

            public a(String str) {
                super(null);
                this.a = str;
            }

            public /* synthetic */ a(String str, int i, nf1 nf1Var) {
                this((i & 1) != 0 ? null : str);
            }
        }

        /* renamed from: com.wandoujia.zendesk.main.ZendeskMainViewModel$b$b  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C0488b extends b {
            public final String a;

            public C0488b(String str) {
                super(null);
                this.a = str;
            }

            public final String a() {
                return this.a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C0488b) && cr3.a(this.a, ((C0488b) obj).a);
            }

            public int hashCode() {
                String str = this.a;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            public String toString() {
                String str = this.a;
                return "FAIL(message=" + str + ")";
            }
        }

        /* loaded from: classes4.dex */
        public static final class c extends b {
            public final String a;

            public c() {
                this(null, 1, null);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof c) && cr3.a(this.a, ((c) obj).a);
            }

            public int hashCode() {
                String str = this.a;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            public String toString() {
                String str = this.a;
                return "INIT(message=" + str + ")";
            }

            public c(String str) {
                super(null);
                this.a = str;
            }

            public /* synthetic */ c(String str, int i, nf1 nf1Var) {
                this((i & 1) != 0 ? null : str);
            }
        }

        /* loaded from: classes4.dex */
        public static final class d extends b {
            public final String a;

            public d() {
                this(null, 1, null);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof d) && cr3.a(this.a, ((d) obj).a);
            }

            public int hashCode() {
                String str = this.a;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            public String toString() {
                String str = this.a;
                return "START(message=" + str + ")";
            }

            public d(String str) {
                super(null);
                this.a = str;
            }

            public /* synthetic */ d(String str, int i, nf1 nf1Var) {
                this((i & 1) != 0 ? null : str);
            }
        }

        public b() {
        }

        public /* synthetic */ b(nf1 nf1Var) {
            this();
        }
    }

    public ZendeskMainViewModel() {
        cz4 cz4Var = new cz4(new b.c(null, 1, null));
        this.a = cz4Var;
        this.b = cz4Var;
        this.c = "";
        this.d = new LinkedHashMap();
    }

    public static /* synthetic */ FeedbackCreateUpdateRequest X(ZendeskMainViewModel zendeskMainViewModel, String str, String str2, Long l, int i, Object obj) {
        if ((i & 4) != 0) {
            l = 0L;
        }
        return zendeskMainViewModel.W(str, str2, l);
    }

    public static final void g0(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void h0(ZendeskMainViewModel zendeskMainViewModel, Throwable th) {
        cr3.f(zendeskMainViewModel, "this$0");
        String message = th.getMessage();
        ProductionEnv.d("ZendeskMainViewModel", "onUploadFeedback fail" + message);
        zendeskMainViewModel.a.m(new b.C0488b(th.getMessage()));
    }

    public static final void j0(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void k0(xz0 xz0Var, vu2 vu2Var, Throwable th) {
        cr3.f(xz0Var, "$compositeSubscription");
        cr3.f(vu2Var, "$onError");
        xz0Var.unsubscribe();
        cr3.e(th, "it");
        vu2Var.invoke(th);
    }

    public static final void m0(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public final FeedbackCreateUpdateRequest W(String str, String str2, Long l) {
        UploadData upload;
        FeedbackCreateUpdateRequest feedbackCreateUpdateRequest = new FeedbackCreateUpdateRequest(null, 1, null);
        Ticket ticket = new Ticket(null, null, null, null, null, 31, null);
        Comment comment = new Comment(l, str, null, null, null, null, null, 124, null);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : this.d.entrySet()) {
            UploadResult uploadResult = (UploadResult) entry.getValue();
            if (uploadResult != null && (upload = uploadResult.getUpload()) != null) {
                if (upload.getToken() != null) {
                    arrayList.add(upload.getToken());
                }
                if (upload.getAttachment() != null) {
                    arrayList2.add(upload.getAttachment());
                }
            }
        }
        comment.setUploads(arrayList);
        comment.setUploadDetail(arrayList2);
        ticket.setComment(comment);
        gg2.c(ticket, md9.a.e().b());
        gg2.a(ticket, 33183040341140L, str2);
        gg2.a(ticket, 33117810693268L, "false");
        gg2.b(ticket);
        feedbackCreateUpdateRequest.setTicket(ticket);
        return feedbackCreateUpdateRequest;
    }

    public final boolean Z(List list) {
        if (list != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (!di2.v(((ChoiceFileAdapter.ChoiceFile) it2.next()).getUrl())) {
                    return false;
                }
            }
            return true;
        }
        return true;
    }

    public final ld2 b0() {
        return this.e;
    }

    public final Object d0(List list, Continuation continuation) {
        return xd0.g(nn1.b(), new ZendeskMainViewModel$getUploadFileSize$2(list, null), continuation);
    }

    public final LiveData e0() {
        return this.b;
    }

    public final void f0(String str, String str2) {
        cr3.f(str, "contentDetail");
        ProductionEnv.d("ZendeskMainViewModel", "onUploadFeedback start");
        rx.c x0 = rx.c.O(X(this, str, str2, null, 4, null)).x0(pu6.d());
        final ZendeskMainViewModel$onUploadFeedback$1 zendeskMainViewModel$onUploadFeedback$1 = new ZendeskMainViewModel$onUploadFeedback$1(this);
        x0.s0(new w3() { // from class: o.wd9
            @Override // o.w3
            public final void call(Object obj) {
                ZendeskMainViewModel.g0(vu2.this, obj);
            }
        }, new w3() { // from class: o.xd9
            @Override // o.w3
            public final void call(Object obj) {
                ZendeskMainViewModel.h0(ZendeskMainViewModel.this, (Throwable) obj);
            }
        });
    }

    public final void i0(List list, final tu2 tu2Var, final vu2 vu2Var) {
        if (list != null && !list.isEmpty()) {
            ProductionEnv.d("ZendeskMainViewModel", "uploadFile start");
            final long currentTimeMillis = System.currentTimeMillis();
            this.d.clear();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                this.d.put((ChoiceFileAdapter.ChoiceFile) it2.next(), null);
            }
            final ArrayList arrayList = new ArrayList(list);
            final xz0 xz0Var = new xz0();
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                final ChoiceFileAdapter.ChoiceFile choiceFile = (ChoiceFileAdapter.ChoiceFile) it3.next();
                String url = choiceFile.getUrl();
                String D = di2.D(url);
                if (D == null) {
                    D = String.valueOf(System.currentTimeMillis());
                } else {
                    cr3.e(D, "FileUtil.getFileName(pat…ntTimeMillis().toString()");
                }
                rx.c W = md9.a.d().a(D, this.c, url).W(yh.c());
                final vu2 vu2Var2 = new vu2() { // from class: com.wandoujia.zendesk.main.ZendeskMainViewModel$onUploadFile$2$subscribe$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // o.vu2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((UploadResult) obj);
                        return dd8.a;
                    }

                    public final void invoke(UploadResult uploadResult) {
                        LinkedHashMap linkedHashMap;
                        arrayList.remove(choiceFile);
                        ZendeskMainViewModel zendeskMainViewModel = this;
                        UploadData upload = uploadResult.getUpload();
                        zendeskMainViewModel.c = upload != null ? upload.getToken() : null;
                        linkedHashMap = this.d;
                        linkedHashMap.put(choiceFile, uploadResult);
                        if (arrayList.isEmpty()) {
                            ProductionEnv.d("ZendeskMainViewModel", "uploadFile onComplete duration = " + (System.currentTimeMillis() - currentTimeMillis));
                            xz0Var.unsubscribe();
                            tu2Var.invoke();
                        }
                    }
                };
                xz0Var.a(W.s0(new w3() { // from class: o.zd9
                    @Override // o.w3
                    public final void call(Object obj) {
                        ZendeskMainViewModel.j0(vu2.this, obj);
                    }
                }, new w3() { // from class: o.ae9
                    @Override // o.w3
                    public final void call(Object obj) {
                        ZendeskMainViewModel.k0(xz0.this, vu2Var, (Throwable) obj);
                    }
                }));
            }
            return;
        }
        tu2Var.invoke();
    }

    public final void l0(String str, String str2, long j, long j2, long j3) {
        Comment comment;
        Comment comment2;
        cr3.f(str, "contentDetail");
        ProductionEnv.d("ZendeskMainViewModel", "replyOrAddMoreFeedback start");
        FeedbackCreateUpdateRequest W = W(str, str2, Long.valueOf(j2));
        if (j > 0) {
            Ticket ticket = W.getTicket();
            if (ticket != null) {
                comment = ticket.getComment();
            } else {
                comment = null;
            }
            if (comment != null) {
                Ticket ticket2 = W.getTicket();
                if (ticket2 != null) {
                    comment2 = ticket2.getComment();
                } else {
                    comment2 = null;
                }
                cr3.c(comment2);
                comment2.setCreatedAt(Long.valueOf(System.currentTimeMillis()));
                this.e = new ld2(j, j2, comment2, str2, j3);
            }
        }
        rx.c x0 = rx.c.O(W).x0(pu6.d());
        final ZendeskMainViewModel$replyOrAddMoreFeedback$2 zendeskMainViewModel$replyOrAddMoreFeedback$2 = new ZendeskMainViewModel$replyOrAddMoreFeedback$2(j, this);
        x0.r0(new w3() { // from class: o.yd9
            @Override // o.w3
            public final void call(Object obj) {
                ZendeskMainViewModel.m0(vu2.this, obj);
            }
        });
    }

    public final void n0() {
        this.a.p(new b.c(null, 1, null));
        this.c = "";
        this.d.clear();
    }

    public final void o0(List list, final tu2 tu2Var) {
        cr3.f(tu2Var, "onUploadFileComplete");
        ProductionEnv.d("ZendeskMainViewModel", "sendFeedback start");
        this.a.m(new b.d(null, 1, null));
        i0(list, new tu2() { // from class: com.wandoujia.zendesk.main.ZendeskMainViewModel$uploadFile$1
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m377invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m377invoke() {
                tu2.this.invoke();
            }
        }, new vu2() { // from class: com.wandoujia.zendesk.main.ZendeskMainViewModel$uploadFile$2
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return dd8.a;
            }

            public final void invoke(@NotNull Throwable th) {
                cz4 cz4Var;
                cr3.f(th, "it");
                String message = th.getMessage();
                ProductionEnv.d("ZendeskMainViewModel", "uploadFile error" + message);
                cz4Var = ZendeskMainViewModel.this.a;
                cz4Var.m(new ZendeskMainViewModel.b.C0488b(th.getMessage()));
            }
        });
    }
}
