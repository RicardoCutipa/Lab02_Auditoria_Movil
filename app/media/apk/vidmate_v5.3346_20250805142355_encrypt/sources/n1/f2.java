package n1;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.logging.Logger;
import n1.e2;
import n1.f2;
import n1.s2;
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
/* loaded from: classes.dex */
public abstract class f2<MessageType extends f2<MessageType, BuilderType>, BuilderType extends e2<MessageType, BuilderType>> implements n4 {
    public int zza = 0;

    public static void i(Iterable iterable, q3 q3Var) {
        Charset charset = l3.f2928a;
        iterable.getClass();
        if (iterable instanceof z3) {
            List<?> d2 = ((z3) iterable).d();
            z3 z3Var = (z3) q3Var;
            int size = q3Var.size();
            for (Object obj : d2) {
                if (obj == null) {
                    StringBuilder sb = new StringBuilder(37);
                    sb.append("Element at index ");
                    sb.append(z3Var.size() - size);
                    sb.append(" is null.");
                    String sb2 = sb.toString();
                    int size2 = z3Var.size();
                    while (true) {
                        size2--;
                        if (size2 < size) {
                            break;
                        }
                        z3Var.remove(size2);
                    }
                    throw new NullPointerException(sb2);
                } else if (obj instanceof o2) {
                    z3Var.f((o2) obj);
                } else {
                    z3Var.add((String) obj);
                }
            }
        } else if (iterable instanceof y4) {
            q3Var.addAll((Collection) iterable);
        } else {
            if ((q3Var instanceof ArrayList) && (iterable instanceof Collection)) {
                ((ArrayList) q3Var).ensureCapacity(((Collection) iterable).size() + q3Var.size());
            }
            int size3 = q3Var.size();
            for (Object obj2 : iterable) {
                if (obj2 == null) {
                    StringBuilder sb3 = new StringBuilder(37);
                    sb3.append("Element at index ");
                    sb3.append(q3Var.size() - size3);
                    sb3.append(" is null.");
                    String sb4 = sb3.toString();
                    int size4 = q3Var.size();
                    while (true) {
                        size4--;
                        if (size4 < size3) {
                            break;
                        }
                        q3Var.remove(size4);
                    }
                    throw new NullPointerException(sb4);
                }
                q3Var.add(obj2);
            }
        }
    }

    @Override // n1.n4
    public final r2 f() {
        try {
            i3 i3Var = (i3) this;
            int d2 = i3Var.d();
            r2 r2Var = o2.f2978b;
            byte[] bArr = new byte[d2];
            Logger logger = s2.f3056b;
            s2.a aVar = new s2.a(bArr, d2);
            i3Var.h(aVar);
            if (aVar.w() == 0) {
                return new r2(bArr);
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e) {
            String name = getClass().getName();
            StringBuilder sb = new StringBuilder(name.length() + 62 + 10);
            sb.append("Serializing ");
            sb.append(name);
            sb.append(" to a ");
            sb.append("ByteString");
            sb.append(" threw an IOException (should never happen).");
            throw new RuntimeException(sb.toString(), e);
        }
    }

    public final byte[] j() {
        try {
            i3 i3Var = (i3) this;
            int d2 = i3Var.d();
            byte[] bArr = new byte[d2];
            Logger logger = s2.f3056b;
            s2.a aVar = new s2.a(bArr, d2);
            i3Var.h(aVar);
            if (aVar.w() == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e) {
            String name = getClass().getName();
            StringBuilder sb = new StringBuilder(name.length() + 62 + 10);
            sb.append("Serializing ");
            sb.append(name);
            sb.append(" to a ");
            sb.append("byte array");
            sb.append(" threw an IOException (should never happen).");
            throw new RuntimeException(sb.toString(), e);
        }
    }

    public int k() {
        throw new UnsupportedOperationException();
    }

    public void l(int i6) {
        throw new UnsupportedOperationException();
    }
}
