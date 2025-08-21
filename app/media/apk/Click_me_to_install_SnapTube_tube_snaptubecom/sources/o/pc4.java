package o;

import android.graphics.Rect;
import com.airbnb.lottie.model.layer.Layer;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public class pc4 {
    public Map c;
    public Map d;
    public Map e;
    public List f;
    public ji7 g;
    public gc4 h;
    public List i;
    public Rect j;
    public float k;
    public float l;
    public float m;
    public boolean n;
    public final co5 a = new co5();
    public final HashSet b = new HashSet();

    /* renamed from: o  reason: collision with root package name */
    public int f630o = 0;

    public void a(String str) {
        ib4.c(str);
        this.b.add(str);
    }

    public Rect b() {
        return this.j;
    }

    public ji7 c() {
        return this.g;
    }

    public float d() {
        return (e() / this.m) * 1000.0f;
    }

    public float e() {
        return this.l - this.k;
    }

    public float f() {
        return this.l;
    }

    public Map g() {
        return this.e;
    }

    public float h(float f) {
        return bu4.i(this.k, this.l, f);
    }

    public float i() {
        return this.m;
    }

    public Map j() {
        return this.d;
    }

    public List k() {
        return this.i;
    }

    public ki4 l(String str) {
        int size = this.f.size();
        for (int i = 0; i < size; i++) {
            ki4 ki4Var = (ki4) this.f.get(i);
            if (ki4Var.a(str)) {
                return ki4Var;
            }
        }
        return null;
    }

    public int m() {
        return this.f630o;
    }

    public co5 n() {
        return this.a;
    }

    public List o(String str) {
        return (List) this.c.get(str);
    }

    public float p() {
        return this.k;
    }

    public boolean q() {
        return this.n;
    }

    public void r(int i) {
        this.f630o += i;
    }

    public void s(Rect rect, float f, float f2, float f3, List list, gc4 gc4Var, Map map, Map map2, ji7 ji7Var, Map map3, List list2) {
        this.j = rect;
        this.k = f;
        this.l = f2;
        this.m = f3;
        this.i = list;
        this.h = gc4Var;
        this.c = map;
        this.d = map2;
        this.g = ji7Var;
        this.e = map3;
        this.f = list2;
    }

    public Layer t(long j) {
        return (Layer) this.h.g(j);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("LottieComposition:\n");
        for (Layer layer : this.i) {
            sb.append(layer.y("\t"));
        }
        return sb.toString();
    }

    public void u(boolean z) {
        this.n = z;
    }

    public void v(boolean z) {
        this.a.b(z);
    }
}
