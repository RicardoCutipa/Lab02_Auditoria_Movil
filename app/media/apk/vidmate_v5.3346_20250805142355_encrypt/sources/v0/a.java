package v0;

import android.util.SparseArray;
import java.util.EnumMap;
import l0.d;
/* compiled from: PriorityMapping.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static SparseArray<d> f4533a = new SparseArray<>();

    /* renamed from: b  reason: collision with root package name */
    public static EnumMap<d, Integer> f4534b;

    static {
        EnumMap<d, Integer> enumMap = new EnumMap<>(d.class);
        f4534b = enumMap;
        enumMap.put((EnumMap<d, Integer>) d.DEFAULT, (d) 0);
        f4534b.put((EnumMap<d, Integer>) d.VERY_LOW, (d) 1);
        f4534b.put((EnumMap<d, Integer>) d.HIGHEST, (d) 2);
        for (d dVar : f4534b.keySet()) {
            f4533a.append(f4534b.get(dVar).intValue(), dVar);
        }
    }

    public static int a(d dVar) {
        Integer num = f4534b.get(dVar);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException("PriorityMapping is missing known Priority value " + dVar);
    }

    public static d b(int i6) {
        d dVar = f4533a.get(i6);
        if (dVar != null) {
            return dVar;
        }
        throw new IllegalArgumentException("Unknown Priority for value " + i6);
    }
}
