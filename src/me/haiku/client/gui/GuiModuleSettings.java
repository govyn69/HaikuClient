package me.haiku.client.gui;

import me.haiku.client.HaikuClient;
import me.haiku.client.module.Module;
import me.haiku.client.setting.*;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;
import org.lwjgl.input.Keyboard;

public class GuiModuleSettings extends GuiScreen {
    private static final Minecraft mc = Minecraft.getMinecraft();
    private final Module module;
    private int guiLeft;
    private int guiTop;
    private Setting<?> keybindTarget = null;

    public GuiModuleSettings(Module module) {
        this.module = module;
        this.guiLeft = 450;
        this.guiTop = 100;
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawDefaultBackground();
        ScaledResolution res = new ScaledResolution(mc);

        drawRect(guiLeft, guiTop, guiLeft + 200, guiTop + 300, 0xFF1A1A1A);
        drawGradientRect(guiLeft, guiTop, guiLeft + 200, guiTop + 20, 0xFFFFD700, 0xFFFFFFFF);
        mc.fontRendererObj.drawStringWithShadow(module.getName() + " Settings", guiLeft + 5, guiTop + 5, 0xFF000000);

        int y = guiTop + 30;
        for (Setting<?> s : module.getSettings()) {
            boolean isTarget = (keybindTarget == s);
            int color = isTarget ? 0xFF55FF55 : 0xFFFFFFFF;
            drawRect(guiLeft + 5, y, guiLeft + 195, y + 20, 0xFF222222);
            mc.fontRendererObj.drawStringWithShadow(s.getName(), guiLeft + 10, y + 3, 0xFFF5F5F5);
            String val;
            if (isTarget) {
                val = "PRESS KEY...";
            } else {
                val = String.valueOf(s.getValue());
                if (s instanceof KeybindSetting) {
                    val = "[" + org.lwjgl.input.Keyboard.getKeyName(((KeybindSetting) s).getValue()) + "]";
                }
            }
            mc.fontRendererObj.drawStringWithShadow(val, guiLeft + 190 - mc.fontRendererObj.getStringWidth(val), y + 3, color);
            y += 25;
        }

        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    @Override
    protected void mouseClicked(int mouseX, int mouseY, int button) throws java.io.IOException {
        int y = guiTop + 30;
        for (Setting<?> s : module.getSettings()) {
            if (mouseX >= guiLeft + 5 && mouseX <= guiLeft + 195 &&
                mouseY >= y && mouseY <= y + 20) {
                if (s instanceof BooleanSetting) {
                    ((BooleanSetting) s).setValue(!((BooleanSetting) s).getValue());
                } else if (s instanceof ModeSetting) {
                    ((ModeSetting) s).nextMode();
                } else if (s instanceof KeybindSetting) {
                    keybindTarget = s;
                }
            }
            y += 25;
        }
        super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public void handleKeyboardInput() throws java.io.IOException {
        super.handleKeyboardInput();
        if (keybindTarget != null && keybindTarget instanceof KeybindSetting) {
            int key = Keyboard.getEventKey();
            if (Keyboard.getEventKeyState() && key != 0 && key != Keyboard.KEY_ESCAPE) {
                ((KeybindSetting) keybindTarget).setValue(key);
                keybindTarget = null;
            } else if (Keyboard.getEventKeyState() && key == Keyboard.KEY_ESCAPE) {
                keybindTarget = null;
            }
        }
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }

    private void drawRect(int left, int top, int right, int bottom, int color) {
        net.minecraft.client.gui.Gui.drawRect(left, top, right, bottom, color);
    }

    private void drawGradientRect(int left, int top, int right, int bottom, int startColor, int endColor) {
        org.lwjgl.opengl.GL11.glPushMatrix();
        org.lwjgl.opengl.GL11.glEnable(org.lwjgl.opengl.GL11.GL_BLEND);
        org.lwjgl.opengl.GL11.glDisable(org.lwjgl.opengl.GL11.GL_TEXTURE_2D);
        org.lwjgl.opengl.GL11.glShadeModel(org.lwjgl.opengl.GL11.GL_SMOOTH);
        org.lwjgl.opengl.GL11.glBegin(org.lwjgl.opengl.GL11.GL_QUADS);
        float sr = (startColor >> 16 & 255) / 255f, sg = (startColor >> 8 & 255) / 255f, sb = (startColor & 255) / 255f, sa = (startColor >> 24) / 255f;
        float er = (endColor >> 16 & 255) / 255f, eg = (endColor >> 8 & 255) / 255f, eb = (endColor & 255) / 255f, ea = (endColor >> 24) / 255f;
        org.lwjgl.opengl.GL11.glColor4f(sr, sg, sb, sa);
        org.lwjgl.opengl.GL11.glVertex2f(left, top);
        org.lwjgl.opengl.GL11.glVertex2f(right, top);
        org.lwjgl.opengl.GL11.glColor4f(er, eg, eb, ea);
        org.lwjgl.opengl.GL11.glVertex2f(right, bottom);
        org.lwjgl.opengl.GL11.glVertex2f(left, bottom);
        org.lwjgl.opengl.GL11.glEnd();
        org.lwjgl.opengl.GL11.glShadeModel(org.lwjgl.opengl.GL11.GL_FLAT);
        org.lwjgl.opengl.GL11.glEnable(org.lwjgl.opengl.GL11.GL_TEXTURE_2D);
        org.lwjgl.opengl.GL11.glDisable(org.lwjgl.opengl.GL11.GL_BLEND);
        org.lwjgl.opengl.GL11.glPopMatrix();
    }
}
