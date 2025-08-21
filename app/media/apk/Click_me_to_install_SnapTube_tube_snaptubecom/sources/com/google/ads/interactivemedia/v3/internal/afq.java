package com.google.ads.interactivemedia.v3.internal;

import java.nio.ByteBuffer;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
/* loaded from: classes2.dex */
public final class afq {
    private final afo a;

    public afq(afo afoVar, SecureRandom secureRandom) {
        this.a = afoVar;
    }

    public final byte[] a(String str) throws afr {
        try {
            byte[] a = this.a.a(str, false);
            if (a.length == 32) {
                byte[] bArr = new byte[16];
                ByteBuffer.wrap(a, 4, 16).get(bArr);
                for (int i = 0; i < 16; i++) {
                    bArr[i] = (byte) (bArr[i] ^ 68);
                }
                return bArr;
            }
            throw new afr(this);
        } catch (IllegalArgumentException e) {
            throw new afr(this, e);
        }
    }

    public final byte[] a(byte[] bArr, String str) throws afr {
        if (bArr.length == 16) {
            try {
                byte[] a = this.a.a(str, false);
                if (a.length > 16) {
                    ByteBuffer allocate = ByteBuffer.allocate(a.length);
                    allocate.put(a);
                    allocate.flip();
                    byte[] bArr2 = new byte[16];
                    byte[] bArr3 = new byte[a.length - 16];
                    allocate.get(bArr2);
                    allocate.get(bArr3);
                    SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
                    Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
                    cipher.init(2, secretKeySpec, new IvParameterSpec(bArr2));
                    return cipher.doFinal(bArr3);
                }
                throw new afr(this);
            } catch (IllegalArgumentException e) {
                throw new afr(this, e);
            } catch (InvalidAlgorithmParameterException e2) {
                throw new afr(this, e2);
            } catch (InvalidKeyException e3) {
                throw new afr(this, e3);
            } catch (NoSuchAlgorithmException e4) {
                throw new afr(this, e4);
            } catch (BadPaddingException e5) {
                throw new afr(this, e5);
            } catch (IllegalBlockSizeException e6) {
                throw new afr(this, e6);
            } catch (NoSuchPaddingException e7) {
                throw new afr(this, e7);
            }
        }
        throw new afr(this);
    }
}
