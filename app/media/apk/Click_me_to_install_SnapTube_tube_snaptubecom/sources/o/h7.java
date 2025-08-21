package o;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.util.Base64;
import android.view.View;
import android.widget.Toast;
import com.mopub.mraid.AdReport;
import java.io.ByteArrayOutputStream;
import java.text.SimpleDateFormat;
import java.util.Locale;
/* loaded from: classes3.dex */
public class h7 {
    public final String a;
    public final View b;
    public final Context c;
    public Intent d;
    public String e;
    public String f;

    public h7(Context context, View view, AdReport adReport) {
        c26.a(context);
        this.b = view;
        this.c = context;
        this.a = new SimpleDateFormat("M/d/yy hh:mm:ss a z", Locale.US).format(ld1.b());
        d();
        String c = c(f());
        this.e = "";
        this.f = "";
        if (adReport != null) {
            this.e = adReport.toString();
            this.f = adReport.getResponseString();
        }
        b();
        a(this.e, this.f, c);
    }

    public final void a(String... strArr) {
        StringBuilder sb = new StringBuilder();
        sb.append("Thank you for taking the time to tell us about your ad experience.\n\nPlease share with us how the ad experience was poor:\n\n");
        sb.append("\n=================\n");
        for (int i = 0; i < strArr.length; i++) {
            sb.append(strArr[i]);
            if (i != strArr.length - 1) {
                sb.append("\n=================\n");
            }
        }
        this.d.putExtra("android.intent.extra.TEXT", sb.toString());
    }

    public final void b() {
        Intent intent = this.d;
        intent.putExtra("android.intent.extra.SUBJECT", "New creative violation report - " + this.a);
    }

    public final String c(Bitmap bitmap) {
        if (bitmap != null) {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.JPEG, 25, byteArrayOutputStream);
                return Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public final void d() {
        Intent intent = new Intent("android.intent.action.SENDTO");
        this.d = intent;
        intent.setData(Uri.parse("mailto:creative-review@mopub.com"));
        this.d.addFlags(268435456);
    }

    public void e() {
        try {
            this.c.startActivity(this.d);
        } catch (Exception unused) {
            Context applicationContext = this.c.getApplicationContext();
            if (applicationContext != null) {
                Toast.makeText(applicationContext, "No email client available", 0).show();
            }
        }
    }

    public final Bitmap f() {
        View view = this.b;
        if (view == null || view.getRootView() == null) {
            return null;
        }
        View rootView = this.b.getRootView();
        boolean isDrawingCacheEnabled = rootView.isDrawingCacheEnabled();
        rootView.setDrawingCacheEnabled(true);
        Bitmap drawingCache = rootView.getDrawingCache();
        if (drawingCache == null) {
            return null;
        }
        Bitmap createBitmap = Bitmap.createBitmap(drawingCache);
        rootView.setDrawingCacheEnabled(isDrawingCacheEnabled);
        return createBitmap;
    }
}
