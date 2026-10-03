package brentmaas.buildguide.fabric;

import com.mojang.blaze3d.platform.InputConstants;

import brentmaas.buildguide.common.AbstractInputHandler;
import brentmaas.buildguide.common.BuildGuide;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.KeyMapping.Category;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;

public class InputHandler extends AbstractInputHandler {
	public IKeyBind registerKeyBind(String name, String keyName) {
		return new KeyBindImpl(name, keyName);
	}
	
	public void registerOnKeyInput() {
		ClientTickEvents.END_CLIENT_TICK.register(this::onKeyInputProxy);
	}
	
	public void onKeyInputProxy(Minecraft minecraft) {
		onKeyInput();
	}
	
	public class KeyBindImpl implements IKeyBind {
		private static final Category keyCategory = Category.register(Identifier.tryBuild(BuildGuide.modid, BuildGuide.modid));
		private KeyMapping bind;
		
		public KeyBindImpl(String name, String keyName) {
			bind = KeyMappingHelper.registerKeyMapping(new KeyMapping(name, InputConstants.Type.KEYBOARD, InputConstants.getKey(keyName).getValue(), keyCategory));
		}
		
		public boolean isDown() {
			return bind.isDown();
		}
	}
}
