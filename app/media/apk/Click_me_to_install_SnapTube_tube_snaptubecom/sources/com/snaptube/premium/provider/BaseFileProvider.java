package com.snaptube.premium.provider;

import android.content.Context;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import androidx.core.content.FileProvider;
import com.snaptube.util.ProductionEnv;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
/* loaded from: classes4.dex */
public class BaseFileProvider extends FileProvider {
    public boolean a = false;
    public ProviderInfo b;

    public final synchronized void a() {
        if (Build.VERSION.SDK_INT >= 30 && !this.a) {
            try {
                try {
                    try {
                        Field declaredField = FileProvider.class.getDeclaredField("mResourceId");
                        declaredField.setAccessible(true);
                        Object obj = declaredField.get(this);
                        Method declaredMethod = FileProvider.class.getDeclaredMethod("getPathStrategy", Context.class, String.class, Integer.TYPE);
                        declaredMethod.setAccessible(true);
                        Object invoke = declaredMethod.invoke(this, getContext(), this.b.authority.split(";")[0], obj);
                        Field declaredField2 = FileProvider.class.getDeclaredField("mStrategy");
                        declaredField2.setAccessible(true);
                        declaredField2.set(this, invoke);
                        this.a = true;
                    } catch (InvocationTargetException e) {
                        e.printStackTrace();
                    }
                } catch (NoSuchFieldException e2) {
                    e2.printStackTrace();
                }
            } catch (IllegalAccessException e3) {
                e3.printStackTrace();
            } catch (NoSuchMethodException e4) {
                e4.printStackTrace();
            }
        }
    }

    @Override // androidx.core.content.FileProvider, android.content.ContentProvider
    public void attachInfo(Context context, ProviderInfo providerInfo) {
        this.b = providerInfo;
        if (Build.VERSION.SDK_INT >= 30) {
            boolean z = providerInfo.grantUriPermissions;
            providerInfo.grantUriPermissions = false;
            try {
                super.attachInfo(context, providerInfo);
            } catch (Throwable th) {
                ProductionEnv.errorLog("BaseFileProvider", th.toString());
            }
            providerInfo.grantUriPermissions = z;
            return;
        }
        super.attachInfo(context, providerInfo);
    }

    @Override // androidx.core.content.FileProvider, android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        a();
        return super.delete(uri, str, strArr);
    }

    @Override // androidx.core.content.FileProvider, android.content.ContentProvider
    public String getType(Uri uri) {
        a();
        return super.getType(uri);
    }

    @Override // androidx.core.content.FileProvider, android.content.ContentProvider
    public ParcelFileDescriptor openFile(Uri uri, String str) {
        a();
        return super.openFile(uri, str);
    }

    @Override // androidx.core.content.FileProvider, android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        a();
        return super.query(uri, strArr, str, strArr2, str2);
    }
}
