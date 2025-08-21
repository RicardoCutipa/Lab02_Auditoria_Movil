package com.tencent.shadow.core.loader.delegates;

import android.annotation.TargetApi;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.res.Configuration;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import com.tencent.shadow.core.loader.managers.PluginContentProviderManager;
import com.tencent.shadow.core.runtime.container.HostContentProviderDelegate;
import y4.f;
/* compiled from: ShadowContentProviderDelegate.kt */
/* loaded from: classes.dex */
public final class ShadowContentProviderDelegate extends ShadowDelegate implements HostContentProviderDelegate {
    private final PluginContentProviderManager mProviderManager;

    public ShadowContentProviderDelegate(PluginContentProviderManager pluginContentProviderManager) {
        this.mProviderManager = pluginContentProviderManager;
    }

    @Override // com.tencent.shadow.core.runtime.container.HostContentProviderDelegate
    public int bulkInsert(Uri uri, ContentValues[] contentValuesArr) {
        Uri convert2PluginUri = this.mProviderManager.convert2PluginUri(uri);
        PluginContentProviderManager pluginContentProviderManager = this.mProviderManager;
        String authority = convert2PluginUri.getAuthority();
        if (authority != null) {
            f.b(authority, "pluginUri.authority!!");
            ContentProvider pluginContentProvider = pluginContentProviderManager.getPluginContentProvider(authority);
            if (pluginContentProvider != null) {
                return pluginContentProvider.bulkInsert(convert2PluginUri, contentValuesArr);
            }
            f.i();
            throw null;
        }
        f.i();
        throw null;
    }

    @Override // com.tencent.shadow.core.runtime.container.HostContentProviderDelegate
    public Bundle call(String str, String str2, Bundle bundle) {
        Uri convert2PluginUri = this.mProviderManager.convert2PluginUri(bundle);
        PluginContentProviderManager pluginContentProviderManager = this.mProviderManager;
        String authority = convert2PluginUri.getAuthority();
        if (authority != null) {
            f.b(authority, "pluginUri.authority!!");
            ContentProvider pluginContentProvider = pluginContentProviderManager.getPluginContentProvider(authority);
            if (pluginContentProvider != null) {
                return pluginContentProvider.call(str, str2, bundle);
            }
            f.i();
            throw null;
        }
        f.i();
        throw null;
    }

    @Override // com.tencent.shadow.core.runtime.container.HostContentProviderDelegate
    public int delete(Uri uri, String str, String[] strArr) {
        Uri convert2PluginUri = this.mProviderManager.convert2PluginUri(uri);
        PluginContentProviderManager pluginContentProviderManager = this.mProviderManager;
        String authority = convert2PluginUri.getAuthority();
        if (authority != null) {
            f.b(authority, "pluginUri.authority!!");
            ContentProvider pluginContentProvider = pluginContentProviderManager.getPluginContentProvider(authority);
            if (pluginContentProvider != null) {
                return pluginContentProvider.delete(convert2PluginUri, str, strArr);
            }
            f.i();
            throw null;
        }
        f.i();
        throw null;
    }

    @Override // com.tencent.shadow.core.runtime.container.HostContentProviderDelegate
    public String getType(Uri uri) {
        Uri convert2PluginUri = this.mProviderManager.convert2PluginUri(uri);
        PluginContentProviderManager pluginContentProviderManager = this.mProviderManager;
        String authority = convert2PluginUri.getAuthority();
        if (authority != null) {
            f.b(authority, "pluginUri.authority!!");
            ContentProvider pluginContentProvider = pluginContentProviderManager.getPluginContentProvider(authority);
            if (pluginContentProvider != null) {
                return pluginContentProvider.getType(convert2PluginUri);
            }
            f.i();
            throw null;
        }
        f.i();
        throw null;
    }

    @Override // com.tencent.shadow.core.runtime.container.HostContentProviderDelegate
    public Uri insert(Uri uri, ContentValues contentValues) {
        Uri convert2PluginUri = this.mProviderManager.convert2PluginUri(uri);
        PluginContentProviderManager pluginContentProviderManager = this.mProviderManager;
        String authority = convert2PluginUri.getAuthority();
        if (authority != null) {
            f.b(authority, "pluginUri.authority!!");
            ContentProvider pluginContentProvider = pluginContentProviderManager.getPluginContentProvider(authority);
            if (pluginContentProvider != null) {
                return pluginContentProvider.insert(convert2PluginUri, contentValues);
            }
            f.i();
            throw null;
        }
        f.i();
        throw null;
    }

    @Override // com.tencent.shadow.core.runtime.container.HostContentProviderDelegate
    public void onConfigurationChanged(Configuration configuration) {
        for (ContentProvider contentProvider : this.mProviderManager.getAllContentProvider()) {
            contentProvider.onConfigurationChanged(configuration);
        }
    }

    @Override // com.tencent.shadow.core.runtime.container.HostContentProviderDelegate
    public boolean onCreate() {
        return true;
    }

    @Override // com.tencent.shadow.core.runtime.container.HostContentProviderDelegate
    public void onLowMemory() {
        for (ContentProvider contentProvider : this.mProviderManager.getAllContentProvider()) {
            contentProvider.onLowMemory();
        }
    }

    @Override // com.tencent.shadow.core.runtime.container.HostContentProviderDelegate
    public void onTrimMemory(int i6) {
        for (ContentProvider contentProvider : this.mProviderManager.getAllContentProvider()) {
            contentProvider.onTrimMemory(i6);
        }
    }

    @Override // com.tencent.shadow.core.runtime.container.HostContentProviderDelegate
    public ParcelFileDescriptor openFile(Uri uri, String str) {
        Uri convert2PluginUri = this.mProviderManager.convert2PluginUri(uri);
        PluginContentProviderManager pluginContentProviderManager = this.mProviderManager;
        String authority = convert2PluginUri.getAuthority();
        if (authority == null) {
            f.i();
            throw null;
        }
        f.b(authority, "pluginUri.authority!!");
        ContentProvider pluginContentProvider = pluginContentProviderManager.getPluginContentProvider(authority);
        if (pluginContentProvider != null) {
            return pluginContentProvider.openFile(convert2PluginUri, str);
        }
        f.i();
        throw null;
    }

    @Override // com.tencent.shadow.core.runtime.container.HostContentProviderDelegate
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        Uri convert2PluginUri = this.mProviderManager.convert2PluginUri(uri);
        PluginContentProviderManager pluginContentProviderManager = this.mProviderManager;
        String authority = convert2PluginUri.getAuthority();
        if (authority != null) {
            f.b(authority, "pluginUri.authority!!");
            ContentProvider pluginContentProvider = pluginContentProviderManager.getPluginContentProvider(authority);
            if (pluginContentProvider != null) {
                return pluginContentProvider.query(convert2PluginUri, strArr, str, strArr2, str2);
            }
            f.i();
            throw null;
        }
        f.i();
        throw null;
    }

    @Override // com.tencent.shadow.core.runtime.container.HostContentProviderDelegate
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        Uri convert2PluginUri = this.mProviderManager.convert2PluginUri(uri);
        PluginContentProviderManager pluginContentProviderManager = this.mProviderManager;
        String authority = convert2PluginUri.getAuthority();
        if (authority != null) {
            f.b(authority, "pluginUri.authority!!");
            ContentProvider pluginContentProvider = pluginContentProviderManager.getPluginContentProvider(authority);
            if (pluginContentProvider != null) {
                return pluginContentProvider.update(convert2PluginUri, contentValues, str, strArr);
            }
            f.i();
            throw null;
        }
        f.i();
        throw null;
    }

    @Override // com.tencent.shadow.core.runtime.container.HostContentProviderDelegate
    @TargetApi(19)
    public ParcelFileDescriptor openFile(Uri uri, String str, CancellationSignal cancellationSignal) {
        Uri convert2PluginUri = this.mProviderManager.convert2PluginUri(uri);
        PluginContentProviderManager pluginContentProviderManager = this.mProviderManager;
        String authority = convert2PluginUri.getAuthority();
        if (authority == null) {
            f.i();
            throw null;
        }
        f.b(authority, "pluginUri.authority!!");
        ContentProvider pluginContentProvider = pluginContentProviderManager.getPluginContentProvider(authority);
        if (pluginContentProvider != null) {
            return pluginContentProvider.openFile(convert2PluginUri, str, cancellationSignal);
        }
        f.i();
        throw null;
    }
}
