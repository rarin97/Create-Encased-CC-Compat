package net.Rarin.create_connected_encased.blocks;

import com.hlysine.create_connected.content.dashboard.DashboardBlock;
import com.hlysine.create_connected.content.dashboard.DashboardBlockEntity;
import net.Rarin.create_connected_encased.registries.CCEncasedBlockEntities;
import net.minecraft.world.level.block.entity.BlockEntityType;

public class CustomDashboardBlock extends DashboardBlock {

    private final String type;

    public CustomDashboardBlock(Properties properties, String type) {
        super(properties);
        this.type = type;
    }

    public String getType() {
        return type;
    }

    @Override
    public BlockEntityType<? extends DashboardBlockEntity> getBlockEntityType() {
        return CCEncasedBlockEntities.DASHBOARD.get();
    }
}
