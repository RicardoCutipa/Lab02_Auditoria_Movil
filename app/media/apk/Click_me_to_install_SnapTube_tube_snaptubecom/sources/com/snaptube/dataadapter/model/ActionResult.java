package com.snaptube.dataadapter.model;
/* loaded from: classes3.dex */
public class ActionResult<T> {
    private Code code;
    private T content;
    private String feedbackText;

    /* loaded from: classes3.dex */
    public static class ActionResultBuilder<T> {
        private Code code;
        private T content;
        private String feedbackText;

        public ActionResult<T> build() {
            return new ActionResult<>(this.code, this.feedbackText, this.content);
        }

        public ActionResultBuilder<T> code(Code code) {
            this.code = code;
            return this;
        }

        public ActionResultBuilder<T> content(T t) {
            this.content = t;
            return this;
        }

        public ActionResultBuilder<T> feedbackText(String str) {
            this.feedbackText = str;
            return this;
        }

        public String toString() {
            Code code = this.code;
            String str = this.feedbackText;
            T t = this.content;
            return "ActionResult.ActionResultBuilder(code=" + code + ", feedbackText=" + str + ", content=" + t + ")";
        }
    }

    /* loaded from: classes3.dex */
    public enum Code {
        SUCCESS,
        UNKNOWN;

        public static Code fromString(String str) {
            str.hashCode();
            if (!str.equals("SUCCESS")) {
                return UNKNOWN;
            }
            return SUCCESS;
        }
    }

    public ActionResult(Code code, String str, T t) {
        this.code = code;
        this.feedbackText = str;
        this.content = t;
    }

    public static <T> ActionResultBuilder<T> builder() {
        return new ActionResultBuilder<>();
    }

    public boolean canEqual(Object obj) {
        return obj instanceof ActionResult;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ActionResult)) {
            return false;
        }
        ActionResult actionResult = (ActionResult) obj;
        if (!actionResult.canEqual(this)) {
            return false;
        }
        Code code = getCode();
        Code code2 = actionResult.getCode();
        if (code != null ? !code.equals(code2) : code2 != null) {
            return false;
        }
        String feedbackText = getFeedbackText();
        String feedbackText2 = actionResult.getFeedbackText();
        if (feedbackText != null ? !feedbackText.equals(feedbackText2) : feedbackText2 != null) {
            return false;
        }
        T content = getContent();
        Object content2 = actionResult.getContent();
        if (content != null ? content.equals(content2) : content2 == null) {
            return true;
        }
        return false;
    }

    public Code getCode() {
        return this.code;
    }

    public T getContent() {
        return this.content;
    }

    public String getFeedbackText() {
        return this.feedbackText;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        Code code = getCode();
        int i = 43;
        if (code == null) {
            hashCode = 43;
        } else {
            hashCode = code.hashCode();
        }
        String feedbackText = getFeedbackText();
        int i2 = (hashCode + 59) * 59;
        if (feedbackText == null) {
            hashCode2 = 43;
        } else {
            hashCode2 = feedbackText.hashCode();
        }
        int i3 = i2 + hashCode2;
        T content = getContent();
        int i4 = i3 * 59;
        if (content != null) {
            i = content.hashCode();
        }
        return i4 + i;
    }

    public void setCode(Code code) {
        this.code = code;
    }

    public void setContent(T t) {
        this.content = t;
    }

    public void setFeedbackText(String str) {
        this.feedbackText = str;
    }

    public String toString() {
        Code code = getCode();
        String feedbackText = getFeedbackText();
        T content = getContent();
        return "ActionResult(code=" + code + ", feedbackText=" + feedbackText + ", content=" + content + ")";
    }
}
