//Grupo 26: Nicolae Gabriel Caliman
package tp1.logic.gameobjects;

import tp1.logic.GameWorld;
import tp1.logic.Position;
import tp1.view.Messages;

public class Land extends GameObject{
	
	private static final String LAND_NAME = Messages.LAND_NAME;
	private static final String LAND_SHORTCUT = Messages.LAND_SHORTCUT;

	public Land(GameWorld game, Position pos) {
		super(game, pos);
	}
	
	protected Land()
	{
		super();	
	}
	
	@Override
	public boolean isSolid() { return true; } //land es un objeto solido

	@Override
	public boolean interactWith(GameItem item) { 
		boolean canInteract = item.isInPosition(this.pos);
		 
		//si land se encuentra en la misma posicion que item
	    if (canInteract) {
	        item.receiveInteraction(this); //item recibe interacion porparte de land
	    }
	    
	    return canInteract; 
	}

	@Override
	//no recibe interaccion de land
	public boolean receiveInteraction(Land obj) { return false;	}		//no recibe interaccion por parte de Land

	@Override
	//no recibe interaccion de exit door
	public boolean receiveInteraction(ExitDoor obj) { return false; }		//no recibe interaccion por parte de ExitDoor

	@Override
	//no recibe interaccion de mario
	public boolean receiveInteraction(Mario obj) { return false; }	//no recibe interaccion por parte de Mario

	@Override
	//no recibe interaccion de goomba
	public boolean receiveInteraction(Goomba obj) {	return false; }		//no recibe interaccion por parte de Goomba

	@Override
	public boolean receiveInteraction(Mushroom mushroom) {	return false; } 	//no recibe interaccion por parte de Mushroom

	@Override
	public boolean receiveInteraction(Box box) { return false; }	//no recibe interaccion por parte de Box
	
	@Override
	//icono de land
	public String getIcon() { return Messages.LAND;	}	

	@Override
	public void update() { } //land no hace nada

	@Override
	//nombre de land
	protected String getName() { return LAND_NAME; }

	@Override
	//shotrcut de land
	protected String getShortcut() { return LAND_SHORTCUT; }

	@Override
	//constructor por copia
	public GameObject copy() { return new Land(); }	
}
