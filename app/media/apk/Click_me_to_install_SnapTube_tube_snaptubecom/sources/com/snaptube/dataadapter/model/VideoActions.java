package com.snaptube.dataadapter.model;

import java.util.List;
/* loaded from: classes3.dex */
public class VideoActions {
    private List<Button> buttons;
    private List<Menu> menus;

    /* loaded from: classes3.dex */
    public static class VideoActionsBuilder {
        private List<Button> buttons;
        private List<Menu> menus;

        public VideoActions build() {
            return new VideoActions(this.menus, this.buttons);
        }

        public VideoActionsBuilder buttons(List<Button> list) {
            this.buttons = list;
            return this;
        }

        public VideoActionsBuilder menus(List<Menu> list) {
            this.menus = list;
            return this;
        }

        public String toString() {
            List<Menu> list = this.menus;
            List<Button> list2 = this.buttons;
            return "VideoActions.VideoActionsBuilder(menus=" + list + ", buttons=" + list2 + ")";
        }
    }

    public VideoActions(List<Menu> list, List<Button> list2) {
        this.menus = list;
        this.buttons = list2;
    }

    public static VideoActionsBuilder builder() {
        return new VideoActionsBuilder();
    }

    public boolean canEqual(Object obj) {
        return obj instanceof VideoActions;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof VideoActions)) {
            return false;
        }
        VideoActions videoActions = (VideoActions) obj;
        if (!videoActions.canEqual(this)) {
            return false;
        }
        List<Menu> menus = getMenus();
        List<Menu> menus2 = videoActions.getMenus();
        if (menus != null ? !menus.equals(menus2) : menus2 != null) {
            return false;
        }
        List<Button> buttons = getButtons();
        List<Button> buttons2 = videoActions.getButtons();
        if (buttons != null ? buttons.equals(buttons2) : buttons2 == null) {
            return true;
        }
        return false;
    }

    public List<Button> getButtons() {
        return this.buttons;
    }

    public List<Menu> getMenus() {
        return this.menus;
    }

    public int hashCode() {
        int hashCode;
        List<Menu> menus = getMenus();
        int i = 43;
        if (menus == null) {
            hashCode = 43;
        } else {
            hashCode = menus.hashCode();
        }
        List<Button> buttons = getButtons();
        int i2 = (hashCode + 59) * 59;
        if (buttons != null) {
            i = buttons.hashCode();
        }
        return i2 + i;
    }

    public void setButtons(List<Button> list) {
        this.buttons = list;
    }

    public void setMenus(List<Menu> list) {
        this.menus = list;
    }

    public String toString() {
        List<Menu> menus = getMenus();
        List<Button> buttons = getButtons();
        return "VideoActions(menus=" + menus + ", buttons=" + buttons + ")";
    }
}
