//Grupo 26: Nicolae Gabriel Caliman
package tp1.logic.gameobjects;

import tp1.logic.Action;
import tp1.logic.GameWorld;
import tp1.logic.Position;
import tp1.view.Messages;

public class Goomba extends MovingObject{

	private static final String GOOMBA_NAME = Messages.GOOMBA_NAME;
	private static final String GOOMBA_SHORTCUT = Messages.GOOMBA_SHORTCUT;
	
	public Goomba(GameWorld game, Position pos) 
	{
		super(game, pos);	//llamo al constructor de MovingObject que a su vez llama a GameObject
		this.dir = Action.LEFT;	//direccion inicial: LEFT
		this.isFalling = !super.hasGroundBelow();	
	}
	
	protected Goomba()
	{
		super();
		this.dir = Action.LEFT;
		this.isFalling = false;
	}
	
	@Override
	public boolean isSolid() {	return false; }	//goomba no es un objeto solido

	@Override
	public boolean interactWith(GameItem item) {
		 boolean canInteract = item.isInPosition(this.pos);
		 
		    if (canInteract) {
		        item.receiveInteraction(this); // << segundo despacho
		    }
		    
		    return canInteract;
	}

	@Override
	public boolean receiveInteraction(Land obj) { return false;	}	//no recibe interaccion por parte de land

	@Override
	public boolean receiveInteraction(ExitDoor obj) { return false;	}	//no recibe interaccion por parte de exit door

	@Override
	public boolean receiveInteraction(Mushroom mushroom) {	return false; }

	@Override
	public boolean receiveInteraction(Mario obj) 
	{
			this.dead();				//goomba muere
			this.game.addPoints(100);	//player recibe +100 puntos
		return true;
	}

	@Override
	public boolean receiveInteraction(Goomba obj) {	return false; } //no recibe interaccion por parte de otro goomba

	@Override
	public boolean receiveInteraction(Box box) { return false; }
	
	@Override
	public String getIcon()	{ return Messages.GOOMBA;}	//icono de goomba
	
	@Override
	public void update() {
		//ejecutar movimiento automatico del GOOMBA
		super.executeAutoMovement();	
		
		this.game.doInteractionsFrom(this);
	}	
		
		//representacion de goomba
		@Override
		public String toString()
		{
			return "Goomba " + (!this.isAlive() ? "[dead] " : "[alive] ") + 
					this.pos + (this.isInAir() ? " falling": " not falling") + 
					" moving " + this.dir;
		}

		@Override
		protected String getName() { return GOOMBA_NAME; }	//nombre de goomba

		@Override
		protected String getShortcut() { return GOOMBA_SHORTCUT; } 	//abreviatura de goomba

		@Override
		public GameObject copy() { return new Goomba();	}	
}
