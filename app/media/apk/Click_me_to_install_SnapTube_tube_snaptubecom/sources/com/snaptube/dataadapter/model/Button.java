package com.snaptube.dataadapter.model;

import javax.annotation.Nullable;
/* loaded from: classes3.dex */
public class Button {
    private ConfirmDialog confirmDialog;
    private NavigationEndpoint defaultNavigationEndpoint;
    private ServiceEndpoint defaultServiceEndpoint;
    @Nullable
    private Boolean disabled;
    private IconType iconType;
    private boolean isToggleButton;
    private String shortText;
    private String text;
    @Nullable
    private Boolean toggled;
    private ServiceEndpoint toggledServiceEndpoint;
    private String toggledShortText;
    private String toggledText;

    /* loaded from: classes3.dex */
    public static class ButtonBuilder {
        private ConfirmDialog confirmDialog;
        private NavigationEndpoint defaultNavigationEndpoint;
        private ServiceEndpoint defaultServiceEndpoint;
        private Boolean disabled;
        private IconType iconType;
        private boolean isToggleButton;
        private String shortText;
        private String text;
        private Boolean toggled;
        private ServiceEndpoint toggledServiceEndpoint;
        private String toggledShortText;
        private String toggledText;

        public Button build() {
            return new Button(this.text, this.toggledText, this.shortText, this.toggledShortText, this.toggled, this.disabled, this.iconType, this.toggledServiceEndpoint, this.defaultServiceEndpoint, this.defaultNavigationEndpoint, this.confirmDialog, this.isToggleButton);
        }

        public ButtonBuilder confirmDialog(ConfirmDialog confirmDialog) {
            this.confirmDialog = confirmDialog;
            return this;
        }

        public ButtonBuilder defaultNavigationEndpoint(NavigationEndpoint navigationEndpoint) {
            this.defaultNavigationEndpoint = navigationEndpoint;
            return this;
        }

        public ButtonBuilder defaultServiceEndpoint(ServiceEndpoint serviceEndpoint) {
            this.defaultServiceEndpoint = serviceEndpoint;
            return this;
        }

        public ButtonBuilder disabled(@Nullable Boolean bool) {
            this.disabled = bool;
            return this;
        }

        public ButtonBuilder iconType(IconType iconType) {
            this.iconType = iconType;
            return this;
        }

        public ButtonBuilder isToggleButton(boolean z) {
            this.isToggleButton = z;
            return this;
        }

        public ButtonBuilder shortText(String str) {
            this.shortText = str;
            return this;
        }

        public ButtonBuilder text(String str) {
            this.text = str;
            return this;
        }

        public String toString() {
            String str = this.text;
            String str2 = this.toggledText;
            String str3 = this.shortText;
            String str4 = this.toggledShortText;
            Boolean bool = this.toggled;
            Boolean bool2 = this.disabled;
            IconType iconType = this.iconType;
            ServiceEndpoint serviceEndpoint = this.toggledServiceEndpoint;
            ServiceEndpoint serviceEndpoint2 = this.defaultServiceEndpoint;
            NavigationEndpoint navigationEndpoint = this.defaultNavigationEndpoint;
            ConfirmDialog confirmDialog = this.confirmDialog;
            boolean z = this.isToggleButton;
            return "Button.ButtonBuilder(text=" + str + ", toggledText=" + str2 + ", shortText=" + str3 + ", toggledShortText=" + str4 + ", toggled=" + bool + ", disabled=" + bool2 + ", iconType=" + iconType + ", toggledServiceEndpoint=" + serviceEndpoint + ", defaultServiceEndpoint=" + serviceEndpoint2 + ", defaultNavigationEndpoint=" + navigationEndpoint + ", confirmDialog=" + confirmDialog + ", isToggleButton=" + z + ")";
        }

        public ButtonBuilder toggled(@Nullable Boolean bool) {
            this.toggled = bool;
            return this;
        }

        public ButtonBuilder toggledServiceEndpoint(ServiceEndpoint serviceEndpoint) {
            this.toggledServiceEndpoint = serviceEndpoint;
            return this;
        }

        public ButtonBuilder toggledShortText(String str) {
            this.toggledShortText = str;
            return this;
        }

        public ButtonBuilder toggledText(String str) {
            this.toggledText = str;
            return this;
        }
    }

    public Button(String str, String str2, String str3, String str4, @Nullable Boolean bool, @Nullable Boolean bool2, IconType iconType, ServiceEndpoint serviceEndpoint, ServiceEndpoint serviceEndpoint2, NavigationEndpoint navigationEndpoint, ConfirmDialog confirmDialog, boolean z) {
        this.text = str;
        this.toggledText = str2;
        this.shortText = str3;
        this.toggledShortText = str4;
        this.toggled = bool;
        this.disabled = bool2;
        this.iconType = iconType;
        this.toggledServiceEndpoint = serviceEndpoint;
        this.defaultServiceEndpoint = serviceEndpoint2;
        this.defaultNavigationEndpoint = navigationEndpoint;
        this.confirmDialog = confirmDialog;
        this.isToggleButton = z;
    }

    public static ButtonBuilder builder() {
        return new ButtonBuilder();
    }

    public boolean canEqual(Object obj) {
        return obj instanceof Button;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Button)) {
            return false;
        }
        Button button = (Button) obj;
        if (!button.canEqual(this) || isToggleButton() != button.isToggleButton()) {
            return false;
        }
        Boolean toggled = getToggled();
        Boolean toggled2 = button.getToggled();
        if (toggled != null ? !toggled.equals(toggled2) : toggled2 != null) {
            return false;
        }
        Boolean disabled = getDisabled();
        Boolean disabled2 = button.getDisabled();
        if (disabled != null ? !disabled.equals(disabled2) : disabled2 != null) {
            return false;
        }
        String text = getText();
        String text2 = button.getText();
        if (text != null ? !text.equals(text2) : text2 != null) {
            return false;
        }
        String toggledText = getToggledText();
        String toggledText2 = button.getToggledText();
        if (toggledText != null ? !toggledText.equals(toggledText2) : toggledText2 != null) {
            return false;
        }
        String shortText = getShortText();
        String shortText2 = button.getShortText();
        if (shortText != null ? !shortText.equals(shortText2) : shortText2 != null) {
            return false;
        }
        String toggledShortText = getToggledShortText();
        String toggledShortText2 = button.getToggledShortText();
        if (toggledShortText != null ? !toggledShortText.equals(toggledShortText2) : toggledShortText2 != null) {
            return false;
        }
        IconType iconType = getIconType();
        IconType iconType2 = button.getIconType();
        if (iconType != null ? !iconType.equals(iconType2) : iconType2 != null) {
            return false;
        }
        ServiceEndpoint toggledServiceEndpoint = getToggledServiceEndpoint();
        ServiceEndpoint toggledServiceEndpoint2 = button.getToggledServiceEndpoint();
        if (toggledServiceEndpoint != null ? !toggledServiceEndpoint.equals(toggledServiceEndpoint2) : toggledServiceEndpoint2 != null) {
            return false;
        }
        ServiceEndpoint defaultServiceEndpoint = getDefaultServiceEndpoint();
        ServiceEndpoint defaultServiceEndpoint2 = button.getDefaultServiceEndpoint();
        if (defaultServiceEndpoint != null ? !defaultServiceEndpoint.equals(defaultServiceEndpoint2) : defaultServiceEndpoint2 != null) {
            return false;
        }
        NavigationEndpoint defaultNavigationEndpoint = getDefaultNavigationEndpoint();
        NavigationEndpoint defaultNavigationEndpoint2 = button.getDefaultNavigationEndpoint();
        if (defaultNavigationEndpoint != null ? !defaultNavigationEndpoint.equals(defaultNavigationEndpoint2) : defaultNavigationEndpoint2 != null) {
            return false;
        }
        ConfirmDialog confirmDialog = getConfirmDialog();
        ConfirmDialog confirmDialog2 = button.getConfirmDialog();
        if (confirmDialog != null ? confirmDialog.equals(confirmDialog2) : confirmDialog2 == null) {
            return true;
        }
        return false;
    }

    public ConfirmDialog getConfirmDialog() {
        return this.confirmDialog;
    }

    public NavigationEndpoint getDefaultNavigationEndpoint() {
        return this.defaultNavigationEndpoint;
    }

    public ServiceEndpoint getDefaultServiceEndpoint() {
        return this.defaultServiceEndpoint;
    }

    @Nullable
    public Boolean getDisabled() {
        return this.disabled;
    }

    public IconType getIconType() {
        return this.iconType;
    }

    public String getShortText() {
        return this.shortText;
    }

    public String getText() {
        return this.text;
    }

    @Nullable
    public Boolean getToggled() {
        return this.toggled;
    }

    public ServiceEndpoint getToggledServiceEndpoint() {
        return this.toggledServiceEndpoint;
    }

    public String getToggledShortText() {
        return this.toggledShortText;
    }

    public String getToggledText() {
        return this.toggledText;
    }

    public int hashCode() {
        int i;
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        int hashCode6;
        int hashCode7;
        int hashCode8;
        int hashCode9;
        int hashCode10;
        if (isToggleButton()) {
            i = 79;
        } else {
            i = 97;
        }
        Boolean toggled = getToggled();
        int i2 = (i + 59) * 59;
        int i3 = 43;
        if (toggled == null) {
            hashCode = 43;
        } else {
            hashCode = toggled.hashCode();
        }
        int i4 = i2 + hashCode;
        Boolean disabled = getDisabled();
        int i5 = i4 * 59;
        if (disabled == null) {
            hashCode2 = 43;
        } else {
            hashCode2 = disabled.hashCode();
        }
        int i6 = i5 + hashCode2;
        String text = getText();
        int i7 = i6 * 59;
        if (text == null) {
            hashCode3 = 43;
        } else {
            hashCode3 = text.hashCode();
        }
        int i8 = i7 + hashCode3;
        String toggledText = getToggledText();
        int i9 = i8 * 59;
        if (toggledText == null) {
            hashCode4 = 43;
        } else {
            hashCode4 = toggledText.hashCode();
        }
        int i10 = i9 + hashCode4;
        String shortText = getShortText();
        int i11 = i10 * 59;
        if (shortText == null) {
            hashCode5 = 43;
        } else {
            hashCode5 = shortText.hashCode();
        }
        int i12 = i11 + hashCode5;
        String toggledShortText = getToggledShortText();
        int i13 = i12 * 59;
        if (toggledShortText == null) {
            hashCode6 = 43;
        } else {
            hashCode6 = toggledShortText.hashCode();
        }
        int i14 = i13 + hashCode6;
        IconType iconType = getIconType();
        int i15 = i14 * 59;
        if (iconType == null) {
            hashCode7 = 43;
        } else {
            hashCode7 = iconType.hashCode();
        }
        int i16 = i15 + hashCode7;
        ServiceEndpoint toggledServiceEndpoint = getToggledServiceEndpoint();
        int i17 = i16 * 59;
        if (toggledServiceEndpoint == null) {
            hashCode8 = 43;
        } else {
            hashCode8 = toggledServiceEndpoint.hashCode();
        }
        int i18 = i17 + hashCode8;
        ServiceEndpoint defaultServiceEndpoint = getDefaultServiceEndpoint();
        int i19 = i18 * 59;
        if (defaultServiceEndpoint == null) {
            hashCode9 = 43;
        } else {
            hashCode9 = defaultServiceEndpoint.hashCode();
        }
        int i20 = i19 + hashCode9;
        NavigationEndpoint defaultNavigationEndpoint = getDefaultNavigationEndpoint();
        int i21 = i20 * 59;
        if (defaultNavigationEndpoint == null) {
            hashCode10 = 43;
        } else {
            hashCode10 = defaultNavigationEndpoint.hashCode();
        }
        int i22 = i21 + hashCode10;
        ConfirmDialog confirmDialog = getConfirmDialog();
        int i23 = i22 * 59;
        if (confirmDialog != null) {
            i3 = confirmDialog.hashCode();
        }
        return i23 + i3;
    }

    public boolean isToggleButton() {
        return this.isToggleButton;
    }

    public void setConfirmDialog(ConfirmDialog confirmDialog) {
        this.confirmDialog = confirmDialog;
    }

    public void setDefaultNavigationEndpoint(NavigationEndpoint navigationEndpoint) {
        this.defaultNavigationEndpoint = navigationEndpoint;
    }

    public void setDefaultServiceEndpoint(ServiceEndpoint serviceEndpoint) {
        this.defaultServiceEndpoint = serviceEndpoint;
    }

    public void setDisabled(@Nullable Boolean bool) {
        this.disabled = bool;
    }

    public void setIconType(IconType iconType) {
        this.iconType = iconType;
    }

    public void setShortText(String str) {
        this.shortText = str;
    }

    public void setText(String str) {
        this.text = str;
    }

    public void setToggleButton(boolean z) {
        this.isToggleButton = z;
    }

    public void setToggled(@Nullable Boolean bool) {
        this.toggled = bool;
    }

    public void setToggledServiceEndpoint(ServiceEndpoint serviceEndpoint) {
        this.toggledServiceEndpoint = serviceEndpoint;
    }

    public void setToggledShortText(String str) {
        this.toggledShortText = str;
    }

    public void setToggledText(String str) {
        this.toggledText = str;
    }

    public String toString() {
        String text = getText();
        String toggledText = getToggledText();
        String shortText = getShortText();
        String toggledShortText = getToggledShortText();
        Boolean toggled = getToggled();
        Boolean disabled = getDisabled();
        IconType iconType = getIconType();
        ServiceEndpoint toggledServiceEndpoint = getToggledServiceEndpoint();
        ServiceEndpoint defaultServiceEndpoint = getDefaultServiceEndpoint();
        NavigationEndpoint defaultNavigationEndpoint = getDefaultNavigationEndpoint();
        ConfirmDialog confirmDialog = getConfirmDialog();
        boolean isToggleButton = isToggleButton();
        return "Button(text=" + text + ", toggledText=" + toggledText + ", shortText=" + shortText + ", toggledShortText=" + toggledShortText + ", toggled=" + toggled + ", disabled=" + disabled + ", iconType=" + iconType + ", toggledServiceEndpoint=" + toggledServiceEndpoint + ", defaultServiceEndpoint=" + defaultServiceEndpoint + ", defaultNavigationEndpoint=" + defaultNavigationEndpoint + ", confirmDialog=" + confirmDialog + ", isToggleButton=" + isToggleButton + ")";
    }
}
