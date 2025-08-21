package o;

import com.snaptube.extractor.pluginlib.models.Format;
/* loaded from: classes3.dex */
public class e72 implements ie3 {
    public final Format a;
    public final Format[] b;
    public final boolean c;

    public e72(Format format) {
        this(format, (Format[]) null);
    }

    @Override // java.lang.Comparable
    /* renamed from: a */
    public int compareTo(ie3 ie3Var) {
        if (z()) {
            return -1;
        }
        if (ie3Var.z()) {
            return 1;
        }
        return this.a.getOrder() - ((e72) ie3Var).c().getOrder();
    }

    public Format[] b() {
        return this.b;
    }

    public Format c() {
        return this.a;
    }

    @Override // o.ie3
    public boolean e(ie3 ie3Var) {
        if ((ie3Var instanceof e72) && ((e72) ie3Var).a == this.a) {
            return true;
        }
        return false;
    }

    @Override // o.ie3
    public String getAlias() {
        return this.a.getAlias().replaceAll("([0-9]+)P", "$1p");
    }

    @Override // o.ie3
    public int getQualityId() {
        return this.a.getQuality();
    }

    @Override // o.ie3
    public boolean z() {
        return this.c;
    }

    public e72(Format format, Format[] formatArr) {
        this.a = format;
        this.b = formatArr;
        this.c = false;
    }

    public e72(Format format, boolean z) {
        this.a = format;
        this.b = null;
        this.c = z;
    }
}
