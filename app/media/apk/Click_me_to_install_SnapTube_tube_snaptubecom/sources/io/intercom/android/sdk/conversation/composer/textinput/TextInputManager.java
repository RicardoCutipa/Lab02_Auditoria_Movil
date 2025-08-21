package io.intercom.android.sdk.conversation.composer.textinput;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.annotation.StringRes;
import com.intercom.composer.input.IconProvider;
import com.intercom.composer.input.Input;
import com.intercom.composer.input.text.SendTextCallback;
import io.intercom.android.nexus.NexusClient;
import io.intercom.android.sdk.R;
import io.intercom.android.sdk.actions.Actions;
import io.intercom.android.sdk.conversation.composer.ComposerInputIndentifier;
import io.intercom.android.sdk.conversation.composer.ComposerPresenter;
import io.intercom.android.sdk.conversation.composer.InputDrawableManager;
import io.intercom.android.sdk.identity.UserIdentity;
import io.intercom.android.sdk.metrics.MetricTracker;
import io.intercom.android.sdk.metrics.MetricsComposerTextWatcher;
import io.intercom.android.sdk.state.State;
import io.intercom.android.sdk.store.Store;
/* loaded from: classes5.dex */
public class TextInputManager {
    private final EditText composerText;
    private final Context context;
    private String conversationId;
    private String initialMessage;
    private final ComposerPresenter.Listener listener;
    private final MetricsComposerTextWatcher metricsTextWatcher;
    private final Store<State> store;
    private final Drawable textIcon;
    private final TextInputWatcher textWatcher;

    public TextInputManager(Context context, LayoutInflater layoutInflater, UserIdentity userIdentity, NexusClient nexusClient, MetricTracker metricTracker, String str, String str2, InputDrawableManager inputDrawableManager, Store<State> store, ComposerPresenter.Listener listener, String str3) {
        this.context = context;
        this.listener = listener;
        this.conversationId = str;
        this.initialMessage = str2;
        this.store = store;
        this.textIcon = inputDrawableManager.createDrawable(context, R.drawable.intercom_input_text);
        EditText editText = (EditText) layoutInflater.inflate(R.layout.intercom_composer_edit_text, (ViewGroup) null);
        this.composerText = editText;
        TextInputWatcher textInputWatcher = new TextInputWatcher(userIdentity.getIntercomId(), nexusClient, store, new Handler(Looper.getMainLooper()));
        this.textWatcher = textInputWatcher;
        MetricsComposerTextWatcher metricsComposerTextWatcher = new MetricsComposerTextWatcher(metricTracker, str3);
        this.metricsTextWatcher = metricsComposerTextWatcher;
        metricsComposerTextWatcher.setConversationId(str);
        editText.addTextChangedListener(textInputWatcher);
        editText.addTextChangedListener(metricsComposerTextWatcher);
    }

    public void cleanup() {
        this.store.dispatch(Actions.composerCleared(this.conversationId));
        this.composerText.removeTextChangedListener(this.textWatcher);
        this.composerText.removeTextChangedListener(this.metricsTextWatcher);
        this.composerText.clearFocus();
        this.metricsTextWatcher.reset();
    }

    public void clearFocus() {
        this.composerText.clearFocus();
    }

    public Input createInput() {
        String string;
        if (TextUtils.isEmpty(this.conversationId)) {
            string = this.context.getResources().getString(R.string.intercom_start_conversation);
        } else {
            string = this.context.getResources().getString(R.string.intercom_reply_to_conversation);
        }
        return new MessengerTextInput(ComposerInputIndentifier.TEXT, new IconProvider() { // from class: io.intercom.android.sdk.conversation.composer.textinput.TextInputManager.1
            @Override // com.intercom.composer.input.IconProvider
            public Drawable getIconDrawable(String str, Context context) {
                return TextInputManager.this.textIcon;
            }
        }, string, this.initialMessage, new SendTextCallback() { // from class: io.intercom.android.sdk.conversation.composer.textinput.TextInputManager.2
            @Override // com.intercom.composer.input.text.SendTextCallback
            public void textToBeSent(Input input, CharSequence charSequence) {
                TextInputManager.this.listener.onSendButtonPressed(charSequence);
                TextInputManager.this.store.dispatch(Actions.composerSendButtonPressed());
            }
        }, this.composerText);
    }

    public void requestFocus() {
        this.composerText.requestFocus();
    }

    public void setConversationId(String str) {
        this.textWatcher.setConversationId(str);
        this.metricsTextWatcher.setConversationId(str);
    }

    public void setHint(@StringRes int i) {
        this.composerText.setHint(i);
    }

    public void updateMaxLines() {
        this.composerText.setMaxLines(this.context.getResources().getInteger(R.integer.intercom_max_composer_lines));
    }
}
