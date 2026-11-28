/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.AO;
import manthe.CQ;
import manthe.DB;
import manthe.DF;
import manthe.y5;

public class yT
extends y5 {
    private final DB w = DB.a((Object)this, "Speed Check", false, "Ignore falling when Speed is enabled.");
    private final DF v = DF.a((Object)this, "Fall Dist", "#.#", "m", 0.1, 2.0, 5.0, "The amount of blocks to fall before attempting to lag back.");
    private final AO u = new AO();
    private boolean x;

    public yT() {
        super("AntiFall", 16028225, CQ.f, "Helps you with your Parkinson's\nPrevents you from falling into the void.");
        this.a(this.w, this.v);
    }
}

