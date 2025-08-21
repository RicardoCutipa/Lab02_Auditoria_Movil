package o;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
/* loaded from: classes5.dex */
public interface qo1 {
    public static final a a = a.a;
    public static final qo1 b = new a.C0557a();

    /* loaded from: classes5.dex */
    public static final class a {
        public static final /* synthetic */ a a = new a();

        /* renamed from: o.qo1$a$a  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C0557a implements qo1 {
            @Override // o.qo1
            public List lookup(String str) {
                cr3.f(str, "hostname");
                try {
                    InetAddress[] allByName = InetAddress.getAllByName(str);
                    cr3.e(allByName, "getAllByName(hostname)");
                    return ArraysKt___ArraysKt.T(allByName);
                } catch (NullPointerException e) {
                    UnknownHostException unknownHostException = new UnknownHostException(cr3.o("Broken system behaviour for dns lookup of ", str));
                    unknownHostException.initCause(e);
                    throw unknownHostException;
                }
            }
        }
    }

    List lookup(String str);
}
