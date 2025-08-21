package o;

import java.util.List;
import okhttp3.internal.http2.ErrorCode;
/* loaded from: classes5.dex */
public interface ia6 {
    public static final a a = a.a;
    public static final ia6 b = new a.C0529a();

    /* loaded from: classes5.dex */
    public static final class a {
        public static final /* synthetic */ a a = new a();

        /* renamed from: o.ia6$a$a  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C0529a implements ia6 {
            @Override // o.ia6
            public boolean a(int i, ud0 ud0Var, int i2, boolean z) {
                cr3.f(ud0Var, "source");
                ud0Var.skip(i2);
                return true;
            }

            @Override // o.ia6
            public void b(int i, ErrorCode errorCode) {
                cr3.f(errorCode, "errorCode");
            }

            @Override // o.ia6
            public boolean onHeaders(int i, List list, boolean z) {
                cr3.f(list, "responseHeaders");
                return true;
            }

            @Override // o.ia6
            public boolean onRequest(int i, List list) {
                cr3.f(list, "requestHeaders");
                return true;
            }
        }
    }

    boolean a(int i, ud0 ud0Var, int i2, boolean z);

    void b(int i, ErrorCode errorCode);

    boolean onHeaders(int i, List list, boolean z);

    boolean onRequest(int i, List list);
}
