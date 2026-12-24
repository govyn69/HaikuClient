package me.haiku.client.setting;

import java.util.ArrayList;
import java.util.List;

public class ModeSetting extends Setting<String> {
    private final List<String> modes = new ArrayList<>();
    private int modeIndex;

    public ModeSetting(String name, String defaultMode, String... modes) {
        super(name, defaultMode);
        for (String m : modes) this.modes.add(m);
        this.modeIndex = modes.indexOf(defaultMode);
        if (this.modeIndex < 0) this.modeIndex = 0;
    }

    public List<String> getModes() { return modes; }
    public int getModeIndex() { return modeIndex; }

    public void setModeIndex(int index) {
        this.modeIndex = index;
        if (modeIndex >= 0 && modeIndex < modes.size()) {
            setValue(modes.get(modeIndex));
        }
    }

    public void nextMode() {
        modeIndex = (modeIndex + 1) % modes.size();
        setValue(modes.get(modeIndex));
    }

    @Override
    public SettingType getType() {
        return SettingType.MODE;
    }
}
