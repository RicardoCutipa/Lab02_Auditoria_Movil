package o;

import android.util.Base64;
import android.util.Log;
import com.snaptube.video.videoextractor.LogLevel;
/* loaded from: classes3.dex */
public class hh implements aj1 {
    @Override // o.aj1
    public String a(byte[] bArr) {
        return Base64.encodeToString(bArr, 2);
    }

    @Override // o.aj1
    public void b(LogLevel logLevel, String str, Throwable th) {
        if (logLevel == LogLevel.DEBUG) {
            Log.d("extractor", str, th);
        } else if (logLevel == LogLevel.INFO) {
            Log.i("extractor", str, th);
        } else if (logLevel == LogLevel.WARN) {
            Log.w("extractor", str, th);
        } else if (logLevel == LogLevel.ERROR) {
            Log.e("extractor", str, th);
        } else {
            Log.wtf("extractor", str, th);
        }
    }

    @Override // o.aj1
    public byte[] c(String str) {
        return Base64.decode(str, 0);
    }
}
