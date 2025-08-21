package io.intercom.android.sdk;

import android.app.Application;
import android.app.TaskStackBuilder;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.intercom.twig.Twig;
import io.intercom.android.sdk.helpcenter.api.CollectionContentRequestCallback;
import io.intercom.android.sdk.helpcenter.api.CollectionRequestCallback;
import io.intercom.android.sdk.helpcenter.api.SearchRequestCallback;
import io.intercom.android.sdk.identity.Registration;
import io.intercom.android.sdk.logger.LumberMill;
import io.intercom.android.sdk.utilities.ValidatorUtil;
import java.util.List;
import java.util.Map;
/* loaded from: classes5.dex */
public abstract class Intercom {
    public static final String PUSH_RECEIVER = "intercom_sdk";
    @Nullable
    private static Intercom instance;
    public static final Visibility VISIBLE = Visibility.VISIBLE;
    public static final Visibility GONE = Visibility.GONE;
    private static final Twig TWIG = LumberMill.getLogger();

    /* loaded from: classes5.dex */
    public @interface LogLevel {
        public static final int ASSERT = 7;
        public static final int DEBUG = 3;
        public static final int DISABLED = 8;
        public static final int ERROR = 6;
        public static final int INFO = 4;
        public static final int VERBOSE = 2;
        public static final int WARN = 5;
    }

    /* loaded from: classes5.dex */
    public enum Visibility {
        GONE,
        VISIBLE
    }

    public static synchronized Intercom client() {
        Intercom intercom;
        synchronized (Intercom.class) {
            intercom = instance;
            if (intercom == null) {
                throw new IllegalStateException("Please call Intercom.initialize() before requesting the client.");
            }
        }
        return intercom;
    }

    public static synchronized void initialize(Application application, String str, String str2) {
        synchronized (Intercom.class) {
            if (instance != null) {
                TWIG.i("Intercom has already been initialized", new Object[0]);
                return;
            }
            if (ValidatorUtil.isValidConstructorParams(application, str, str2)) {
                TWIG.i("Intercom has already been initialized", new Object[0]);
                instance = RealIntercom.create(application, str, str2);
                LateInitializationPreparer.getInstance().handlePastLifecycleEvents(application, Injector.get());
            } else {
                instance = new InvalidIntercom();
            }
        }
    }

    public static synchronized void registerForLaterInitialisation(@NonNull Application application) {
        synchronized (Intercom.class) {
            if (instance != null) {
                TWIG.i("Intercom has already been initialized", new Object[0]);
            } else if (application != null) {
                LateInitializationPreparer.getInstance().register(application);
            } else {
                throw new NullPointerException("Cannot call registerForLaterInitialisation() with a null Application");
            }
        }
    }

    public static void setLogLevel(@LogLevel int i) {
        LumberMill.setLogLevel(i);
    }

    public static void unregisterForLateInitialisation(@NonNull Application application) {
        if (application != null) {
            LateInitializationPreparer.getInstance().unregister(application);
            return;
        }
        throw new NullPointerException("Cannot call unregisterForLateInitialisation() with a null Application");
    }

    public abstract void addUnreadConversationCountListener(@NonNull UnreadConversationCountListener unreadConversationCountListener);

    public abstract void displayArticle(@NonNull String str);

    public abstract void displayCarousel(String str);

    @Deprecated
    public abstract void displayConversationsList();

    public abstract void displayHelpCenter();

    public abstract void displayHelpCenterCollections(List<String> list);

    public abstract void displayMessageComposer();

    public abstract void displayMessageComposer(String str);

    public abstract void displayMessenger();

    public abstract void fetchHelpCenterCollection(String str, CollectionContentRequestCallback collectionContentRequestCallback);

    public abstract void fetchHelpCenterCollections(CollectionRequestCallback collectionRequestCallback);

    public abstract int getUnreadConversationCount();

    public abstract void handlePushMessage();

    public abstract void handlePushMessage(TaskStackBuilder taskStackBuilder);

    public abstract void hideIntercom();

    public abstract void logEvent(String str);

    public abstract void logEvent(String str, Map<String, ?> map);

    public abstract void logout();

    public abstract void registerIdentifiedUser(Registration registration);

    public abstract void registerUnidentifiedUser();

    public abstract void removeUnreadConversationCountListener(UnreadConversationCountListener unreadConversationCountListener);

    @Deprecated
    public abstract void reset();

    public abstract void searchHelpCenter(String str, SearchRequestCallback searchRequestCallback);

    public abstract void setBottomPadding(int i);

    public abstract void setInAppMessageVisibility(Visibility visibility);

    public abstract void setLauncherVisibility(Visibility visibility);

    public abstract void setUserHash(String str);

    public abstract void updateUser(UserAttributes userAttributes);
}
