package o;

import com.mobiuspace.youtube.ump.proto.FormatId;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/* loaded from: classes3.dex */
public class vn4 implements Comparable {
    public final int a;
    public final int b;
    public FormatId c;
    public final int d;
    public final long e;
    public final long f;
    public final int g;
    public final long h;
    public List i;

    public vn4(int i, int i2, FormatId formatId, int i3, long j, long j2, int i4, long j3) {
        this.a = i;
        this.b = i2;
        this.c = formatId;
        this.d = i3;
        this.e = j;
        this.f = j2;
        this.g = i4;
        this.h = j3;
    }

    public void a(ByteBuffer byteBuffer) {
        if (this.i == null) {
            this.i = new ArrayList();
        }
        this.i.add(byteBuffer);
    }

    @Override // java.lang.Comparable
    /* renamed from: b */
    public int compareTo(vn4 vn4Var) {
        return Long.compare(this.f, vn4Var.f);
    }

    public List c() {
        List list = this.i;
        if (list == null) {
            return Collections.emptyList();
        }
        return list;
    }

    public long d() {
        int i = 0;
        for (ByteBuffer byteBuffer : c()) {
            i += byteBuffer.capacity();
        }
        return i;
    }
}
