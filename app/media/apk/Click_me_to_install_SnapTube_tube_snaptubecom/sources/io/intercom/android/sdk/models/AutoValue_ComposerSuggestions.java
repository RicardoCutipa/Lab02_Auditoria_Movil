package io.intercom.android.sdk.models;

import java.util.List;
/* loaded from: classes5.dex */
final class AutoValue_ComposerSuggestions extends ComposerSuggestions {
    private final boolean composerDisabled;
    private final String prompt;
    private final List<Suggestion> suggestions;

    public AutoValue_ComposerSuggestions(String str, List<Suggestion> list, boolean z) {
        if (str != null) {
            this.prompt = str;
            if (list != null) {
                this.suggestions = list;
                this.composerDisabled = z;
                return;
            }
            throw new NullPointerException("Null suggestions");
        }
        throw new NullPointerException("Null prompt");
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ComposerSuggestions)) {
            return false;
        }
        ComposerSuggestions composerSuggestions = (ComposerSuggestions) obj;
        if (this.prompt.equals(composerSuggestions.getPrompt()) && this.suggestions.equals(composerSuggestions.getSuggestions()) && this.composerDisabled == composerSuggestions.isComposerDisabled()) {
            return true;
        }
        return false;
    }

    @Override // io.intercom.android.sdk.models.ComposerSuggestions
    public String getPrompt() {
        return this.prompt;
    }

    @Override // io.intercom.android.sdk.models.ComposerSuggestions
    public List<Suggestion> getSuggestions() {
        return this.suggestions;
    }

    public int hashCode() {
        int i;
        int hashCode = (((this.prompt.hashCode() ^ 1000003) * 1000003) ^ this.suggestions.hashCode()) * 1000003;
        if (this.composerDisabled) {
            i = 1231;
        } else {
            i = 1237;
        }
        return hashCode ^ i;
    }

    @Override // io.intercom.android.sdk.models.ComposerSuggestions
    public boolean isComposerDisabled() {
        return this.composerDisabled;
    }

    public String toString() {
        return "ComposerSuggestions{prompt=" + this.prompt + ", suggestions=" + this.suggestions + ", composerDisabled=" + this.composerDisabled + "}";
    }
}
