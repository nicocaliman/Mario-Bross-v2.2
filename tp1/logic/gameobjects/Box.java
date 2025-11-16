//Gruo 26: Nicolae Gabriel Caliman
package tp1.logic.gameobjects;

import tp1.logic.Action;
import tp1.logic.GameWorld;
import tp1.logic.Position;
import tp1.view.Messages;

public class Box extends GameObject{
	
	private static final String BOX_NAME = Messages.BOX_NAME;
	private static final String BOX_SHORTCUT = Messages.BOX_SHORTCUT;
	
	protected boolean isEmpty;	//compruebo si esta vacio o no (puede soltar mushroom)

	public Box(GameWorld game, Position pos) {
		super(game, pos);
		this.isEmpty = false;	//inicialmente lleno
	}
	
	protected Box()
	{
		super();				//llamo a GameObject()
		this.isEmpty = false;	//lo modifica el parse
	}
	
	//comprobar si el objeto es solido (= land, box)
	@Override
	public boolean isSolid() { return true; }	//es solido
		

	@Override
	public boolean interactWith(GameItem item) 
	{	//si hay un objeto debajo, y se que solo puede intactuar con mario
		boolean canInteract = item.isInPosition(new Position(Action.DOWN, this.pos));
		 
	    if (canInteract) {
	        item.receiveInteraction(this); //mario recibe interaccion por parte de Box
	    }
	    
	    return canInteract; 
	}

	@Override
	public boolean receiveInteraction(Land obj) { return false;	}	//recibe interaccion solo de Mario

	@Override
	public boolean receiveInteraction(ExitDoor obj) { return false;	}	//recibe interaccion solo de Mario

	@Override
	public boolean receiveInteraction(Mario obj) 
	{
		//si el box puede soltar un mushroom
		if (!isEmpty) {
			this.isEmpty = true;	//box vacio
			this.game.addPoints(50);	//agrego +50 pts a la puntuacion total
			
			//creo un mushroom
			Mushroom mushroom = new Mushroom(this.game, new Position(Action.UP, this.pos));
			
			//lo agrego a la lista de objetos pendientes
			this.game.addPendingGameObject(mushroom);
		}
		return true;
	}

	@Override
	public boolean receiveInteraction(Goomba obj) {	return false; }	//recibe interaccion solo de Mario

	@Override
	public boolean receiveInteraction(Mushroom mushroom) { return false; }	//recibe interaccion solo de Mario


	@Override
	public boolean receiveInteraction(Box box) { return false; } //recibe interaccion solo de Mario
	@Override
	public void update() {	}	//se comporta igual que land

	@Override
	public String getIcon() 
	{
		return (!this.isEmpty ? Messages.BOX: Messages.EMPTY_BOX);	//icono de box
	}

	@Override
	protected String getName() { return BOX_NAME; }	//nombre de box

	@Override
	protected String getShortcut() { return BOX_SHORTCUT; }	//abreviatura de box
	
	
	@Override
	protected GameObject parse(String[] objWords, GameWorld game) {
		
	    // Primero usamos el parse genérico de GameObject
	    Box b = (Box) super.parse(objWords, game);
	    
	    if (b != null) 
	    {
		    // Si tiene tres → "(x,y) Box Empty" o "(x,y) Box Full"
		    if (objWords.length == 3) {
		        if (objWords[2].equalsIgnoreCase("Empty") || objWords[2].equalsIgnoreCase("E"))
		            b.isEmpty = true;
		    }
	    }
		    return b;
	}


	@Override
	public GameObject copy() {	return new Box(); }	//constructor por copia

	@Override 
	public String toString()
	{
		return super.toString() + (this.isEmpty ? " is empty" : " is not empty" );	//representacion de box
	}
}
