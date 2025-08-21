package com.tencent.shadow.core.runtime;

import android.annotation.TargetApi;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Pair;
import android.view.LayoutInflater;
import c.b;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator;
import com.tencent.shadow.core.runtime.container.HostActivityDelegator;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public class ShadowContext extends SubDirContextThemeWrapper {
    public ApplicationInfo mApplicationInfo;
    private final Map<BroadcastReceiver, BroadcastReceiverWapper> mBroadcastReceivers;
    private String mBusinessName;
    public LayoutInflater mLayoutInflater;
    public Resources mMixResources;
    public String mPartKey;
    public ClassLoader mPluginClassLoader;
    public PluginComponentLauncher mPluginComponentLauncher;
    public Resources mPluginResources;
    public ShadowApplication mShadowApplication;

    /* loaded from: classes.dex */
    public interface PluginComponentLauncher {
        Pair<Boolean, Boolean> bindService(ShadowContext shadowContext, Intent intent, ServiceConnection serviceConnection, int i6);

        Intent convertPluginActivityIntent(Intent intent);

        boolean startActivity(ShadowContext shadowContext, Intent intent, Bundle bundle);

        boolean startActivityForResult(GeneratedHostActivityDelegator generatedHostActivityDelegator, Intent intent, int i6, Bundle bundle, ComponentName componentName);

        Pair<Boolean, ComponentName> startService(ShadowContext shadowContext, Intent intent);

        Pair<Boolean, Boolean> stopService(ShadowContext shadowContext, Intent intent);

        Pair<Boolean, ?> unbindService(ShadowContext shadowContext, ServiceConnection serviceConnection);
    }

    public ShadowContext() {
        this.mBroadcastReceivers = new HashMap();
    }

    private BroadcastReceiverWapper wrapBroadcastReceiver(BroadcastReceiver broadcastReceiver) {
        BroadcastReceiverWapper broadcastReceiverWapper;
        if (broadcastReceiver == null) {
            return null;
        }
        synchronized (this.mBroadcastReceivers) {
            broadcastReceiverWapper = this.mBroadcastReceivers.get(broadcastReceiver);
            if (broadcastReceiverWapper == null) {
                broadcastReceiverWapper = new BroadcastReceiverWapper(broadcastReceiver, this);
            }
            this.mBroadcastReceivers.put(broadcastReceiver, broadcastReceiverWapper);
        }
        return broadcastReceiverWapper;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public boolean bindService(Intent intent, ServiceConnection serviceConnection, int i6) {
        Pair<Boolean, Boolean> bindService = this.mPluginComponentLauncher.bindService(this, intent, serviceConnection, i6);
        if (!((Boolean) bindService.first).booleanValue()) {
            return super.bindService(intent, serviceConnection, i6);
        }
        return ((Boolean) bindService.second).booleanValue();
    }

    @Override // com.tencent.shadow.core.runtime.SubDirContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public /* bridge */ /* synthetic */ String[] databaseList() {
        return super.databaseList();
    }

    @Override // com.tencent.shadow.core.runtime.SubDirContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public /* bridge */ /* synthetic */ boolean deleteDatabase(String str) {
        return super.deleteDatabase(str);
    }

    @Override // com.tencent.shadow.core.runtime.SubDirContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public /* bridge */ /* synthetic */ boolean deleteFile(String str) {
        return super.deleteFile(str);
    }

    @Override // com.tencent.shadow.core.runtime.SubDirContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public /* bridge */ /* synthetic */ boolean deleteSharedPreferences(String str) {
        return super.deleteSharedPreferences(str);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Context getApplicationContext() {
        return this.mShadowApplication;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public ApplicationInfo getApplicationInfo() {
        return this.mApplicationInfo;
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return this.mPluginResources.getAssets();
    }

    @Override // com.tencent.shadow.core.runtime.SubDirContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public /* bridge */ /* synthetic */ File getCacheDir() {
        return super.getCacheDir();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public ClassLoader getClassLoader() {
        return this.mPluginClassLoader;
    }

    @Override // com.tencent.shadow.core.runtime.SubDirContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public /* bridge */ /* synthetic */ File getCodeCacheDir() {
        return super.getCodeCacheDir();
    }

    @Override // com.tencent.shadow.core.runtime.SubDirContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public /* bridge */ /* synthetic */ File getDataDir() {
        return super.getDataDir();
    }

    @Override // com.tencent.shadow.core.runtime.SubDirContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public /* bridge */ /* synthetic */ File getDatabasePath(String str) {
        return super.getDatabasePath(str);
    }

    @Override // com.tencent.shadow.core.runtime.SubDirContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public /* bridge */ /* synthetic */ File getDir(String str, int i6) {
        return super.getDir(str, i6);
    }

    @Override // com.tencent.shadow.core.runtime.SubDirContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public /* bridge */ /* synthetic */ File getExternalCacheDir() {
        return super.getExternalCacheDir();
    }

    @Override // com.tencent.shadow.core.runtime.SubDirContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public /* bridge */ /* synthetic */ File[] getExternalCacheDirs() {
        return super.getExternalCacheDirs();
    }

    @Override // com.tencent.shadow.core.runtime.SubDirContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public /* bridge */ /* synthetic */ File getExternalFilesDir(String str) {
        return super.getExternalFilesDir(str);
    }

    @Override // com.tencent.shadow.core.runtime.SubDirContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public /* bridge */ /* synthetic */ File[] getExternalFilesDirs(String str) {
        return super.getExternalFilesDirs(str);
    }

    @Override // com.tencent.shadow.core.runtime.SubDirContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public /* bridge */ /* synthetic */ File[] getExternalMediaDirs() {
        return super.getExternalMediaDirs();
    }

    @Override // com.tencent.shadow.core.runtime.SubDirContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public /* bridge */ /* synthetic */ File getFilesDir() {
        return super.getFilesDir();
    }

    @Override // com.tencent.shadow.core.runtime.SubDirContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public /* bridge */ /* synthetic */ File getNoBackupFilesDir() {
        return super.getNoBackupFilesDir();
    }

    @Override // com.tencent.shadow.core.runtime.SubDirContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public /* bridge */ /* synthetic */ File getObbDir() {
        return super.getObbDir();
    }

    @Override // com.tencent.shadow.core.runtime.SubDirContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public /* bridge */ /* synthetic */ File[] getObbDirs() {
        return super.getObbDirs();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public String getPackageName() {
        return this.mApplicationInfo.packageName;
    }

    public PluginComponentLauncher getPendingIntentConverter() {
        return this.mPluginComponentLauncher;
    }

    public Resources getPluginResources() {
        return this.mPluginResources;
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        Resources resources;
        if (this.mMixResources == null) {
            Context baseContext = getBaseContext();
            if (baseContext instanceof HostActivityDelegator) {
                resources = ((HostActivityDelegator) baseContext).superGetResources();
            } else {
                resources = baseContext.getResources();
            }
            this.mMixResources = new MixResources(resources, this.mPluginResources);
        }
        return this.mMixResources;
    }

    @Override // com.tencent.shadow.core.runtime.SubDirContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public /* bridge */ /* synthetic */ SharedPreferences getSharedPreferences(String str, int i6) {
        return super.getSharedPreferences(str, i6);
    }

    @Override // com.tencent.shadow.core.runtime.SubDirContextThemeWrapper
    public String getSubDirName() {
        if (this.mBusinessName == null) {
            return null;
        }
        StringBuilder c6 = b.c("ShadowPlugin_");
        c6.append(this.mBusinessName);
        return c6.toString();
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if ("layout_inflater".equals(str)) {
            if (this.mLayoutInflater == null) {
                this.mLayoutInflater = ShadowLayoutInflater.build((LayoutInflater) super.getSystemService(str), this, this.mPartKey);
            }
            return this.mLayoutInflater;
        }
        return super.getSystemService(str);
    }

    @Override // com.tencent.shadow.core.runtime.SubDirContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public /* bridge */ /* synthetic */ boolean moveDatabaseFrom(Context context, String str) {
        return super.moveDatabaseFrom(context, str);
    }

    @Override // com.tencent.shadow.core.runtime.SubDirContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public /* bridge */ /* synthetic */ FileInputStream openFileInput(String str) {
        return super.openFileInput(str);
    }

    @Override // com.tencent.shadow.core.runtime.SubDirContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public /* bridge */ /* synthetic */ FileOutputStream openFileOutput(String str, int i6) {
        return super.openFileOutput(str, i6);
    }

    @Override // com.tencent.shadow.core.runtime.SubDirContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public /* bridge */ /* synthetic */ SQLiteDatabase openOrCreateDatabase(String str, int i6, SQLiteDatabase.CursorFactory cursorFactory) {
        return super.openOrCreateDatabase(str, i6, cursorFactory);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Intent registerReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        return super.registerReceiver(wrapBroadcastReceiver(broadcastReceiver), intentFilter);
    }

    public void setApplicationInfo(ApplicationInfo applicationInfo) {
        ApplicationInfo applicationInfo2 = new ApplicationInfo(applicationInfo);
        applicationInfo2.metaData = null;
        this.mApplicationInfo = applicationInfo2;
    }

    public void setBusinessName(String str) {
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        this.mBusinessName = str;
    }

    public final void setPluginClassLoader(ClassLoader classLoader) {
        this.mPluginClassLoader = classLoader;
    }

    public void setPluginComponentLauncher(PluginComponentLauncher pluginComponentLauncher) {
        this.mPluginComponentLauncher = pluginComponentLauncher;
    }

    public void setPluginPartKey(String str) {
        this.mPartKey = str;
    }

    public final void setPluginResources(Resources resources) {
        this.mPluginResources = resources;
    }

    public void setShadowApplication(ShadowApplication shadowApplication) {
        this.mShadowApplication = shadowApplication;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void startActivity(Intent intent) {
        startActivity(intent, null);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public ComponentName startForegroundService(Intent intent) {
        return startService(intent);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public ComponentName startService(Intent intent) {
        Pair<Boolean, ComponentName> startService = this.mPluginComponentLauncher.startService(this, intent);
        if (!((Boolean) startService.first).booleanValue()) {
            return super.startService(intent);
        }
        return (ComponentName) startService.second;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public boolean stopService(Intent intent) {
        Pair<Boolean, Boolean> stopService = this.mPluginComponentLauncher.stopService(this, intent);
        if (!((Boolean) stopService.first).booleanValue()) {
            return super.stopService(intent);
        }
        return ((Boolean) stopService.second).booleanValue();
    }

    @TargetApi(CommonUtils.DEVICE_STATE_VENDORINTERNAL)
    public void superStartActivity(Intent intent, Bundle bundle) {
        super.startActivity(intent, bundle);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void unbindService(ServiceConnection serviceConnection) {
        if (!((Boolean) this.mPluginComponentLauncher.unbindService(this, serviceConnection).first).booleanValue()) {
            super.unbindService(serviceConnection);
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void unregisterReceiver(BroadcastReceiver broadcastReceiver) {
        synchronized (this.mBroadcastReceivers) {
            BroadcastReceiverWapper broadcastReceiverWapper = this.mBroadcastReceivers.get(broadcastReceiver);
            if (broadcastReceiverWapper != null) {
                this.mBroadcastReceivers.remove(broadcastReceiver);
                super.unregisterReceiver(broadcastReceiverWapper);
            } else {
                super.unregisterReceiver(broadcastReceiver);
            }
        }
    }

    @Override // com.tencent.shadow.core.runtime.SubDirContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public /* bridge */ /* synthetic */ SQLiteDatabase openOrCreateDatabase(String str, int i6, SQLiteDatabase.CursorFactory cursorFactory, DatabaseErrorHandler databaseErrorHandler) {
        return super.openOrCreateDatabase(str, i6, cursorFactory, databaseErrorHandler);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Intent registerReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, int i6) {
        return super.registerReceiver(wrapBroadcastReceiver(broadcastReceiver), intentFilter, i6);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void startActivity(Intent intent, Bundle bundle) {
        Intent intent2 = new Intent(intent);
        intent2.setExtrasClassLoader(this.mPluginClassLoader);
        if (this.mPluginComponentLauncher.startActivity(this, intent2, bundle)) {
            return;
        }
        super.startActivity(intent, bundle);
    }

    public ShadowContext(Context context, int i6) {
        super(context, i6);
        this.mBroadcastReceivers = new HashMap();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Intent registerReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler) {
        return super.registerReceiver(wrapBroadcastReceiver(broadcastReceiver), intentFilter, str, handler);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Intent registerReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler, int i6) {
        return super.registerReceiver(wrapBroadcastReceiver(broadcastReceiver), intentFilter, str, handler, i6);
    }
}
