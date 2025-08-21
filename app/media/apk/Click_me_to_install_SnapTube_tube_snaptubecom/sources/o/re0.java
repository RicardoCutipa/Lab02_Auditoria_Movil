package o;

import com.bumptech.glide.load.data.a;
import java.nio.ByteBuffer;
/* loaded from: classes.dex */
public class re0 implements com.bumptech.glide.load.data.a {
    public final ByteBuffer a;

    /* loaded from: classes.dex */
    public static class a implements a.InterfaceC0063a {
        @Override // com.bumptech.glide.load.data.a.InterfaceC0063a
        public Class a() {
            return ByteBuffer.class;
        }

        @Override // com.bumptech.glide.load.data.a.InterfaceC0063a
        /* renamed from: b */
        public com.bumptech.glide.load.data.a build(ByteBuffer byteBuffer) {
            return new re0(byteBuffer);
        }
    }

    public re0(ByteBuffer byteBuffer) {
        this.a = byteBuffer;
    }

    @Override // com.bumptech.glide.load.data.a
    /* renamed from: a */
    public ByteBuffer c() {
        this.a.position(0);
        return this.a;
    }

    @Override // com.bumptech.glide.load.data.a
    public void b() {
    }
}
