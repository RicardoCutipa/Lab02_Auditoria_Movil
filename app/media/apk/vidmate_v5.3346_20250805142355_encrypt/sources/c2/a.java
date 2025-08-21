package c2;

import android.content.Context;
import c2.d;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import s0.h;
/* compiled from: BreakpadController.java */
/* loaded from: classes.dex */
public final class a implements c {

    /* renamed from: d  reason: collision with root package name */
    public static final Charset f376d = Charset.forName("UTF-8");

    /* renamed from: a  reason: collision with root package name */
    public final Context f377a;

    /* renamed from: b  reason: collision with root package name */
    public final b f378b;

    /* renamed from: c  reason: collision with root package name */
    public final h f379c;

    public a(Context context, b bVar, h hVar) {
        this.f377a = context;
        this.f378b = bVar;
        this.f379c = hVar;
    }

    public static File b(File file, String str) {
        File[] listFiles;
        for (File file2 : file.listFiles()) {
            if (file2.getName().endsWith(str)) {
                return file2;
            }
        }
        return null;
    }

    public final d a(String str) {
        File c6 = this.f379c.c(str);
        d.a aVar = new d.a();
        if (c6 != null && c6.exists()) {
            aVar.f386a = b(c6, ".dmp");
            aVar.f387b = b(c6, ".maps");
            aVar.f388c = b(c6, ".device_info");
            aVar.f389d = new File(c6, "session.json");
            aVar.e = new File(c6, "app.json");
            aVar.f390f = new File(c6, "device.json");
            aVar.f391g = new File(c6, "os.json");
        }
        return new d(aVar);
    }

    public final void c(String str, String str2, String str3) {
        File file = new File(this.f379c.c(str), str3);
        BufferedWriter bufferedWriter = null;
        try {
            BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file), f376d));
            try {
                bufferedWriter2.write(str2);
                CommonUtils.closeOrLog(bufferedWriter2, "Failed to close " + file);
            } catch (IOException unused) {
                bufferedWriter = bufferedWriter2;
                CommonUtils.closeOrLog(bufferedWriter, "Failed to close " + file);
            } catch (Throwable th) {
                th = th;
                bufferedWriter = bufferedWriter2;
                CommonUtils.closeOrLog(bufferedWriter, "Failed to close " + file);
                throw th;
            }
        } catch (IOException unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
