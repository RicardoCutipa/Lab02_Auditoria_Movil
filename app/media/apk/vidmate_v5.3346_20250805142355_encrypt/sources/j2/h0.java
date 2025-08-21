package j2;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Log;
import com.bytedance.boost_multidex.Constants;
import com.google.firebase.iid.FirebaseInstanceId;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLConnection;
import java.util.ArrayDeque;
import java.util.concurrent.Callable;
import org.json.JSONException;
import org.json.JSONObject;
/* compiled from: com.google.firebase:firebase-iid@@20.1.6 */
/* loaded from: classes.dex */
public final /* synthetic */ class h0 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2027a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f2028b;

    public /* synthetic */ h0(int i6, Object obj) {
        this.f2027a = i6;
        this.f2028b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        FileInputStream fileInputStream;
        u2.d dVar;
        byte[] bArr;
        switch (this.f2027a) {
            case 0:
                String stringExtra = ((Intent) this.f2028b).getStringExtra("CMD");
                if (stringExtra != null) {
                    Log.isLoggable("FirebaseInstanceId", 3);
                    if (!"RST".equals(stringExtra) && !"RST_FULL".equals(stringExtra)) {
                        if ("SYNC".equals(stringExtra)) {
                            r rVar = FirebaseInstanceId.f985j;
                            FirebaseInstanceId firebaseInstanceId = FirebaseInstanceId.getInstance(u1.c.c());
                            r rVar2 = FirebaseInstanceId.f985j;
                            String k6 = firebaseInstanceId.k();
                            synchronized (rVar2) {
                                String concat = String.valueOf(k6).concat("|T|");
                                SharedPreferences.Editor edit = rVar2.f2059a.edit();
                                for (String str : rVar2.f2059a.getAll().keySet()) {
                                    if (str.startsWith(concat)) {
                                        edit.remove(str);
                                    }
                                }
                                edit.commit();
                            }
                            synchronized (firebaseInstanceId) {
                                if (!firebaseInstanceId.f993g) {
                                    firebaseInstanceId.c(0L);
                                }
                            }
                        }
                    } else {
                        r rVar3 = FirebaseInstanceId.f985j;
                        FirebaseInstanceId.getInstance(u1.c.c()).h();
                    }
                }
                return -1;
            case 1:
                r2.j jVar = (r2.j) this.f2028b;
                URLConnection openConnection = jVar.f4283a.openConnection();
                if (openConnection.getContentLength() <= 1048576) {
                    InputStream inputStream = openConnection.getInputStream();
                    try {
                        jVar.f4285c = inputStream;
                        int i6 = m1.c.f2469a;
                        m1.e eVar = new m1.e(inputStream);
                        ArrayDeque arrayDeque = new ArrayDeque(20);
                        int i7 = Constants.BUFFER_SIZE;
                        int i8 = 0;
                        while (true) {
                            if (i8 < 2147483639) {
                                int min = Math.min(i7, 2147483639 - i8);
                                byte[] bArr2 = new byte[min];
                                arrayDeque.add(bArr2);
                                int i9 = 0;
                                while (i9 < min) {
                                    int read = eVar.read(bArr2, i9, min - i9);
                                    if (read == -1) {
                                        bArr = new byte[i8];
                                        int i10 = i8;
                                        while (i10 > 0) {
                                            byte[] bArr3 = (byte[]) arrayDeque.removeFirst();
                                            int min2 = Math.min(i10, bArr3.length);
                                            System.arraycopy(bArr3, 0, bArr, i8 - i10, min2);
                                            i10 -= min2;
                                        }
                                    } else {
                                        i9 += read;
                                        i8 += read;
                                    }
                                }
                                long j6 = i7 << 1;
                                if (j6 > 2147483647L) {
                                    i7 = Integer.MAX_VALUE;
                                } else if (j6 < -2147483648L) {
                                    i7 = Integer.MIN_VALUE;
                                } else {
                                    i7 = (int) j6;
                                }
                            } else if (eVar.read() == -1) {
                                bArr = new byte[2147483639];
                                int i11 = 2147483639;
                                while (i11 > 0) {
                                    byte[] bArr4 = (byte[]) arrayDeque.removeFirst();
                                    int min3 = Math.min(i11, bArr4.length);
                                    System.arraycopy(bArr4, 0, bArr, 2147483639 - i11, min3);
                                    i11 -= min3;
                                }
                            } else {
                                throw new OutOfMemoryError("input is too large to fit in a byte array");
                            }
                        }
                        inputStream.close();
                        Log.isLoggable("FirebaseMessaging", 2);
                        if (bArr.length <= 1048576) {
                            Bitmap decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
                            if (decodeByteArray != null) {
                                Log.isLoggable("FirebaseMessaging", 3);
                                return decodeByteArray;
                            }
                            String valueOf = String.valueOf(jVar.f4283a);
                            StringBuilder sb = new StringBuilder(valueOf.length() + 24);
                            sb.append("Failed to decode image: ");
                            sb.append(valueOf);
                            throw new IOException(sb.toString());
                        }
                        throw new IOException("Image exceeds max size of 1048576");
                    } catch (Throwable th) {
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Throwable th2) {
                                m1.f.f2473a.u(th, th2);
                            }
                        }
                        throw th;
                    }
                }
                throw new IOException("Content-Length exceeds max size of 1048576");
            case 2:
                return ((t2.h) this.f2028b).c();
            default:
                u2.f fVar = (u2.f) this.f2028b;
                synchronized (fVar) {
                    FileInputStream fileInputStream2 = null;
                    dVar = null;
                    try {
                        fileInputStream = fVar.f4524a.openFileInput(fVar.f4525b);
                    } catch (FileNotFoundException | JSONException unused) {
                        fileInputStream = null;
                    } catch (Throwable th3) {
                        th = th3;
                    }
                    try {
                        int available = fileInputStream.available();
                        byte[] bArr5 = new byte[available];
                        fileInputStream.read(bArr5, 0, available);
                        dVar = u2.d.a(new JSONObject(new String(bArr5, "UTF-8")));
                        fileInputStream.close();
                    } catch (FileNotFoundException | JSONException unused2) {
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                        return dVar;
                    } catch (Throwable th4) {
                        th = th4;
                        fileInputStream2 = fileInputStream;
                        if (fileInputStream2 != null) {
                            fileInputStream2.close();
                        }
                        throw th;
                    }
                }
                return dVar;
        }
    }
}
