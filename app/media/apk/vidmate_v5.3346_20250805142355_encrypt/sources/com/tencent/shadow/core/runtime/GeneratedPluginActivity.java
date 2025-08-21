package com.tencent.shadow.core.runtime;

import android.annotation.SuppressLint;
import android.app.ActionBar;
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
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.LocusId;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.media.session.MediaController;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.PersistableBundle;
import android.transition.Scene;
import android.transition.TransitionManager;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.ContextMenu;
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
import com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.List;
import java.util.function.Consumer;
@SuppressLint({"NullableProblems", "deprecation"})
/* loaded from: classes.dex */
public abstract class GeneratedPluginActivity extends ShadowContext implements Window.Callback, KeyEvent.Callback {
    public GeneratedHostActivityDelegator hostActivityDelegator;

    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        this.hostActivityDelegator.addContentView(view, layoutParams);
    }

    public void closeContextMenu() {
        this.hostActivityDelegator.closeContextMenu();
    }

    public void closeOptionsMenu() {
        this.hostActivityDelegator.closeOptionsMenu();
    }

    public PendingIntent createPendingResult(int i6, Intent intent, int i7) {
        return this.hostActivityDelegator.createPendingResult(i6, intent, i7);
    }

    public void dismissDialog(int i6) {
        this.hostActivityDelegator.dismissDialog(i6);
    }

    public void dismissKeyboardShortcutsHelper() {
        this.hostActivityDelegator.dismissKeyboardShortcutsHelper();
    }

    @Override // android.view.Window.Callback
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        return this.hostActivityDelegator.superDispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return this.hostActivityDelegator.superDispatchKeyEvent(keyEvent);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        return this.hostActivityDelegator.superDispatchKeyShortcutEvent(keyEvent);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return this.hostActivityDelegator.superDispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.hostActivityDelegator.superDispatchTouchEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        return this.hostActivityDelegator.superDispatchTrackballEvent(motionEvent);
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        this.hostActivityDelegator.dump(str, fileDescriptor, printWriter, strArr);
    }

    public <T extends View> T findViewById(int i6) {
        return (T) this.hostActivityDelegator.findViewById(i6);
    }

    public void finish() {
        this.hostActivityDelegator.superFinish();
    }

    public void finishActivity(int i6) {
        this.hostActivityDelegator.finishActivity(i6);
    }

    public abstract void finishActivityFromChild(ShadowActivity shadowActivity, int i6);

    public void finishAffinity() {
        this.hostActivityDelegator.finishAffinity();
    }

    public void finishAfterTransition() {
        this.hostActivityDelegator.finishAfterTransition();
    }

    public void finishAndRemoveTask() {
        this.hostActivityDelegator.finishAndRemoveTask();
    }

    public abstract void finishFromChild(ShadowActivity shadowActivity);

    public ActionBar getActionBar() {
        return this.hostActivityDelegator.getActionBar();
    }

    public abstract ShadowApplication getApplication();

    public ComponentName getCallingActivity() {
        return this.hostActivityDelegator.superGetCallingActivity();
    }

    public String getCallingPackage() {
        return this.hostActivityDelegator.getCallingPackage();
    }

    public int getChangingConfigurations() {
        return this.hostActivityDelegator.getChangingConfigurations();
    }

    public ComponentName getComponentName() {
        return this.hostActivityDelegator.getComponentName();
    }

    public Scene getContentScene() {
        return this.hostActivityDelegator.getContentScene();
    }

    public TransitionManager getContentTransitionManager() {
        return this.hostActivityDelegator.getContentTransitionManager();
    }

    public View getCurrentFocus() {
        return this.hostActivityDelegator.getCurrentFocus();
    }

    public FragmentManager getFragmentManager() {
        return this.hostActivityDelegator.getFragmentManager();
    }

    public Intent getIntent() {
        return this.hostActivityDelegator.getIntent();
    }

    public Object getLastNonConfigurationInstance() {
        return this.hostActivityDelegator.getLastNonConfigurationInstance();
    }

    public LayoutInflater getLayoutInflater() {
        return this.hostActivityDelegator.superGetLayoutInflater();
    }

    public LoaderManager getLoaderManager() {
        return this.hostActivityDelegator.getLoaderManager();
    }

    public String getLocalClassName() {
        return this.hostActivityDelegator.getLocalClassName();
    }

    public MediaController getMediaController() {
        return this.hostActivityDelegator.getMediaController();
    }

    public MenuInflater getMenuInflater() {
        return this.hostActivityDelegator.getMenuInflater();
    }

    public OnBackInvokedDispatcher getOnBackInvokedDispatcher() {
        return this.hostActivityDelegator.getOnBackInvokedDispatcher();
    }

    public abstract ShadowActivity getParent();

    public Intent getParentActivityIntent() {
        return this.hostActivityDelegator.getParentActivityIntent();
    }

    public SharedPreferences getPreferences(int i6) {
        return this.hostActivityDelegator.getPreferences(i6);
    }

    public Uri getReferrer() {
        return this.hostActivityDelegator.getReferrer();
    }

    public int getRequestedOrientation() {
        return this.hostActivityDelegator.getRequestedOrientation();
    }

    public SearchEvent getSearchEvent() {
        return this.hostActivityDelegator.getSearchEvent();
    }

    public SplashScreen getSplashScreen() {
        return this.hostActivityDelegator.getSplashScreen();
    }

    public int getTaskId() {
        return this.hostActivityDelegator.getTaskId();
    }

    public CharSequence getTitle() {
        return this.hostActivityDelegator.getTitle();
    }

    public int getTitleColor() {
        return this.hostActivityDelegator.getTitleColor();
    }

    public VoiceInteractor getVoiceInteractor() {
        return this.hostActivityDelegator.getVoiceInteractor();
    }

    public int getVolumeControlStream() {
        return this.hostActivityDelegator.getVolumeControlStream();
    }

    public Window getWindow() {
        return this.hostActivityDelegator.getWindow();
    }

    public WindowManager getWindowManager() {
        return this.hostActivityDelegator.getWindowManager();
    }

    public boolean hasWindowFocus() {
        return this.hostActivityDelegator.hasWindowFocus();
    }

    public void invalidateOptionsMenu() {
        this.hostActivityDelegator.invalidateOptionsMenu();
    }

    public boolean isActivityTransitionRunning() {
        return this.hostActivityDelegator.isActivityTransitionRunning();
    }

    public boolean isChangingConfigurations() {
        return this.hostActivityDelegator.superIsChangingConfigurations();
    }

    public boolean isChild() {
        return this.hostActivityDelegator.isChild();
    }

    public boolean isDestroyed() {
        return this.hostActivityDelegator.isDestroyed();
    }

    public boolean isFinishing() {
        return this.hostActivityDelegator.isFinishing();
    }

    public boolean isImmersive() {
        return this.hostActivityDelegator.isImmersive();
    }

    public boolean isInMultiWindowMode() {
        return this.hostActivityDelegator.isInMultiWindowMode();
    }

    public boolean isInPictureInPictureMode() {
        return this.hostActivityDelegator.isInPictureInPictureMode();
    }

    public boolean isLaunchedFromBubble() {
        return this.hostActivityDelegator.isLaunchedFromBubble();
    }

    public boolean isLocalVoiceInteractionSupported() {
        return this.hostActivityDelegator.isLocalVoiceInteractionSupported();
    }

    public boolean isTaskRoot() {
        return this.hostActivityDelegator.isTaskRoot();
    }

    public boolean isVoiceInteraction() {
        return this.hostActivityDelegator.isVoiceInteraction();
    }

    public boolean isVoiceInteractionRoot() {
        return this.hostActivityDelegator.isVoiceInteractionRoot();
    }

    public Cursor managedQuery(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return this.hostActivityDelegator.managedQuery(uri, strArr, str, strArr2, str2);
    }

    public boolean moveTaskToBack(boolean z5) {
        return this.hostActivityDelegator.moveTaskToBack(z5);
    }

    public boolean navigateUpTo(Intent intent) {
        return this.hostActivityDelegator.navigateUpTo(intent);
    }

    public abstract boolean navigateUpToFromChild(ShadowActivity shadowActivity, Intent intent);

    @Override // android.view.Window.Callback
    public void onActionModeFinished(ActionMode actionMode) {
        this.hostActivityDelegator.superOnActionModeFinished(actionMode);
    }

    @Override // android.view.Window.Callback
    public void onActionModeStarted(ActionMode actionMode) {
        this.hostActivityDelegator.superOnActionModeStarted(actionMode);
    }

    public void onActivityReenter(int i6, Intent intent) {
        this.hostActivityDelegator.superOnActivityReenter(i6, intent);
    }

    public void onActivityResult(int i6, int i7, Intent intent) {
        this.hostActivityDelegator.superOnActivityResult(i6, i7, intent);
    }

    @Override // android.view.ContextThemeWrapper
    public void onApplyThemeResource(Resources.Theme theme, int i6, boolean z5) {
        this.hostActivityDelegator.superOnApplyThemeResource(theme, i6, z5);
    }

    public void onAttachFragment(Fragment fragment) {
        this.hostActivityDelegator.superOnAttachFragment(fragment);
    }

    @Override // android.view.Window.Callback
    public void onAttachedToWindow() {
        this.hostActivityDelegator.superOnAttachedToWindow();
    }

    public void onBackPressed() {
        this.hostActivityDelegator.superOnBackPressed();
    }

    public abstract void onChildTitleChanged(ShadowActivity shadowActivity, CharSequence charSequence);

    public void onConfigurationChanged(Configuration configuration) {
        this.hostActivityDelegator.superOnConfigurationChanged(configuration);
    }

    @Override // android.view.Window.Callback
    public void onContentChanged() {
        this.hostActivityDelegator.superOnContentChanged();
    }

    public boolean onContextItemSelected(MenuItem menuItem) {
        return this.hostActivityDelegator.superOnContextItemSelected(menuItem);
    }

    public void onContextMenuClosed(Menu menu) {
        this.hostActivityDelegator.superOnContextMenuClosed(menu);
    }

    public void onCreate(Bundle bundle, PersistableBundle persistableBundle) {
        this.hostActivityDelegator.superOnCreate(bundle, persistableBundle);
    }

    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        this.hostActivityDelegator.superOnCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    public CharSequence onCreateDescription() {
        return this.hostActivityDelegator.superOnCreateDescription();
    }

    public Dialog onCreateDialog(int i6) {
        return this.hostActivityDelegator.superOnCreateDialog(i6);
    }

    public void onCreateNavigateUpTaskStack(TaskStackBuilder taskStackBuilder) {
        this.hostActivityDelegator.superOnCreateNavigateUpTaskStack(taskStackBuilder);
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        return this.hostActivityDelegator.superOnCreateOptionsMenu(menu);
    }

    @Override // android.view.Window.Callback
    public boolean onCreatePanelMenu(int i6, Menu menu) {
        return this.hostActivityDelegator.superOnCreatePanelMenu(i6, menu);
    }

    @Override // android.view.Window.Callback
    public View onCreatePanelView(int i6) {
        return this.hostActivityDelegator.superOnCreatePanelView(i6);
    }

    public boolean onCreateThumbnail(Bitmap bitmap, Canvas canvas) {
        return this.hostActivityDelegator.superOnCreateThumbnail(bitmap, canvas);
    }

    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return this.hostActivityDelegator.superOnCreateView(str, context, attributeSet);
    }

    public void onDestroy() {
        this.hostActivityDelegator.superOnDestroy();
    }

    @Override // android.view.Window.Callback
    public void onDetachedFromWindow() {
        this.hostActivityDelegator.superOnDetachedFromWindow();
    }

    public void onEnterAnimationComplete() {
        this.hostActivityDelegator.superOnEnterAnimationComplete();
    }

    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        return this.hostActivityDelegator.superOnGenericMotionEvent(motionEvent);
    }

    public void onGetDirectActions(CancellationSignal cancellationSignal, Consumer<List<DirectAction>> consumer) {
        this.hostActivityDelegator.superOnGetDirectActions(cancellationSignal, consumer);
    }

    @Override // android.view.KeyEvent.Callback
    public boolean onKeyDown(int i6, KeyEvent keyEvent) {
        return this.hostActivityDelegator.superOnKeyDown(i6, keyEvent);
    }

    @Override // android.view.KeyEvent.Callback
    public boolean onKeyLongPress(int i6, KeyEvent keyEvent) {
        return this.hostActivityDelegator.superOnKeyLongPress(i6, keyEvent);
    }

    @Override // android.view.KeyEvent.Callback
    public boolean onKeyMultiple(int i6, int i7, KeyEvent keyEvent) {
        return this.hostActivityDelegator.superOnKeyMultiple(i6, i7, keyEvent);
    }

    public boolean onKeyShortcut(int i6, KeyEvent keyEvent) {
        return this.hostActivityDelegator.superOnKeyShortcut(i6, keyEvent);
    }

    @Override // android.view.KeyEvent.Callback
    public boolean onKeyUp(int i6, KeyEvent keyEvent) {
        return this.hostActivityDelegator.superOnKeyUp(i6, keyEvent);
    }

    public void onLocalVoiceInteractionStarted() {
        this.hostActivityDelegator.superOnLocalVoiceInteractionStarted();
    }

    public void onLocalVoiceInteractionStopped() {
        this.hostActivityDelegator.superOnLocalVoiceInteractionStopped();
    }

    public void onLowMemory() {
        this.hostActivityDelegator.superOnLowMemory();
    }

    @Override // android.view.Window.Callback
    public boolean onMenuItemSelected(int i6, MenuItem menuItem) {
        return this.hostActivityDelegator.superOnMenuItemSelected(i6, menuItem);
    }

    @Override // android.view.Window.Callback
    public boolean onMenuOpened(int i6, Menu menu) {
        return this.hostActivityDelegator.superOnMenuOpened(i6, menu);
    }

    public void onMultiWindowModeChanged(boolean z5) {
        this.hostActivityDelegator.superOnMultiWindowModeChanged(z5);
    }

    public boolean onNavigateUp() {
        return this.hostActivityDelegator.superOnNavigateUp();
    }

    public abstract boolean onNavigateUpFromChild(ShadowActivity shadowActivity);

    public void onNewIntent(Intent intent) {
        this.hostActivityDelegator.superOnNewIntent(intent);
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        return this.hostActivityDelegator.superOnOptionsItemSelected(menuItem);
    }

    public void onOptionsMenuClosed(Menu menu) {
        this.hostActivityDelegator.superOnOptionsMenuClosed(menu);
    }

    @Override // android.view.Window.Callback
    public void onPanelClosed(int i6, Menu menu) {
        this.hostActivityDelegator.superOnPanelClosed(i6, menu);
    }

    public void onPause() {
        this.hostActivityDelegator.superOnPause();
    }

    public void onPerformDirectAction(String str, Bundle bundle, CancellationSignal cancellationSignal, Consumer<Bundle> consumer) {
        this.hostActivityDelegator.superOnPerformDirectAction(str, bundle, cancellationSignal, consumer);
    }

    public void onPictureInPictureModeChanged(boolean z5) {
        this.hostActivityDelegator.superOnPictureInPictureModeChanged(z5);
    }

    public boolean onPictureInPictureRequested() {
        return this.hostActivityDelegator.superOnPictureInPictureRequested();
    }

    public void onPictureInPictureUiStateChanged(PictureInPictureUiState pictureInPictureUiState) {
        this.hostActivityDelegator.superOnPictureInPictureUiStateChanged(pictureInPictureUiState);
    }

    @Override // android.view.Window.Callback
    public void onPointerCaptureChanged(boolean z5) {
        this.hostActivityDelegator.superOnPointerCaptureChanged(z5);
    }

    public void onPostCreate(Bundle bundle, PersistableBundle persistableBundle) {
        this.hostActivityDelegator.superOnPostCreate(bundle, persistableBundle);
    }

    public void onPostResume() {
        this.hostActivityDelegator.superOnPostResume();
    }

    public void onPrepareDialog(int i6, Dialog dialog) {
        this.hostActivityDelegator.superOnPrepareDialog(i6, dialog);
    }

    public void onPrepareNavigateUpTaskStack(TaskStackBuilder taskStackBuilder) {
        this.hostActivityDelegator.superOnPrepareNavigateUpTaskStack(taskStackBuilder);
    }

    public boolean onPrepareOptionsMenu(Menu menu) {
        return this.hostActivityDelegator.superOnPrepareOptionsMenu(menu);
    }

    @Override // android.view.Window.Callback
    public boolean onPreparePanel(int i6, View view, Menu menu) {
        return this.hostActivityDelegator.superOnPreparePanel(i6, view, menu);
    }

    public void onProvideAssistContent(AssistContent assistContent) {
        this.hostActivityDelegator.superOnProvideAssistContent(assistContent);
    }

    public void onProvideAssistData(Bundle bundle) {
        this.hostActivityDelegator.superOnProvideAssistData(bundle);
    }

    @Override // android.view.Window.Callback
    public void onProvideKeyboardShortcuts(List<KeyboardShortcutGroup> list, Menu menu, int i6) {
        this.hostActivityDelegator.superOnProvideKeyboardShortcuts(list, menu, i6);
    }

    public Uri onProvideReferrer() {
        return this.hostActivityDelegator.superOnProvideReferrer();
    }

    public void onRequestPermissionsResult(int i6, String[] strArr, int[] iArr) {
        this.hostActivityDelegator.superOnRequestPermissionsResult(i6, strArr, iArr);
    }

    public void onRestart() {
        this.hostActivityDelegator.superOnRestart();
    }

    public void onRestoreInstanceState(Bundle bundle, PersistableBundle persistableBundle) {
        this.hostActivityDelegator.superOnRestoreInstanceState(bundle, persistableBundle);
    }

    public void onResume() {
        this.hostActivityDelegator.superOnResume();
    }

    public Object onRetainNonConfigurationInstance() {
        return this.hostActivityDelegator.superOnRetainNonConfigurationInstance();
    }

    public void onSaveInstanceState(Bundle bundle, PersistableBundle persistableBundle) {
        this.hostActivityDelegator.superOnSaveInstanceState(bundle, persistableBundle);
    }

    @Override // android.view.Window.Callback
    public boolean onSearchRequested() {
        return this.hostActivityDelegator.superOnSearchRequested();
    }

    public void onStart() {
        this.hostActivityDelegator.superOnStart();
    }

    public void onStateNotSaved() {
        this.hostActivityDelegator.superOnStateNotSaved();
    }

    public void onStop() {
        this.hostActivityDelegator.superOnStop();
    }

    public void onTitleChanged(CharSequence charSequence, int i6) {
        this.hostActivityDelegator.superOnTitleChanged(charSequence, i6);
    }

    public void onTopResumedActivityChanged(boolean z5) {
        this.hostActivityDelegator.superOnTopResumedActivityChanged(z5);
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.hostActivityDelegator.superOnTouchEvent(motionEvent);
    }

    public boolean onTrackballEvent(MotionEvent motionEvent) {
        return this.hostActivityDelegator.superOnTrackballEvent(motionEvent);
    }

    public void onTrimMemory(int i6) {
        this.hostActivityDelegator.superOnTrimMemory(i6);
    }

    public void onUserInteraction() {
        this.hostActivityDelegator.superOnUserInteraction();
    }

    public void onUserLeaveHint() {
        this.hostActivityDelegator.superOnUserLeaveHint();
    }

    public void onVisibleBehindCanceled() {
        this.hostActivityDelegator.superOnVisibleBehindCanceled();
    }

    @Override // android.view.Window.Callback
    public void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        this.hostActivityDelegator.superOnWindowAttributesChanged(layoutParams);
    }

    @Override // android.view.Window.Callback
    public void onWindowFocusChanged(boolean z5) {
        this.hostActivityDelegator.superOnWindowFocusChanged(z5);
    }

    @Override // android.view.Window.Callback
    public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        return this.hostActivityDelegator.superOnWindowStartingActionMode(callback);
    }

    public void openContextMenu(View view) {
        this.hostActivityDelegator.openContextMenu(view);
    }

    public void openOptionsMenu() {
        this.hostActivityDelegator.openOptionsMenu();
    }

    public void overridePendingTransition(int i6, int i7) {
        this.hostActivityDelegator.overridePendingTransition(i6, i7);
    }

    public void postponeEnterTransition() {
        this.hostActivityDelegator.postponeEnterTransition();
    }

    public void recreate() {
        this.hostActivityDelegator.superRecreate();
    }

    public void registerActivityLifecycleCallbacks(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        this.hostActivityDelegator.registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
    }

    public void registerForContextMenu(View view) {
        this.hostActivityDelegator.registerForContextMenu(view);
    }

    public boolean releaseInstance() {
        return this.hostActivityDelegator.releaseInstance();
    }

    public void removeDialog(int i6) {
        this.hostActivityDelegator.removeDialog(i6);
    }

    public void reportFullyDrawn() {
        this.hostActivityDelegator.reportFullyDrawn();
    }

    public DragAndDropPermissions requestDragAndDropPermissions(DragEvent dragEvent) {
        return this.hostActivityDelegator.requestDragAndDropPermissions(dragEvent);
    }

    public void requestPermissions(String[] strArr, int i6) {
        this.hostActivityDelegator.requestPermissions(strArr, i6);
    }

    public void requestShowKeyboardShortcuts() {
        this.hostActivityDelegator.requestShowKeyboardShortcuts();
    }

    public boolean requestVisibleBehind(boolean z5) {
        return this.hostActivityDelegator.requestVisibleBehind(z5);
    }

    public boolean requestWindowFeature(int i6) {
        return this.hostActivityDelegator.requestWindowFeature(i6);
    }

    public <T extends View> T requireViewById(int i6) {
        return (T) this.hostActivityDelegator.requireViewById(i6);
    }

    public void runOnUiThread(Runnable runnable) {
        this.hostActivityDelegator.runOnUiThread(runnable);
    }

    public void setActionBar(Toolbar toolbar) {
        this.hostActivityDelegator.setActionBar(toolbar);
    }

    public void setContentTransitionManager(TransitionManager transitionManager) {
        this.hostActivityDelegator.setContentTransitionManager(transitionManager);
    }

    public void setContentView(View view) {
        this.hostActivityDelegator.setContentView(view);
    }

    public void setDefaultKeyMode(int i6) {
        this.hostActivityDelegator.setDefaultKeyMode(i6);
    }

    public void setEnterSharedElementCallback(SharedElementCallback sharedElementCallback) {
        this.hostActivityDelegator.setEnterSharedElementCallback(sharedElementCallback);
    }

    public void setExitSharedElementCallback(SharedElementCallback sharedElementCallback) {
        this.hostActivityDelegator.setExitSharedElementCallback(sharedElementCallback);
    }

    public void setFeatureDrawable(int i6, Drawable drawable) {
        this.hostActivityDelegator.setFeatureDrawable(i6, drawable);
    }

    public void setFeatureDrawableAlpha(int i6, int i7) {
        this.hostActivityDelegator.setFeatureDrawableAlpha(i6, i7);
    }

    public void setFeatureDrawableResource(int i6, int i7) {
        this.hostActivityDelegator.setFeatureDrawableResource(i6, i7);
    }

    public void setFeatureDrawableUri(int i6, Uri uri) {
        this.hostActivityDelegator.setFeatureDrawableUri(i6, uri);
    }

    public void setFinishOnTouchOutside(boolean z5) {
        this.hostActivityDelegator.setFinishOnTouchOutside(z5);
    }

    public void setImmersive(boolean z5) {
        this.hostActivityDelegator.setImmersive(z5);
    }

    public void setInheritShowWhenLocked(boolean z5) {
        this.hostActivityDelegator.setInheritShowWhenLocked(z5);
    }

    public void setIntent(Intent intent) {
        this.hostActivityDelegator.setIntent(intent);
    }

    public void setLocusContext(LocusId locusId, Bundle bundle) {
        this.hostActivityDelegator.setLocusContext(locusId, bundle);
    }

    public void setMediaController(MediaController mediaController) {
        this.hostActivityDelegator.setMediaController(mediaController);
    }

    public void setProgress(int i6) {
        this.hostActivityDelegator.setProgress(i6);
    }

    public void setProgressBarIndeterminate(boolean z5) {
        this.hostActivityDelegator.setProgressBarIndeterminate(z5);
    }

    public void setProgressBarIndeterminateVisibility(boolean z5) {
        this.hostActivityDelegator.setProgressBarIndeterminateVisibility(z5);
    }

    public void setProgressBarVisibility(boolean z5) {
        this.hostActivityDelegator.setProgressBarVisibility(z5);
    }

    public void setRecentsScreenshotEnabled(boolean z5) {
        this.hostActivityDelegator.setRecentsScreenshotEnabled(z5);
    }

    public void setRequestedOrientation(int i6) {
        this.hostActivityDelegator.setRequestedOrientation(i6);
    }

    public void setResult(int i6) {
        this.hostActivityDelegator.setResult(i6);
    }

    public void setSecondaryProgress(int i6) {
        this.hostActivityDelegator.setSecondaryProgress(i6);
    }

    public void setShouldDockBigOverlays(boolean z5) {
        this.hostActivityDelegator.setShouldDockBigOverlays(z5);
    }

    public void setShowWhenLocked(boolean z5) {
        this.hostActivityDelegator.setShowWhenLocked(z5);
    }

    public void setTaskDescription(ActivityManager.TaskDescription taskDescription) {
        this.hostActivityDelegator.setTaskDescription(taskDescription);
    }

    public void setTitle(int i6) {
        this.hostActivityDelegator.setTitle(i6);
    }

    public void setTitleColor(int i6) {
        this.hostActivityDelegator.setTitleColor(i6);
    }

    public boolean setTranslucent(boolean z5) {
        return this.hostActivityDelegator.setTranslucent(z5);
    }

    public void setTurnScreenOn(boolean z5) {
        this.hostActivityDelegator.setTurnScreenOn(z5);
    }

    public void setVisible(boolean z5) {
        this.hostActivityDelegator.setVisible(z5);
    }

    public void setVolumeControlStream(int i6) {
        this.hostActivityDelegator.setVolumeControlStream(i6);
    }

    public void setVrModeEnabled(boolean z5, ComponentName componentName) {
        this.hostActivityDelegator.setVrModeEnabled(z5, componentName);
    }

    public boolean shouldDockBigOverlays() {
        return this.hostActivityDelegator.shouldDockBigOverlays();
    }

    public boolean shouldShowRequestPermissionRationale(String str) {
        return this.hostActivityDelegator.shouldShowRequestPermissionRationale(str);
    }

    public boolean shouldUpRecreateTask(Intent intent) {
        return this.hostActivityDelegator.shouldUpRecreateTask(intent);
    }

    public boolean showAssist(Bundle bundle) {
        return this.hostActivityDelegator.showAssist(bundle);
    }

    public void showDialog(int i6) {
        this.hostActivityDelegator.showDialog(i6);
    }

    public void showLockTaskEscapeMessage() {
        this.hostActivityDelegator.showLockTaskEscapeMessage();
    }

    public ActionMode startActionMode(ActionMode.Callback callback) {
        return this.hostActivityDelegator.startActionMode(callback);
    }

    public void startActivityForResult(Intent intent, int i6, Bundle bundle) {
        this.hostActivityDelegator.startActivityForResult(intent, i6, bundle);
    }

    public abstract void startActivityFromChild(ShadowActivity shadowActivity, Intent intent, int i6);

    public abstract void startActivityFromChild(ShadowActivity shadowActivity, Intent intent, int i6, Bundle bundle);

    public void startActivityFromFragment(Fragment fragment, Intent intent, int i6) {
        this.hostActivityDelegator.startActivityFromFragment(fragment, intent, i6);
    }

    public boolean startActivityIfNeeded(Intent intent, int i6, Bundle bundle) {
        return this.hostActivityDelegator.startActivityIfNeeded(intent, i6, bundle);
    }

    public void startIntentSenderForResult(IntentSender intentSender, int i6, Intent intent, int i7, int i8, int i9) {
        this.hostActivityDelegator.startIntentSenderForResult(intentSender, i6, intent, i7, i8, i9);
    }

    public abstract void startIntentSenderFromChild(ShadowActivity shadowActivity, IntentSender intentSender, int i6, Intent intent, int i7, int i8, int i9);

    public abstract void startIntentSenderFromChild(ShadowActivity shadowActivity, IntentSender intentSender, int i6, Intent intent, int i7, int i8, int i9, Bundle bundle);

    public void startLocalVoiceInteraction(Bundle bundle) {
        this.hostActivityDelegator.startLocalVoiceInteraction(bundle);
    }

    public void startLockTask() {
        this.hostActivityDelegator.startLockTask();
    }

    public void startManagingCursor(Cursor cursor) {
        this.hostActivityDelegator.startManagingCursor(cursor);
    }

    public boolean startNextMatchingActivity(Intent intent) {
        return this.hostActivityDelegator.startNextMatchingActivity(intent);
    }

    public void startPostponedEnterTransition() {
        this.hostActivityDelegator.startPostponedEnterTransition();
    }

    public void startSearch(String str, boolean z5, Bundle bundle, boolean z6) {
        this.hostActivityDelegator.startSearch(str, z5, bundle, z6);
    }

    public void stopLocalVoiceInteraction() {
        this.hostActivityDelegator.stopLocalVoiceInteraction();
    }

    public void stopLockTask() {
        this.hostActivityDelegator.stopLockTask();
    }

    public void stopManagingCursor(Cursor cursor) {
        this.hostActivityDelegator.stopManagingCursor(cursor);
    }

    public void takeKeyEvents(boolean z5) {
        this.hostActivityDelegator.takeKeyEvents(z5);
    }

    public void triggerSearch(String str, Bundle bundle) {
        this.hostActivityDelegator.triggerSearch(str, bundle);
    }

    public void unregisterActivityLifecycleCallbacks(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        this.hostActivityDelegator.unregisterActivityLifecycleCallbacks(activityLifecycleCallbacks);
    }

    public void unregisterForContextMenu(View view) {
        this.hostActivityDelegator.unregisterForContextMenu(view);
    }

    public void onCreate(Bundle bundle) {
        this.hostActivityDelegator.superOnCreate(bundle);
    }

    public Dialog onCreateDialog(int i6, Bundle bundle) {
        return this.hostActivityDelegator.superOnCreateDialog(i6, bundle);
    }

    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return this.hostActivityDelegator.superOnCreateView(view, str, context, attributeSet);
    }

    public void onMultiWindowModeChanged(boolean z5, Configuration configuration) {
        this.hostActivityDelegator.superOnMultiWindowModeChanged(z5, configuration);
    }

    public void onPictureInPictureModeChanged(boolean z5, Configuration configuration) {
        this.hostActivityDelegator.superOnPictureInPictureModeChanged(z5, configuration);
    }

    public void onPostCreate(Bundle bundle) {
        this.hostActivityDelegator.superOnPostCreate(bundle);
    }

    public void onPrepareDialog(int i6, Dialog dialog, Bundle bundle) {
        this.hostActivityDelegator.superOnPrepareDialog(i6, dialog, bundle);
    }

    public void onRestoreInstanceState(Bundle bundle) {
        this.hostActivityDelegator.superOnRestoreInstanceState(bundle);
    }

    public void onSaveInstanceState(Bundle bundle) {
        this.hostActivityDelegator.superOnSaveInstanceState(bundle);
    }

    @Override // android.view.Window.Callback
    public boolean onSearchRequested(SearchEvent searchEvent) {
        return this.hostActivityDelegator.superOnSearchRequested(searchEvent);
    }

    @Override // android.view.Window.Callback
    public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i6) {
        return this.hostActivityDelegator.superOnWindowStartingActionMode(callback, i6);
    }

    public void overridePendingTransition(int i6, int i7, int i8) {
        this.hostActivityDelegator.overridePendingTransition(i6, i7, i8);
    }

    public void setContentView(int i6) {
        this.hostActivityDelegator.setContentView(i6);
    }

    public void setResult(int i6, Intent intent) {
        this.hostActivityDelegator.setResult(i6, intent);
    }

    public void setTitle(CharSequence charSequence) {
        this.hostActivityDelegator.setTitle(charSequence);
    }

    public boolean showDialog(int i6, Bundle bundle) {
        return this.hostActivityDelegator.showDialog(i6, bundle);
    }

    public ActionMode startActionMode(ActionMode.Callback callback, int i6) {
        return this.hostActivityDelegator.startActionMode(callback, i6);
    }

    public void startActivityForResult(Intent intent, int i6) {
        this.hostActivityDelegator.startActivityForResult(intent, i6);
    }

    public void startActivityFromFragment(Fragment fragment, Intent intent, int i6, Bundle bundle) {
        this.hostActivityDelegator.startActivityFromFragment(fragment, intent, i6, bundle);
    }

    public boolean startActivityIfNeeded(Intent intent, int i6) {
        return this.hostActivityDelegator.startActivityIfNeeded(intent, i6);
    }

    public void startIntentSenderForResult(IntentSender intentSender, int i6, Intent intent, int i7, int i8, int i9, Bundle bundle) {
        this.hostActivityDelegator.startIntentSenderForResult(intentSender, i6, intent, i7, i8, i9, bundle);
    }

    public boolean startNextMatchingActivity(Intent intent, Bundle bundle) {
        return this.hostActivityDelegator.startNextMatchingActivity(intent, bundle);
    }

    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        this.hostActivityDelegator.setContentView(view, layoutParams);
    }
}
