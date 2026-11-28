package anightdazingzoroark.squirrelwitchery.server.items;

import anightdazingzoroark.squirrelwitchery.SquirrelWitcheryUtils;
import anightdazingzoroark.squirrelwitchery.server.entity.MagicalSquirrelEntity;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.entity.Entity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.util.Date;
import java.util.List;

public class MagicalSquirrelEssenceItem extends Item {
    public MagicalSquirrelEssenceItem() {
        super();
        this.setMaxStackSize(1);
    }

    @SideOnly(Side.CLIENT)
    public void addInformation(ItemStack stack, @Nullable World worldIn, List<String> tooltip, ITooltipFlag flagIn) {
        NBTTagCompound stackNBT = stack.getTagCompound().getCompoundTag("MagicalSquirrel");

        //owner tooltip
        if (stackNBT.hasKey("OwnerLeast") && stackNBT.hasKey("OwnerMost")) {
            Entity ownerEntity = SquirrelWitcheryUtils.getEntityWithUUID(worldIn, stackNBT.getUniqueId("Owner"));
            if (ownerEntity != null) {
                tooltip.add(I18n.format("item.magical_squirrel_essence.owner", ownerEntity.getName()));
            }
        }

        //death time
        if (stackNBT.hasKey("DeathTime")) {
            long deathTime = stackNBT.getLong("DeathTime");
            SimpleDateFormat sdf = new SimpleDateFormat("MMM dd yyyy HH:mm:ss");
            String formattedDeathTime = sdf.format(Date.from(Instant.ofEpochMilli(deathTime)));
            tooltip.add(I18n.format("item.magical_squirrel_essence.death_time", formattedDeathTime));
        }
    }

    @NotNull
    public static NBTTagCompound createNBTFromEntity(@NotNull MagicalSquirrelEntity magicalSquirrelEntity) {
        NBTTagCompound squirrelData = new NBTTagCompound();
        if (magicalSquirrelEntity.getOwnerId() != null) squirrelData.setUniqueId("Owner", magicalSquirrelEntity.getOwnerId());
        squirrelData.setBoolean("Transformed", magicalSquirrelEntity.getTransformed());
        squirrelData.setByte("Behavior", (byte) magicalSquirrelEntity.getBehavior().ordinal());
        squirrelData.setString("CustomName", magicalSquirrelEntity.getCustomNameTag());
        squirrelData.setBoolean("CustomNameVisible", magicalSquirrelEntity.getAlwaysRenderNameTag());
        squirrelData.setLong("DeathTime", Instant.now().toEpochMilli());
        return squirrelData;
    }
}
