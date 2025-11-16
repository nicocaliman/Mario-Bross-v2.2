//Grupo 26: Nicolae Gabriel Caliman
package tp1.logic.gameobjects;

import tp1.logic.Action;
import tp1.logic.GameWorld;
import tp1.logic.Position;

public abstract class MovingObject extends GameObject{
	
	protected boolean isFalling;		//para saber si cae
	protected Action dir;	//direccion del moving object

	public MovingObject(GameWorld game, Position pos) {
		super(game, pos);
	}
	
	public MovingObject() {
	}

	protected boolean isInAir()
	{
		return this.isFalling;
	}
	
	protected GameObject parse(String[] objWords, GameWorld game)
	{
		MovingObject mo = (MovingObject) super.parse(objWords, game);
		
		if (mo != null)
		{
			if (objWords.length >= 3) {
				mo.dir = Action.parse(objWords[2]);
			}
			
			Position posBelow = new Position(Action.DOWN, mo.pos);
			if (!mo.game.isSolid(posBelow)) {
				mo.isFalling = true;
			}
		}
		
		return mo;
	}
	
	protected void executeAutoMovement()
	{
		//si object se encuentra sobre un objeto solido
	    if (hasGroundBelow()) 
	    {
	    	//realizar movimiento automatico
	        moveObjectHorizontal();
	        this.isFalling = false;
	    } 
	    else	//si no tiene suelo debajo 
	    {
	    	//cae hasta encontrar un objeto solido
	        moveObjectDown();
	        this.isFalling = true;
	    }
	}
	
	protected boolean hasGroundBelow() 
	{
		//calculo la posicion que hay debajo del object
	    Position posBelow = new Position(Action.DOWN, this.pos);
	    return game.isSolid(posBelow);	//true si la posicion de abajo contiene un objeto solido (LAND)
	}
	
	//ejecutar movimiento lateral del object
	private void moveObjectHorizontal() 
	{
		//calculo la nueva posicion a la que se desplazaria el object
	    Position newPosition = new Position(this.dir, this.pos);

	    //si sale por los bordes laterales o choca contra un objeto solido (LAND) lateralmente
	    if (newPosition.isOutOfBoardSides() || game.isSolid(newPosition)) {
	        // cambio de dirección; si LEFT -> RIGHT, si RIGHT -> LEFT
	        this.dir = (this.dir == Action.LEFT ? Action.RIGHT : Action.LEFT);
	    } 
	    else	//sino
	    {
	    	//confirmo la nueva posicion
	        this.pos = newPosition;
	    }
	}

	//ejecutar caida del object
	private void moveObjectDown() 
	{
	    this.pos = new Position(Action.DOWN, this.pos);

	    //si sale del tablero por abajo
	    if (pos.isOutOfBoardBottom()) 
	    {
	    	//muere
	    	this.dead();	//llamo a dead() de la clase GameObject.java
	    }
	}	
}
