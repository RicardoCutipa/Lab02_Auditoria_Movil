package q5;

import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;
/* compiled from: BufferedSource.java */
/* loaded from: classes.dex */
public interface f extends w, ReadableByteChannel {
    long C();

    boolean D(g gVar);

    String E(Charset charset);

    d b();

    g k(long j6);

    String l();

    boolean n();

    byte readByte();

    int readInt();

    short readShort();

    String s(long j6);

    void skip(long j6);

    void y(long j6);
}
