package com.snaptube.dataadapter.model;
/* loaded from: classes3.dex */
public final class ConfirmDialog {
    private final String cancelButtonText;
    private final String confirmButtonText;
    private final String message;
    private final String title;

    /* loaded from: classes3.dex */
    public static class ConfirmDialogBuilder {
        private String cancelButtonText;
        private String confirmButtonText;
        private String message;
        private String title;

        public ConfirmDialog build() {
            return new ConfirmDialog(this.title, this.message, this.confirmButtonText, this.cancelButtonText);
        }

        public ConfirmDialogBuilder cancelButtonText(String str) {
            this.cancelButtonText = str;
            return this;
        }

        public ConfirmDialogBuilder confirmButtonText(String str) {
            this.confirmButtonText = str;
            return this;
        }

        public ConfirmDialogBuilder message(String str) {
            this.message = str;
            return this;
        }

        public ConfirmDialogBuilder title(String str) {
            this.title = str;
            return this;
        }

        public String toString() {
            String str = this.title;
            String str2 = this.message;
            String str3 = this.confirmButtonText;
            String str4 = this.cancelButtonText;
            return "ConfirmDialog.ConfirmDialogBuilder(title=" + str + ", message=" + str2 + ", confirmButtonText=" + str3 + ", cancelButtonText=" + str4 + ")";
        }
    }

    public ConfirmDialog(String str, String str2, String str3, String str4) {
        this.title = str;
        this.message = str2;
        this.confirmButtonText = str3;
        this.cancelButtonText = str4;
    }

    public static ConfirmDialogBuilder builder() {
        return new ConfirmDialogBuilder();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ConfirmDialog)) {
            return false;
        }
        ConfirmDialog confirmDialog = (ConfirmDialog) obj;
        String title = getTitle();
        String title2 = confirmDialog.getTitle();
        if (title != null ? !title.equals(title2) : title2 != null) {
            return false;
        }
        String message = getMessage();
        String message2 = confirmDialog.getMessage();
        if (message != null ? !message.equals(message2) : message2 != null) {
            return false;
        }
        String confirmButtonText = getConfirmButtonText();
        String confirmButtonText2 = confirmDialog.getConfirmButtonText();
        if (confirmButtonText != null ? !confirmButtonText.equals(confirmButtonText2) : confirmButtonText2 != null) {
            return false;
        }
        String cancelButtonText = getCancelButtonText();
        String cancelButtonText2 = confirmDialog.getCancelButtonText();
        if (cancelButtonText != null ? cancelButtonText.equals(cancelButtonText2) : cancelButtonText2 == null) {
            return true;
        }
        return false;
    }

    public String getCancelButtonText() {
        return this.cancelButtonText;
    }

    public String getConfirmButtonText() {
        return this.confirmButtonText;
    }

    public String getMessage() {
        return this.message;
    }

    public String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        String title = getTitle();
        int i = 43;
        if (title == null) {
            hashCode = 43;
        } else {
            hashCode = title.hashCode();
        }
        String message = getMessage();
        int i2 = (hashCode + 59) * 59;
        if (message == null) {
            hashCode2 = 43;
        } else {
            hashCode2 = message.hashCode();
        }
        int i3 = i2 + hashCode2;
        String confirmButtonText = getConfirmButtonText();
        int i4 = i3 * 59;
        if (confirmButtonText == null) {
            hashCode3 = 43;
        } else {
            hashCode3 = confirmButtonText.hashCode();
        }
        int i5 = i4 + hashCode3;
        String cancelButtonText = getCancelButtonText();
        int i6 = i5 * 59;
        if (cancelButtonText != null) {
            i = cancelButtonText.hashCode();
        }
        return i6 + i;
    }

    public String toString() {
        String title = getTitle();
        String message = getMessage();
        String confirmButtonText = getConfirmButtonText();
        String cancelButtonText = getCancelButtonText();
        return "ConfirmDialog(title=" + title + ", message=" + message + ", confirmButtonText=" + confirmButtonText + ", cancelButtonText=" + cancelButtonText + ")";
    }
}
