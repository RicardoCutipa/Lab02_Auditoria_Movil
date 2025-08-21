package androidx.emoji2.text;

import android.graphics.Typeface;
import android.util.SparseArray;
import java.nio.ByteBuffer;
import o.e26;
import o.h68;
import o.ks4;
import o.ls4;
/* loaded from: classes.dex */
public final class h {
    public final ks4 a;
    public final char[] b;
    public final a c = new a(1024);
    public final Typeface d;

    /* loaded from: classes.dex */
    public static class a {
        public final SparseArray a;
        public EmojiMetadata b;

        public a() {
            this(1);
        }

        public a a(int i) {
            SparseArray sparseArray = this.a;
            if (sparseArray == null) {
                return null;
            }
            return (a) sparseArray.get(i);
        }

        public final EmojiMetadata b() {
            return this.b;
        }

        public void c(EmojiMetadata emojiMetadata, int i, int i2) {
            a a = a(emojiMetadata.b(i));
            if (a == null) {
                a = new a();
                this.a.put(emojiMetadata.b(i), a);
            }
            if (i2 > i) {
                a.c(emojiMetadata, i + 1, i2);
            } else {
                a.b = emojiMetadata;
            }
        }

        public a(int i) {
            this.a = new SparseArray(i);
        }
    }

    public h(Typeface typeface, ks4 ks4Var) {
        this.d = typeface;
        this.a = ks4Var;
        this.b = new char[ks4Var.k() * 2];
        a(ks4Var);
    }

    public static h b(Typeface typeface, ByteBuffer byteBuffer) {
        try {
            h68.a("EmojiCompat.MetadataRepo.create");
            return new h(typeface, ls4.b(byteBuffer));
        } finally {
            h68.b();
        }
    }

    public final void a(ks4 ks4Var) {
        int k = ks4Var.k();
        for (int i = 0; i < k; i++) {
            EmojiMetadata emojiMetadata = new EmojiMetadata(this, i);
            emojiMetadata.f();
            h(emojiMetadata);
        }
    }

    public char[] c() {
        return this.b;
    }

    public ks4 d() {
        return this.a;
    }

    public int e() {
        return this.a.l();
    }

    public a f() {
        return this.c;
    }

    public Typeface g() {
        return this.d;
    }

    public void h(EmojiMetadata emojiMetadata) {
        boolean z;
        e26.h(emojiMetadata, "emoji metadata cannot be null");
        if (emojiMetadata.c() > 0) {
            z = true;
        } else {
            z = false;
        }
        e26.b(z, "invalid metadata codepoint length");
        this.c.c(emojiMetadata, 0, emojiMetadata.c() - 1);
    }
}
