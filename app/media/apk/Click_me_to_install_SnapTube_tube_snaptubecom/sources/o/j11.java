package o;

import android.content.Context;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public class j11 {
    public static final Map c = new HashMap();
    public final Context a;
    public final String b;

    public j11(Context context, String str) {
        this.a = context;
        this.b = str;
    }

    public static synchronized j11 c(Context context, String str) {
        j11 j11Var;
        synchronized (j11.class) {
            try {
                Map map = c;
                if (!map.containsKey(str)) {
                    map.put(str, new j11(context, str));
                }
                j11Var = (j11) map.get(str);
            } catch (Throwable th) {
                throw th;
            }
        }
        return j11Var;
    }

    public synchronized Void a() {
        this.a.deleteFile(this.b);
        return null;
    }

    public String b() {
        return this.b;
    }

    public synchronized com.google.firebase.remoteconfig.internal.a d() {
        FileInputStream fileInputStream;
        Throwable th;
        try {
            fileInputStream = this.a.openFileInput(this.b);
        } catch (FileNotFoundException | JSONException unused) {
            fileInputStream = null;
        } catch (Throwable th2) {
            fileInputStream = null;
            th = th2;
        }
        try {
            int available = fileInputStream.available();
            byte[] bArr = new byte[available];
            fileInputStream.read(bArr, 0, available);
            com.google.firebase.remoteconfig.internal.a b = com.google.firebase.remoteconfig.internal.a.b(new JSONObject(new String(bArr, "UTF-8")));
            fileInputStream.close();
            return b;
        } catch (FileNotFoundException | JSONException unused2) {
            if (fileInputStream != null) {
                fileInputStream.close();
            }
            return null;
        } catch (Throwable th3) {
            th = th3;
            if (fileInputStream != null) {
                fileInputStream.close();
            }
            throw th;
        }
    }

    public synchronized Void e(com.google.firebase.remoteconfig.internal.a aVar) {
        FileOutputStream openFileOutput = this.a.openFileOutput(this.b, 0);
        openFileOutput.write(aVar.toString().getBytes("UTF-8"));
        openFileOutput.close();
        return null;
    }
}
