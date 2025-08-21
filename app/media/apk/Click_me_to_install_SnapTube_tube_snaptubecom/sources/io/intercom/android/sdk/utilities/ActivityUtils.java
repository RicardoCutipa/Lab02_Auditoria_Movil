package io.intercom.android.sdk.utilities;

import android.app.Activity;
import android.content.Intent;
import com.intercom.composer.ComposerFragment;
import com.intercom.input.gallery.GalleryInput;
import io.intercom.android.sdk.Intercom;
import io.intercom.android.sdk.helpcenter.collections.IntercomHelpCenterActivity;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import o.cr3;
import o.wq7;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0007J\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0004H\u0002J\u0012\u0010\u0011\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0007R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0007\u001a\u0010\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u00040\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR\u0016\u0010\n\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lio/intercom/android/sdk/utilities/ActivityUtils;", "", "()V", "COMPOSER_INPUT_PACKAGE_NAME", "", "kotlin.jvm.PlatformType", "COMPOSER_PACKAGE_NAME", "INTERCOM_PACKAGES", "", "[Ljava/lang/String;", "PACKAGE_NAME", "isHostActivity", "", "activity", "Landroid/app/Activity;", "isInHostAppPackage", "activityName", "isStandaloneHelpCenter", "intercom-sdk-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
/* loaded from: classes5.dex */
public final class ActivityUtils {
    private static final String COMPOSER_INPUT_PACKAGE_NAME;
    private static final String COMPOSER_PACKAGE_NAME;
    @NotNull
    public static final ActivityUtils INSTANCE = new ActivityUtils();
    @NotNull
    private static final String[] INTERCOM_PACKAGES;
    private static final String PACKAGE_NAME;

    static {
        String name = Intercom.class.getPackage().getName();
        PACKAGE_NAME = name;
        String name2 = ComposerFragment.class.getPackage().getName();
        COMPOSER_PACKAGE_NAME = name2;
        String name3 = GalleryInput.class.getPackage().getName();
        COMPOSER_INPUT_PACKAGE_NAME = name3;
        INTERCOM_PACKAGES = new String[]{name, name2, name3};
    }

    private ActivityUtils() {
    }

    @JvmStatic
    public static final boolean isHostActivity(@Nullable Activity activity) {
        if (activity != null) {
            ActivityUtils activityUtils = INSTANCE;
            String name = activity.getClass().getName();
            cr3.e(name, "activity.javaClass.name");
            if (activityUtils.isInHostAppPackage(name)) {
                return true;
            }
        }
        return false;
    }

    private final boolean isInHostAppPackage(String str) {
        String[] strArr = INTERCOM_PACKAGES;
        int length = strArr.length;
        int i = 0;
        while (i < length) {
            String str2 = strArr[i];
            i++;
            cr3.e(str2, "packageName");
            if (wq7.M(str, str2, false, 2, null)) {
                return false;
            }
        }
        return true;
    }

    @JvmStatic
    public static final boolean isStandaloneHelpCenter(@Nullable Activity activity) {
        if (activity == null || activity.getIntent() == null || !(activity instanceof IntercomHelpCenterActivity)) {
            return false;
        }
        IntercomHelpCenterActivity.Companion companion = IntercomHelpCenterActivity.Companion;
        Intent intent = ((IntercomHelpCenterActivity) activity).getIntent();
        cr3.e(intent, "activity.intent");
        return !cr3.a("search_browse", companion.getArguments(intent).getMetricPlace());
    }
}
