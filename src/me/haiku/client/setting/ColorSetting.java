package me.haiku.client.setting;

import java.awt.Color;

public class ColorSetting extends Setting<Color> {
    private final boolean rainbow;

    public ColorSetting(String name, Color defaultColor, boolean rainbow) {
        super(name, defaultColor);
        this.rainbow = rainbow;
    }

    public boolean isRainbow() { return rainbow; }

    @Override
    public SettingType getType() {
        return SettingType.COLOR;
    }
}
