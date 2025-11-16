package tp1.logic.gameobjects;

import tp1.logic.Action;
import tp1.logic.GameWorld;
import tp1.logic.Position;
import tp1.view.Messages;

public class Mushroom extends MovingObject{

	private static final String MUSHROOM_NAME = Messages.MUSHROOM_NAME;
	private static final String MUSHROOM_SHORTCUT = Messages.MUSHROOM_SHORTCUT;
	
	public Mushroom(GameWorld game, Position pos) {
		super(game, pos);
		this.dir = Action.RIGHT;
		this.isFalling = false;
	}
	
	protected Mushroom()
	{
		super();
		this.isFalling = false;
		this.dir = Action.RIGHT;
	}

	@Override
	public boolean interactWith(GameItem item) {
		 boolean canInteract = item.isInPosition(this.pos);
		 
		    if (canInteract) {
		        item.receiveInteraction(this); // << segundo despacho
		    }
		    
		    return canInteract;
	}

	@Override
	public boolean receiveInteraction(Land obj) { return false; }	//interactua solo con Mario

	@Override
	public boolean receiveInteraction(ExitDoor obj) { return false; }	//interactua solo con Mario
	
	@Override
	public boolean receiveInteraction(Mushroom mushroom) {	return false;	} //interactua solo con Mario

	@Override
	public boolean receiveInteraction(Mario obj)
	{
		this.dead();	//mushroom muere si Mario es Big o Small
		return true;
	}

	@Override
	public boolean receiveInteraction(Goomba obj) {	return false; }	//interactua solo con Mario

	@Override
	public void update() {
		//ejecutar movimiento automatico de MUSHROOm
				this.executeAutoMovement();	
				
				this.game.doInteractionsFrom(this);
	}
	
	@Override
	public String getIcon() { return Messages.MUSHROOM; }

	@Override
	public boolean receiveInteraction(Box box) { return false; }	//no recibe interaccion por parte de Box

	@Override
	protected String getName() { return MUSHROOM_NAME; }	//nombre de la seta

	@Override
	protected String getShortcut() { return MUSHROOM_SHORTCUT; }	//abreviatura de la seta

	@Override
	public GameObject copy() {	return new Mushroom(); }
}
