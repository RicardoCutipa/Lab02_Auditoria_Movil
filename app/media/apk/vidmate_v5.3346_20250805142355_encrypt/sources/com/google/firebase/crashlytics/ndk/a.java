package com.google.firebase.crashlytics.ndk;

import android.text.TextUtils;
import c.b;
import c2.c;
import c2.e;
import com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.NativeSessionFileProvider;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import org.json.JSONObject;
import s0.h;
/* compiled from: FirebaseCrashlyticsNdk.java */
/* loaded from: classes.dex */
public final class a implements CrashlyticsNativeComponent {

    /* renamed from: a  reason: collision with root package name */
    public final c f983a;

    public a(c2.a aVar) {
        this.f983a = aVar;
    }

    @Override // com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent
    public final boolean finalizeSession(String str) {
        h hVar = ((c2.a) this.f983a).f379c;
        hVar.getClass();
        h.d(new File((File) hVar.f4346b, str));
        return true;
    }

    @Override // com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent
    public final NativeSessionFileProvider getSessionFileProvider(String str) {
        return new e(((c2.a) this.f983a).a(str));
    }

    @Override // com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent
    public final boolean hasCrashDataForSession(String str) {
        File file;
        c2.a aVar = (c2.a) this.f983a;
        h hVar = aVar.f379c;
        hVar.getClass();
        if (!new File((File) hVar.f4346b, str).exists() || (file = aVar.a(str).f380a) == null || !file.exists()) {
            return false;
        }
        return true;
    }

    @Override // com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent
    public final boolean openSession(String str) {
        String str2;
        c2.a aVar = (c2.a) this.f983a;
        File c6 = aVar.f379c.c(str);
        boolean z5 = false;
        if (c6 != null) {
            try {
                String canonicalPath = c6.getCanonicalPath();
                z5 = ((JniNativeApi) aVar.f378b).a(canonicalPath, aVar.f377a.getAssets());
            } catch (IOException e) {
                Logger.getLogger().e("Error initializing CrashlyticsNdk", e);
            }
        }
        Logger logger = Logger.getLogger();
        StringBuilder c7 = b.c("Crashlytics NDK initialization ");
        if (z5) {
            str2 = "successful";
        } else {
            str2 = "FAILED";
        }
        c7.append(str2);
        logger.i(c7.toString());
        return z5;
    }

    @Override // com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent
    public final void writeBeginSession(String str, String str2, long j6) {
        c2.a aVar = (c2.a) this.f983a;
        aVar.getClass();
        HashMap hashMap = new HashMap();
        hashMap.put("session_id", str);
        hashMap.put("generator", str2);
        hashMap.put("started_at_seconds", Long.valueOf(j6));
        aVar.c(str, new JSONObject(hashMap).toString(), "session.json");
    }

    @Override // com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent
    public final void writeSessionApp(String str, String str2, String str3, String str4, String str5, int i6, String str6) {
        c2.a aVar = (c2.a) this.f983a;
        aVar.getClass();
        if (TextUtils.isEmpty(str6)) {
            str6 = "";
        }
        HashMap hashMap = new HashMap();
        hashMap.put("app_identifier", str2);
        hashMap.put("version_code", str3);
        hashMap.put("version_name", str4);
        hashMap.put("install_uuid", str5);
        hashMap.put("delivery_mechanism", Integer.valueOf(i6));
        hashMap.put("unity_version", str6);
        aVar.c(str, new JSONObject(hashMap).toString(), "app.json");
    }

    @Override // com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent
    public final void writeSessionDevice(String str, int i6, String str2, int i7, long j6, long j7, boolean z5, int i8, String str3, String str4) {
        c2.a aVar = (c2.a) this.f983a;
        aVar.getClass();
        HashMap hashMap = new HashMap();
        hashMap.put("arch", Integer.valueOf(i6));
        hashMap.put("build_model", str2);
        hashMap.put("available_processors", Integer.valueOf(i7));
        hashMap.put("total_ram", Long.valueOf(j6));
        hashMap.put("disk_space", Long.valueOf(j7));
        hashMap.put("is_emulator", Boolean.valueOf(z5));
        hashMap.put("state", Integer.valueOf(i8));
        hashMap.put("build_manufacturer", str3);
        hashMap.put("build_product", str4);
        aVar.c(str, new JSONObject(hashMap).toString(), "device.json");
    }

    @Override // com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent
    public final void writeSessionOs(String str, String str2, String str3, boolean z5) {
        c2.a aVar = (c2.a) this.f983a;
        aVar.getClass();
        HashMap hashMap = new HashMap();
        hashMap.put("version", str2);
        hashMap.put("build_version", str3);
        hashMap.put("is_rooted", Boolean.valueOf(z5));
        aVar.c(str, new JSONObject(hashMap).toString(), "os.json");
    }
}
