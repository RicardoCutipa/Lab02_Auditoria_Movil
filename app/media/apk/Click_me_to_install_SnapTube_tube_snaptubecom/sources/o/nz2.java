package o;

import io.protostuff.ProtobufException;
import io.protostuff.UninitializedMessageException;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.InputStream;
/* loaded from: classes5.dex */
public abstract class nz2 {
    public static int a(DataInput dataInput, Object obj, vu6 vu6Var) {
        byte readByte = dataInput.readByte();
        int i = readByte & 128;
        int i2 = readByte;
        if (i != 0) {
            i2 = fu0.r(dataInput, readByte);
        }
        if (i2 >= 0) {
            if (i2 != 0) {
                if (i2 > 4096 && (dataInput instanceof InputStream)) {
                    fu0 fu0Var = new fu0(new v24((InputStream) dataInput, i2), true);
                    vu6Var.mergeFrom(new mz2(fu0Var), obj);
                    fu0Var.e(0);
                } else {
                    byte[] bArr = new byte[i2];
                    dataInput.readFully(bArr, 0, i2);
                    ie0 ie0Var = new ie0(bArr, 0, i2, true);
                    try {
                        vu6Var.mergeFrom(new lz2(ie0Var), obj);
                        ie0Var.e(0);
                    } catch (ArrayIndexOutOfBoundsException e) {
                        throw ProtobufException.truncatedMessage(e);
                    }
                }
            }
            if (vu6Var.isInitialized(obj)) {
                return i2;
            }
            throw new UninitializedMessageException(obj, vu6Var);
        }
        throw ProtobufException.negativeSize();
    }

    public static int b(DataOutput dataOutput, Object obj, vu6 vu6Var) {
        f34 f34Var = new f34(256);
        z66 z66Var = new z66(f34Var);
        vu6Var.writeTo(new oz2(z66Var), obj);
        u66.l(dataOutput, z66Var.c);
        f34.c(dataOutput, f34Var);
        return z66Var.c;
    }
}
