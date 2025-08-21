package o;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import java.nio.ByteBuffer;
import java.util.Arrays;
/* loaded from: classes2.dex */
public final class h52 implements gs4 {
    @Override // o.gs4
    public Metadata a(is4 is4Var) {
        ByteBuffer byteBuffer = (ByteBuffer) ju.e(is4Var.c);
        return new Metadata(b(new em5(byteBuffer.array(), byteBuffer.limit())));
    }

    public EventMessage b(em5 em5Var) {
        return new EventMessage((String) ju.e(em5Var.t()), (String) ju.e(em5Var.t()), em5Var.B(), em5Var.B(), Arrays.copyOfRange(em5Var.a, em5Var.c(), em5Var.d()));
    }
}
