package o;

import android.os.Bundle;
import java.util.List;
import java.util.Map;
/* loaded from: classes2.dex */
public interface lg {

    /* loaded from: classes2.dex */
    public interface a {
    }

    /* loaded from: classes2.dex */
    public interface b {
        void a(int i, Bundle bundle);
    }

    /* loaded from: classes2.dex */
    public static class c {
        public String a;
        public String b;
        public Object c;
        public String d;
        public long e;
        public String f;
        public Bundle g;
        public String h;
        public Bundle i;
        public long j;
        public String k;
        public Bundle l;
        public long m;
        public boolean n;

        /* renamed from: o  reason: collision with root package name */
        public long f600o;
    }

    void a(String str, String str2, Bundle bundle);

    void b(c cVar);

    void c(String str, String str2, Object obj);

    void clearConditionalUserProperty(String str, String str2, Bundle bundle);

    Map d(boolean z);

    a e(String str, b bVar);

    int f(String str);

    List g(String str, String str2);
}
