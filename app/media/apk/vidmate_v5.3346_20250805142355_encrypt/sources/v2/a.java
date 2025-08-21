package v2;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.List;
import y4.f;
/* compiled from: HighSample.kt */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final List<c> f4545a;

    /* JADX WARN: Multi-variable type inference failed */
    public a(List<? extends c> list) {
        f.f(list, "sampleList");
        this.f4545a = list;
    }

    public final q4.d<Boolean, w2.a> a(String str, ArrayList<String> arrayList) {
        Boolean bool;
        w2.a aVar;
        boolean z5;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        w2.a aVar2 = null;
        q4.d<Boolean, w2.a> dVar = null;
        for (c cVar : this.f4545a) {
            dVar = cVar.a(str, arrayList);
            if (dVar != null) {
                aVar = dVar.f4123b;
            } else {
                aVar = null;
            }
            if (aVar != null) {
                z5 = true;
                continue;
            } else {
                z5 = false;
                continue;
            }
            if (z5) {
                break;
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("hsample(), actionCode: ");
        sb.append(str);
        sb.append(", sample result: first - ");
        if (dVar != null) {
            bool = dVar.f4122a;
        } else {
            bool = null;
        }
        sb.append(bool);
        sb.append(", second - ");
        if (dVar != null) {
            aVar2 = dVar.f4123b;
        }
        sb.append(aVar2);
        sb.append(", use time: ");
        sb.append(SystemClock.elapsedRealtime() - elapsedRealtime);
        sb.append("ms");
        f.f(sb.toString(), "msg");
        return dVar;
    }
}
