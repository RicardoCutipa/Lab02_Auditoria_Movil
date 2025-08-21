package com.snaptube.ads.selfbuild.cookie;

import com.snaptube.util.ProductionEnv;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.net.HttpCookie;
/* loaded from: classes3.dex */
public class SerializableHttpCookie implements Serializable {
    private static final String TAG = "SerializableHttpCookie";
    private static final long serialVersionUID = 6374381323722046732L;
    private transient HttpCookie cookie;
    private Field fieldHttpOnly;
    private Field fieldWhenCreated;

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        HttpCookie httpCookie = new HttpCookie((String) objectInputStream.readObject(), (String) objectInputStream.readObject());
        this.cookie = httpCookie;
        httpCookie.setComment((String) objectInputStream.readObject());
        this.cookie.setCommentURL((String) objectInputStream.readObject());
        this.cookie.setDomain((String) objectInputStream.readObject());
        this.cookie.setMaxAge(objectInputStream.readLong());
        this.cookie.setPath((String) objectInputStream.readObject());
        this.cookie.setPortlist((String) objectInputStream.readObject());
        this.cookie.setVersion(objectInputStream.readInt());
        this.cookie.setSecure(objectInputStream.readBoolean());
        this.cookie.setDiscard(objectInputStream.readBoolean());
        g(objectInputStream.readBoolean());
        h(objectInputStream.readLong());
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeObject(this.cookie.getName());
        objectOutputStream.writeObject(this.cookie.getValue());
        objectOutputStream.writeObject(this.cookie.getComment());
        objectOutputStream.writeObject(this.cookie.getCommentURL());
        objectOutputStream.writeObject(this.cookie.getDomain());
        objectOutputStream.writeLong(this.cookie.getMaxAge());
        objectOutputStream.writeObject(this.cookie.getPath());
        objectOutputStream.writeObject(this.cookie.getPortlist());
        objectOutputStream.writeInt(this.cookie.getVersion());
        objectOutputStream.writeBoolean(this.cookie.getSecure());
        objectOutputStream.writeBoolean(this.cookie.getDiscard());
        objectOutputStream.writeBoolean(b());
        objectOutputStream.writeLong(c());
    }

    public final String a(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b : bArr) {
            int i = b & 255;
            if (i < 16) {
                sb.append('0');
            }
            sb.append(Integer.toHexString(i));
        }
        return sb.toString();
    }

    public final boolean b() {
        try {
            e();
            return ((Boolean) this.fieldHttpOnly.get(this.cookie)).booleanValue();
        } catch (Exception e) {
            ProductionEnv.w(TAG, e);
            return false;
        }
    }

    public final long c() {
        try {
            f();
            return ((Long) this.fieldWhenCreated.get(this.cookie)).longValue();
        } catch (Exception e) {
            ProductionEnv.w(TAG, e);
            return 0L;
        }
    }

    public final byte[] d(String str) {
        int length = str.length();
        byte[] bArr = new byte[length / 2];
        for (int i = 0; i < length; i += 2) {
            bArr[i / 2] = (byte) ((Character.digit(str.charAt(i), 16) << 4) + Character.digit(str.charAt(i + 1), 16));
        }
        return bArr;
    }

    public HttpCookie decode(String str) {
        try {
            return ((SerializableHttpCookie) new ObjectInputStream(new ByteArrayInputStream(d(str))).readObject()).cookie;
        } catch (IOException e) {
            ProductionEnv.errorLog(TAG, "IOException in decodeCookie", e);
            return null;
        } catch (ClassNotFoundException e2) {
            ProductionEnv.errorLog(TAG, "ClassNotFoundException in decodeCookie", e2);
            return null;
        }
    }

    public final void e() {
        Field declaredField = this.cookie.getClass().getDeclaredField("httpOnly");
        this.fieldHttpOnly = declaredField;
        declaredField.setAccessible(true);
    }

    public String encode(HttpCookie httpCookie) {
        this.cookie = httpCookie;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            new ObjectOutputStream(byteArrayOutputStream).writeObject(this);
            return a(byteArrayOutputStream.toByteArray());
        } catch (IOException e) {
            ProductionEnv.errorLog(TAG, "IOException in encodeCookie", e);
            return null;
        }
    }

    public final void f() {
        Field declaredField = this.cookie.getClass().getDeclaredField("whenCreated");
        this.fieldWhenCreated = declaredField;
        declaredField.setAccessible(true);
    }

    public final void g(boolean z) {
        try {
            e();
            this.fieldHttpOnly.set(this.cookie, Boolean.valueOf(z));
        } catch (Exception e) {
            ProductionEnv.w(TAG, e);
        }
    }

    public final void h(long j) {
        try {
            f();
            this.fieldWhenCreated.set(this.cookie, Long.valueOf(j));
        } catch (Exception e) {
            ProductionEnv.w(TAG, e);
        }
    }
}
