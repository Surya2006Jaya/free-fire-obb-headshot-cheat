package com.freefire.game.obb.headshot;

public interface PlayerEntity {
    String getId();
    double getX();
    double getY();
    double getZ();
    int getHealth();
    boolean isAlive();
    boolean hasWeapon();
    WeaponInfo getWeapon();
    int getCurrentAmmo(String weaponId);
    int getMagazineSize(String weaponId);
    double getDistance();
}
