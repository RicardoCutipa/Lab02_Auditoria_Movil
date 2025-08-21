package n2;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import n2.a;
import org.json.JSONException;
import org.json.JSONObject;
import p.i;
/* compiled from: PersistedInstallation.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public final File f3201a;

    /* renamed from: b  reason: collision with root package name */
    public final u1.c f3202b;

    public c(u1.c cVar) {
        cVar.a();
        File filesDir = cVar.f4488a.getFilesDir();
        StringBuilder c6 = c.b.c("PersistedInstallation.");
        c6.append(cVar.d());
        c6.append(".json");
        this.f3201a = new File(filesDir, c6.toString());
        this.f3202b = cVar;
    }

    public final void a(a aVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Fid", aVar.f3186b);
            jSONObject.put("Status", i.b(aVar.f3187c));
            jSONObject.put("AuthToken", aVar.f3188d);
            jSONObject.put("RefreshToken", aVar.e);
            jSONObject.put("TokenCreationEpochInSecs", aVar.f3190g);
            jSONObject.put("ExpiresInSecs", aVar.f3189f);
            jSONObject.put("FisError", aVar.f3191h);
            u1.c cVar = this.f3202b;
            cVar.a();
            File createTempFile = File.createTempFile("PersistedInstallation", "tmp", cVar.f4488a.getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(createTempFile);
            fileOutputStream.write(jSONObject.toString().getBytes("UTF-8"));
            fileOutputStream.close();
            if (!createTempFile.renameTo(this.f3201a)) {
                throw new IOException("unable to rename the tmpfile to PersistedInstallation");
            }
        } catch (IOException | JSONException unused) {
        }
    }

    public final a b() {
        JSONObject jSONObject;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[16384];
        try {
            FileInputStream fileInputStream = new FileInputStream(this.f3201a);
            while (true) {
                int read = fileInputStream.read(bArr, 0, 16384);
                if (read < 0) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, read);
            }
            jSONObject = new JSONObject(byteArrayOutputStream.toString());
            fileInputStream.close();
        } catch (IOException | JSONException unused) {
            jSONObject = new JSONObject();
        }
        String optString = jSONObject.optString("Fid", null);
        int optInt = jSONObject.optInt("Status", 0);
        String optString2 = jSONObject.optString("AuthToken", null);
        String optString3 = jSONObject.optString("RefreshToken", null);
        long optLong = jSONObject.optLong("TokenCreationEpochInSecs", 0L);
        long optLong2 = jSONObject.optLong("ExpiresInSecs", 0L);
        String optString4 = jSONObject.optString("FisError", null);
        int i6 = d.f3203a;
        a.C0041a c0041a = new a.C0041a();
        c0041a.f3196f = 0L;
        c0041a.b(1);
        c0041a.e = 0L;
        c0041a.f3192a = optString;
        c0041a.b(i.c(5)[optInt]);
        c0041a.f3194c = optString2;
        c0041a.f3195d = optString3;
        c0041a.f3196f = Long.valueOf(optLong);
        c0041a.e = Long.valueOf(optLong2);
        c0041a.f3197g = optString4;
        return c0041a.a();
    }
}
