package com.ryderbelserion.masher.paper.loader;

public interface MasherBootstrap {

    void onLoad();

    default void onEnable() {}

    default void onDisable() {}

    Object getLoader();

}