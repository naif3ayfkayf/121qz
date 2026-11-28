/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.CQ;
import manthe.DF;
import manthe.DX;
import manthe.db_0;
import manthe.p4;
import manthe.pb_0;
import manthe.rz_0;
import manthe.y2;
import manthe.y5;
import manthe.yC;
import manthe.yd_0;
import manthe.yj_0;

/*
 * Renamed from manthe.zz
 */
public class zz_0
extends y5 {
    private final p4 y = new p4("AntiCheat A", new yd_0(this, "AntiCheat A"));
    private final p4 v = new p4("AntiCheat B", new yj_0(this, "AntiCheat B"));
    private final p4 A = new p4("", new yC(this, ""));
    private final p4 B = new p4("Y-Port", new y2(this, "Y-Port"));
    private final DX u = DX.a((Object)this, "Mode", "Speed mode to use.\nAntiCheat A/B works on various servers\nBhop - Bypasses Old NCP\nY-Port - Bypasses Old NCP", (pb_0)this.y, this.y, this.v, this.B);
    public double z;
    public double C;
    public int x;
    public DF w = DF.a((Object)this, "Steps", "#.#", "", 20.0, 25.5, 30.0, "The amount of degrees to step by per tick.\nThe lower the number the smoother Speed rotates.");

    public zz_0() {
        super("Speed(legit)", 49630, CQ.f, "Increases your movement with various methods doesnt bypass main servers.");
        ((rz_0)this.u.c()).a(new db_0(this));
        this.u.a(this.y, this.w);
        this.a(this.u, this.w);
    }
}

