package com.tencent.shadow.core.runtime.container;

import android.app.ActionBar;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.app.Dialog;
import android.app.DirectAction;
import android.app.Fragment;
import android.app.FragmentManager;
import android.app.LoaderManager;
import android.app.PendingIntent;
import android.app.PictureInPictureUiState;
import android.app.SharedElementCallback;
import android.app.TaskStackBuilder;
import android.app.VoiceInteractor;
import android.app.assist.AssistContent;
import android.content.AttributionSource;
import android.content.BroadcastReceiver;
import android.content.ComponentCallbacks;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.ContextParams;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.IntentSender;
import android.content.LocusId;
import android.content.ServiceConnection;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.Cursor;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.media.session.MediaController;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.os.PersistableBundle;
import android.os.UserHandle;
import android.transition.Scene;
import android.transition.TransitionManager;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.ContextMenu;
import android.view.Display;
import android.view.DragAndDropPermissions;
import android.view.DragEvent;
import android.view.KeyEvent;
import android.view.KeyboardShortcutGroup;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.widget.Toolbar;
import android.window.OnBackInvokedDispatcher;
import android.window.SplashScreen;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.PrintWriter;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
/* loaded from: classes.dex */
public interface GeneratedHostActivityDelegator {
    void addContentView(View view, ViewGroup.LayoutParams layoutParams);

    void applyOverrideConfiguration(Configuration configuration);

    void attachBaseContext(Context context);

    boolean bindIsolatedService(Intent intent, int i6, String str, Executor executor, ServiceConnection serviceConnection);

    boolean bindService(Intent intent, int i6, Executor executor, ServiceConnection serviceConnection);

    boolean bindService(Intent intent, ServiceConnection serviceConnection, int i6);

    boolean bindServiceAsUser(Intent intent, ServiceConnection serviceConnection, int i6, UserHandle userHandle);

    int checkCallingOrSelfPermission(String str);

    int checkCallingOrSelfUriPermission(Uri uri, int i6);

    int[] checkCallingOrSelfUriPermissions(List<Uri> list, int i6);

    int checkCallingPermission(String str);

    int checkCallingUriPermission(Uri uri, int i6);

    int[] checkCallingUriPermissions(List<Uri> list, int i6);

    int checkPermission(String str, int i6, int i7);

    int checkSelfPermission(String str);

    int checkUriPermission(Uri uri, int i6, int i7, int i8);

    int checkUriPermission(Uri uri, String str, String str2, int i6, int i7, int i8);

    int[] checkUriPermissions(List<Uri> list, int i6, int i7, int i8);

    void clearWallpaper();

    void closeContextMenu();

    void closeOptionsMenu();

    Context createAttributionContext(String str);

    Context createConfigurationContext(Configuration configuration);

    Context createContext(ContextParams contextParams);

    Context createContextForSplit(String str);

    Context createDeviceProtectedStorageContext();

    Context createDisplayContext(Display display);

    Context createPackageContext(String str, int i6);

    PendingIntent createPendingResult(int i6, Intent intent, int i7);

    Context createWindowContext(int i6, Bundle bundle);

    Context createWindowContext(Display display, int i6, Bundle bundle);

    String[] databaseList();

    boolean deleteDatabase(String str);

    boolean deleteFile(String str);

    boolean deleteSharedPreferences(String str);

    void dismissDialog(int i6);

    void dismissKeyboardShortcutsHelper();

    boolean dispatchGenericMotionEvent(MotionEvent motionEvent);

    boolean dispatchKeyEvent(KeyEvent keyEvent);

    boolean dispatchKeyShortcutEvent(KeyEvent keyEvent);

    boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent);

    boolean dispatchTouchEvent(MotionEvent motionEvent);

    boolean dispatchTrackballEvent(MotionEvent motionEvent);

    void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    void enforceCallingOrSelfPermission(String str, String str2);

    void enforceCallingOrSelfUriPermission(Uri uri, int i6, String str);

    void enforceCallingPermission(String str, String str2);

    void enforceCallingUriPermission(Uri uri, int i6, String str);

    void enforcePermission(String str, int i6, int i7, String str2);

    void enforceUriPermission(Uri uri, int i6, int i7, int i8, String str);

    void enforceUriPermission(Uri uri, String str, String str2, int i6, int i7, int i8, String str3);

    String[] fileList();

    <T extends View> T findViewById(int i6);

    void finish();

    void finishActivity(int i6);

    void finishActivityFromChild(Activity activity, int i6);

    void finishAffinity();

    void finishAfterTransition();

    void finishAndRemoveTask();

    void finishFromChild(Activity activity);

    ActionBar getActionBar();

    Application getApplication();

    Context getApplicationContext();

    ApplicationInfo getApplicationInfo();

    AssetManager getAssets();

    AttributionSource getAttributionSource();

    String getAttributionTag();

    Context getBaseContext();

    File getCacheDir();

    ComponentName getCallingActivity();

    String getCallingPackage();

    int getChangingConfigurations();

    ClassLoader getClassLoader();

    File getCodeCacheDir();

    ComponentName getComponentName();

    ContentResolver getContentResolver();

    Scene getContentScene();

    TransitionManager getContentTransitionManager();

    View getCurrentFocus();

    File getDataDir();

    File getDatabasePath(String str);

    File getDir(String str, int i6);

    Display getDisplay();

    File getExternalCacheDir();

    File[] getExternalCacheDirs();

    File getExternalFilesDir(String str);

    File[] getExternalFilesDirs(String str);

    File[] getExternalMediaDirs();

    File getFileStreamPath(String str);

    File getFilesDir();

    FragmentManager getFragmentManager();

    Intent getIntent();

    Object getLastNonConfigurationInstance();

    LayoutInflater getLayoutInflater();

    LoaderManager getLoaderManager();

    String getLocalClassName();

    Executor getMainExecutor();

    Looper getMainLooper();

    MediaController getMediaController();

    MenuInflater getMenuInflater();

    File getNoBackupFilesDir();

    File getObbDir();

    File[] getObbDirs();

    OnBackInvokedDispatcher getOnBackInvokedDispatcher();

    String getOpPackageName();

    String getPackageCodePath();

    PackageManager getPackageManager();

    String getPackageName();

    String getPackageResourcePath();

    ContextParams getParams();

    Activity getParent();

    Intent getParentActivityIntent();

    SharedPreferences getPreferences(int i6);

    Uri getReferrer();

    int getRequestedOrientation();

    Resources getResources();

    SearchEvent getSearchEvent();

    SharedPreferences getSharedPreferences(String str, int i6);

    SplashScreen getSplashScreen();

    Object getSystemService(String str);

    String getSystemServiceName(Class<?> cls);

    int getTaskId();

    Resources.Theme getTheme();

    CharSequence getTitle();

    int getTitleColor();

    VoiceInteractor getVoiceInteractor();

    int getVolumeControlStream();

    Drawable getWallpaper();

    int getWallpaperDesiredMinimumHeight();

    int getWallpaperDesiredMinimumWidth();

    Window getWindow();

    WindowManager getWindowManager();

    void grantUriPermission(String str, Uri uri, int i6);

    boolean hasWindowFocus();

    void invalidateOptionsMenu();

    boolean isActivityTransitionRunning();

    boolean isChangingConfigurations();

    boolean isChild();

    boolean isDestroyed();

    boolean isDeviceProtectedStorage();

    boolean isFinishing();

    boolean isImmersive();

    boolean isInMultiWindowMode();

    boolean isInPictureInPictureMode();

    boolean isLaunchedFromBubble();

    boolean isLocalVoiceInteractionSupported();

    boolean isRestricted();

    boolean isTaskRoot();

    boolean isUiContext();

    boolean isVoiceInteraction();

    boolean isVoiceInteractionRoot();

    Cursor managedQuery(Uri uri, String[] strArr, String str, String[] strArr2, String str2);

    boolean moveDatabaseFrom(Context context, String str);

    boolean moveSharedPreferencesFrom(Context context, String str);

    boolean moveTaskToBack(boolean z5);

    boolean navigateUpTo(Intent intent);

    boolean navigateUpToFromChild(Activity activity, Intent intent);

    void onActionModeFinished(ActionMode actionMode);

    void onActionModeStarted(ActionMode actionMode);

    void onAttachedToWindow();

    void onContentChanged();

    boolean onCreatePanelMenu(int i6, Menu menu);

    View onCreatePanelView(int i6);

    void onDetachedFromWindow();

    boolean onMenuItemSelected(int i6, MenuItem menuItem);

    boolean onMenuOpened(int i6, Menu menu);

    void onPanelClosed(int i6, Menu menu);

    void onPointerCaptureChanged(boolean z5);

    boolean onPreparePanel(int i6, View view, Menu menu);

    void onProvideKeyboardShortcuts(List<KeyboardShortcutGroup> list, Menu menu, int i6);

    boolean onSearchRequested();

    boolean onSearchRequested(SearchEvent searchEvent);

    void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams);

    void onWindowFocusChanged(boolean z5);

    ActionMode onWindowStartingActionMode(ActionMode.Callback callback);

    ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i6);

    void openContextMenu(View view);

    FileInputStream openFileInput(String str);

    FileOutputStream openFileOutput(String str, int i6);

    void openOptionsMenu();

    SQLiteDatabase openOrCreateDatabase(String str, int i6, SQLiteDatabase.CursorFactory cursorFactory);

    SQLiteDatabase openOrCreateDatabase(String str, int i6, SQLiteDatabase.CursorFactory cursorFactory, DatabaseErrorHandler databaseErrorHandler);

    void overridePendingTransition(int i6, int i7);

    void overridePendingTransition(int i6, int i7, int i8);

    Drawable peekWallpaper();

    void postponeEnterTransition();

    void recreate();

    void registerActivityLifecycleCallbacks(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks);

    void registerComponentCallbacks(ComponentCallbacks componentCallbacks);

    void registerForContextMenu(View view);

    Intent registerReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter);

    Intent registerReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, int i6);

    Intent registerReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler);

    Intent registerReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler, int i6);

    boolean releaseInstance();

    void removeDialog(int i6);

    void removeStickyBroadcast(Intent intent);

    void removeStickyBroadcastAsUser(Intent intent, UserHandle userHandle);

    void reportFullyDrawn();

    DragAndDropPermissions requestDragAndDropPermissions(DragEvent dragEvent);

    void requestPermissions(String[] strArr, int i6);

    void requestShowKeyboardShortcuts();

    boolean requestVisibleBehind(boolean z5);

    boolean requestWindowFeature(int i6);

    <T extends View> T requireViewById(int i6);

    void revokeSelfPermissionOnKill(String str);

    void revokeSelfPermissionsOnKill(Collection<String> collection);

    void revokeUriPermission(Uri uri, int i6);

    void revokeUriPermission(String str, Uri uri, int i6);

    void runOnUiThread(Runnable runnable);

    void sendBroadcast(Intent intent);

    void sendBroadcast(Intent intent, String str);

    void sendBroadcastAsUser(Intent intent, UserHandle userHandle);

    void sendBroadcastAsUser(Intent intent, UserHandle userHandle, String str);

    void sendBroadcastWithMultiplePermissions(Intent intent, String[] strArr);

    void sendOrderedBroadcast(Intent intent, int i6, String str, String str2, BroadcastReceiver broadcastReceiver, Handler handler, String str3, Bundle bundle, Bundle bundle2);

    void sendOrderedBroadcast(Intent intent, String str);

    void sendOrderedBroadcast(Intent intent, String str, BroadcastReceiver broadcastReceiver, Handler handler, int i6, String str2, Bundle bundle);

    void sendOrderedBroadcast(Intent intent, String str, String str2, BroadcastReceiver broadcastReceiver, Handler handler, int i6, String str3, Bundle bundle);

    void sendOrderedBroadcastAsUser(Intent intent, UserHandle userHandle, String str, BroadcastReceiver broadcastReceiver, Handler handler, int i6, String str2, Bundle bundle);

    void sendStickyBroadcast(Intent intent);

    void sendStickyBroadcast(Intent intent, Bundle bundle);

    void sendStickyBroadcastAsUser(Intent intent, UserHandle userHandle);

    void sendStickyOrderedBroadcast(Intent intent, BroadcastReceiver broadcastReceiver, Handler handler, int i6, String str, Bundle bundle);

    void sendStickyOrderedBroadcastAsUser(Intent intent, UserHandle userHandle, BroadcastReceiver broadcastReceiver, Handler handler, int i6, String str, Bundle bundle);

    void setActionBar(Toolbar toolbar);

    void setContentTransitionManager(TransitionManager transitionManager);

    void setContentView(int i6);

    void setContentView(View view);

    void setContentView(View view, ViewGroup.LayoutParams layoutParams);

    void setDefaultKeyMode(int i6);

    void setEnterSharedElementCallback(SharedElementCallback sharedElementCallback);

    void setExitSharedElementCallback(SharedElementCallback sharedElementCallback);

    void setFeatureDrawable(int i6, Drawable drawable);

    void setFeatureDrawableAlpha(int i6, int i7);

    void setFeatureDrawableResource(int i6, int i7);

    void setFeatureDrawableUri(int i6, Uri uri);

    void setFinishOnTouchOutside(boolean z5);

    void setImmersive(boolean z5);

    void setInheritShowWhenLocked(boolean z5);

    void setIntent(Intent intent);

    void setLocusContext(LocusId locusId, Bundle bundle);

    void setMediaController(MediaController mediaController);

    void setProgress(int i6);

    void setProgressBarIndeterminate(boolean z5);

    void setProgressBarIndeterminateVisibility(boolean z5);

    void setProgressBarVisibility(boolean z5);

    void setRecentsScreenshotEnabled(boolean z5);

    void setRequestedOrientation(int i6);

    void setResult(int i6);

    void setResult(int i6, Intent intent);

    void setSecondaryProgress(int i6);

    void setShouldDockBigOverlays(boolean z5);

    void setShowWhenLocked(boolean z5);

    void setTaskDescription(ActivityManager.TaskDescription taskDescription);

    void setTheme(int i6);

    void setTheme(Resources.Theme theme);

    void setTitle(int i6);

    void setTitle(CharSequence charSequence);

    void setTitleColor(int i6);

    boolean setTranslucent(boolean z5);

    void setTurnScreenOn(boolean z5);

    void setVisible(boolean z5);

    void setVolumeControlStream(int i6);

    void setVrModeEnabled(boolean z5, ComponentName componentName);

    void setWallpaper(Bitmap bitmap);

    void setWallpaper(InputStream inputStream);

    boolean shouldDockBigOverlays();

    boolean shouldShowRequestPermissionRationale(String str);

    boolean shouldUpRecreateTask(Intent intent);

    boolean showAssist(Bundle bundle);

    void showDialog(int i6);

    boolean showDialog(int i6, Bundle bundle);

    void showLockTaskEscapeMessage();

    ActionMode startActionMode(ActionMode.Callback callback);

    ActionMode startActionMode(ActionMode.Callback callback, int i6);

    void startActivities(Intent[] intentArr);

    void startActivities(Intent[] intentArr, Bundle bundle);

    void startActivity(Intent intent);

    void startActivity(Intent intent, Bundle bundle);

    void startActivityForResult(Intent intent, int i6);

    void startActivityForResult(Intent intent, int i6, Bundle bundle);

    void startActivityFromChild(Activity activity, Intent intent, int i6);

    void startActivityFromChild(Activity activity, Intent intent, int i6, Bundle bundle);

    void startActivityFromFragment(Fragment fragment, Intent intent, int i6);

    void startActivityFromFragment(Fragment fragment, Intent intent, int i6, Bundle bundle);

    boolean startActivityIfNeeded(Intent intent, int i6);

    boolean startActivityIfNeeded(Intent intent, int i6, Bundle bundle);

    ComponentName startForegroundService(Intent intent);

    boolean startInstrumentation(ComponentName componentName, String str, Bundle bundle);

    void startIntentSender(IntentSender intentSender, Intent intent, int i6, int i7, int i8);

    void startIntentSender(IntentSender intentSender, Intent intent, int i6, int i7, int i8, Bundle bundle);

    void startIntentSenderForResult(IntentSender intentSender, int i6, Intent intent, int i7, int i8, int i9);

    void startIntentSenderForResult(IntentSender intentSender, int i6, Intent intent, int i7, int i8, int i9, Bundle bundle);

    void startIntentSenderFromChild(Activity activity, IntentSender intentSender, int i6, Intent intent, int i7, int i8, int i9);

    void startIntentSenderFromChild(Activity activity, IntentSender intentSender, int i6, Intent intent, int i7, int i8, int i9, Bundle bundle);

    void startLocalVoiceInteraction(Bundle bundle);

    void startLockTask();

    void startManagingCursor(Cursor cursor);

    boolean startNextMatchingActivity(Intent intent);

    boolean startNextMatchingActivity(Intent intent, Bundle bundle);

    void startPostponedEnterTransition();

    void startSearch(String str, boolean z5, Bundle bundle, boolean z6);

    ComponentName startService(Intent intent);

    void stopLocalVoiceInteraction();

    void stopLockTask();

    void stopManagingCursor(Cursor cursor);

    boolean stopService(Intent intent);

    void superAddContentView(View view, ViewGroup.LayoutParams layoutParams);

    void superApplyOverrideConfiguration(Configuration configuration);

    void superAttachBaseContext(Context context);

    boolean superBindIsolatedService(Intent intent, int i6, String str, Executor executor, ServiceConnection serviceConnection);

    boolean superBindService(Intent intent, int i6, Executor executor, ServiceConnection serviceConnection);

    boolean superBindService(Intent intent, ServiceConnection serviceConnection, int i6);

    boolean superBindServiceAsUser(Intent intent, ServiceConnection serviceConnection, int i6, UserHandle userHandle);

    int superCheckCallingOrSelfPermission(String str);

    int superCheckCallingOrSelfUriPermission(Uri uri, int i6);

    int[] superCheckCallingOrSelfUriPermissions(List<Uri> list, int i6);

    int superCheckCallingPermission(String str);

    int superCheckCallingUriPermission(Uri uri, int i6);

    int[] superCheckCallingUriPermissions(List<Uri> list, int i6);

    int superCheckPermission(String str, int i6, int i7);

    int superCheckSelfPermission(String str);

    int superCheckUriPermission(Uri uri, int i6, int i7, int i8);

    int superCheckUriPermission(Uri uri, String str, String str2, int i6, int i7, int i8);

    int[] superCheckUriPermissions(List<Uri> list, int i6, int i7, int i8);

    void superClearWallpaper();

    void superCloseContextMenu();

    void superCloseOptionsMenu();

    Context superCreateAttributionContext(String str);

    Context superCreateConfigurationContext(Configuration configuration);

    Context superCreateContext(ContextParams contextParams);

    Context superCreateContextForSplit(String str);

    Context superCreateDeviceProtectedStorageContext();

    Context superCreateDisplayContext(Display display);

    Context superCreatePackageContext(String str, int i6);

    PendingIntent superCreatePendingResult(int i6, Intent intent, int i7);

    Context superCreateWindowContext(int i6, Bundle bundle);

    Context superCreateWindowContext(Display display, int i6, Bundle bundle);

    String[] superDatabaseList();

    boolean superDeleteDatabase(String str);

    boolean superDeleteFile(String str);

    boolean superDeleteSharedPreferences(String str);

    void superDismissDialog(int i6);

    void superDismissKeyboardShortcutsHelper();

    boolean superDispatchGenericMotionEvent(MotionEvent motionEvent);

    boolean superDispatchKeyEvent(KeyEvent keyEvent);

    boolean superDispatchKeyShortcutEvent(KeyEvent keyEvent);

    boolean superDispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent);

    boolean superDispatchTouchEvent(MotionEvent motionEvent);

    boolean superDispatchTrackballEvent(MotionEvent motionEvent);

    void superDump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    void superEnforceCallingOrSelfPermission(String str, String str2);

    void superEnforceCallingOrSelfUriPermission(Uri uri, int i6, String str);

    void superEnforceCallingPermission(String str, String str2);

    void superEnforceCallingUriPermission(Uri uri, int i6, String str);

    void superEnforcePermission(String str, int i6, int i7, String str2);

    void superEnforceUriPermission(Uri uri, int i6, int i7, int i8, String str);

    void superEnforceUriPermission(Uri uri, String str, String str2, int i6, int i7, int i8, String str3);

    String[] superFileList();

    <T extends View> T superFindViewById(int i6);

    void superFinish();

    void superFinishActivity(int i6);

    void superFinishActivityFromChild(Activity activity, int i6);

    void superFinishAffinity();

    void superFinishAfterTransition();

    void superFinishAndRemoveTask();

    void superFinishFromChild(Activity activity);

    ActionBar superGetActionBar();

    Application superGetApplication();

    Context superGetApplicationContext();

    ApplicationInfo superGetApplicationInfo();

    AssetManager superGetAssets();

    AttributionSource superGetAttributionSource();

    String superGetAttributionTag();

    Context superGetBaseContext();

    File superGetCacheDir();

    ComponentName superGetCallingActivity();

    String superGetCallingPackage();

    int superGetChangingConfigurations();

    ClassLoader superGetClassLoader();

    File superGetCodeCacheDir();

    ComponentName superGetComponentName();

    ContentResolver superGetContentResolver();

    Scene superGetContentScene();

    TransitionManager superGetContentTransitionManager();

    View superGetCurrentFocus();

    File superGetDataDir();

    File superGetDatabasePath(String str);

    File superGetDir(String str, int i6);

    Display superGetDisplay();

    File superGetExternalCacheDir();

    File[] superGetExternalCacheDirs();

    File superGetExternalFilesDir(String str);

    File[] superGetExternalFilesDirs(String str);

    File[] superGetExternalMediaDirs();

    File superGetFileStreamPath(String str);

    File superGetFilesDir();

    FragmentManager superGetFragmentManager();

    Intent superGetIntent();

    Object superGetLastNonConfigurationInstance();

    LayoutInflater superGetLayoutInflater();

    LoaderManager superGetLoaderManager();

    String superGetLocalClassName();

    Executor superGetMainExecutor();

    Looper superGetMainLooper();

    MediaController superGetMediaController();

    MenuInflater superGetMenuInflater();

    File superGetNoBackupFilesDir();

    File superGetObbDir();

    File[] superGetObbDirs();

    OnBackInvokedDispatcher superGetOnBackInvokedDispatcher();

    String superGetOpPackageName();

    String superGetPackageCodePath();

    PackageManager superGetPackageManager();

    String superGetPackageName();

    String superGetPackageResourcePath();

    ContextParams superGetParams();

    Activity superGetParent();

    Intent superGetParentActivityIntent();

    SharedPreferences superGetPreferences(int i6);

    Uri superGetReferrer();

    int superGetRequestedOrientation();

    Resources superGetResources();

    SearchEvent superGetSearchEvent();

    SharedPreferences superGetSharedPreferences(String str, int i6);

    SplashScreen superGetSplashScreen();

    Object superGetSystemService(String str);

    String superGetSystemServiceName(Class<?> cls);

    int superGetTaskId();

    Resources.Theme superGetTheme();

    CharSequence superGetTitle();

    int superGetTitleColor();

    VoiceInteractor superGetVoiceInteractor();

    int superGetVolumeControlStream();

    Drawable superGetWallpaper();

    int superGetWallpaperDesiredMinimumHeight();

    int superGetWallpaperDesiredMinimumWidth();

    Window superGetWindow();

    WindowManager superGetWindowManager();

    void superGrantUriPermission(String str, Uri uri, int i6);

    boolean superHasWindowFocus();

    void superInvalidateOptionsMenu();

    boolean superIsActivityTransitionRunning();

    boolean superIsChangingConfigurations();

    boolean superIsChild();

    boolean superIsDestroyed();

    boolean superIsDeviceProtectedStorage();

    boolean superIsFinishing();

    boolean superIsImmersive();

    boolean superIsInMultiWindowMode();

    boolean superIsInPictureInPictureMode();

    boolean superIsLaunchedFromBubble();

    boolean superIsLocalVoiceInteractionSupported();

    boolean superIsRestricted();

    boolean superIsTaskRoot();

    boolean superIsUiContext();

    boolean superIsVoiceInteraction();

    boolean superIsVoiceInteractionRoot();

    Cursor superManagedQuery(Uri uri, String[] strArr, String str, String[] strArr2, String str2);

    boolean superMoveDatabaseFrom(Context context, String str);

    boolean superMoveSharedPreferencesFrom(Context context, String str);

    boolean superMoveTaskToBack(boolean z5);

    boolean superNavigateUpTo(Intent intent);

    boolean superNavigateUpToFromChild(Activity activity, Intent intent);

    void superOnActionModeFinished(ActionMode actionMode);

    void superOnActionModeStarted(ActionMode actionMode);

    void superOnActivityReenter(int i6, Intent intent);

    void superOnActivityResult(int i6, int i7, Intent intent);

    void superOnApplyThemeResource(Resources.Theme theme, int i6, boolean z5);

    void superOnAttachFragment(Fragment fragment);

    void superOnAttachedToWindow();

    void superOnBackPressed();

    void superOnChildTitleChanged(Activity activity, CharSequence charSequence);

    void superOnConfigurationChanged(Configuration configuration);

    void superOnContentChanged();

    boolean superOnContextItemSelected(MenuItem menuItem);

    void superOnContextMenuClosed(Menu menu);

    void superOnCreate(Bundle bundle);

    void superOnCreate(Bundle bundle, PersistableBundle persistableBundle);

    void superOnCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo);

    CharSequence superOnCreateDescription();

    Dialog superOnCreateDialog(int i6);

    Dialog superOnCreateDialog(int i6, Bundle bundle);

    void superOnCreateNavigateUpTaskStack(TaskStackBuilder taskStackBuilder);

    boolean superOnCreateOptionsMenu(Menu menu);

    boolean superOnCreatePanelMenu(int i6, Menu menu);

    View superOnCreatePanelView(int i6);

    boolean superOnCreateThumbnail(Bitmap bitmap, Canvas canvas);

    View superOnCreateView(View view, String str, Context context, AttributeSet attributeSet);

    View superOnCreateView(String str, Context context, AttributeSet attributeSet);

    void superOnDestroy();

    void superOnDetachedFromWindow();

    void superOnEnterAnimationComplete();

    boolean superOnGenericMotionEvent(MotionEvent motionEvent);

    void superOnGetDirectActions(CancellationSignal cancellationSignal, Consumer<List<DirectAction>> consumer);

    boolean superOnKeyDown(int i6, KeyEvent keyEvent);

    boolean superOnKeyLongPress(int i6, KeyEvent keyEvent);

    boolean superOnKeyMultiple(int i6, int i7, KeyEvent keyEvent);

    boolean superOnKeyShortcut(int i6, KeyEvent keyEvent);

    boolean superOnKeyUp(int i6, KeyEvent keyEvent);

    void superOnLocalVoiceInteractionStarted();

    void superOnLocalVoiceInteractionStopped();

    void superOnLowMemory();

    boolean superOnMenuItemSelected(int i6, MenuItem menuItem);

    boolean superOnMenuOpened(int i6, Menu menu);

    void superOnMultiWindowModeChanged(boolean z5);

    void superOnMultiWindowModeChanged(boolean z5, Configuration configuration);

    boolean superOnNavigateUp();

    boolean superOnNavigateUpFromChild(Activity activity);

    void superOnNewIntent(Intent intent);

    boolean superOnOptionsItemSelected(MenuItem menuItem);

    void superOnOptionsMenuClosed(Menu menu);

    void superOnPanelClosed(int i6, Menu menu);

    void superOnPause();

    void superOnPerformDirectAction(String str, Bundle bundle, CancellationSignal cancellationSignal, Consumer<Bundle> consumer);

    void superOnPictureInPictureModeChanged(boolean z5);

    void superOnPictureInPictureModeChanged(boolean z5, Configuration configuration);

    boolean superOnPictureInPictureRequested();

    void superOnPictureInPictureUiStateChanged(PictureInPictureUiState pictureInPictureUiState);

    void superOnPointerCaptureChanged(boolean z5);

    void superOnPostCreate(Bundle bundle);

    void superOnPostCreate(Bundle bundle, PersistableBundle persistableBundle);

    void superOnPostResume();

    void superOnPrepareDialog(int i6, Dialog dialog);

    void superOnPrepareDialog(int i6, Dialog dialog, Bundle bundle);

    void superOnPrepareNavigateUpTaskStack(TaskStackBuilder taskStackBuilder);

    boolean superOnPrepareOptionsMenu(Menu menu);

    boolean superOnPreparePanel(int i6, View view, Menu menu);

    void superOnProvideAssistContent(AssistContent assistContent);

    void superOnProvideAssistData(Bundle bundle);

    void superOnProvideKeyboardShortcuts(List<KeyboardShortcutGroup> list, Menu menu, int i6);

    Uri superOnProvideReferrer();

    void superOnRequestPermissionsResult(int i6, String[] strArr, int[] iArr);

    void superOnRestart();

    void superOnRestoreInstanceState(Bundle bundle);

    void superOnRestoreInstanceState(Bundle bundle, PersistableBundle persistableBundle);

    void superOnResume();

    Object superOnRetainNonConfigurationInstance();

    void superOnSaveInstanceState(Bundle bundle);

    void superOnSaveInstanceState(Bundle bundle, PersistableBundle persistableBundle);

    boolean superOnSearchRequested();

    boolean superOnSearchRequested(SearchEvent searchEvent);

    void superOnStart();

    void superOnStateNotSaved();

    void superOnStop();

    void superOnTitleChanged(CharSequence charSequence, int i6);

    void superOnTopResumedActivityChanged(boolean z5);

    boolean superOnTouchEvent(MotionEvent motionEvent);

    boolean superOnTrackballEvent(MotionEvent motionEvent);

    void superOnTrimMemory(int i6);

    void superOnUserInteraction();

    void superOnUserLeaveHint();

    void superOnVisibleBehindCanceled();

    void superOnWindowAttributesChanged(WindowManager.LayoutParams layoutParams);

    void superOnWindowFocusChanged(boolean z5);

    ActionMode superOnWindowStartingActionMode(ActionMode.Callback callback);

    ActionMode superOnWindowStartingActionMode(ActionMode.Callback callback, int i6);

    void superOpenContextMenu(View view);

    FileInputStream superOpenFileInput(String str);

    FileOutputStream superOpenFileOutput(String str, int i6);

    void superOpenOptionsMenu();

    SQLiteDatabase superOpenOrCreateDatabase(String str, int i6, SQLiteDatabase.CursorFactory cursorFactory);

    SQLiteDatabase superOpenOrCreateDatabase(String str, int i6, SQLiteDatabase.CursorFactory cursorFactory, DatabaseErrorHandler databaseErrorHandler);

    void superOverridePendingTransition(int i6, int i7);

    void superOverridePendingTransition(int i6, int i7, int i8);

    Drawable superPeekWallpaper();

    void superPostponeEnterTransition();

    void superRecreate();

    void superRegisterActivityLifecycleCallbacks(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks);

    void superRegisterComponentCallbacks(ComponentCallbacks componentCallbacks);

    void superRegisterForContextMenu(View view);

    Intent superRegisterReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter);

    Intent superRegisterReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, int i6);

    Intent superRegisterReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler);

    Intent superRegisterReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler, int i6);

    boolean superReleaseInstance();

    void superRemoveDialog(int i6);

    void superRemoveStickyBroadcast(Intent intent);

    void superRemoveStickyBroadcastAsUser(Intent intent, UserHandle userHandle);

    void superReportFullyDrawn();

    DragAndDropPermissions superRequestDragAndDropPermissions(DragEvent dragEvent);

    void superRequestPermissions(String[] strArr, int i6);

    void superRequestShowKeyboardShortcuts();

    boolean superRequestVisibleBehind(boolean z5);

    boolean superRequestWindowFeature(int i6);

    <T extends View> T superRequireViewById(int i6);

    void superRevokeSelfPermissionOnKill(String str);

    void superRevokeSelfPermissionsOnKill(Collection<String> collection);

    void superRevokeUriPermission(Uri uri, int i6);

    void superRevokeUriPermission(String str, Uri uri, int i6);

    void superRunOnUiThread(Runnable runnable);

    void superSendBroadcast(Intent intent);

    void superSendBroadcast(Intent intent, String str);

    void superSendBroadcastAsUser(Intent intent, UserHandle userHandle);

    void superSendBroadcastAsUser(Intent intent, UserHandle userHandle, String str);

    void superSendBroadcastWithMultiplePermissions(Intent intent, String[] strArr);

    void superSendOrderedBroadcast(Intent intent, int i6, String str, String str2, BroadcastReceiver broadcastReceiver, Handler handler, String str3, Bundle bundle, Bundle bundle2);

    void superSendOrderedBroadcast(Intent intent, String str);

    void superSendOrderedBroadcast(Intent intent, String str, BroadcastReceiver broadcastReceiver, Handler handler, int i6, String str2, Bundle bundle);

    void superSendOrderedBroadcast(Intent intent, String str, String str2, BroadcastReceiver broadcastReceiver, Handler handler, int i6, String str3, Bundle bundle);

    void superSendOrderedBroadcastAsUser(Intent intent, UserHandle userHandle, String str, BroadcastReceiver broadcastReceiver, Handler handler, int i6, String str2, Bundle bundle);

    void superSendStickyBroadcast(Intent intent);

    void superSendStickyBroadcast(Intent intent, Bundle bundle);

    void superSendStickyBroadcastAsUser(Intent intent, UserHandle userHandle);

    void superSendStickyOrderedBroadcast(Intent intent, BroadcastReceiver broadcastReceiver, Handler handler, int i6, String str, Bundle bundle);

    void superSendStickyOrderedBroadcastAsUser(Intent intent, UserHandle userHandle, BroadcastReceiver broadcastReceiver, Handler handler, int i6, String str, Bundle bundle);

    void superSetActionBar(Toolbar toolbar);

    void superSetContentTransitionManager(TransitionManager transitionManager);

    void superSetContentView(int i6);

    void superSetContentView(View view);

    void superSetContentView(View view, ViewGroup.LayoutParams layoutParams);

    void superSetDefaultKeyMode(int i6);

    void superSetEnterSharedElementCallback(SharedElementCallback sharedElementCallback);

    void superSetExitSharedElementCallback(SharedElementCallback sharedElementCallback);

    void superSetFeatureDrawable(int i6, Drawable drawable);

    void superSetFeatureDrawableAlpha(int i6, int i7);

    void superSetFeatureDrawableResource(int i6, int i7);

    void superSetFeatureDrawableUri(int i6, Uri uri);

    void superSetFinishOnTouchOutside(boolean z5);

    void superSetImmersive(boolean z5);

    void superSetInheritShowWhenLocked(boolean z5);

    void superSetIntent(Intent intent);

    void superSetLocusContext(LocusId locusId, Bundle bundle);

    void superSetMediaController(MediaController mediaController);

    void superSetProgress(int i6);

    void superSetProgressBarIndeterminate(boolean z5);

    void superSetProgressBarIndeterminateVisibility(boolean z5);

    void superSetProgressBarVisibility(boolean z5);

    void superSetRecentsScreenshotEnabled(boolean z5);

    void superSetRequestedOrientation(int i6);

    void superSetResult(int i6);

    void superSetResult(int i6, Intent intent);

    void superSetSecondaryProgress(int i6);

    void superSetShouldDockBigOverlays(boolean z5);

    void superSetShowWhenLocked(boolean z5);

    void superSetTaskDescription(ActivityManager.TaskDescription taskDescription);

    void superSetTheme(int i6);

    void superSetTheme(Resources.Theme theme);

    void superSetTitle(int i6);

    void superSetTitle(CharSequence charSequence);

    void superSetTitleColor(int i6);

    boolean superSetTranslucent(boolean z5);

    void superSetTurnScreenOn(boolean z5);

    void superSetVisible(boolean z5);

    void superSetVolumeControlStream(int i6);

    void superSetVrModeEnabled(boolean z5, ComponentName componentName);

    void superSetWallpaper(Bitmap bitmap);

    void superSetWallpaper(InputStream inputStream);

    boolean superShouldDockBigOverlays();

    boolean superShouldShowRequestPermissionRationale(String str);

    boolean superShouldUpRecreateTask(Intent intent);

    boolean superShowAssist(Bundle bundle);

    void superShowDialog(int i6);

    boolean superShowDialog(int i6, Bundle bundle);

    void superShowLockTaskEscapeMessage();

    ActionMode superStartActionMode(ActionMode.Callback callback);

    ActionMode superStartActionMode(ActionMode.Callback callback, int i6);

    void superStartActivities(Intent[] intentArr);

    void superStartActivities(Intent[] intentArr, Bundle bundle);

    void superStartActivity(Intent intent);

    void superStartActivity(Intent intent, Bundle bundle);

    void superStartActivityForResult(Intent intent, int i6);

    void superStartActivityForResult(Intent intent, int i6, Bundle bundle);

    void superStartActivityFromChild(Activity activity, Intent intent, int i6);

    void superStartActivityFromChild(Activity activity, Intent intent, int i6, Bundle bundle);

    void superStartActivityFromFragment(Fragment fragment, Intent intent, int i6);

    void superStartActivityFromFragment(Fragment fragment, Intent intent, int i6, Bundle bundle);

    boolean superStartActivityIfNeeded(Intent intent, int i6);

    boolean superStartActivityIfNeeded(Intent intent, int i6, Bundle bundle);

    ComponentName superStartForegroundService(Intent intent);

    boolean superStartInstrumentation(ComponentName componentName, String str, Bundle bundle);

    void superStartIntentSender(IntentSender intentSender, Intent intent, int i6, int i7, int i8);

    void superStartIntentSender(IntentSender intentSender, Intent intent, int i6, int i7, int i8, Bundle bundle);

    void superStartIntentSenderForResult(IntentSender intentSender, int i6, Intent intent, int i7, int i8, int i9);

    void superStartIntentSenderForResult(IntentSender intentSender, int i6, Intent intent, int i7, int i8, int i9, Bundle bundle);

    void superStartIntentSenderFromChild(Activity activity, IntentSender intentSender, int i6, Intent intent, int i7, int i8, int i9);

    void superStartIntentSenderFromChild(Activity activity, IntentSender intentSender, int i6, Intent intent, int i7, int i8, int i9, Bundle bundle);

    void superStartLocalVoiceInteraction(Bundle bundle);

    void superStartLockTask();

    void superStartManagingCursor(Cursor cursor);

    boolean superStartNextMatchingActivity(Intent intent);

    boolean superStartNextMatchingActivity(Intent intent, Bundle bundle);

    void superStartPostponedEnterTransition();

    void superStartSearch(String str, boolean z5, Bundle bundle, boolean z6);

    ComponentName superStartService(Intent intent);

    void superStopLocalVoiceInteraction();

    void superStopLockTask();

    void superStopManagingCursor(Cursor cursor);

    boolean superStopService(Intent intent);

    void superTakeKeyEvents(boolean z5);

    void superTriggerSearch(String str, Bundle bundle);

    void superUnbindService(ServiceConnection serviceConnection);

    void superUnregisterActivityLifecycleCallbacks(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks);

    void superUnregisterComponentCallbacks(ComponentCallbacks componentCallbacks);

    void superUnregisterForContextMenu(View view);

    void superUnregisterReceiver(BroadcastReceiver broadcastReceiver);

    void superUpdateServiceGroup(ServiceConnection serviceConnection, int i6, int i7);

    void takeKeyEvents(boolean z5);

    void triggerSearch(String str, Bundle bundle);

    void unbindService(ServiceConnection serviceConnection);

    void unregisterActivityLifecycleCallbacks(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks);

    void unregisterComponentCallbacks(ComponentCallbacks componentCallbacks);

    void unregisterForContextMenu(View view);

    void unregisterReceiver(BroadcastReceiver broadcastReceiver);

    void updateServiceGroup(ServiceConnection serviceConnection, int i6, int i7);
}
