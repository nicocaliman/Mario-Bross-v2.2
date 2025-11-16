//Grupo 26: Nicolae Gabriel Caliman
package tp1.logic.gameobjects;

import java.util.ArrayList;
import java.util.List;

import tp1.logic.Action;
import tp1.logic.ActionList;
import tp1.logic.GameWorld;
import tp1.logic.Position;
import tp1.view.Messages;

public class Mario extends MovingObject{
	
	private static final String MARIO_NAME = Messages.MARIO_NAME;
	private static final String MARIO_SHORTCUT = Messages.MARIO_SHORTCUT;
	
	private boolean isBig;
	private ActionList actionList; 
	
	public Mario(GameWorld game, Position pos) {
		super(game, pos);
		this.dir = Action.RIGHT;	//movimiento inicial
		this.actionList = new ActionList();	//lista de acciones
		this.isFalling = false;
		this.isBig = true;
	}
	
	protected Mario()
	{
		super();
		this.actionList = new ActionList();	//lista de acciones
		this.isFalling = false;	//lo modifica el parse
		this.isBig = false;	//lo modifica el parse
	}

	/**
	 *  Implements the automatic update	
	 */
	public void update() {	
		Position prevPos = pos;
		// 1ºaplicar acciones del jugador a Mario
		actionList.processActions(this);

		//si Mario no se ha movido con las acciones del usuario
		if(this.pos.equals(prevPos)) 
		{
			//2º aplicar movimiento automatico
			this.executeAutoMovement();
		}

		//3ºcolision con otros objetos
		game.doInteractionsFrom(this);		
	}	
	
	@Override
	public void dead()
	{
		//actualizo numero de vidas del player
		this.game.updateLives();
		
		//si el numero de vidas es 0
		if (game.getLives() == 0) 
		{
			super.dead();	//mario muere -> isAlive = false;
		} 
		else {
			//si no es Grande o la posicion de mario esta fuera de los rangos del tablero
			if (!this.isBig || !this.pos.isInBoard()) {
				super.dead();	//mario muere
				game.marioDies();	//reseteo el nivel
			}
		}
	}

	//agregar accion a la lista de acciones de Mario
	public void addAction(Action action)
	{
		this.actionList.add(action);
	}
	
	//icono de Mario
	 public String getIcon() {
		 String icon = null;
		 
         switch (this.dir) {
             case LEFT:
                 icon = Messages.MARIO_LEFT;
                 break;
             case STOP:
                 icon = Messages.MARIO_STOP;
                 break;
             default:
                 icon = Messages.MARIO_RIGHT;
                 break;
         }
         
         return icon;
     }

	 //lo llamo desde isInPosition()
		private List<Position> occupiedPositions() {
			// lista para guardar las posiciones que ocupa Mario
			List<Position> occupiedPositions = new ArrayList<>();

			occupiedPositions.add(pos);
			// si Mario es grande
			if (this.isBig) {
				// guardo tambien la posicion de arriba
				Position posAbove = new Position(Action.UP, pos);
				occupiedPositions.add(posAbove);
			}
			
			return occupiedPositions;	//devuelvo la lista de posiciones que ocupa Mario
		}
	 
		@Override
		public boolean isInPosition(Position p) 
		{
		    boolean inPosition = false;
		    List<Position> positions = occupiedPositions();	//posiciones que ocupa Mario
		    int i = 0;
		    
		    if(this.isAlive())
		    {
			    // mientras queden posiciones y aún no haya coincidido
			    while (i < positions.size() && !inPosition) 
			    {
			    	//si la posicion que busco (p) coincide con alguna de la lista
			    	if(positions.get(i).equals(p)) 
			    	{
			    		inPosition = true;	//Mario esta en esa posicion
			    	}
			        
			        ++i;
			    }	
		    }
		    
		    return inPosition;
		}
		
		private void applyActionLeftRight(Action act)
		{
			Position newPos = new Position(act, pos);
	        if (!game.isSolid(newPos) && !newPos.isOutOfBoardSides()) {
	            this.dir = act; // cambia la dirección horizontal
	            pos = newPos;
	        }
	        else if (game.isSolid(newPos))
	        {
	        	this.dir = act == Action.RIGHT ? Action.LEFT : Action.RIGHT;
			}
		}
		
		private void applyActionDown(Action act)
		{
			Position below = new Position(act, pos);

			if (game.isSolid(below)) {
				// está en el suelo → STOP
				this.dir = Action.STOP;
			} else {
				// está en el aire → cae hasta el suelo
				isFalling = true;
				// mientras que lo que haya debajo de Mario no sea solido o Mario no se salga
				// del tablero
				while (!game.isSolid(below) && !below.isOutOfBoardBottom()) {
					pos = below;
					below = new Position(act, pos);
					this.game.doInteractionsFrom(this);			}
				if (below.isOutOfBoardBottom()) {
					this.dead();
				}
			}
		}
		
		private void applyActionUp(Action act) 
		{
			isFalling = true;
	        Position upPos = new Position(act, pos);
	        if (!game.isSolid(upPos)) {
	            pos = upPos;
	        }
		}

		public void applyAction(Action act) {

		    switch (act) {
		        case LEFT:
		        case RIGHT:
		            this.applyActionLeftRight(act);
		            break;

		        case UP:
		        	this.applyActionUp(act);
		            break;

		        case DOWN:
		        	this.applyActionDown(act);
		            break;

		        case STOP:
		            this.dir = act;
		            break;
		    }
		    
		    this.game.doInteractionsFrom(this);
		}
		

	@Override
	public boolean interactWith(GameItem item) {
		 boolean canInteract = false;
		 int i = 0;
		 
		 while(i < this.occupiedPositions().size() && !canInteract)
		 {
			 if (item.isInPosition(this.occupiedPositions().get(i)) || (item.isSolid() && item.isInPosition(new Position(Action.UP, this.occupiedPositions().get(i)))))
				canInteract = true;
			 
			 ++i;
		 }
		 
		    if (canInteract) {
		        item.receiveInteraction(this); // << segundo despacho
		    }
		    
		    return canInteract;
	}

	@Override
	public boolean receiveInteraction(Land obj) {return false; } //no recibe interaccion por parte de land

	@Override
	//la puerta es estatica, por lo que es exit door quien recibe la interaccion 
	//y quien decide que el game acaba
	public boolean receiveInteraction(ExitDoor obj) { return true; } 

	@Override
	public boolean receiveInteraction(Mushroom mushroom)
	{
		if (!this.isBig) {
			this.isBig = true;
		}
		
		return true;
	} 
	
	@Override
	public boolean receiveInteraction(Mario obj) { return false; } //no recibe interaccion por parte de Mario

	@Override
	public boolean receiveInteraction(Box box) 
	{
		return true;
	}
	
	@Override
	public boolean receiveInteraction(Goomba obj) {
		
			//si es grande
			if (this.isBig) {
				for (Position position : this.occupiedPositions()) {
					if(obj.isInPosition(position))
						this.handleGoombaCollision(obj);
				}
			}
			
			else
			{
				this.handleGoombaCollision(obj);
			}		
		return true;
	}
	
	private void handleGoombaCollision(Goomba goomba) {
		
		if (!goomba.isInAir()) {
			if (this.isBig) {
				if(!this.isInAir())
					this.isBig = false;
			}
			else
				this.dead();
		}
		else {
			if (this.isBig) {

				this.isBig = false;
				if(!this.isInAir()) {
					goomba.receiveInteraction(this);
				}
			}
			else
				this.dead();
		}
	}
		
	@Override
	public String toString()
	{
		StringBuilder sb = new StringBuilder();

	    sb.append("Mario ")
	      .append(this.isAlive() ? "[alive] " : "[dead] ");

	    // Mostrar posiciones
	    if (this.isBig) {
	        sb.append("Positions: ");
	        for (Position p : this.occupiedPositions()) {
	            sb.append(p).append(" ");
	        }
	    } else {
	        sb.append(pos).append(" ");
	    }

	    sb.append(this.isBig ? "BIG " : "TINY ")
	      .append("moving ").append(this.dir);

	    return sb.toString();
	}

	@Override
	protected GameObject parse(String[] objWords, GameWorld game) {
		
		Mario m = (Mario) super.parse(objWords, game);
		
		if (m != null) {
			if (objWords.length == 4) {
				if (objWords[3].equalsIgnoreCase("B") || objWords[3].equalsIgnoreCase("BIG")) {
					this.isBig = true;
				}
				
				game.setMario(m);
			}
		}
		
		return m;
	}

	@Override
	protected String getName() { return MARIO_NAME; }

	@Override
	protected String getShortcut() { return MARIO_SHORTCUT; }

	@Override
	public GameObject copy() {	return new Mario(); }
}
