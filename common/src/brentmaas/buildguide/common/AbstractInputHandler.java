package brentmaas.buildguide.common;

import brentmaas.buildguide.common.shape.ShapeSet.Origin;

public abstract class AbstractInputHandler {
	private IKeyBind openBuildGuide;
	private IKeyBind toggleEnable;
	private IKeyBind setOrigin;
	private IKeyBind setGlobalOrigin;
	
	public abstract IKeyBind registerKeyBind(String name, String keyName);
	public abstract void registerOnKeyInput();
	
	public void register() {
		openBuildGuide = registerKeyBind("key.buildguide.openbuildguide", "key.keyboard.b");
		toggleEnable = registerKeyBind("key.buildguide.toggleenable", "key.keyboard.unknown");
		setOrigin = registerKeyBind("key.buildguide.setorigin", "key.keyboard.unknown");
		setGlobalOrigin = registerKeyBind("key.buildguide.setglobalorigin", "key.keyboard.unknown");
	}
	
	public void onKeyInput() {
		if(openBuildGuide.isDown()) {
			BuildGuide.screenHandler.showScreen(BuildGuide.stateManager.getState().createNewScreen());
		}
		
		if(toggleEnable.isDown()) {
			BuildGuide.stateManager.getState().initCheck();
			BuildGuide.stateManager.getState().setEnabled(!BuildGuide.stateManager.getState().isEnabled()); 
		}
		
		if(setOrigin.isDown() && BuildGuide.stateManager.getState().isShapeAvailable()) { 
			BuildGuide.stateManager.getState().resetOrigin();
		}
		
		if(setGlobalOrigin.isDown() && BuildGuide.stateManager.getState().isShapeAvailable()) {
			Origin pos = BuildGuide.shapeHandler.getPlayerPosition();
			int dx = pos.x - BuildGuide.stateManager.getState().getCurrentShapeSet().getOriginX();
			int dy = pos.y - BuildGuide.stateManager.getState().getCurrentShapeSet().getOriginY();
			int dz = pos.z - BuildGuide.stateManager.getState().getCurrentShapeSet().getOriginZ();
			BuildGuide.stateManager.getState().shiftOrigins(dx, dy, dz);
		}
	}
	
	public interface IKeyBind {
		public static final String category = "key.category.buildguide.buildguide";
		
		public boolean isDown();
	}
}
