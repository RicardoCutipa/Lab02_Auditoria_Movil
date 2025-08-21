package e5;

import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import x4.p;
/* compiled from: Strings.kt */
/* loaded from: classes.dex */
public final class h extends y4.g implements p<CharSequence, Integer, q4.d<? extends Integer, ? extends Integer>> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ List<String> f1238a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f1239b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(List<String> list, boolean z5) {
        super(2);
        this.f1238a = list;
        this.f1239b = z5;
    }

    @Override // x4.p
    public final q4.d<? extends Integer, ? extends Integer> invoke(CharSequence charSequence, Integer num) {
        Object obj;
        q4.d dVar;
        Object obj2;
        CharSequence charSequence2 = charSequence;
        int intValue = num.intValue();
        y4.f.f(charSequence2, "$this$$receiver");
        List<String> list = this.f1238a;
        boolean z5 = this.f1239b;
        if (!z5 && list.size() == 1) {
            int size = list.size();
            if (size != 0) {
                if (size == 1) {
                    String str = list.get(0);
                    int D = i.D(charSequence2, str, intValue, false, 4);
                    if (D >= 0) {
                        dVar = new q4.d(Integer.valueOf(D), str);
                    }
                    dVar = null;
                } else {
                    throw new IllegalArgumentException("List has more than one element.");
                }
            } else {
                throw new NoSuchElementException("List is empty.");
            }
        } else {
            if (intValue < 0) {
                intValue = 0;
            }
            b5.c cVar = new b5.c(intValue, charSequence2.length());
            if (charSequence2 instanceof String) {
                int i6 = cVar.f334b;
                int i7 = cVar.f335c;
                if ((i7 > 0 && intValue <= i6) || (i7 < 0 && i6 <= intValue)) {
                    while (true) {
                        Iterator<T> it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                obj2 = it.next();
                                String str2 = (String) obj2;
                                if (g.x(str2, 0, (String) charSequence2, intValue, str2.length(), z5)) {
                                    break;
                                }
                            } else {
                                obj2 = null;
                                break;
                            }
                        }
                        String str3 = (String) obj2;
                        if (str3 != null) {
                            dVar = new q4.d(Integer.valueOf(intValue), str3);
                            break;
                        } else if (intValue == i6) {
                            break;
                        } else {
                            intValue += i7;
                        }
                    }
                }
                dVar = null;
            } else {
                int i8 = cVar.f334b;
                int i9 = cVar.f335c;
                if ((i9 > 0 && intValue <= i8) || (i9 < 0 && i8 <= intValue)) {
                    while (true) {
                        Iterator<T> it2 = list.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                obj = it2.next();
                                String str4 = (String) obj;
                                if (i.E(str4, charSequence2, intValue, str4.length(), z5)) {
                                    break;
                                }
                            } else {
                                obj = null;
                                break;
                            }
                        }
                        String str5 = (String) obj;
                        if (str5 != null) {
                            dVar = new q4.d(Integer.valueOf(intValue), str5);
                            break;
                        } else if (intValue == i8) {
                            break;
                        } else {
                            intValue += i9;
                        }
                    }
                }
                dVar = null;
            }
        }
        if (dVar == null) {
            return null;
        }
        return new q4.d<>(dVar.f4122a, Integer.valueOf(((String) dVar.f4123b).length()));
    }
}
