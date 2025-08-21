package com.google.ads.interactivemedia.v3.internal;

import android.content.Context;
import android.util.DisplayMetrics;
import com.mbridge.msdk.foundation.tools.SameMD5;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.UUID;
/* loaded from: classes2.dex */
public abstract class afi {
    protected DisplayMetrics a;
    protected afo b;
    private afp c;

    public afi(Context context, afo afoVar, afp afpVar) {
        this.b = afoVar;
        this.c = afpVar;
        try {
            this.a = context.getResources().getDisplayMetrics();
        } catch (UnsupportedOperationException unused) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            this.a = displayMetrics;
            displayMetrics.density = 1.0f;
        }
    }

    private byte[] b() throws IOException {
        return this.c.b();
    }

    public String a(Context context) {
        return a(context, null, false);
    }

    public abstract void b(Context context);

    public abstract void c(Context context);

    private String a(Context context, String str, boolean z) {
        byte[] b;
        try {
            synchronized (this) {
                try {
                    a();
                    if (z) {
                        c(context);
                    } else {
                        b(context);
                    }
                    b = b();
                } finally {
                }
            }
            if (b.length == 0) {
                return Integer.toString(5);
            }
            return a(b, str);
        } catch (UnsupportedEncodingException unused) {
            return Integer.toString(7);
        } catch (IOException unused2) {
            return Integer.toString(3);
        } catch (NoSuchAlgorithmException unused3) {
            return Integer.toString(7);
        }
    }

    public void a(int i, long j) throws IOException {
        this.c.a(i, j);
    }

    public void a(int i, String str) throws IOException {
        this.c.a(i, str);
    }

    private void a() {
        this.c.a();
    }

    public String a(byte[] bArr, String str) throws NoSuchAlgorithmException, UnsupportedEncodingException, IOException {
        byte[] array;
        if (bArr.length > 239) {
            a();
            a(20, 1L);
            bArr = b();
        }
        if (bArr.length < 239) {
            byte[] bArr2 = new byte[239 - bArr.length];
            new SecureRandom().nextBytes(bArr2);
            array = ByteBuffer.allocate(240).put((byte) bArr.length).put(bArr).put(bArr2).array();
        } else {
            array = ByteBuffer.allocate(240).put((byte) bArr.length).put(bArr).array();
        }
        MessageDigest messageDigest = MessageDigest.getInstance(SameMD5.TAG);
        messageDigest.update(array);
        byte[] array2 = ByteBuffer.allocate(256).put(messageDigest.digest()).put(array).array();
        byte[] bArr3 = new byte[256];
        for (aev aevVar : new aeu().cN) {
            aevVar.a(array2, bArr3);
        }
        if (str != null && str.length() > 0) {
            a(str, bArr3);
        }
        return this.b.a(bArr3, true);
    }

    public static void a(String str, byte[] bArr) throws UnsupportedEncodingException {
        if (str.length() > 32) {
            str = str.substring(0, 32);
        }
        new ahb(str.getBytes("UTF-8")).a(bArr);
    }

    public String a(String str) {
        if (str == null || !str.matches("^[a-fA-F0-9]{8}-([a-fA-F0-9]{4}-){3}[a-fA-F0-9]{12}$")) {
            return str;
        }
        UUID fromString = UUID.fromString(str);
        byte[] bArr = new byte[16];
        ByteBuffer wrap = ByteBuffer.wrap(bArr);
        wrap.putLong(fromString.getMostSignificantBits());
        wrap.putLong(fromString.getLeastSignificantBits());
        return this.b.a(bArr, true);
    }
}
