package com.ryderbelserion.masher.common;

import com.ryderbelserion.fusion.kyori.FusionKyori;
import net.kyori.adventure.audience.Audience;

public abstract class MasherCommon<S extends Audience, F extends FusionKyori<S>> {

    protected F fusion;

    public void init(final F fusion) {
        this.fusion = fusion;
    }
}