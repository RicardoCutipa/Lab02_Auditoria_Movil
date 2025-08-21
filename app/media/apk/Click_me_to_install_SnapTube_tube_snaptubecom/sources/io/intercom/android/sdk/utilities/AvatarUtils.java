package io.intercom.android.sdk.utilities;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import io.intercom.android.sdk.identity.AppConfig;
import io.intercom.android.sdk.models.Avatar;
import io.intercom.android.sdk.views.AvatarDefaultDrawable;
import io.intercom.android.sdk.views.AvatarInitialsDrawable;
import o.dk3;
import o.ek3;
import o.qo0;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes5.dex */
public class AvatarUtils {
    public static void createAvatar(Avatar avatar, ImageView imageView, int i, AppConfig appConfig) {
        Drawable initialsDrawable;
        Context context = imageView.getContext();
        if (avatar.getInitials().isEmpty()) {
            initialsDrawable = getDefaultDrawable(context, appConfig);
        } else {
            initialsDrawable = getInitialsDrawable(avatar.getInitials(), appConfig);
        }
        IntercomCoilKt.loadIntercomImage(context, new dk3.a(context).d(avatar.getImageUrl()).j(initialsDrawable).g(initialsDrawable).v(imageView).c(true).z(new qo0()).a());
    }

    public static AvatarDefaultDrawable getDefaultDrawable(Context context, AppConfig appConfig) {
        return new AvatarDefaultDrawable(context, appConfig.getSecondaryColorDark());
    }

    public static AvatarInitialsDrawable getInitialsDrawable(String str, AppConfig appConfig) {
        return new AvatarInitialsDrawable(str.toUpperCase(), appConfig.getSecondaryColorDark());
    }

    public static void loadAvatarIntoView(Avatar avatar, ImageView imageView, AppConfig appConfig) {
        createAvatar(avatar, imageView, 0, appConfig);
    }

    public static void preloadAvatar(Avatar avatar, final Runnable runnable, Activity activity) {
        if (avatar.getImageUrl().isEmpty()) {
            runnable.run();
        } else {
            IntercomCoilKt.loadIntercomImage(activity, new dk3.a(activity).d(avatar.getImageUrl()).h(new dk3.b() { // from class: io.intercom.android.sdk.utilities.AvatarUtils.1
                @Override // o.dk3.b
                public void onError(@NotNull dk3 dk3Var, @NotNull Throwable th) {
                    runnable.run();
                }

                @Override // o.dk3.b
                public void onSuccess(@NotNull dk3 dk3Var, @NotNull ek3.a aVar) {
                    runnable.run();
                }

                @Override // o.dk3.b
                public void onCancel(@NotNull dk3 dk3Var) {
                }

                @Override // o.dk3.b
                public void onStart(@NotNull dk3 dk3Var) {
                }
            }).a());
        }
    }
}
