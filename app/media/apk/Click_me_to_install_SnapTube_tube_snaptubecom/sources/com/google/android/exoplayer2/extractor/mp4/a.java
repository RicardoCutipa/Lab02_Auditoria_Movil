package com.google.android.exoplayer2.extractor.mp4;

import androidx.core.view.ViewCompat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import o.em5;
/* loaded from: classes2.dex */
public abstract class a {
    public final int a;

    /* renamed from: com.google.android.exoplayer2.extractor.mp4.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0212a extends a {
        public final long b;
        public final List c;
        public final List d;

        public C0212a(int i, long j) {
            super(i);
            this.b = j;
            this.c = new ArrayList();
            this.d = new ArrayList();
        }

        public void d(C0212a c0212a) {
            this.d.add(c0212a);
        }

        public void e(b bVar) {
            this.c.add(bVar);
        }

        public C0212a f(int i) {
            int size = this.d.size();
            for (int i2 = 0; i2 < size; i2++) {
                C0212a c0212a = (C0212a) this.d.get(i2);
                if (c0212a.a == i) {
                    return c0212a;
                }
            }
            return null;
        }

        public b g(int i) {
            int size = this.c.size();
            for (int i2 = 0; i2 < size; i2++) {
                b bVar = (b) this.c.get(i2);
                if (bVar.a == i) {
                    return bVar;
                }
            }
            return null;
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.a
        public String toString() {
            return a.a(this.a) + " leaves: " + Arrays.toString(this.c.toArray()) + " containers: " + Arrays.toString(this.d.toArray());
        }
    }

    /* loaded from: classes2.dex */
    public static final class b extends a {
        public final em5 b;

        public b(int i, em5 em5Var) {
            super(i);
            this.b = em5Var;
        }
    }

    public a(int i) {
        this.a = i;
    }

    public static String a(int i) {
        return "" + ((char) ((i >> 24) & 255)) + ((char) ((i >> 16) & 255)) + ((char) ((i >> 8) & 255)) + ((char) (i & 255));
    }

    public static int b(int i) {
        return i & ViewCompat.MEASURED_SIZE_MASK;
    }

    public static int c(int i) {
        return (i >> 24) & 255;
    }

    public String toString() {
        return a(this.a);
    }
}
