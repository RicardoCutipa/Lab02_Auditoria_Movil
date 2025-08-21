package o;

import android.graphics.Path;
import com.airbnb.lottie.model.content.MergePaths;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
/* loaded from: classes.dex */
public class ar4 implements dn5, rz2 {
    public final String d;
    public final MergePaths f;
    public final Path a = new Path();
    public final Path b = new Path();
    public final Path c = new Path();
    public final List e = new ArrayList();

    /* loaded from: classes.dex */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[MergePaths.MergePathsMode.values().length];
            a = iArr;
            try {
                iArr[MergePaths.MergePathsMode.MERGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[MergePaths.MergePathsMode.ADD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[MergePaths.MergePathsMode.SUBTRACT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[MergePaths.MergePathsMode.INTERSECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[MergePaths.MergePathsMode.EXCLUDE_INTERSECTIONS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public ar4(MergePaths mergePaths) {
        this.d = mergePaths.c();
        this.f = mergePaths;
    }

    public final void a() {
        for (int i = 0; i < this.e.size(); i++) {
            this.c.addPath(((dn5) this.e.get(i)).z());
        }
    }

    @Override // o.p31
    public void b(List list, List list2) {
        for (int i = 0; i < this.e.size(); i++) {
            ((dn5) this.e.get(i)).b(list, list2);
        }
    }

    public final void c(Path.Op op) {
        this.b.reset();
        this.a.reset();
        for (int size = this.e.size() - 1; size >= 1; size--) {
            dn5 dn5Var = (dn5) this.e.get(size);
            if (dn5Var instanceof q31) {
                q31 q31Var = (q31) dn5Var;
                List j = q31Var.j();
                for (int size2 = j.size() - 1; size2 >= 0; size2--) {
                    Path z = ((dn5) j.get(size2)).z();
                    z.transform(q31Var.k());
                    this.b.addPath(z);
                }
            } else {
                this.b.addPath(dn5Var.z());
            }
        }
        dn5 dn5Var2 = (dn5) this.e.get(0);
        if (dn5Var2 instanceof q31) {
            q31 q31Var2 = (q31) dn5Var2;
            List j2 = q31Var2.j();
            for (int i = 0; i < j2.size(); i++) {
                Path z2 = ((dn5) j2.get(i)).z();
                z2.transform(q31Var2.k());
                this.a.addPath(z2);
            }
        } else {
            this.a.set(dn5Var2.z());
        }
        this.c.op(this.a, this.b, op);
    }

    @Override // o.rz2
    public void g(ListIterator listIterator) {
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        while (listIterator.hasPrevious()) {
            p31 p31Var = (p31) listIterator.previous();
            if (p31Var instanceof dn5) {
                this.e.add((dn5) p31Var);
                listIterator.remove();
            }
        }
    }

    @Override // o.dn5
    public Path z() {
        this.c.reset();
        if (this.f.d()) {
            return this.c;
        }
        int i = a.a[this.f.b().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            c(Path.Op.XOR);
                        }
                    } else {
                        c(Path.Op.INTERSECT);
                    }
                } else {
                    c(Path.Op.REVERSE_DIFFERENCE);
                }
            } else {
                c(Path.Op.UNION);
            }
        } else {
            a();
        }
        return this.c;
    }
}
