package net.medievalweapons.compat;

import com.zigythebird.playeranim.animation.PlayerAnimResources;
import com.zigythebird.playeranim.animation.PlayerAnimationController;
import com.zigythebird.playeranim.api.PlayerAnimationFactory;
import com.zigythebird.playeranimcore.animation.RawAnimation;
import com.zigythebird.playeranimcore.animation.layered.modifier.AbstractFadeModifier;
import com.zigythebird.playeranimcore.api.firstPerson.FirstPersonMode;
import com.zigythebird.playeranimcore.easing.EasingType;
import com.zigythebird.playeranimcore.enums.PlayState;
import net.medievalweapons.MedievalMain;
import net.medievalweapons.init.TagInit;
import net.medievalweapons.item.BigAxeItem;
import net.medievalweapons.item.LongSwordItem;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Avatar;
import net.minecraft.world.item.ItemStack;

public class DefenseAnimation {

    public static final Identifier LAYER_ID = MedievalMain.identifierOf("defense");
    public static final int PRIORITY = 1500;
    private static final int FADE_IN_TICKS = 4;

    public static void register() {
        PlayerAnimationFactory.ANIMATION_DATA_FACTORY.registerFactory(LAYER_ID, PRIORITY, avatar -> {
            PlayerAnimationController controller = new PlayerAnimationController(avatar, (animationController, data, setter) -> {
                RawAnimation animation = getAnimation(avatar);
                if (animation == null) {
                    animationController.forceAnimationReset();
                    return PlayState.STOP;
                }
                if (!animationController.isActive()) {
                    animationController.removeModifierIf(modifier -> modifier instanceof AbstractFadeModifier);
                    animationController.addModifierBefore(AbstractFadeModifier.standardFadeIn(FADE_IN_TICKS, EasingType.EASE_IN_OUT_SINE));
                }
                return setter.setAnimation(animation);
            });
            controller.setFirstPersonMode(FirstPersonMode.NONE);
            return controller;
        });
    }

    private static RawAnimation getAnimation(Avatar avatar) {
        if (!avatar.isUsingItem() || avatar.getUsedItemHand() != InteractionHand.MAIN_HAND || avatar.isCrouching() || avatar.isVisuallySwimming() || avatar.isPassenger()) {
            return null;
        }
        ItemStack itemStack = avatar.getMainHandItem();
        if (!itemStack.has(DataComponents.BLOCKS_ATTACKS)) {
            return null;
        }
        if (itemStack.is(TagInit.DOUBLE_HANDED_ITEMS) || itemStack.getItem() instanceof LongSwordItem) {
            return build("sword_defense");
        }
        if (itemStack.is(TagInit.ACROSS_DOUBLE_HANDED_ITEMS) || itemStack.getItem() instanceof BigAxeItem) {
            return build("axe_defense");
        }
        return null;
    }

    private static RawAnimation build(String name) {
        return PlayerAnimResources.getAnimationOptional(MedievalMain.identifierOf(name)).map(animation -> RawAnimation.begin().thenLoop(animation)).orElse(null);
    }

}
