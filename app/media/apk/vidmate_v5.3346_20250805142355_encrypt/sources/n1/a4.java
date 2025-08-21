package n1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
/* loaded from: classes.dex */
public final class a4 extends y3 {

    /* renamed from: c  reason: collision with root package name */
    public static final Class<?> f2714c = Collections.unmodifiableList(Collections.emptyList()).getClass();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // n1.y3
    public final void a(long j6, Object obj, Object obj2) {
        w3 w3Var;
        List list = (List) v5.t(obj2, j6);
        int size = list.size();
        List list2 = (List) v5.t(obj, j6);
        if (list2.isEmpty()) {
            if (list2 instanceof z3) {
                list2 = new w3(size);
            } else if ((list2 instanceof y4) && (list2 instanceof q3)) {
                list2 = ((q3) list2).c(size);
            } else {
                list2 = new ArrayList(size);
            }
            v5.i(j6, obj, list2);
        } else {
            if (f2714c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList = new ArrayList(list2.size() + size);
                arrayList.addAll(list2);
                v5.i(j6, obj, arrayList);
                w3Var = arrayList;
            } else if (list2 instanceof q5) {
                w3 w3Var2 = new w3(list2.size() + size);
                w3Var2.addAll((q5) list2);
                v5.i(j6, obj, w3Var2);
                w3Var = w3Var2;
            } else if ((list2 instanceof y4) && (list2 instanceof q3)) {
                q3 q3Var = (q3) list2;
                if (!q3Var.a()) {
                    list2 = q3Var.c(list2.size() + size);
                    v5.i(j6, obj, list2);
                }
            }
            list2 = w3Var;
        }
        int size2 = list2.size();
        int size3 = list.size();
        if (size2 > 0 && size3 > 0) {
            list2.addAll(list);
        }
        if (size2 > 0) {
            list = list2;
        }
        v5.i(j6, obj, list);
    }

    @Override // n1.y3
    public final void b(Object obj, long j6) {
        Object unmodifiableList;
        List list = (List) v5.t(obj, j6);
        if (list instanceof z3) {
            unmodifiableList = ((z3) list).e();
        } else if (f2714c.isAssignableFrom(list.getClass())) {
            return;
        } else {
            if ((list instanceof y4) && (list instanceof q3)) {
                q3 q3Var = (q3) list;
                if (q3Var.a()) {
                    q3Var.b();
                    return;
                }
                return;
            }
            unmodifiableList = Collections.unmodifiableList(list);
        }
        v5.i(j6, obj, unmodifiableList);
    }
}
