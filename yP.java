/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import manthe.CQ;
import manthe.DX;
import manthe.n7;
import manthe.pb_0;
import manthe.rz_0;
import manthe.y5;

public class yP
extends y5 {
    private final pb_0 x = new pb_0("Packet");
    private final pb_0 w = new pb_0("Jump");
    public pb_0 y = new pb_0("Ground");
    public pb_0 u = new pb_0("AntiCheat");
    public DX z = DX.a((Object)this, "Mode", "Criticals bypass method\nPacket - May not bypass anti-cheats.\nGround - Ground crits (Works with Switch)\nAntiCheat - Like Ground but bypasses various anti-cheats\nGround/AntiCheat mode does not work separate from Switch mode Killaura.", this.x, this.x, this.y, this.u);
    private boolean A;
    private boolean v;

    public yP() {
        super("Criticals", new Color(193, 183, 92).getRGB(), CQ.f, "Forces critical hit every attack\nMay not bypass anti-cheats");
        this.a(this.z);
        ((rz_0)this.z.c()).a(new n7(this));
    }
}

