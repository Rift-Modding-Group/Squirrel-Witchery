package anightdazingzoroark.squirrelwitchery.server.aspects;

import anightdazingzoroark.squirrelwitchery.SquirrelWitchery;
import anightdazingzoroark.squirrelwitchery.server.items.SquirrelWitcheryItems;
import com.pam.harvestcraft.blocks.CropRegistry;
import com.pam.harvestcraft.blocks.FruitRegistry;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.oredict.OreDictionary;
import thaumcraft.api.ThaumcraftApi;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.AspectHelper;
import thaumcraft.api.aspects.AspectList;
import thaumcraft.api.aspects.AspectRegistryEvent;

import java.util.ArrayList;
import java.util.List;

public final class SquirrelWitcheryAspects {
    private static final List<AspectAssignment<?>> ASPECT_ASSIGNMENTS = new ArrayList<>();
    public static final Aspect RISUNIUM = new Aspect(
            "risunium", 0xFB8E9A, null,
            new ResourceLocation(SquirrelWitchery.MODID, "textures/aspects/risunium.png"), 1
    );

    public static void assignAspects() {
        //---item assignments---
        ASPECT_ASSIGNMENTS.add(new AspectAssignment<Item>(SquirrelWitcheryItems.NUT, false, new AspectPair(RISUNIUM, 5)));
        ASPECT_ASSIGNMENTS.add(new AspectAssignment<Item>(SquirrelWitcheryItems.BIG_NUT, false, new AspectPair(RISUNIUM, 35)));
        ASPECT_ASSIGNMENTS.add(new AspectAssignment<Item>(SquirrelWitcheryItems.SQUIRREL_FUR, false,
                new AspectPair(RISUNIUM, 10), new AspectPair(Aspect.BEAST, 10)
        ));
        ASPECT_ASSIGNMENTS.add(new AspectAssignment<Item>(
                SquirrelWitcheryItems.CRYSTALLIZED_SQUIRREL_HEART, false,
                new AspectPair(RISUNIUM, 30), new AspectPair(Aspect.BEAST, 5), new AspectPair(Aspect.CRYSTAL, 5),
                new AspectPair(Aspect.MAGIC, 5)
        ));
        ASPECT_ASSIGNMENTS.add(new AspectAssignment<Item>(
                SquirrelWitcheryItems.WITCH_HAT, OreDictionary.WILDCARD_VALUE, true,
                new AspectPair(RISUNIUM, 89), new AspectPair(Aspect.CRAFT, 7), new AspectPair(Aspect.MAGIC, 7)
        ));
        ASPECT_ASSIGNMENTS.add(new AspectAssignment<Item>(
                SquirrelWitcheryItems.WITCH_ROBE, OreDictionary.WILDCARD_VALUE, true,
                new AspectPair(RISUNIUM, 156), new AspectPair(Aspect.CRAFT, 36), new AspectPair(Aspect.MAGIC, 13)
        ));
        ASPECT_ASSIGNMENTS.add(new AspectAssignment<Item>(
                SquirrelWitcheryItems.WITCH_SKIRT, OreDictionary.WILDCARD_VALUE, true,
                new AspectPair(RISUNIUM, 136), new AspectPair(Aspect.CRAFT, 31), new AspectPair(Aspect.MAGIC, 12)
        ));
        ASPECT_ASSIGNMENTS.add(new AspectAssignment<Item>(
                SquirrelWitcheryItems.WITCH_BOOTS, OreDictionary.WILDCARD_VALUE, true,
                new AspectPair(RISUNIUM, 78), new AspectPair(Aspect.CRAFT, 18), new AspectPair(Aspect.MAGIC, 10)
        ));
        //note to self: in gimp, use 0x791aa1 to color dark witch costume
        ASPECT_ASSIGNMENTS.add(new AspectAssignment<Item>(
                SquirrelWitcheryItems.DARK_WITCH_HAT, OreDictionary.WILDCARD_VALUE, true,
                new AspectPair(RISUNIUM, 89), new AspectPair(Aspect.MAGIC, 15),
                new AspectPair(Aspect.LIGHT, 64), new AspectPair(Aspect.DARKNESS, 64),
                new AspectPair(Aspect.CRAFT, 18), new AspectPair(Aspect.FLUX, 6)
        ));
        ASPECT_ASSIGNMENTS.add(new AspectAssignment<Item>(
                SquirrelWitcheryItems.DARK_WITCH_ROBE, OreDictionary.WILDCARD_VALUE, true,
                new AspectPair(RISUNIUM, 140), new AspectPair(Aspect.MAGIC, 14),
                new AspectPair(Aspect.LIFE, 48), new AspectPair(Aspect.DEATH, 48),
                new AspectPair(Aspect.CRAFT, 31), new AspectPair(Aspect.ELDRITCH, 10)
        ));
        ASPECT_ASSIGNMENTS.add(new AspectAssignment<Item>(
                SquirrelWitcheryItems.DARK_WITCH_SKIRT, OreDictionary.WILDCARD_VALUE, true,
                new AspectPair(RISUNIUM, 125), new AspectPair(Aspect.MAGIC, 13),
                new AspectPair(Aspect.ORDER, 32), new AspectPair(Aspect.ENTROPY, 32),
                new AspectPair(Aspect.CRAFT, 27), new AspectPair(Aspect.ELDRITCH, 8)
        ));
        ASPECT_ASSIGNMENTS.add(new AspectAssignment<Item>(
                SquirrelWitcheryItems.DARK_WITCH_BOOTS, OreDictionary.WILDCARD_VALUE, true,
                new AspectPair(RISUNIUM, 78), new AspectPair(Aspect.MAGIC, 12),
                new AspectPair(Aspect.CRAFT, 9), new AspectPair(Aspect.FLUX, 6)
        ));
        ASPECT_ASSIGNMENTS.add(new AspectAssignment<Item>(
                SquirrelWitcheryItems.WITCH_BROOM, true,
                new AspectPair(RISUNIUM, 51), new AspectPair(Aspect.FLIGHT, 46), new AspectPair(Aspect.MAGIC, 23),
                new AspectPair(Aspect.EARTH, 13), new AspectPair(Aspect.AIR, 16)
        ));
        ASPECT_ASSIGNMENTS.add(new AspectAssignment<Item>(
                SquirrelWitcheryItems.WITCH_STAFF, true,
                new AspectPair(RISUNIUM, 69), new AspectPair(Aspect.MAGIC, 81), new AspectPair(Aspect.EARTH, 39),
                new AspectPair(Aspect.ENTROPY, 47), new AspectPair(Aspect.ENERGY, 77)
        ));
        ASPECT_ASSIGNMENTS.add(new AspectAssignment<Item>(
                SquirrelWitcheryItems.RISUNIC_FOCAL_POWER_BOOSTER, false,
                new AspectPair(RISUNIUM, 25), new AspectPair(Aspect.MECHANISM, 10), new AspectPair(Aspect.ENERGY, 10)
        ));
        ASPECT_ASSIGNMENTS.add(new AspectAssignment<Item>(
                SquirrelWitcheryItems.RISUNIC_FOCAL_LINGERER, false,
                new AspectPair(RISUNIUM, 25), new AspectPair(Aspect.MECHANISM, 10), new AspectPair(Aspect.ENTROPY, 10)
        ));
        ASPECT_ASSIGNMENTS.add(new AspectAssignment<Item>(
                SquirrelWitcheryItems.RISUNIC_FOCAL_PROJECTILE_BOOSTER, false,
                new AspectPair(RISUNIUM, 25), new AspectPair(Aspect.MECHANISM, 10), new AspectPair(Aspect.MOTION, 10)
        ));
        ASPECT_ASSIGNMENTS.add(new AspectAssignment<Item>(
                SquirrelWitcheryItems.WITCH_SHOTGUN, false,
                new AspectPair(RISUNIUM, 87), new AspectPair(Aspect.MECHANISM, 42), new AspectPair(Aspect.ENTROPY, 39),
                new AspectPair(Aspect.TOOL, 41)
        ));
        ASPECT_ASSIGNMENTS.add(new AspectAssignment<Item>(
                SquirrelWitcheryItems.NUTSABER_CORE, false,
                new AspectPair(RISUNIUM, 55), new AspectPair(Aspect.MECHANISM, 30), new AspectPair(Aspect.ENERGY, 20)
        ));
        ASPECT_ASSIGNMENTS.add(new AspectAssignment<Item>(
                SquirrelWitcheryItems.NUTSABER, false,
                new AspectPair(RISUNIUM, 105), new AspectPair(Aspect.AVERSION, 50), new AspectPair(Aspect.ENERGY, 45),
                new AspectPair(Aspect.TOOL, 35), new AspectPair(Aspect.MECHANISM, 25)
        ));
        ASPECT_ASSIGNMENTS.add(new AspectAssignment<Item>(
                SquirrelWitcheryItems.SQUIRREL_TAIL_HAMMER, OreDictionary.WILDCARD_VALUE, false,
                new AspectPair(Aspect.AVERSION, 12)
        ));
        ASPECT_ASSIGNMENTS.add(new AspectAssignment<Item>(
                SquirrelWitcheryItems.MAGICAL_SQUIRREL_ESSENCE, false,
                new AspectPair(RISUNIUM, 25), new AspectPair(Aspect.VOID, 15)
        ));

        if (Loader.isModLoaded("harvestcraft")) {
            ASPECT_ASSIGNMENTS.add(new SquirrelWitcheryAspects.AspectAssignment<Item>(
                    CropRegistry.getFood(CropRegistry.PEANUT), false,
                    new SquirrelWitcheryAspects.AspectPair(RISUNIUM, 5)
            ));
            ASPECT_ASSIGNMENTS.add(new SquirrelWitcheryAspects.AspectAssignment<Item>(
                    CropRegistry.getFood(CropRegistry.WATERCHESTNUT), false,
                    new SquirrelWitcheryAspects.AspectPair(RISUNIUM, 5)
            ));
            ASPECT_ASSIGNMENTS.add(new SquirrelWitcheryAspects.AspectAssignment<Item>(
                    FruitRegistry.getFood(FruitRegistry.HAZELNUT), false,
                    new SquirrelWitcheryAspects.AspectPair(RISUNIUM, 5)
            ));
            ASPECT_ASSIGNMENTS.add(new SquirrelWitcheryAspects.AspectAssignment<Block>(
                    FruitRegistry.getSapling(FruitRegistry.HAZELNUT), false,
                    new SquirrelWitcheryAspects.AspectPair(RISUNIUM, 5)
            ));
            ASPECT_ASSIGNMENTS.add(new SquirrelWitcheryAspects.AspectAssignment<Item>(
                    FruitRegistry.getFood(FruitRegistry.COCONUT), false,
                    new SquirrelWitcheryAspects.AspectPair(RISUNIUM, 35)
            ));
            ASPECT_ASSIGNMENTS.add(new SquirrelWitcheryAspects.AspectAssignment<Block>(
                    FruitRegistry.getSapling(FruitRegistry.COCONUT), false,
                    new SquirrelWitcheryAspects.AspectPair(RISUNIUM, 15)
            ));
            ASPECT_ASSIGNMENTS.add(new SquirrelWitcheryAspects.AspectAssignment<Item>(
                    FruitRegistry.getFood(FruitRegistry.CHESTNUT), false,
                    new SquirrelWitcheryAspects.AspectPair(RISUNIUM, 5)
            ));
            ASPECT_ASSIGNMENTS.add(new SquirrelWitcheryAspects.AspectAssignment<Block>(
                    FruitRegistry.getSapling(FruitRegistry.CHESTNUT), false,
                    new SquirrelWitcheryAspects.AspectPair(RISUNIUM, 5)
            ));
            ASPECT_ASSIGNMENTS.add(new SquirrelWitcheryAspects.AspectAssignment<Item>(
                    FruitRegistry.getFood(FruitRegistry.WALNUT), false,
                    new SquirrelWitcheryAspects.AspectPair(RISUNIUM, 5)
            ));
            ASPECT_ASSIGNMENTS.add(new SquirrelWitcheryAspects.AspectAssignment<Block>(
                    FruitRegistry.getSapling(FruitRegistry.WALNUT), false,
                    new SquirrelWitcheryAspects.AspectPair(RISUNIUM, 5)
            ));
            ASPECT_ASSIGNMENTS.add(new SquirrelWitcheryAspects.AspectAssignment<Item>(
                    FruitRegistry.getFood(FruitRegistry.NUTMEG), false,
                    new SquirrelWitcheryAspects.AspectPair(RISUNIUM, 5)
            ));
            ASPECT_ASSIGNMENTS.add(new SquirrelWitcheryAspects.AspectAssignment<Block>(
                    FruitRegistry.getSapling(FruitRegistry.NUTMEG), false,
                    new SquirrelWitcheryAspects.AspectPair(RISUNIUM, 5)
            ));
        }

        //---entity assignments---
        ThaumcraftApi.registerEntityTag(
                "squirrel",
                new AspectList().add(RISUNIUM, 15).add(Aspect.BEAST, 10)
        );
        ThaumcraftApi.registerEntityTag(
                "squirrel_with_gun",
                new AspectList().add(RISUNIUM, 15).add(Aspect.BEAST, 10).add(Aspect.AVERSION, 10)
        );
        ThaumcraftApi.registerEntityTag("magical_squirrel", new AspectList().add(RISUNIUM, 100));
        ThaumcraftApi.registerEntityTag(
                "swarmer_squirrel",
                new AspectList().add(RISUNIUM, 15).add(Aspect.AVERSION, 10).add(Aspect.DARKNESS, 10)
        );
    }

    @SubscribeEvent
    public void onAspectRegistry(AspectRegistryEvent event) {
        for (AspectAssignment<?> itemAspectAssignment : ASPECT_ASSIGNMENTS) {
            ItemStack itemStack;
            if (itemAspectAssignment.object instanceof Item item) {
                int metadataToUse;
                if (itemAspectAssignment.metadata == OreDictionary.WILDCARD_VALUE) metadataToUse = 0;
                else metadataToUse = itemAspectAssignment.metadata;
                itemStack = new ItemStack(item, 1, metadataToUse);
            }
            else if (itemAspectAssignment.object instanceof Block block) itemStack = new ItemStack(block);
            else throw new RuntimeException();

            AspectList aspects;
            if (itemAspectAssignment.clearExistingAspects) aspects = new AspectList();
            else {
                aspects = AspectHelper.getObjectAspects(itemStack);
                aspects = aspects == null ? new AspectList() : aspects.copy();
            }

            for (AspectPair aspectPair : itemAspectAssignment.aspects) {
                aspects.merge(aspectPair.aspect, aspectPair.amount);
            }

            if (itemAspectAssignment.metadata == OreDictionary.WILDCARD_VALUE) {
                itemStack.setItemDamage(OreDictionary.WILDCARD_VALUE);
            }
            event.register.registerObjectTag(itemStack, aspects);
        }
    }

    private record AspectAssignment<T>(T object, int metadata, boolean clearExistingAspects, AspectPair... aspects) {
        private AspectAssignment(T object, boolean clearExistingAspects, AspectPair... aspects) {
            this(object, 0, clearExistingAspects, aspects);
        }
    }

    private record AspectPair(Aspect aspect, int amount) {}
}
