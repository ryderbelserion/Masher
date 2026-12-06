package com.ryderbelserion.masher.loader;

public interface MasherBootstrap {

    void onLoad();

    default void onEnable() {}

    default void onDisable() {}

    Object getLoader();

}