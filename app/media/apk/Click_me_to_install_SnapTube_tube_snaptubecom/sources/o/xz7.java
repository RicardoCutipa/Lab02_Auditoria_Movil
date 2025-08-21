package o;

import com.airbnb.lottie.model.DocumentData;
import java.util.List;
/* loaded from: classes.dex */
public class xz7 extends py3 {

    /* loaded from: classes.dex */
    public class a extends be4 {
        public final /* synthetic */ qd4 d;
        public final /* synthetic */ be4 e;
        public final /* synthetic */ DocumentData f;

        public a(qd4 qd4Var, be4 be4Var, DocumentData documentData) {
            this.d = qd4Var;
            this.e = be4Var;
            this.f = documentData;
        }

        @Override // o.be4
        /* renamed from: d */
        public DocumentData a(qd4 qd4Var) {
            Object g;
            this.d.h(qd4Var.f(), qd4Var.a(), ((DocumentData) qd4Var.g()).a, ((DocumentData) qd4Var.b()).a, qd4Var.d(), qd4Var.c(), qd4Var.e());
            String str = (String) this.e.a(this.d);
            if (qd4Var.c() == 1.0f) {
                g = qd4Var.b();
            } else {
                g = qd4Var.g();
            }
            DocumentData documentData = (DocumentData) g;
            this.f.a(str, documentData.b, documentData.c, documentData.d, documentData.e, documentData.f, documentData.g, documentData.h, documentData.i, documentData.j, documentData.k);
            return this.f;
        }
    }

    public xz7(List list) {
        super(list);
    }

    @Override // o.u40
    /* renamed from: p */
    public DocumentData i(oy3 oy3Var, float f) {
        Object obj;
        float floatValue;
        DocumentData documentData;
        be4 be4Var = this.e;
        if (be4Var != null) {
            float f2 = oy3Var.g;
            Float f3 = oy3Var.h;
            if (f3 == null) {
                floatValue = Float.MAX_VALUE;
            } else {
                floatValue = f3.floatValue();
            }
            Object obj2 = oy3Var.b;
            DocumentData documentData2 = (DocumentData) obj2;
            Object obj3 = oy3Var.c;
            if (obj3 == null) {
                documentData = (DocumentData) obj2;
            } else {
                documentData = (DocumentData) obj3;
            }
            return (DocumentData) be4Var.b(f2, floatValue, documentData2, documentData, f, d(), f());
        } else if (f == 1.0f && (obj = oy3Var.c) != null) {
            return (DocumentData) obj;
        } else {
            return (DocumentData) oy3Var.b;
        }
    }

    public void q(be4 be4Var) {
        super.n(new a(new qd4(), be4Var, new DocumentData()));
    }
}
