package dev.claudevisuals;

import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.KeyInput;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;
import java.time.format.DateTimeFormatter;

/** Маленькое чёрное меню. */
public class MenuScreen extends BaseScreen {
    private static final Identifier LOGO = Identifier.of("claudevisuals", "textures/logo.png");
    private final Screen parent;

    public MenuScreen(Screen parent) { this.parent = parent; }

    private int left() { return w / 2 - px(260); }
    private int top() { return h / 2 - px(140); }

    @Override
    protected void draw(DrawContext c) {
        int x = left(), y = top();
        c.fill(0, 0, w, h, parent == null ? 0x66000000 : 0xFF0B0710);
        Draw.rect(c, x, y, px(520), px(280), px(22), 0xF5000000);

        // Свой logo.png заменяет значок CV
        if (client.getResourceManager().getResource(LOGO).isPresent()) {
            int s = px(48);
            c.drawTexture(RenderPipelines.GUI_TEXTURED, LOGO, x + px(22), y + px(20), 0, 0, s, s, s, s);
        } else {
            Draw.circle(c, x + px(46), y + px(44), px(24), 0xFFFFFFFF);
            Draw.text(c, "CV", x + px(46), y + px(44), 18, u, 0xFF000000);
        }
        Draw.text(c, "Claude Visuals", x + px(175), y + px(44), 26, u, 0xFFFFFFFF);
        c.fill(x + px(22), y + px(84), x + px(498), y + px(84) + 1, 0x33FFFFFF);

        Draw.rect(c, x + px(22), y + px(104), px(476), px(152), px(14), 0xFF141414);
        Draw.text(c, "Часовой пояс", x + px(260), y + px(132), 18, u, 0x99FFFFFF);
        arrow(c, "‹", x + px(42), y + px(155));
        arrow(c, "›", x + px(430), y + px(155));
        var now = Config.now();
        Draw.text(c, Config.ZONES[Config.zone][1], x + px(260), y + px(179), 40, u, 0xFFFFFFFF);
        Draw.text(c, "UTC" + now.format(DateTimeFormatter.ofPattern("xxx"))
                + "  •  " + now.format(DateTimeFormatter.ofPattern("HH:mm")),
                x + px(260), y + px(227), 18, u, 0xBBFFFFFF);
    }

    private void arrow(DrawContext c, String s, int x, int y) {
        Draw.rect(c, x, y, px(48), px(48), px(24), over(x, y, px(48), px(48)) ? 0xFF3A3A3A : 0xFF222222);
        Draw.text(c, s, x + px(24), y + px(23), 40, u, 0xFFFFFFFF);
    }

    @Override
    protected void click() {
        int y = top() + px(155);
        if (over(left() + px(42), y, px(48), px(48))) Config.shift(-1);
        if (over(left() + px(430), y, px(48), px(48))) Config.shift(1);
    }

    @Override
    public boolean keyPressed(KeyInput input) {
        if (input.key() == GLFW.GLFW_KEY_RIGHT_SHIFT) {
            close();
            return true;
        }
        return super.keyPressed(input);
    }

    @Override
    public void close() { client.setScreen(parent); }

    @Override
    public boolean shouldPause() { return false; }
}
