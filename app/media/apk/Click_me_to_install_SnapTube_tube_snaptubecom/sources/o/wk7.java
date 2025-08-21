package o;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.scte35.PrivateCommand;
import com.google.android.exoplayer2.metadata.scte35.SpliceInsertCommand;
import com.google.android.exoplayer2.metadata.scte35.SpliceNullCommand;
import com.google.android.exoplayer2.metadata.scte35.SpliceScheduleCommand;
import com.google.android.exoplayer2.metadata.scte35.TimeSignalCommand;
import java.nio.ByteBuffer;
/* loaded from: classes2.dex */
public final class wk7 implements gs4 {
    public final em5 a = new em5();
    public final dm5 b = new dm5();
    public o38 c;

    @Override // o.gs4
    public Metadata a(is4 is4Var) {
        Metadata.Entry spliceNullCommand;
        ByteBuffer byteBuffer = (ByteBuffer) ju.e(is4Var.c);
        o38 o38Var = this.c;
        if (o38Var == null || is4Var.h != o38Var.e()) {
            o38 o38Var2 = new o38(is4Var.e);
            this.c = o38Var2;
            o38Var2.a(is4Var.e - is4Var.h);
        }
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        this.a.K(array, limit);
        this.b.n(array, limit);
        this.b.q(39);
        long h = (this.b.h(1) << 32) | this.b.h(32);
        this.b.q(20);
        int h2 = this.b.h(12);
        int h3 = this.b.h(8);
        this.a.N(14);
        if (h3 != 0) {
            if (h3 != 255) {
                if (h3 != 4) {
                    if (h3 != 5) {
                        if (h3 != 6) {
                            spliceNullCommand = null;
                        } else {
                            spliceNullCommand = TimeSignalCommand.a(this.a, h, this.c);
                        }
                    } else {
                        spliceNullCommand = SpliceInsertCommand.a(this.a, h, this.c);
                    }
                } else {
                    spliceNullCommand = SpliceScheduleCommand.a(this.a);
                }
            } else {
                spliceNullCommand = PrivateCommand.a(this.a, h2, h);
            }
        } else {
            spliceNullCommand = new SpliceNullCommand();
        }
        if (spliceNullCommand == null) {
            return new Metadata(new Metadata.Entry[0]);
        }
        return new Metadata(spliceNullCommand);
    }
}
