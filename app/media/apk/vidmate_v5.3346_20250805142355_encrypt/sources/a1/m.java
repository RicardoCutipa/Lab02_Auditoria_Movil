package a1;

import java.util.ArrayList;
/* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
/* loaded from: classes.dex */
public final class m {

    /* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final ArrayList f67a;

        /* renamed from: b  reason: collision with root package name */
        public final Object f68b;

        public a(Object obj) {
            n.g(obj);
            this.f68b = obj;
            this.f67a = new ArrayList();
        }

        public final void a(Object obj, String str) {
            ArrayList arrayList = this.f67a;
            String valueOf = String.valueOf(obj);
            StringBuilder sb = new StringBuilder(valueOf.length() + str.length() + 1);
            sb.append(str);
            sb.append("=");
            sb.append(valueOf);
            arrayList.add(sb.toString());
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder(100);
            sb.append(this.f68b.getClass().getSimpleName());
            sb.append('{');
            int size = this.f67a.size();
            for (int i6 = 0; i6 < size; i6++) {
                sb.append((String) this.f67a.get(i6));
                if (i6 < size - 1) {
                    sb.append(", ");
                }
            }
            sb.append('}');
            return sb.toString();
        }
    }

    public static boolean a(Object obj, Object obj2) {
        if (obj != obj2) {
            if (obj == null || !obj.equals(obj2)) {
                return false;
            }
            return true;
        }
        return true;
    }
}
