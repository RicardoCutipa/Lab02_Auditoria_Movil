package com.snaptube.premium.share;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.content.FileProvider;
import com.snaptube.premium.provider.BaseFileProvider;
import java.io.File;
import o.di2;
/* loaded from: classes4.dex */
public class GenericFileProvider extends BaseFileProvider {
    public static Uri b(Context context, Uri uri) {
        if (Build.VERSION.SDK_INT >= 24 && TextUtils.equals(uri.getScheme(), "file")) {
            return c(context, di2.a(uri));
        }
        return uri;
    }

    public static Uri c(Context context, File file) {
        return FileProvider.getUriForFile(context, "com.snaptube.premium.fileprovider", file);
    }

    public static Intent d(Intent intent, Context context, Uri uri, String str, String str2) {
        Uri b = b(context, uri);
        if (!TextUtils.isEmpty(str2)) {
            intent.setType(str2);
        }
        intent.putExtra(str, b);
        intent.addFlags(1);
        return intent;
    }
}
