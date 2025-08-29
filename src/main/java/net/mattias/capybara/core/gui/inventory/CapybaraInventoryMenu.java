package net.mattias.capybara.core.gui.inventory;

import net.mattias.capybara.core.entity.custom.CapybaraEntity;
import net.mattias.capybara.core.item.ModItems;
import net.mattias.capybara.core.gui.ModMenuTypes;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class CapybaraInventoryMenu extends AbstractContainerMenu {
    private static final int CONTAINER_SIZE = 3;
    private final SimpleContainer capybaraContainer;
    public final CapybaraEntity capybara;

    public static CapybaraInventoryMenu create(int i, Inventory inventory, FriendlyByteBuf buf) {
        if (buf == null) {
            return new CapybaraInventoryMenu(i, inventory, new SimpleContainer(CONTAINER_SIZE), null);
        }

        int entityId = buf.readInt();
        CapybaraEntity capybara = (CapybaraEntity) inventory.player.level().getEntity(entityId);

        if (capybara == null) {
            return new CapybaraInventoryMenu(i, inventory, new SimpleContainer(CONTAINER_SIZE), null);
        }

        return new CapybaraInventoryMenu(i, inventory, capybara.getInventory(), capybara);
    }

    public CapybaraInventoryMenu(int containerId, Inventory playerInventory, SimpleContainer simpleContainer, CapybaraEntity capybara) {
        super(ModMenuTypes.CAPYBARA_INVENTORY.get(), containerId);
        this.capybara = capybara;
        this.capybaraContainer = simpleContainer;
        this.capybaraContainer.startOpen(playerInventory.player);

        // Cosmetic Slot
        this.addSlot(new Slot(simpleContainer, 0, 8, 18) {
            @Override
            public boolean mayPlace(ItemStack stack) {
                return stack.is(ModItems.CAPYBARA_TOP_HAT.get());
            }

            @Override
            public int getMaxStackSize() {
                return 1;
            }

            @Override
            public boolean mayPickup(Player player) {
                return true;
            }
        });

        // Armor Slot
        this.addSlot(new Slot(simpleContainer, 1, 8, 36) {
            @Override
            public boolean mayPlace(ItemStack stack) {
                return stack.is(ModItems.CAPYBARA_IRON_ARMOR.get()) ||
                        stack.is(ModItems.CAPYBARA_GOLD_ARMOR.get()) ||
                        stack.is(ModItems.CAPYBARA_DIAMOND_ARMOR.get());
            }

            @Override
            public int getMaxStackSize() {
                return 1;
            }

            @Override
            public boolean mayPickup(Player player) {
                return true;
            }
        });

        this.addSlot(new Slot(simpleContainer, 2, 8, 54) {
            @Override
            public boolean mayPlace(ItemStack stack) {
                return false;
            }
        });

        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 9; ++j) {
                this.addSlot(new Slot(playerInventory, j + i * 9 + 9,
                        8 + j * 18, 102 + i * 18 - 18));
            }
        }

        for (int k = 0; k < 9; ++k) {
            this.addSlot(new Slot(playerInventory, k, 8 + k * 18, 142));
        }
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        ItemStack result = ItemStack.EMPTY;
        Slot slot = this.slots.get(index);

        if (slot != null && slot.hasItem()) {
            ItemStack stack = slot.getItem();
            result = stack.copy();

            if (index < CONTAINER_SIZE) {
                if (!this.moveItemStackTo(stack, CONTAINER_SIZE, this.slots.size(), true)) {
                    return ItemStack.EMPTY;
                }
            } else {
                boolean moved = false;

                if (stack.is(ModItems.CAPYBARA_TOP_HAT.get()) ||
                        stack.is(Items.SADDLE)) {
                    moved = this.moveItemStackTo(stack, 0, 1, false);
                }
                else if (stack.is(ModItems.CAPYBARA_IRON_ARMOR.get()) ||
                        stack.is(ModItems.CAPYBARA_GOLD_ARMOR.get()) ||
                        stack.is(ModItems.CAPYBARA_DIAMOND_ARMOR.get())) {
                    moved = this.moveItemStackTo(stack, 1, 2, false);
                }

                if (!moved) {
                    if (index < 36) {
                        this.moveItemStackTo(stack, 36, 45, false);
                    } else {
                        this.moveItemStackTo(stack, 0, 36, false);
                    }

                    if (stack.isEmpty()) {
                        return ItemStack.EMPTY;
                    }
                }
            }

            if (stack.isEmpty()) {
                slot.set(ItemStack.EMPTY);
            } else {
                slot.setChanged();
            }
        }

        return result;
    }

    @Override
    public boolean stillValid(Player player) {
        return this.capybara != null
                && this.capybaraContainer.stillValid(player)
                && this.capybara.isAlive()
                && this.capybara.distanceTo(player) < 8.0F;
    }

    @Override
    public void removed(Player player) {
        super.removed(player);
        this.capybaraContainer.stopOpen(player);
    }

    @Override
    public boolean canTakeItemForPickAll(ItemStack stack, Slot slot) {
        return true;
    }

    @Override
    public void clicked(int slotId, int button, ClickType clickType, Player player) {
        if (slotId >= 0 && slotId < CONTAINER_SIZE) {
            Slot slot = this.slots.get(slotId);
            if (slot != null && slot.hasItem()) {
                ItemStack stack = slot.getItem();

                boolean isCosmetic = stack.is(ModItems.CAPYBARA_TOP_HAT.get()) ||
                        stack.is(Items.SADDLE);
                boolean isArmor = stack.is(ModItems.CAPYBARA_IRON_ARMOR.get()) ||
                        stack.is(ModItems.CAPYBARA_GOLD_ARMOR.get()) ||
                        stack.is(ModItems.CAPYBARA_DIAMOND_ARMOR.get());

                if ((slotId == 0 && isCosmetic) || (slotId == 1 && isArmor)) {
                    super.clicked(slotId, button, clickType, player);
                    return;
                }
            }
        }
        super.clicked(slotId, button, clickType, player);
    }
}