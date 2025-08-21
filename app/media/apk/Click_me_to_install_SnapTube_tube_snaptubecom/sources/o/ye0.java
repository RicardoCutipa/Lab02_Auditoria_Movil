package o;

import androidx.fragment.app.FragmentTransaction;
import java.io.InputStream;
import java.io.OutputStream;
/* loaded from: classes5.dex */
public abstract class ye0 {
    public static final long a(InputStream inputStream, OutputStream outputStream, int i) {
        cr3.f(inputStream, "<this>");
        cr3.f(outputStream, "out");
        byte[] bArr = new byte[i];
        int read = inputStream.read(bArr);
        long j = 0;
        while (read >= 0) {
            outputStream.write(bArr, 0, read);
            j += read;
            read = inputStream.read(bArr);
        }
        return j;
    }

    public static /* synthetic */ long b(InputStream inputStream, OutputStream outputStream, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = FragmentTransaction.TRANSIT_EXIT_MASK;
        }
        return a(inputStream, outputStream, i);
    }
}
