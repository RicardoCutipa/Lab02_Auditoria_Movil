package com.mbridge.msdk.foundation.same.net.a;

import java.io.ByteArrayOutputStream;
import java.nio.channels.WritableByteChannel;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import org.chromium.net.UrlRequest;
/* loaded from: classes3.dex */
public final class c extends UrlRequest.Callback {
    BlockingQueue<b> a;
    ByteArrayOutputStream b = null;
    com.mbridge.msdk.foundation.same.net.f.b c = null;
    WritableByteChannel d = null;
    AtomicBoolean e = new AtomicBoolean(false);

    public c(BlockingQueue<b> blockingQueue) {
        this.a = blockingQueue;
    }
}
